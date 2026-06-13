from fastapi.testclient import TestClient
from app.main import app

client = TestClient(app)

def test_ingestion_ok():
    response = client.post(
        "/ingest/",
        headers={"X-API-Key": "SECRET_DEVICE_KEY"},
        json={
            "device_id": "ESP32_01",
            "animal_id": "ANIMAL_001",
            "temperature": 38.5,
            "heart_rate": 80,
            "movement": True,
            "activity": "walk",
            "timestamp": "2025-01-01T10:00:00"
        }
    )
    assert response.status_code == 200
    assert response.json()["activity_level"] > 0

