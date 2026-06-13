from fastapi import FastAPI, HTTPException
from typing import List
import threading


def compute_activity_level(activity_type: str, heart_rate: int) -> float:
    base = {"rest": 1, "walk": 5, "run": 8}
    return min(10, base.get(activity_type, 1) + heart_rate / 50)

def detect_anomaly(data) -> bool:
    return data.temperature > 39.5 or data.heart_rate > 150

def trigger_alert(record):
    if record.temperature >= 40:
        print(f"🚨 ALERTE: {record.animal_id} température critique")
