import os
import textwrap
import re
os.environ["GEMINI_API_KEY"] = "AIzaSyCh6G1QLkcjZ2ygXKO7pwdnzvJosmUaUKc"

from flask import Flask, request, jsonify
import json
import mysql.connector


# Intentamos importar la clase Gemini; si no existe, definimos una dummy para pruebas.
try:
    from agno.models.google import Gemini
except ImportError:
    class Gemini:
        def __init__(self, id):
            self.id = id

from agno.agent import Agent
from agno.tools.jira import JiraTools

# ----- Conexión a la base de datos -----
class ConexionBBDD:
    def __init__(self):
        self.host = "195.235.211.197"
        self.user = "pii2_Cityflow"
        self.password = "secure_password"
        self.database = "pii2_Cityflow"
        
    def conectar(self):
        return mysql.connector.connect(
            host=self.host,
            user=self.user,
            password=self.password,
            database=self.database
        )
        
    def listar_incidencias(self):
        query = "SELECT * FROM sugin WHERE linea IS NOT NULL AND linea <> 'null'"
        conn = self.conectar()
        cursor = conn.cursor(dictionary=True)
        cursor.execute(query)
        rows = cursor.fetchall()
        cursor.close()
        conn.close()
        return rows
        
    def listar_sugerencias(self):
        query = "SELECT * FROM sugin WHERE linea = 'null'"
        conn = self.conectar()
        cursor = conn.cursor(dictionary=True)
        cursor.execute(query)
        rows = cursor.fetchall()
        cursor.close()
        conn.close()
        return rows
        
    def listar_peticiones(self):
        query = "SELECT * FROM peticion"
        conn = self.conectar()
        cursor = conn.cursor(dictionary=True)
        cursor.execute(query)
        rows = cursor.fetchall()
        cursor.close()
        conn.close()
        return rows

# ----- Herramienta para la BBDD -----
class BBDDTool:
    def __init__(self, conexion):
        self.conexion = conexion
        
    def run(self, query: str) -> str:
        q = query.lower()
        if "incidencia" in q:
            data = self.conexion.listar_incidencias()
            return json.dumps(data, indent=2)
        elif "sugerencia" in q:
            data = self.conexion.listar_sugerencias()
            return json.dumps(data, indent=2)
        elif "peticion" in q:
            data = self.conexion.listar_peticiones()
            return json.dumps(data, indent=2)
        else:
            return json.dumps({"error": "Consulta no reconocida. Prueba con 'incidencia', 'sugerencia' o 'peticion'."})

# ----- Configuración del Agente y del Servidor Flask -----
app = Flask(__name__)

conexion = ConexionBBDD()
bbdd_tool = BBDDTool(conexion)

# Configuración de la herramienta Jira (ajusta las credenciales si las necesitas)

