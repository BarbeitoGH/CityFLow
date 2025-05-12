# servicio_ocupacion.py
from flask import Flask, request, jsonify
import joblib, pandas as pd

app = Flask(__name__)
model = joblib.load("modelo_ocupacion.pkl")

# mapeo castellano → inglés
DIA_EN = {
    "Lunes":"Monday", "Martes":"Tuesday", "Miércoles":"Wednesday",
    "Jueves":"Thursday", "Viernes":"Friday", "Sábado":"Saturday", "Domingo":"Sunday"
}

@app.post("/predecir")
def predecir():
    data = request.get_json(force=True)

    # completar campos derivados en el servidor para
    # no duplicar lógica en Java
    dia_en = DIA_EN.get(data["dia_semana"], data["dia_semana"])
    es_finde = 1 if dia_en in ("Saturday", "Sunday") else 0
    hora_rango = pd.cut(
        [data["hora"]], bins=[0,6,12,18,24],
        labels=["noche","mañana","tarde","noche2"]
    )[0]

    df = pd.DataFrame([{
        "linea": data["linea"],
        "parada": data["parada"],
        "hora": data["hora"],
        "dia_semana": dia_en,
        "es_fin_de_semana": es_finde,
        "hora_rango": hora_rango
    }])

    ocupacion = float(model.predict(df)[0])
    return jsonify({"ocupacion": ocupacion})

if __name__ == "__main__":
    # puerto 8000 para coincidir con tu Java
    app.run(host="0.0.0.0", port=8000)
