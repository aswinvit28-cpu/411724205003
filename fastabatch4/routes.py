from fastapi import APIRouter

router = APIRouter()

@router.get("/getdata")
def get_data():
    return "Get Data"


@router.post("/postdata")
def post_data(name):
    return "Post Data" + name


@router.put("/putdata")
def put_data():
    return "Put Data"


@router.patch("/patchdata")
def patch_data():
    return "Patch Data"


@router.delete("/deletedata")
def delete_data():
    return "Delete Data"
