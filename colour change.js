document.body.style.backgroundColor = "white";

// Create buttons
const redBtn = document.createElement("button");
const blueBtn = document.createElement("button");
const greenBtn = document.createElement("button");

// Text
redBtn.innerText = "Red";
blueBtn.innerText = "Blue";
greenBtn.innerText = "Green";

// Add to page
document.body.appendChild(redBtn);
document.body.appendChild(blueBtn);
document.body.appendChild(greenBtn);

// Click events
redBtn.onclick = () => {
    document.body.style.backgroundColor = "red";
};

blueBtn.onclick = () => {
    document.body.style.backgroundColor = "blue";
};

greenBtn.onclick = () => {
    document.body.style.backgroundColor = "green";
};