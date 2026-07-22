import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import 'bootstrap/dist/css/bootstrap.min.css';
import Dashboard from './components/Dashboard';
import Header from './components/Header';
import Account from "./components/Account";
import ForgotPassword from "./components/ForgotPassword";
import ResetPassword from "./components/ResetPassword";
import Verify from "./components/Verify";
import CreateProfile from "./components/CreateProfile";
import Login from "./components/login";
import Register from "./components/register";


function App() {
  return (
    <Router>
      <Routes>
       
<Route path="/dashboard" element={<Dashboard />} />
<Route path="/create-profile" element={<CreateProfile />} />
<Route path="/account" element={<Account />} />
<Route path="/forgot-password" element={<ForgotPassword />} />
<Route path="/reset-password" element={<ResetPassword />} />
<Route path="/verify" element={<Verify />} />
<Route path="/create-profile" element={<CreateProfile />} />
<Route path="/login" element={<Login />} />
<Route path="/register" element={<Register />} />
      </Routes>
    </Router>
  );
}

export default App;