from sqlalchemy import Column, Integer, String, Int, Float, Date
from database import Base

class Animal(Base):
    __tablename__ = "animals"

    id = Column(Integer, primary_key=True, index=True)
    tag_id = Column(String, unique=True, index=True)
    name = Column(String)
    species = Column(String)
    breed = Column(String)
    sex = Column(String)
    weight = Column(Float)
    birth_date = Column(Date)
    age = Column(Int)
    status = Column(String)