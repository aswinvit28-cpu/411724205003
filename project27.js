// Get elements
let messageInput = document.getElementById("messageInput");
let addBtn = document.getElementById("addBtn");
let clearBtn = document.getElementById("clearBtn");
let messagesDiv = document.getElementById("messages");
let count = document.getElementById("count");
let status = document.getElementById("status");

// Character count
messageInput.addEventListener("input", function () {
    count.textContent = "Character Count: " + messageInput.value.length;
});

// Add message
addBtn.addEventListener("click", function () {
    let text = messageInput.value.trim();

    if (text === "") {
        status.textContent = "Please enter a message!";
        status.style.color = "red";
        return;
    }

    // create message element
    let msg = document.createElement("p");
    msg.classList.add("message");
    msg.textContent = text;

    messagesDiv.appendChild(msg);

    // clear input
    messageInput.value = "";
    count.textContent = "Character Count: 0";

    status.textContent = "Message added!";
    status.style.color = "lightgreen";
});

// Clear all messages
clearBtn.addEventListener("click", function () {
    let msgs = document.querySelectorAll(".message");

    msgs.forEach(m => m.remove());

    status.textContent = "All messages cleared!";
    status.style.color = "orange";
});