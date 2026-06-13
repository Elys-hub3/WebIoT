from sqlalchemy.orm import Session
import models, schemas


def get_animals(db: Session):
    return db.query(models.Animal).all()


def get_animal(db: Session, animal_id: int):
    return db.query(models.Animal).filter(models.Animal.id == animal_id).first()


def create_animal(db: Session, animal: schemas.AnimalCreate):
    db_animal = models.Animal(**animal.dict())
    db.add(db_animal)
    db.commit()
    db.refresh(db_animal)
    return db_animal


def update_animal(db: Session, animal_id: int, animal: schemas.AnimalCreate):
    db_animal = db.query(models.Animal).filter(models.Animal.id == animal_id).first()

    for key, value in animal.dict().items():
        setattr(db_animal, key, value)

    db.commit()
    db.refresh(db_animal)
    return db_animal


def delete_animal(db: Session, animal_id: int):
    db_animal = db.query(models.Animal).filter(models.Animal.id == animal_id).first()
    db.delete(db_animal)
    db.commit()