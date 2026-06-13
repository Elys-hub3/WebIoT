from fastapi import WebSocket, Query, WebSocketDisconnect
from security.jwt import verify_token
from websocket.manager import manager

async def websocket_endpoint(websocket: WebSocket, token: str = Query(...)):

    try:
        user = verify_token(token)
    except Exception:
        await websocket.close(code=1008)  # Policy violation
        return

    await manager.connect(websocket)

    try:
        while True:
            data = await websocket.receive_text()
            # tu peux traiter les données ici
    except WebSocketDisconnect:
        manager.disconnect(websocket)