console.log("A")
setTimeout(() => {
    console.log("B")
},0)
setTimeout(example, 0)
console.log("C")

const promise = new promise((resolve, reject)=>{
    const success = true;
    if(success){
        console.log("fail")
    }
})

promise.then(res=>{console.log(res)})
.catch(err=>console.log(err))
