from fastapi import FastAPI, HTTPException
from fastapi import APIRouter, Depends


router = APIRouter()


@router.get("/")
