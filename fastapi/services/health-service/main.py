from fastapi import FastAPI
from database import Base, engine
from shared.routers import animal
from fastapi import Query
from fastapi import FastAPI, WebSocket
from shared.websocket.sensors_ws import websocket_endpoint
from services.health-service.router import sensor


Base.metadata.create_all(bind=engine)

app = FastAPI(title="Animal API")

app.include_router(animal.router)

app.websocket("/ws/sensors")(websocket_endpoint)

app.include_router(sensor.router)

