import { Link } from "react-router-dom"
function Home(){
    return(
        <>
            <h1>Welcome to HomePage</h1>
            <Link to="/regi">Go to Register</Link><br/>
            <Link to="/log">Go to Login</Link>
        </>
    )
}
export default Home