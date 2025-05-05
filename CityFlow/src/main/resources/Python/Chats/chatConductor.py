import os
import re
import json
import textwrap
from flask import Flask, request
from agno.agent import Agent


os.environ["GEMINI_API_KEY"] = "AIzaSyCh6G1QLkcjZ2ygXKO7pwdnzvJosmUaUKc"
try:
    from agno.models.google import Gemini
except ImportError:
    class Gemini:
        def __init__(self, id): self.id = id


import mysql.connector

class PythonConexionBBDD:
    URL      = "195.235.211.197"
    DATABASE = "pii2_Cityflow"
    USER     = "pii2_Cityflow"
    PASS     = "secure_password"

    def conectar(self):
        return mysql.connector.connect(
            host=self.URL,
            user=self.USER,
            password=self.PASS,
            database=self.DATABASE
        )

    def listar_incidencias(self):
        sql = "SELECT id_sugerencia, id_usuario, linea, asunto, descripcion, fecha_hora FROM sugin WHERE linea IS NOT NULL AND linea <> 'null'"
        conn = self.conectar()
        cur  = conn.cursor(dictionary=True)
        cur.execute(sql)
        rows = cur.fetchall()
        cur.close()
        conn.close()
        return rows


class DBTrafficTool:
    name = "DBTrafficTool"
    description = "Consulta incidencias por línea de autobús con 'línea <número>'."

    def __init__(self, conexion: PythonConexionBBDD):
        self.conexion = conexion

    def run(self, query: str) -> str:
        m = re.search(r"línea\s*(\d+)", query.lower())
        if not m:
            return json.dumps({"error":"Indica la línea: 'línea 714'."}, indent=2)
        linea = m.group(1)
        todas  = self.conexion.listar_incidencias()
        filtr = [inc for inc in todas if str(inc.get("linea","")) == linea]
        return json.dumps(filtr, indent=2)


PROMPT = textwrap.dedent("""
Eres TrafficDB‑Agent, asistente de incidencias de EMT Madrid para conductores.

• El usuario pregunta por 'línea X' para conocer incidencias.
• Usa DBTrafficTool para recuperar y filtrar las incidencias.
• Si hay resultados, resume cada uno: “Parada Cibeles – semáforo averiado (08:30)”.
• Si no hay, responde “No hay incidencias reportadas en la línea X.”
• Sin JSON ni código en la respuesta, solo texto natural.
• Termina con “¿Necesitas algo más?”.
""")


app       = Flask(__name__)
conexion  = PythonConexionBBDD()
db_tool   = DBTrafficTool(conexion)
agent     = Agent(
    model      = Gemini(id="gemini-2.0-flash-exp"),
    description= PROMPT,
    tools      = [db_tool],
    show_tool_calls=True,
    markdown   = False
)

def format_answer(raw: str, linea: str) -> str:
    """
    Convierte el JSON de DBTrafficTool en texto amable
    si el agente devolviera JSON por error.
    """
    try:
        data = json.loads(raw)
        if isinstance(data, list):
            if not data:
                return f"No hay incidencias reportadas en la línea {linea}. ¿Necesitas algo más?"
            lines = []
            for inc in data:
                lugar = inc.get("asunto", "Incidencia")
                desc  = inc.get("descripcion", "")
                hora  = inc.get("fecha_hora", "")
                lines.append(f"- {lugar} ({hora}): {desc}")
            return "Incidencias encontradas:\n" + "\n".join(lines) + "\n¿Necesitas algo más?"
    except Exception:
        pass
    return raw

@app.route("/trafficdb", methods=["POST"])
def trafficdb():
    payload = request.get_json(silent=True) or {}
    query   = payload.get("query", "")
    # Extrae línea para formateo
    m      = re.search(r"línea\s*(\d+)", query.lower())
    linea  = m.group(1) if m else ""
    result = agent.run(query)
    # Busca la última respuesta del asistente
    answer = next((m.content for m in reversed(result.messages)
                   if m.role=="assistant" and m.content), "").strip()
    # Si parece JSON, formatea
    if answer.startswith("[") or answer.startswith("{"):
        answer = format_answer(answer, linea)
    return answer, 200, {"Content-Type":"text/plain; charset=utf-8"}

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5002)
