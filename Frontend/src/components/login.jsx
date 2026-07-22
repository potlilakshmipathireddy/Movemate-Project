import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import "bootstrap/dist/css/bootstrap.min.css";
import "bootstrap-icons/font/bootstrap-icons.css";
import "./login.css";

function Login({ switchToRegister }) {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [showPassword, setShowPassword] = useState(false);

  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    console.log("Testing github....");
    try {
      const response = await fetch("http://localhost:8080/auth/generateToken", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          username,
          password,
        }),
      });

      if (!response.ok) {
        const errorMessage = await response.text();
        throw new Error(errorMessage || "Invalid Email or Password");
      }

      const data = await response.json();

      // Remove old tokens
      localStorage.removeItem("accessToken");
      localStorage.removeItem("refreshToken");

      // Save new tokens
      localStorage.setItem("accessToken", data.accessToken);
      localStorage.setItem("refreshToken", data.refreshToken);

      alert("Login Successful");

      navigate("/Dashboard");
    } catch (err) {
      console.error(err);
      alert(err.message);
    }
  };

  return (
    <div className="auth-wrapper">
      <div className="shape shape-1"></div>
      <div className="shape shape-2"></div>

      <div className="auth-container">
        <div className="auth-card">

          <div className="auth-header text-center">
            <h2 className="auth-title">Welcome Back</h2>
            <p className="auth-subtitle">Sign in to your account</p>
          </div>

          <form onSubmit={handleSubmit} className="auth-form">

            {/* Email */}
            <div className="input-wrapper mb-4">
              <label className="field-label">Email Address</label>

              <div className="custom-input-group">
                <span className="input-icon">
                  <i className="bi bi-envelope"></i>
                </span>

                <input
                  type="email"
                  className="clean-input"
                  placeholder="name@company.com"
                  value={username}
                  onChange={(e) => setUsername(e.target.value)}
                  required
                />
              </div>
            </div>

            {/* Password */}
            <div className="input-wrapper mb-3">
              <div className="d-flex justify-content-between align-items-center mb-1">
                <label className="field-label m-0">Password</label>

                <button
                  type="button"
                  className="forgot-link border-0 bg-transparent"
                  onClick={() => navigate("/forgot-password")}
                >
                  Forgot Password?
                </button>
              </div>

              <div className="custom-input-group">
                <span className="input-icon">
                  <i className="bi bi-shield-lock"></i>
                </span>

                <input
                  type={showPassword ? "text" : "password"}
                  className="clean-input"
                  placeholder="••••••••"
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                  required
                />

                <button
                  type="button"
                  className="password-toggle-btn"
                  onClick={() => setShowPassword(!showPassword)}
                >
                  <i
                    className={`bi ${
                      showPassword ? "bi-eye-slash" : "bi-eye"
                    }`}
                  ></i>
                </button>
              </div>
            </div>

            {/* Remember Me */}
            <div className="mb-4">
              <label className="remember-me-label">
                <input type="checkbox" className="custom-checkbox" />
                <span>Keep me logged in</span>
              </label>
            </div>

            {/* Login Button */}
            <button type="submit" className="btn-primary-glow">
              Sign In
            </button>

            <div className="auth-divider">
              <span>or continue with</span>
            </div>

            {/* Google Login */}
            <button type="button" className="btn-google-luxury">
              <svg
                className="google-icon-svg"
                viewBox="0 0 24 24"
                width="18"
                height="18"
              >
                <path
                  fill="#EA4335"
                  d="M12.24 10.285V13.4h6.887c-.275 1.565-1.88 4.604-6.887 4.604-4.33 0-7.866-3.577-7.866-8s3.536-8 7.866-8c2.46 0 4.105 1.025 5.047 1.926l2.427-2.334C17.955 2.192 15.34 1 12.24 1 5.465 1 0 6.465 0 13.24s5.465 12.24 12.24 12.24c7.074 0 11.78-4.975 11.78-11.98 0-.814-.087-1.43-.192-2.215H12.24z"
                />
              </svg>

              Continue with Google
            </button>

            <p className="auth-footer text-center">
              Don't have an account?{" "}
              <button
                type="button"
                className="switch-auth-btn"
                onClick={switchToRegister}
              >
                Create an account
              </button>
            </p>

          </form>
        </div>
      </div>
    </div>
  );
}

export default Login;