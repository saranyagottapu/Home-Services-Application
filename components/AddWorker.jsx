import { useState } from "react"
import axios from "axios"
import { useNavigate } from "react-router-dom"
function Register(){
    const nav=useNavigate();
    const [form,setform]=useState({
        username:"",
        email:"",
        location:"",
        skill:""
    })
    const change=(e)=>{
        setform({...form,[e.target.name]:e.target.value})
    }
    const submit=async(e)=>{
        e.preventDefault();
        if (!form.username || !form.location || !form.skill|| !form.email) {
            alert("All fields are required");
            return;
        }
        try{
            const res=await axios.post("http://localhost:3019/wkdb/worker",form,{withCredentials:true});
            console.log(res);
            console.log(res.data);
            nav('/worker');
        }
        catch(err){
            console.log(err);
        }
    }
    return(
        <>
            <h1>Welcome to Worker Page</h1>
            <form onSubmit={submit}>
                <label>Username</label><br/>
                <input onChange={change} type="text" name="username" placeholder="Username"/><br/><br/>
                <label>Email</label><br/>
                <input onChange={change} type="email" name="email" placeholder="Email"/><br/><br/>
                <label>Location</label><br/>
                <input onChange={change} type="text" name="location" placeholder="Location"/><br/><br/>
                <label>Skill</label><br/>
                <input onChange={change} type="text" name="skill" placeholder="Skill"/><br/><br/>
                <button type="submit">Submit</button>
            </form>
        </>
    )
}
export default Register