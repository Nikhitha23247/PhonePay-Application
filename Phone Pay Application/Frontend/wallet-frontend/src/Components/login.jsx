import React,{useState} from "react";
import { loginUser } from "../Services/api";
import { Link, useNavigate } from "react-router-dom";
import "./Auth.css";

function Login(){

const navigate = useNavigate();

const [form,setForm] = useState({
phone:"",
pin:""
});

const handleChange = (e)=>{
setForm({...form,[e.target.name]:e.target.value});
};

const handleSubmit = async(e)=>{

e.preventDefault();

try{

const res = await loginUser(form);

alert(res.data.message);

if(res.data.message === "Login Successful"){
navigate("/dashboard");
}

}
catch(err){
alert("Login Failed");
}

};

return(

<div className="auth-container">

<div className="auth-card">

<h1 className="app-title">PhonePay</h1>
<p className="college">Malla Reddy College of Engineering</p>

<h2>Login</h2>

<form onSubmit={handleSubmit}>

<label>Phone Number</label>
<input
name="phone"
placeholder="Enter your phone number"
onChange={handleChange}
/>

<label>PIN</label>
<input
type="password"
name="pin"
placeholder="Enter your 4-digit PIN"
onChange={handleChange}
/>

<button className="auth-btn">Login</button>

</form>

<p className="switch-text">
Don't have an account? <Link to="/register">Register here</Link>
</p>

</div>

</div>

);
}

export default Login;