from fastapi import FastAPI
from database import Base, engine
from shared.routers import animal
from fastapi import Query
from fastapi import FastAPI, WebSocket
from shared.websocket.sensors_ws import websocket_endpoint
from services.reproduction-service.routers import router



Base.metadata.create_all(bind=engine)

app = FastAPI(title="repro API")

app.include_router(animal.router)
app.include_router(router.router)


