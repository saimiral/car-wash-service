import { useState } from "react";

function Login({ onLogin }) {

    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");

    function handleLogin() {

        const token = btoa(username + ":" + password);
        localStorage.setItem("auth", token);

        onLogin();
    }

    return (
        <div>
            <h2>Login</h2>

            <input
                placeholder="username"
                value={username}
                onChange={e => setUsername(e.target.value)}
            />

            <input
                type="password"
                placeholder="password"
                value={password}
                onChange={e => setPassword(e.target.value)}
            />

            <button onClick={handleLogin}>
                Login
            </button>
        </div>
    );
}

export default Login;
