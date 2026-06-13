from fastapi import APIRouter, Depends
from sqlalchemy.orm import Session
from .schemas import HealthDataCreate, HealthDataOut
from shared.security.jwt import verify_token
from shared.database.database import SessionLocal
from .models import HealthData
from .utils import compute_activity_level

router = APIRouter(prefix="/ingest")

@router.post("/", response_model=HealthDataOut)
def ingest(
    data: HealthDataCreate,
    api_key=Depends(verify_token)
):
    db = SessionLocal()

    activity_level = compute_activity_level(
        data.activity.value, data.heart_rate
    )

    anomaly = data.temperature > 39.5

    record = HealthData(
        **data.model_dump(),
        activity_level=activity_level,
        anomaly=anomaly
    )

    db.add(record)
    db.commit()
    db.refresh(record)
    return record

