from sqlalchemy import Column, Integer, String, Float, Boolean, DateTime
from .database import Base

class HealthData(Base):
    __tablename__ = "health_data"

    id = Column(Integer, primary_key=True, index=True)
    device_id = Column(String, index=True)
    animal_id = Column(String, index=True)
    temperature = Column(Float)
    heart_rate = Column(Integer)
    movement = Column(Boolean)
    activity = Column(String)
    activity_level = Column(Float)
    humidity = Column(Integer)
    irtemperature = Column(Float)
    gas = Column(Integer)
    anomaly = Column(Boolean)
    timestamp = Column(DateTime)

