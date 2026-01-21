import { BrowserRouter, Routes, Route } from "react-router-dom";
import Register from './components/Register';
import Login from './components/Login';
import Home from './components/Home';
import UserDashboard from './components/UserDashboard';
import AdminDashboard from './components/AdminDashboard';
import WorkerDashboard from './components/WorkerDashboard';
import AddWorker from './components/AddWorker';
import Alldetails from './components/AllDetails';
import Del from './components/Del';
import Update from './components/Update';
import AddCategory from "./components/AddCategory";
import Categories from "./components/Categories";
import AddSubCategory from "./components/Addsubcategory";
import UpdateCat from "./components/UpdateCat";
import Manageworkers from "./components/Manageworkers";
import AvailableWorkers from "./components/AvailableWorkers";
import Workerdetails from "./components/Workerdetails";
import './App.css';
import './Usercat.css';

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/regi" element={<Register />} />
        <Route path="/log" element={<Login />} />
        <Route path="/User" element={<UserDashboard />} />
        <Route path="/Admin" element={<AdminDashboard />} />
        <Route path="/Worker" element={<WorkerDashboard />} />
        <Route path="/add" element={<AddWorker />} />
        <Route path="/all" element={<Alldetails />} />
        <Route path="/del" element={<Del />} />
        <Route path="/upd" element={<Update />} />
        <Route path="/addcat" element={<AddCategory />} />
        <Route path="/cat" element={<Categories />} />
        <Route path="/addsubcat" element={<AddSubCategory />} />
        <Route path="/updcat" element={<UpdateCat />} />
        <Route path="/mngwork" element={<Manageworkers />} />
        <Route path="/avworks" element={<AvailableWorkers />} />
        <Route path="/workdet" element={<Workerdetails />} />
        <Route path="/worker/:id" element={<Workerdetails />} />
        <Route path="/worker/details/:id" element={<Workerdetails />} />
        <Route path="/avworks/:skill" element={<AvailableWorkers />} />

      </Routes>
    </BrowserRouter>
  );
}

export default App;
