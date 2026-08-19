import { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

function LoginPage() {

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");

    const navigate = useNavigate();

    const handleLogin = async () => {

        try {

            const response = await axios.post(
                "http://localhost:8080/auth/login",
                {
                    email,
                    password
                }
            );

            console.log(response.data);

            if (response.data.success) {

                // Save email for OTP verification
                localStorage.setItem("userEmail", email);

                alert(response.data.message);

                navigate("/verify-otp");

            } else {

                alert(response.data.message);

            }

        } catch (error) {

            console.error(error);

            if (error.response) {

                alert(error.response.data.message);

            } else {

                alert("Unable to connect to backend.");

            }
        };
    };

    return (
        <div
            style={{
                height: "100vh",
                display: "flex",
                justifyContent: "center",
                alignItems: "center",
                backgroundColor: "#f4f6f9",
            }}
        >
            <div
                style={{
                    width: "400px",
                    padding: "30px",
                    backgroundColor: "white",
                    borderRadius: "10px",
                    boxShadow: "0px 0px 10px rgba(0,0,0,0.1)",
                }}
            >
                <h2 style={{ textAlign: "center" }}>
                    Login
                </h2>

                <input
                    type="email"
                    placeholder="Enter Email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                    style={{
                        width: "100%",
                        padding: "10px",
                        marginTop: "15px",
                        marginBottom: "15px"
                    }}
                />

                <input
                    type="password"
                    placeholder="Enter Password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    style={{
                        width: "100%",
                        padding: "10px",
                        marginBottom: "20px"
                    }}
                />

                <button
                    onClick={handleLogin}
                    style={{
                        width: "100%",
                        padding: "10px",
                        backgroundColor: "#1e3a8a",
                        color: "white",
                        border: "none",
                        cursor: "pointer",
                        borderRadius: "5px"
                    }}
                >
                    Login
                </button>

            </div>
        </div>
    );
}

export default LoginPage;