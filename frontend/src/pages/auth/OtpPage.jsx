import { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

function OtpPage() {

    const [otp, setOtp] = useState("");

    const navigate = useNavigate();

    const email = localStorage.getItem("userEmail");

    const handleVerifyOtp = async () => {

        try {

            const response = await axios.post(
                "http://localhost:8080/auth/verify-otp",
                {
                    email,
                    otp
                }
            );

            console.log(response.data);

            if (response.data.success) {

                localStorage.setItem(
                    "token",
                    response.data.token
                );
                console.log("OTP Verified");
                console.log("Navigating to dashboard...");
                console.log(localStorage.getItem("token"));

                alert("OTP Verified Successfully");

                navigate("/dashboard", { replace: true });

            } else {

                alert(response.data.message);

            }

        } catch (error) {

            console.error(error);

            alert("OTP Verification Failed");

        }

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
                    Verify OTP
                </h2>

                <p style={{ textAlign: "center" }}>
                    Enter the OTP sent to your email
                </p>

                <input
                    type="text"
                    placeholder="Enter OTP"
                    value={otp}
                    onChange={(e) => setOtp(e.target.value)}
                    style={{
                        width: "100%",
                        padding: "10px",
                        marginTop: "15px",
                    }}
                />

                <button
                    onClick={handleVerifyOtp}
                    style={{
                        width: "100%",
                        padding: "10px",
                        marginTop: "20px",
                        backgroundColor: "#1e3a8a",
                        color: "white",
                        border: "none",
                        cursor: "pointer",
                    }}
                >
                    Verify OTP
                </button>

            </div>

        </div>

    );

}

export default OtpPage;