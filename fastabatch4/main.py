from fastapi import FastAPI
from routes import router
from models import Base
from models
row database import engine

app = FastAPI()

app.include_router(router)
models.Base.metadata.create_all(bind=engine)