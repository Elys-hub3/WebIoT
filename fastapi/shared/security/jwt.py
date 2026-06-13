from jose import jwt, JWTError
from fastapi import HTTPException

SECRET_KEY = "mORaZh58gSkNek6+TI796Khqlow6ZwIYSU0k59xixVc="  # même que Spring
ALGORITHM = "HS256"

def verify_token(token: str):
    try:
        payload = jwt.decode(token, SECRET_KEY, algorithms=[ALGORITHM])
        return payload
    except JWTError:
        raise HTTPException(status_code=401, detail="Invalid token")