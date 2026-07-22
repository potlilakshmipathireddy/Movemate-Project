import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import "./login.css";

function ForgotPassword() {
  const [email, setEmail] = useState("");
  const [loading, setLoading] = useState(false);

  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();

    setLoading(true);

    try {
      const response = await fetch(
        "http://localhost:8080/auth/forgotPassword",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify({
            email: email,
          }),
        }
      );

      const message = await response.text();

      if (!response.ok) {
        throw new Error(message);
      }

      alert(message);

      navigate("/");

    } catch (error) {
      alert(error.message);
    } finally {
      setLoading(false);
    }
    navigate("/login");
  };

  return (
    <div className="auth-wrapper">
      <div className="auth-container">
        <div className="auth-card">

          <div className="auth-header text-center">
            <h2 className="auth-title">Forgot Password</h2>
            <p className="auth-subtitle">
              Enter your registered email address
            </p>
          </div>

          <form onSubmit={handleSubmit}>

            <div className="input-wrapper mb-4">
            

              <input
                type="email"
                className="form-control"
                placeholder="name@company.com"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                required
              />
            </div>

            <button
              className="btn-primary-glow"
              type="submit"
              disabled={loading}
            >
              {loading ? "Sending..." : "Send Reset Link"}
            </button>

          </form>

        </div>
      </div>
    </div>
  );
}

export default ForgotPassword;