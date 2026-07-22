import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { FaUser, FaLock, FaEnvelope, FaPhone } from "react-icons/fa";
import "bootstrap/dist/css/bootstrap.min.css";
import "bootstrap-icons/font/bootstrap-icons.css";
import "./register.css";

function Register() {
  const [username, setUsername] = useState("");
  const [email, setEmail] = useState("");
  const [mobile, setMobile] = useState("");
  const [password, setPassword] = useState("");
  const [confirmPassword, setConfirmPassword] = useState("");
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  const clearForm = () => {
    setUsername("");
    setEmail("");
    setMobile("");
    setPassword("");
    setConfirmPassword("");
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (
      !username.trim() ||
      !email.trim() ||
      !mobile.trim() ||
      !password.trim()
    ) {
      alert("Please fill all fields");
      return;
    }

    if (!/^[0-9]{10}$/.test(mobile)) {
      alert("Mobile number must contain exactly 10 digits");
      return;
    }

    if (password.length < 6) {
      alert("Password must contain at least 6 characters");
      return;
    }

    if (password !== confirmPassword) {
      alert("Passwords do not match");
      return;
    }

    setLoading(true);

    try {
      console.log("username: ",username);
      console.log("email: ",email);
      console.log("Password: ",password);
      console.log("mobile: ",mobile);
      console.log("confirmPassword: ",confirmPassword);
      const response = await fetch(
        "http://localhost:8080/auth/addNewUser",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify({
            name: username.trim(),
            email: email.trim(),
            password: password,
            mobileNumber: mobile.trim(),
            roles: "ROLE_USER",
          }),
        }
      );

      const message = await response.text();

      if (!response.ok) {
        throw new Error(message || "Registration Failed");
      }

      alert(message);

     clearForm();

     navigate("/login");

    } catch (error) {
      console.error(error);
      alert(error.message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-wrapper">
      <div className="shape shape-1"></div>
      <div className="shape shape-2"></div>

      <div className="auth-container">
        <div className="auth-card">

          <div className="auth-header text-center">
            <h2 className="auth-title">Create Account</h2>
            <p className="auth-subtitle subtle-green">
              Register to get started
            </p>
          </div>

          <form onSubmit={handleSubmit} className="auth-form">

            <div className="input-wrapper mb-3">
              <label className="field-label">Username</label>

              <div className="custom-input-group">
                <span className="input-icon">
                  <FaUser />
                </span>

                <input
                  type="text"
                  className="clean-input"
                  placeholder="John Doe"
                  value={username}
                  onChange={(e) => setUsername(e.target.value)}
                  required
                />
              </div>
            </div>

            <div className="input-wrapper mb-3">
              <label className="field-label">Email Address</label>

              <div className="custom-input-group">
                <span className="input-icon">
                  <FaEnvelope />
                </span>

                <input
                  type="email"
                  className="clean-input"
                  placeholder="name@company.com"
                  value={email}
                  onChange={(e) => setEmail(e.target.value)}
                  required
                />
              </div>
            </div>

            <div className="input-wrapper mb-3">
              <label className="field-label">Mobile Number</label>

              <div className="custom-input-group">
                <span className="input-icon">
                  <FaPhone />
                </span>

                <input
                  type="tel"
                  className="clean-input"
                  placeholder="9876543210"
                  value={mobile}
                  onChange={(e) => setMobile(e.target.value)}
                  maxLength={10}
                  required
                />
              </div>
            </div>

            <div className="input-wrapper mb-3">
              <label className="field-label">Password</label>

              <div className="custom-input-group">
                <span className="input-icon">
                  <FaLock />
                </span>

                <input
                  type="password"
                  className="clean-input"
                  placeholder="••••••••"
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                  required
                />
              </div>
            </div>

            <div className="input-wrapper mb-3">
              <label className="field-label">Confirm Password</label>

              <div className="custom-input-group">
                <span className="input-icon">
                  <FaLock />
                </span>

                <input
                  type="password"
                  className="clean-input"
                  placeholder="••••••••"
                  value={confirmPassword}
                  onChange={(e) => setConfirmPassword(e.target.value)}
                  required
                />
              </div>
            </div>

            <div className="mb-4">
              <label className="terms-label">
                <input
                  type="checkbox"
                  className="custom-checkbox"
                  required
                />
                <span>
                  I agree to the{" "}
                  <a href="#" className="terms-link">
                    Terms & Conditions
                  </a>
                </span>
              </label>
            </div>

            <button
              type="submit"
              className="btn-primary-glow mb-3"
              disabled={loading}
            >
              {loading ? "Registering..." : "Register"}
            </button>

            <p className="auth-footer text-center">
              Already have an account?{" "}
              <button
                type="button"
                className="switch-auth-btn"
                onClick={() => navigate("/login")}
              >
                Login here
              </button>
            </p>

          </form>
        </div>
      </div>
    </div>
  );
}

export default Register;