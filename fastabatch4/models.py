from sqlalchemy import Column
from sqlalchemy.orm import declarative_base

base = declarative_base()

class User(base):
    __tablename__ = "user"
    id = Column(Integer, primary_key=True)
    name = Column(String(100))
    
