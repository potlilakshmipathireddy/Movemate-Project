import React, { useState, useEffect } from "react"; 
import { useNavigate, useLocation } from "react-router-dom";
import "bootstrap/dist/css/bootstrap.min.css";
import "bootstrap-icons/font/bootstrap-icons.css";
import "./login.css";

function Login({ switchToRegister, switchToLogin }) {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [showPassword, setShowPassword] = useState(false);

  const navigate = useNavigate();
  const location = useLocation();

  
 useEffect(() => {
    const params = new URLSearchParams(location.search);

    if (params.get("verified") === "true") {
        alert("Email verified successfully! Please login.");
    }

    if (params.get("verified") === "false") {
        alert("Email verification failed.");
    }

    if (params.get("reset") === "true") {
        alert("Password changed successfully! Please login.");
    }

    if (params.get("reset") === "false") {
        alert("Password reset failed.");
    }
}, [location.search]);
    

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      // Login API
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

      // Save Tokens
      localStorage.removeItem("accessToken");
      localStorage.removeItem("refreshToken");

      localStorage.setItem("accessToken", data.accessToken);
      localStorage.setItem("refreshToken", data.refreshToken);

      // Check Profile
      const profileResponse = await fetch(
        "http://localhost:8080/auth/user/getProfile",
        {
          method: "GET",
          headers: {
            Authorization: "Bearer " + data.accessToken,
          },
        }
      );

      if (profileResponse.ok) {
        // Existing User
        navigate("/Dashboard");
      } else if (profileResponse.status === 404) {
        // First Login
        navigate("/create-profile");
      } else {
        const error = await profileResponse.text();
        throw new Error(error || "Unable to load profile");
      }
    } catch (err) {
      console.error(err);
      alert(err.message);
    }
  };
  return (
    <div className="auth-wrapper">
      {/* Background atmospheric blur glows */}
      <div className="shape shape-1"></div>
      <div className="shape shape-2"></div>

      <div className="container auth-container">
        <div className="split-layout">
          
          {/* Left Panel: Sahara Branding */}
          <div className="brand-left">
            <div className="brand-logo-row">
              <div className="compass-icon-wrapper">
                <i className="bi bi-compass"></i>
              </div>
              <h1 className="brand-title-text">Sahara</h1>
            </div>
            <p className="brand-tagline">
              Explore your new city, discover verified PGs, rooms, and track localized budget estimates in real-time.
            </p>
          </div>

          {/* Right Panel: Exact Login Card from image_255ad1.png */}
          <div className="form-right">
            <div className="auth-card">
              <div className="auth-header text-center">
                <h2 className="auth-title">Welcome Back</h2>
                <p className="auth-subtitle">Sign in to your account</p>
              </div>

              <form onSubmit={handleSubmit} className="auth-form">
                
                {/* Email Field */}
                <div className="input-wrapper mb-3">
                  <label className="field-label">Email Address</label>
                  <div className="custom-input-group">
                    <span className="input-icon">
                      <i className="bi bi-envelope"></i>
                    </span>
                    <input
                      type="email"
                      className="clean-input"
                      placeholder="Enter your email"
                      value={username}
                      onChange={(e) => setUsername(e.target.value)}
                      required
                    />
                  </div>
                </div>

                {/* Password Field */}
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
                      placeholder="Enter your password"
                      value={password}
                      onChange={(e) => setPassword(e.target.value)}
                      required
                    />
                    <button
                      type="button"
                      className="password-toggle-btn"
                      onClick={() => setShowPassword(!showPassword)}
                    >
                      <i className={`bi ${showPassword ? "bi-eye" : "bi-eye-slash"}`}></i>
                    </button>
                  </div>
                </div>

                {/* Keep Me Logged In */}
                <div className="mb-4">
                  <label className="remember-me-label">
                    <input type="checkbox" className="custom-checkbox" />
                    <span>Keep me logged in</span>
                  </label>
                </div>

                {/* Sign In Button */}
                <button type="submit" className="btn-primary-glow mb-4">
                  Sign In
                </button>

                {/* Divider */}
                <div className="auth-divider">
                  <span>OR CONTINUE WITH</span>
                </div>

                {/* Google Login */}
                <button type="button" className="btn-google-luxury mb-4">
                  <svg className="google-icon-svg" viewBox="0 0 24 24" width="16" height="16">
                    <path
                      fill="#EA4335"
                      d="M12.24 10.285V13.4h6.887c-.275 1.565-1.88 4.604-6.887 4.604-4.33 0-7.866-3.577-7.866-8s3.536-8 7.866-8c2.46 0 4.105 1.025 5.047 1.926l2.427-2.334C17.955 2.192 15.34 1 12.24 1 5.465 1 0 6.465 0 13.24s5.465 12.24 12.24 12.24c7.074 0 11.78-4.975 11.78-11.98 0-.814-.087-1.43-.192-2.215H12.24z"
                    />
                  </svg>
                  Continue with Google
                </button>

                {/* Form Footer Switch Link */}
                <p className="auth-footer text-center">
                  Don't have an account?{" "}
                  <button type="button" className="switch-auth-btn" onClick={() => navigate("/register")}>
                    Create an account
                  </button>
                </p>

              </form>
            </div>
          </div>

        </div>
      </div>
    </div>
  );
}

export default Login;