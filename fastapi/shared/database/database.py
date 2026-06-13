from pymongo import MongoClient
from sqlalchemy import create_engine
from sqlalchemy.orm import sessionmaker, declarative_base
from models import Base
import os

client = MongoClient("mongodb://localhost:27017")
db = client["smart_farm"]
health_collection = db["health_data"]
ai_results_collection = db["ai_results"]

def save_sensor_data(data):
    health_collection.insert_one(data)

DATABASE_URL = os.getenv("DATABASE_URL")

engine = create_engine(DATABASE_URL, future=True)
SessionLocal = sessionmaker(autocommit=False, autoflush=False, bind=engine)

Base = declarative_base()