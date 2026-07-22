import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import 'bootstrap/dist/css/bootstrap.min.css';
import Authentication from './components/Authentication ';
import Dashboard from './components/Dashboard';
import Header from './components/Header';
import Account from "./components/Account";
import ForgotPassword from "./components/ForgotPassword";
import ResetPassword from "./components/ResetPassword";


function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<Authentication />} />
        <Route path="/dashboard" element={<Dashboard />} />
        <Route path="/profile" element={<h1>Profile Page</h1>} />
        <Route path="/settings" element={<h1>Settings Page</h1>} />
        <Route path="/Home" element={<h1>Home Page</h1>} />
        <Route path="/Account" element={<Account />} />
        <Route path="/forgot-password" element={<ForgotPassword />} />
        <Route path="/reset-password" element={<ResetPassword />} />
      </Routes>
    </Router>
  );
}

export default App;