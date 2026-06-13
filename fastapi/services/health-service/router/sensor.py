from fastapi import FastAPI, HTTPException
from fastapi import APIRouter, Depends
from typing import List
import threading
from mqtt import start_mqtt_listener
from shared.ai.rules import behavior_score, detect_heat
from shared.database.database import save_sensor_data, health_collection
from models import HealthData

router = APIRouter()

@router.post("/sensor")
def receive_data(data: dict):

    data["score"] = behavior_score(data)
    data["heat"] = detect_heat(data)

    save_sensor_data(data)

    return {"status": "ok", "data": data}

@router.post("/health/ingest")
def ingest_health_data(data: HealthData):
    record = data.dict()
    health_collection.insert_one(record)
    return {"status": "success", "message": "Donnée enregistrée"}

@router.get("/health/{animal_id}", response_model=List[HealthData])
def get_health_data(animal_id: str):
    records = health_collection.find({"animal_id": animal_id})
    if not records:
        raise HTTPException(status_code=404, detail="Aucune donnée trouvée")
    return list(records)

@router.on_event("startup")
def startup_event():
    start_mqtt_listener()
    print("Listener MQTT démarré")

@router.get("/")
def root():
    return {"status": "Microservice Santé opérationnel"}