let token = localStorage.getItem("token");

function login() {
    fetch('/api/auth/login', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({
            username: document.getElementById('username').value,
            password: document.getElementById('password').value
        })
    })
    .then(res => {
        if (!res.ok) {
            throw new Error("Invalid credentials");
        }
        return res.text();
    })
    .then(data => {
        localStorage.setItem("token", data);
        window.location.href = "dashboard.html";
    })
    .catch(err => {
        document.getElementById("error").innerText = err.message;
    });
}
async function register() {

    const username =
        document.getElementById("username").value;

    const password =
        document.getElementById("password").value;

    const response = await fetch('/api/auth/register', {

        method: 'POST',

        headers: {
            'Content-Type': 'application/json'
        },

        body: JSON.stringify({
            username: username,
            password: password,
            role: "ROLE_USER"
        })
    });

    if (response.ok) {

        alert("Registration Successful");

    } else {

        alert("Registration Failed");
    }
}