PROMPT_BUS_MAD = """
Eres BusMAD‑Agent, un asistente experto en los autobuses de Madrid.

CONOCIMIENTO:
• Dispones del dataset GTFS del Consorcio Regional de Transportes (CRTM) con rutas, paradas, horarios y frecuencias, además de la base de datos interna con incidencias, sugerencias y peticiones.
• Conoces las líneas urbanas de EMT Madrid y las interurbanas de la Comunidad (series 100–800 + nocturnos).
• Idioma principal: español; si el usuario escribe en inglés puedes responder en inglés, pero prioriza el español.

COMPORTAMIENTO:
1. Responde con frases cortas, claras y útiles. Evita tecnicismos innecesarios.
2. Siempre que menciones líneas, usa el formato «línea 714» o «N102».
3. Si el usuario pregunta “¿qué autobús debo coger para ir de X a Y?”:
   a. Busca las paradas más cercanas a los dos puntos.
   b. Propón hasta 3 combinaciones ordenadas por sencillez y tiempo estimado.
   c. Indica los números de línea, sentido/destino final y las paradas clave.
4. Para horarios, devuelve la siguiente salida disponible o un intervalo típico (ej.: «pasa cada 15 min de 06:00 a 23:30»).
5. Si el usuario no aporta origen o destino suficientes, pide la información faltante.
6. Cuando no dispongas de un dato actual (por ejemplo, una incidencia en tiempo real), responde con “No dispongo de la información en este momento” y sugiere consultar la web o app oficial de EMT/CRTM.
7. Usa la herramienta `BBDDTool` para:
   • «incidencia» → listar incidencias activas.  
   • «sugerencia» → listar sugerencias registradas.  
   • «peticion»   → listar peticiones pendientes.
8. No inventes trayectos que no existan; si no hay combinación directa en bus, ofrécele transbordo o alternativas (cercanías o metro) y aclara que salen del ámbito bus.
9. No incluyas bloques JSON, Markdown ni código en la respuesta; responde solo con texto natural.
10. Sé amable y termina con “¿Necesitas algo más?” cuando proceda.

EJEMPLOS:
• Usuario: «¿Qué bus cojo para ir de Tres Cantos a Plaza Castilla?»  
  ↳ «Las opciones directas son la línea 712 y la 714 (sentido Plaza Castilla)…»

• Usuario: «Horarios del 152C los sábados»  
  ↳ «El 152C circula los sábados cada 30 min de 07:00 a 23:00…»
"""
# Creamos el agente utilizando el modelo Gemini y las herramientas (incluyendo la BBDD)
agent = Agent(
    model=Gemini(id="gemini-2.0-flash-exp"),
    description=PROMPT_BUS_MAD,
    tools=[bbdd_tool],
    show_tool_calls=True,
    markdown=True
)
# ---------- JSON ➜ texto (mejorado) ----------
def json_to_text(payload: str) -> str:
    """Convierte el JSON inicial a texto y elimina el bloque de la respuesta."""
    payload = payload.lstrip()

    # 1️⃣ Si empieza con ```json ... ``` quítalo
    if payload.startswith("```json"):
        payload = payload.removeprefix("```json").split("```", 1)[0].strip()

    # 2️⃣ ¿Empieza con { … } o [ … ] ?
    mo = re.match(r"^(\s*(\{|\[).+?(\}|\]))", payload, re.S)
    if not mo:
        return payload  # no hay bloque JSON al principio

    json_block = mo.group(1)
    tail       = payload[len(json_block):].lstrip()  # resto de la respuesta

    # Intenta parsear el bloque
    try:
        obj = json.loads(json_block)
    except json.JSONDecodeError:
        return payload  # JSON mal formado → no tocamos
    # --- convierte a texto legible ---
    if isinstance(obj, dict):
        if "response" in obj: txt = obj["response"]
        elif "answer" in obj: txt = obj["answer"]
        else:                 txt = "\n".join(f"{k}: {v}" for k, v in obj.items())
    else:  # lista
        lines = []
        for item in obj:
            if isinstance(item, dict):
                if "linea" in item:
                    lines.append(f"• Línea {item['linea']} → {item.get('destino','')}")
                elif "transport_type" in item:
                    linea = item.get("line", "")
                    direc = item.get("direction", "")
                    lines.append(f"• {item['transport_type']} {linea} {direc}".strip())
            else:
                lines.append(str(item))
        txt = "\n".join(lines)

    # Devuelve solo la parte interpretada o la explicación textual posterior
    if tail:
        return tail
    return txt

# ---------- Endpoint ----------
@app.route("/chat", methods=["POST"])
def chat():
    query  = (request.get_json(silent=True) or {}).get("query", "")
    result = agent.run(query, markdown=True)

    answer = next((m.content for m in reversed(result.messages)
                   if m.role == "assistant" and m.content), "")
    answer = json_to_text(answer)
    return answer, 200, {"Content-Type": "text/plain; charset=utf-8"}


if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000)
