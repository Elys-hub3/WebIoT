import pandas as pd
from sklearn.ensemble import RandomForestClassifier
import joblib

# dataset CSV
df = pd.read_csv("dataset_animals.csv")

X = df[[
    "temperature", "activity", "movement_calc",
    "gas", "enclos_temp", "humidity",
    "acc_x", "acc_y", "gyro_x", "yaw"
]]

y = df["heat"]

model = RandomForestClassifier(n_estimators=100)
model.fit(X, y)

joblib.dump(model, "heat_model.pkl")