from fastapi import Depends
from fastapi.security import HTTPBearer, HTTPAuthorizationCredentials
from security.jwt import verify_token
from fastapi import HTTPException, status

security = HTTPBearer()

def get_current_user(credentials: HTTPAuthorizationCredentials = Depends(security)):
    try:
        return verify_token(credentials.credentials)
    except Exception:
        raise HTTPException(
            status_code=status.HTTP_401_UNAUTHORIZED,
            detail="Invalid or expired token"
        )