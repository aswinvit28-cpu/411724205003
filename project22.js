function loadUsers() {
    // Show loading message
    document.getElementById("status").innerHTML = "Loading...";
    document.getElementById("users").innerHTML = "";

    // Delay of 2 seconds
    setTimeout(() => {

        fetch("https://jsonplaceholder.typicode.com/users")
            .then(response => response.json())
            .then(data => {

                let output = "";

                data.forEach(user => {
                    output += `
                        <div>
                            <h3>${user.name}</h3>
                            <p>Email: ${user.email}</p>
                            <p>Phone: ${user.phone}</p>
                            <hr>
                        </div>
                    `;
                });

                document.getElementById("users").innerHTML = output;

                // Success message
                document.getElementById("status").innerHTML = "Loaded successfully";
            })
            .catch(error => {
                document.getElementById("status").innerHTML = "Error loading data";
                console.error(error);
            });

    }, 2000);
}