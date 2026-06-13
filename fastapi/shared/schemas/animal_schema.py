from pydantic import BaseModel
from datetime import date

class AnimalBase(BaseModel):
    tag_id: str
    name: str
    species: str
    breed: str
    sex: str
    weight: float
    birth_date: date
    age: int
    status: str

class AnimalCreate(AnimalBase):
    pass

class Animal(AnimalBase):
    id: int

    class Config:
        orm_mode = True