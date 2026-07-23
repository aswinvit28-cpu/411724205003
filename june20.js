fetch("https://jsonplaceholder.typicode.com/posts/23")
{
    method: "PATCH",
    headers: {
        'content-type': 'application/json'
    },
    body: JSON.stringify({
        body: 'patch',
        userId: 19
    })
}
.then(response => response.json())
.then(data => console.log(data));
