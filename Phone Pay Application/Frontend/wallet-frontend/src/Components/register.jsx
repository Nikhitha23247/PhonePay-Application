import React, { useState } from "react";
import { registerUser } from "../Services/api";
import { Link, useNavigate } from "react-router-dom";
import "./Auth.css";

function Register() {

const navigate = useNavigate();

const [form, setForm] = useState({
name: "",
phone: "",
upiId: "",
pin: "",
confirmPin: ""
});

const handleChange = (e) => {
setForm({ ...form, [e.target.name]: e.target.value });
};

const handleSubmit = async (e) => {

e.preventDefault();

if(form.pin !== form.confirmPin){
alert("PIN does not match");
return;
}

try{

const payload = {
name: form.name,
phone: form.phone,
upiId: form.upiId,
pin: form.pin
};

const res = await registerUser(payload);

alert(res.data.message);

if(res.data.message === "User Registered Successfully"){
navigate("/");
}

}
catch(error){
alert("Registration Failed");
}

};

return (

<div className="auth-container">

<div className="auth-card">

<h1 className="app-title">PhonePay</h1>
<p className="college">Malla Reddy College of Engineering</p>

<h2>Register</h2>

<form onSubmit={handleSubmit}>

<label>Full Name</label>
<input
name="name"
placeholder="Enter your full name"
onChange={handleChange}
/>

<label>Phone Number</label>
<input
name="phone"
placeholder="Enter your phone number"
onChange={handleChange}
/>

<label>UPI ID</label>
<input
name="upiId"
placeholder="Enter your UPI ID (e.g., name@paytm)"
onChange={handleChange}
/>

<label>PIN</label>
<input
type="password"
name="pin"
placeholder="Create a 4-digit PIN"
onChange={handleChange}
/>

<label>Confirm PIN</label>
<input
type="password"
name="confirmPin"
placeholder="Confirm your PIN"
onChange={handleChange}
/>

<button className="auth-btn">Register</button>

</form>

<p className="switch-text">
Already have an account? <Link to="/">Login here</Link>
</p>

</div>

</div>

);
}

export default Register;