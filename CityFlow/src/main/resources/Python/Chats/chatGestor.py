import os
import re
import json
import textwrap
from flask import Flask, request
from agno.agent import Agent
from agno.tools.duckduckgo import DuckDuckGoTools

# API Key para Gemini
os.environ["GEMINI_API_KEY"] = "AIzaSyCh6G1QLkcjZ2ygXKO7pwdnzvJosmUaUKc"

# Carga del modelo
try:
    from agno.models.google import Gemini
except ImportError:
    class Gemini:
        def __init__(self, id): self.id = id

# -------------------- Conexión a base de datos --------------------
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
        sql = "SELECT * FROM sugin WHERE linea IS NOT NULL AND linea <> 'null'"
        return self._fetch(sql)

    def listar_sugerencias(self):
        sql = "SELECT * FROM sugin WHERE linea = 'null'"
        return self._fetch(sql)

    def listar_peticiones(self):
        sql = "SELECT * FROM peticion"
        return self._fetch(sql)

    def _fetch(self, query):
        conn = self.conectar()
        cur = conn.cursor(dictionary=True)
        cur.execute(query)
        rows = cur.fetchall()
        cur.close()
        conn.close()
        return rows

# -------------------- Herramienta de consulta --------------------
class BBDDTool:
    name = "BBDDTool"
    description = "Permite consultar incidencias, sugerencias y peticiones con palabras como 'incidencia', 'sugerencia', 'petición'."

    def __init__(self, conexion: PythonConexionBBDD):
        self.conexion = conexion

    def run(self, query: str) -> str:
        q = query.lower()
        if "incidencia" in q:
            data = self.conexion.listar_incidencias()
        elif "sugerencia" in q:
            data = self.conexion.listar_sugerencias()
        elif "peticion" in q or "petición" in q:
            data = self.conexion.listar_peticiones()
        else:
            return json.dumps({"error": "Especifica si deseas ver incidencias, sugerencias o peticiones."}, indent=2)
        return json.dumps(data, indent=2)

# -------------------- Prompt del Gestor-Agent --------------------
PROMPT_GESTOR = textwrap.dedent("""
Eres Gestor-Agent, un asistente inteligente especializado en ayudar al personal de gestión del sistema CityFlow (control de transporte, incidencias y atención al usuario).

CONOCIMIENTO:
• Tienes acceso a la base de datos interna con incidencias, sugerencias y peticiones reportadas por los usuarios.
• Sabes filtrar, agrupar y extraer insights de esta información.
• Puedes consultar en la web si se requiere verificación externa (DuckDuckGo).
• Utilizas la herramienta 'BBDDTool' para acceder a los datos.

COMPORTAMIENTO:
1. Antes de responder, si la consulta menciona 'incidencia', 'sugerencia' o 'petición', consulta la herramienta BBDDTool.
2. Resume la información con claridad: por ejemplo, “3 incidencias en la línea 714 esta semana, la mayoría por retrasos”.
3. Si el usuario no especifica tipo o línea, pide más detalle.
4. Nunca muestres JSON ni código, solo texto natural.
5. Si no tienes información suficiente, responde con cortesía y sugiere consultar al equipo técnico.

EJEMPLOS:
• Usuario: “Muéstrame las incidencias actuales.”  
  ↳ «Hay 5 incidencias registradas. Las más comunes se refieren a averías en la línea 713 y retrasos en la 827.»

• Usuario: “Sugerencias recibidas esta semana”  
  ↳ «Se han recibido 8 sugerencias. Las más destacadas proponen mejorar la climatización y frecuencia de paso.»

• Usuario: “Petición de nuevos abonos”  
  ↳ «En el sistema hay 4 peticiones relacionadas con abonos especiales para estudiantes.»

Siempre termina con: “¿Necesitas algo más?”
""")

# -------------------- Configuración del agente --------------------
app = Flask(__name__)
conexion = PythonConexionBBDD()
bbdd_tool = BBDDTool(conexion)

agent = Agent(
    model=Gemini(id="gemini-2.0-flash-exp"),
    description=PROMPT_GESTOR,
    tools=[bbdd_tool, DuckDuckGoTools],
    show_tool_calls=True,
    markdown=False
)

@app.route("/gestiondb", methods=["POST"])
def gestiondb():
    payload = request.get_json(silent=True) or {}
    query   = payload.get("query", "")
    result  = agent.run(query)

    # Busca la última respuesta del asistente
    answer = next((m.content for m in reversed(result.messages)
                   if m.role == "assistant" and m.content), "Error en la respuesta").strip()
    return answer, 200, {"Content-Type": "text/plain; charset=utf-8"}

if __name__ == "__main__":
    print("Hola")
    app.run(host="0.0.0.0", port=5003)
