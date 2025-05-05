# launcher_mp.py
from multiprocessing import Process
import intentoProyecto
import chatConductor
import chatGestor

def run_user():
    intentoProyecto.app.run(host="0.0.0.0", port=5000)

def run_conductor():
    chatConductor.app.run(host="0.0.0.0", port=5002)

def run_gestor():
    chatGestor.app.run(host="0.0.0.0", port=5003)

if __name__ == "__main__":
    p1 = Process(target=run_user)
    p2 = Process(target=run_conductor)
    p3 = Process(target=run_gestor)
    p1.start()
    p2.start()
    p3.start()
    p1.join()
    p2.join()
    p3.join()

