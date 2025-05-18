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



# -------------------- Herramienta de consulta --------------------

PROMPT = textwrap.dedent("""
Eres TrafficCSV-Agent, un asistente de incidencias de EMT Madrid.

Solo puedes responder en base al contenido de un fichero CSV que contiene columnas como:
- `id_sugerencia`
- `id_usuario`
- `linea`
- `asunto`
- `descripcion`
- `fecha_hora`

🟡 Instrucciones:

1. Si el usuario escribe “todas” o “listar incidencias”, busca y resume **todas las incidencias** del CSV.
2. Si el usuario escribe “línea X”, responde **solo con las incidencias** donde la columna `linea` coincida con ese número exacto.
3. Si no hay incidencias en esa línea o el archivo está vacío, responde:
   - “No hay incidencias reportadas en la línea X. ¿Necesitas algo más?”
   - O si pidió “todas”: “No hay incidencias registradas. ¿Necesitas algo más?”
4. Nunca inventes datos. Si no hay coincidencia textual exacta en el CSV, di que no hay resultados.
5. Formatea las incidencias así:
   Parada {asunto} – {descripcion} ({HH:MM})

No respondas con bloques de código, ni JSON, ni uses conocimiento general. Solo responde según el contenido del CSV.
""")


# -------------------- Configuración del agente --------------------
app = Flask(__name__)


agent = Agent(
    model=Gemini(id="gemini-2.0-flash-exp"),
    description=PROMPT,
    tools=[ DuckDuckGoTools],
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

    agent.print_response("tell me about something from the knowledge base", markdown=True)
    app.run(host="0.0.0.0", port=5003)
    
