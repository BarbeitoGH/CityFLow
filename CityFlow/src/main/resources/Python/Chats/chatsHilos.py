# launcher_mp.py
from multiprocessing import Process
import intentoProyecto
import chatConductor
import chatGestor
import entrenar_modelo_ocupacion
from servicio_ocupacion import app as ocupacion_app


def run_user():
    intentoProyecto.app.run(host="0.0.0.0", port=5000)

def run_conductor():
    chatConductor.app.run(host="0.0.0.0", port=5002)

def run_gestor():
    chatGestor.app.run(host="0.0.0.0", port=5003)
    

def run_ocupacion():
    ocupacion_app.run(host="0.0.0.0", port=8000)


if __name__ == "__main__":
    p1 = Process(target=run_user)
    p2 = Process(target=run_conductor)
    p3 = Process(target=run_gestor)
    p4 = Process(target=run_ocupacion)
    p1.start()
    p2.start()
    p3.start()
    p4.start()
    p1.join()
    p2.join()
    p3.join()
    p4.join()


