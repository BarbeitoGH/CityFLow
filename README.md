🧠 Integración Java–Python: Servicios Inteligentes para CityFlow
Este repositorio incluye una serie de microservicios Python que actúan como backend inteligente para la aplicación Java. Estos servicios se levantan desde un solo punto de entrada (launcher_mp.py) y se comunican con la app principal a través de peticiones HTTP (REST).

⚠️ IMPORTANTE: Todos los scripts .py deben estar en la misma carpeta del proyecto (junto a launcher_mp.py).
Una vez colocados, simplemente ejecuta chatHilos2 desde tu aplicación Java y todo se conectará automáticamente.

🚀 Inicio rápido

1.Clona este repositorio o descarga los scripts en una misma carpeta.

2.Asegúrate de tener Python 3, pip y las siguientes librerías instaladas:
    pip install flask mediapipe opencv-python mysql-connector-python pandas joblib xgboost scikit-learn agno

3.Ejecuta tu aplicación Java (chatHilos2).
  Esto inicia launcher_mp.py, que a su vez lanza todos los servicios necesarios.

🧩 Scripts Python explicados
🔁 launcher_mp.py
Inicia todos los servicios Python en procesos independientes. Es el script principal.
Inicia los siguientes módulos:

Módulo	Puerto	Función
intentoProyecto.py	5000	Chat general (usuario – IA)
chatConductor.py	5002	Chat especializado en incidencias para conductores
chatGestor.py	5003	Chat orientado a gestores
servicio_ocupacion.py	8000	API de predicción de ocupación de autobuses
gestureDaemon.py	6000	Detección de gestos con cámara (envía alertas a Java vía HTTP)

🗨️ Servicios de conversación

🧠 intentoProyecto.py
Asistente conversacional general (BusMAD-Agent), que accede a la base de datos para responder sobre incidencias, sugerencias y peticiones. Usa Gemini 2.0 y herramientas externas (como DuckDuckGo).

🚍 chatConductor.py
Agente para conductores. Especializado en responder sobre incidencias por línea de bus.
Consulta directa a la base de datos vía DBTrafficTool.

🧑‍💼 chatGestor.py
Agente para gestores de flotas. Puede acceder al histórico de validaciones RFID y otros datos.

🤖 Servicios auxiliares

📸 gestureDaemon.py
Microservicio que activa/desactiva la webcam y detecta gestos de la mano (como mostrar 5 dedos dos veces en menos de 10 segundos).
Cuando detecta el gesto, notifica automáticamente a la aplicación Java (HTTP POST).

POST /start → activa la cámara y comienza a escuchar gestos.

POST /stop → detiene el detector.

💡 Este servicio no se activa solo: debe llamarse desde la app Java con /start.

📊 Predicción de ocupación
🧮 servicio_ocupacion.py
API Flask (Puerto 8000) que recibe información de una parada y hora determinada, y responde con una predicción de ocupación.
Requiere previamente entrenar el modelo.

🧠 entrenar_modelo_ocupacion.py
Script que entrena y guarda el modelo de ocupación usando XGBoost.
Entrada: Dataset_ocupacion_ajustada.csv
Salida: modelo_ocupacion.pkl

⚠️ Este script debe ejecutarse solo una vez para generar el modelo antes de lanzar servicio_ocupacion.py.

✅ Estructura recomendada de carpetas
mi_carpeta_proyecto/
├── launcher_mp.py
├── intentoProyecto.py
├── chatConductor.py
├── chatGestor.py
├── servicio_ocupacion.py
├── entrenar_modelo_ocupacion.py
├── gestureDaemon.py
├── modelo_ocupacion.pkl          ← generado al entrenar
└── Dataset_ocupacion_ajustada.csv
