# entrenar_modelo_ocupacion.py
import pandas as pd, joblib
from sklearn.model_selection import train_test_split, GridSearchCV
from sklearn.preprocessing import OneHotEncoder
from sklearn.compose import ColumnTransformer
from sklearn.pipeline import Pipeline
from xgboost import XGBRegressor

def cargar_entrenar_guardar():
    df = pd.read_csv("C:/Users/JorgePJ/Downloads/Dataset_de_Ocupaci_n_Sint_tico.csv")

    # nuevas variables
    df["es_fin_de_semana"] = df["dia_semana"].isin(["Saturday", "Sunday"]).astype(int)
    df["hora_rango"] = pd.cut(
        df["hora"], bins=[0, 6, 12, 18, 24],
        labels=["noche", "mañana", "tarde", "noche2"]
    )

    X = df[["linea", "parada", "hora", "dia_semana",
            "es_fin_de_semana", "hora_rango"]]
    y = df["ocupacion"]

    pre = ColumnTransformer(
        [("cat", OneHotEncoder(handle_unknown="ignore"),
          ["dia_semana", "hora_rango"])],
        remainder="passthrough"
    )

    pipe = Pipeline([
        ("pre", pre),
        ("reg", XGBRegressor(
            n_estimators=150,   # usa los mejores hiperparámetros
            max_depth=5,
            random_state=42
        ))
    ])

    pipe.fit(X, y)
    joblib.dump(pipe, "modelo_ocupacion.pkl")
    print("✅ Pipeline completo guardado en modelo_ocupacion.pkl")

if __name__ == "__main__":
    cargar_entrenar_guardar()
