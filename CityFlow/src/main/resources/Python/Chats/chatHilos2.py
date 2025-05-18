# launcher_mp.py
# -------------------------------------------------------------------
# Levanta todos los servicios que tu aplicación Java necesita,
# incluido el daemon de gestos.  Estructura final:
#
# • intentoProyecto               → 5000
# • chatConductor                 → 5002
# • chatGestor                    → 5003
# • servicio_ocupacion (FastAPI)  → 8000
# • gesture_daemon                → 6000   (control start/stop)
# -------------------------------------------------------------------
from multiprocessing import Process
import intentoProyecto, chatConductor, chatGestor
from servicio_ocupacion import app as ocupacion_app
import gestureDaemon                # ← asegúrate de que el archivo está en PYTHONPATH

# ───── wrappers que arrancan cada micro-servicio ───────────────────
def run_user():       intentoProyecto.app.run(host="0.0.0.0", port=5000)

def run_conductor():  chatConductor.app.run(host="0.0.0.0", port=5002)

def run_gestor():     chatGestor.app.run(host="0.0.0.0", port=5003)

def run_ocupacion():  ocupacion_app.run(host="0.0.0.0", port=8000)

def run_gestos():     gestureDaemon.app.run(host="0.0.0.0", port=6000)
# ────────────────────────────────────────────────────────────────────

if __name__ == "__main__":
    processes = [
        Process(target=run_user,       name="chat-usuario"),
        Process(target=run_conductor,  name="chat-conductor"),
        Process(target=run_gestor,     name="chat-gestor"),
        Process(target=run_ocupacion,  name="api-ocupacion"),
        Process(target=run_gestos,     name="daemon-gestos")   # ★ nuevo
    ]

    for p in processes:
        p.start()
        print(f"▶ proceso '{p.name}' iniciado (pid {p.pid})")

    for p in processes:            # bloqueo hasta que cada hijo termine
        p.join()
