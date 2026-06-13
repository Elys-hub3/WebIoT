from fastapi import APIRouter, Depends
from sqlalchemy.orm import Session
from security.dependencies import get_current_user

import crud, schemas
from database import SessionLocal

router = APIRouter(prefix="/animals", tags=["Animals"])

@router.get("/animals")
def get_animals(user=Depends(get_current_user)):
    return {"message": "Accès autorisé", "user": user}

def get_db():
    db = SessionLocal()
    try:
        yield db
    finally:
        db.close()


@router.get("/")
def read_animals(db: Session = Depends(get_db)):
    return crud.get_animals(db)

@router.get("/{animal_id}")
def read_animal(animal_id: int, db: Session = Depends(get_db)):
    return crud.get_animal(db, animal_id)


@router.post("/")
def create_animal(animal: schemas.AnimalCreate, db: Session = Depends(get_db)):
    return crud.create_animal(db, animal)


@router.put("/{animal_id}")
def update_animal(animal_id: int, animal: schemas.AnimalCreate, db: Session = Depends(get_db)):
    return crud.update_animal(db, animal_id, animal)


@router.delete("/{animal_id}")
def delete_animal(animal_id: int, db: Session = Depends(get_db)):
    return crud.delete_animal(db, animal_id)