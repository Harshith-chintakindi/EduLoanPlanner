import { useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../../api/authApi";

function RegisterPage() {
    const navigate = useNavigate();

    const [formData, setFormData] = useState({
        fullName: "",
        email: "",
        password: "",
    });

    const handleChange = (e) => {
        setFormData({
            ...formData,
            [e.target.name]: e.target.value,
        });
    };

    const handleRegister = async () => {
        try {
            const response = await API.post("/register", formData);

            alert(response.data);

            navigate("/verify-otp");
        } catch (error) {
            alert("Registration Failed");
            console.log(error);
        }
    };

    return (
        <div>
            <h2>Register</h2>

            <input
                type="text"
                name="fullName"
                placeholder="Full Name"
                onChange={handleChange}
            />

            <br /><br />

            <input
                type="email"
                name="email"
                placeholder="Email"
                onChange={handleChange}
            />

            <br /><br />

            <input
                type="password"
                name="password"
                placeholder="Password"
                onChange={handleChange}
            />

            <br /><br />

            <button onClick={handleRegister}>
                Register
            </button>
        </div>
    );
}

export default RegisterPage;