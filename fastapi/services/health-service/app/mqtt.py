import json
import threading
import logging
import paho.mqtt.client as mqtt
from datetime import datetime
from database import health_collection
from shared.schemas.sensor_schema import HealthDataCreate
from utils import compute_activity_level, detect_anomaly
from shared.websocket.manager import manager
from shared.ai.predictor import behavior_score, detect_heat


logging.basicConfig(level=logging.INFO)

MQTT_BROKER = "localhost"
MQTT_PORT = 1883
MQTT_TOPIC = "iot/elevage/animal1"

def on_connect(client, userdata, flags, rc):
    if rc == 0:
        logging.info("✅ MQTT connecté")
        client.subscribe(MQTT_TOPIC)
    else:
        logging.error(f"❌ MQTT erreur connexion: {rc}")

def on_message(client, userdata, msg):
    try:
        payload = json.loads(msg.payload.decode())

        # Validation Pydantic
        data = HealthDataCreate(**payload)

        activity_level = compute_activity_level(
            data.activity.value,
            data.heart_rate
        )

        anomaly = detect_anomaly(data)

        record = {
            **payload,
            "activity_level": activity_level,
            "anomaly": anomaly,
            "received_at": datetime.utcnow()
        }

        health_collection.insert_one(record)

        if anomaly:
            logging.warning(f"🚨 Anomalie détectée : {record}")

    except Exception as e:
        logging.error(f"MQTT processing error: {e}")

def on_message_detect(client, userdata, msg):
    data = json.loads(msg.payload)

    data["score"] = behavior_score(data)
    data["heat"] = detect_heat(data)

    save_sensor_data(data)

async def process_data(data):

    data["score"] = behavior_score(data)
    data["heat"] = detect_heat(data)

    await manager.broadcast(data)

def start_mqtt_listener():
    client = mqtt.Client(
        client_id="health_service",
        clean_session=True
    )

    client.on_connect = on_connect
    client.on_message = on_message, on_message_detect
    client.connect(MQTT_BROKER, MQTT_PORT, keepalive=60)

    client.loop_start()

