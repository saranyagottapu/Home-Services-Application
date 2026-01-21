import { useState } from "react"
import axios from "axios"
import { useNavigate } from "react-router-dom"
function Login(){
    const nav=useNavigate();
    const [form,setform]=useState({
        email:"",
        password:"",
        role:""
    })
    const change=(e)=>{
        setform({...form,[e.target.name]:e.target.value})
    }
    const submit = async (e) => {
    e.preventDefault();
    if (!form.email || !form.password || !form.role) {
        alert("All fields are required");
        return;
    }
    try {
        const res = await axios.post("http://localhost:3019/auth/log", form, { withCredentials: true });
        console.log(res);
        alert("Login successful");
        localStorage.setItem("email", res.data.email);
        localStorage.setItem("role", res.data.role);
        console.log("hhhhhbmn")
        const role = res.data.role;
        if (role === "Admin") nav( "/Admin");
         else if (role === "User") {
        nav("/User");
        } else if (role === "Worker") {
        nav("/Worker");
        } else {
            alert("no role")
        nav( "/");
        console.log(role);
        }

    } catch (err) {
        console.log(err);
        if (err.response && err.response.status === 409) {
            alert(err.response.data);
        } else {
            alert("Something went wrong. Please try again.");
        }
    }
};

    return(
        <>
            <h1>Welcome to Login Form</h1>
            <form onSubmit={submit}>
                <label>Email</label><br/>
                <input onChange={change} type="email" name="email" value={form.email} placeholder="Email"/><br/><br/>
                <label>Password</label><br/>
                <input onChange={change} type="password" name="password" value={form.password} placeholder="Password"/><br/><br/>
                <select name="role" value={form.role} onChange={change}>
                    <option value="">Select Role</option>
                    <option value="Worker">Worker</option>
                    <option value="User">User</option>
                    <option value="Admin">Admin</option>
                </select>

                <button type="submit">Submit</button>
            </form>
        </>
    )
}
export default Login