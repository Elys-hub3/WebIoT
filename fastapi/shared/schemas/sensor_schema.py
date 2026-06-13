from pydantic import BaseModel, Field, field_validator
from datetime import datetime
from enum import Enum
from typing import Dict

class ActivityType(str, Enum):
    REST = "rest"
    WALK = "walk"
    RUN = "run"

class IMU(BaseModel):
    accelerometer: Dict[str, float]
    gyroscope: Dict[str, float]
    orientation: Dict[str, float]

class HealthDataCreate(BaseModel):
    device_id: str = Field(..., example="ESP32_01")
    animal_id: str = Field(..., example="ANIMAL_001")
    temperature: float = Field(..., gt=30, lt=45)
    activity: float
    activity_type: ActivityType
    movement: bool
    movement_calc: float
    irtemperature: float = Field(..., gt=30, lt=45)
    gas: int = Field(..., gt=20, lt=200)
    enclos_temp: float = Field(..., gt=30, lt=45)
    humidity: int = Field(..., gt=20, lt=200)
    timestamp: datetime
    imu: IMU

    @field_validator("temperature")
    def detect_temperature_anomaly(cls, v):
        if v > 40:
            raise ValueError("🚨 Température critique détectée")
        return v

class HealthDataOut(HealthDataCreate):
    id: int
    activity_level: float
    anomaly: bool

    class Config:
        from_attributes = True

