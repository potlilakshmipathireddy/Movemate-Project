import React, { useState } from "react";
import { useSearchParams, useNavigate } from "react-router-dom";
import "bootstrap/dist/css/bootstrap.min.css";
import "bootstrap-icons/font/bootstrap-icons.css";
import "./login.css";

function ResetPassword() {
  const [searchParams] = useSearchParams();
  const token = searchParams.get("token");

  const navigate = useNavigate();

  const [newPassword, setNewPassword] = useState("");
  const [confirmPassword, setConfirmPassword] = useState("");

  const [showNewPassword, setShowNewPassword] = useState(false);
  const [showConfirmPassword, setShowConfirmPassword] = useState(false);

  const handleSubmit = async (e) => {
  e.preventDefault();

  if (newPassword !== confirmPassword) {
    alert("Passwords do not match");
    return;
  }

  try {
    const response = await fetch(
      "http://localhost:8080/auth/resetPassword",
      {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          token: token,
          newPassword: newPassword,
        }),
      }
    );

    const message = await response.text();

    console.log("Status :", response.status);
    console.log("Message :", message);

    if (!response.ok) {
      throw new Error(message);
    }

    alert(message || "Password Reset Successful");

    navigate("/");
  } catch (error) {
    console.error(error);
    alert(error.message);
  }
};
  return (
    <div className="auth-wrapper">
      <div className="shape shape-1"></div>
      <div className="shape shape-2"></div>

      <div className="auth-container">
        <div className="auth-card">

          <div className="auth-header text-center">
            <h2 className="auth-title">
              Reset Password
            </h2>

            <p className="auth-subtitle">
              Create a new secure password
            </p>
          </div>

          <form onSubmit={handleSubmit} className="auth-form">

            {/* New Password */}

            <div className="input-wrapper mb-4">

              <label className="field-label">
                New Password
              </label>

              <div className="custom-input-group">

                <span className="input-icon">
                  <i className="bi bi-shield-lock"></i>
                </span>

                <input
                  type={showNewPassword ? "text" : "password"}
                  className="clean-input"
                  placeholder="Enter new password"
                  value={newPassword}
                  onChange={(e) =>
                    setNewPassword(e.target.value)
                  }
                  required
                />

                <button
                  type="button"
                  className="password-toggle-btn"
                  onClick={() =>
                    setShowNewPassword(!showNewPassword)
                  }
                >
                  <i
                    className={`bi ${
                      showNewPassword
                        ? "bi-eye-slash"
                        : "bi-eye"
                    }`}
                  ></i>
                </button>

              </div>

            </div>

            {/* Confirm Password */}

            <div className="input-wrapper mb-4">

              <label className="field-label">
                Confirm Password
              </label>

              <div className="custom-input-group">

                <span className="input-icon">
                  <i className="bi bi-shield-lock"></i>
                </span>

                <input
                  type={showConfirmPassword ? "text" : "password"}
                  className="clean-input"
                  placeholder="Confirm new password"
                  value={confirmPassword}
                  onChange={(e) =>
                    setConfirmPassword(e.target.value)
                  }
                  required
                />

                <button
                  type="button"
                  className="password-toggle-btn"
                  onClick={() =>
                    setShowConfirmPassword(!showConfirmPassword)
                  }
                >
                  <i
                    className={`bi ${
                      showConfirmPassword
                        ? "bi-eye-slash"
                        : "bi-eye"
                    }`}
                  ></i>
                </button>

              </div>

            </div>

            <button
              type="submit"
              className="btn-primary-glow"
            >
              Reset Password
            </button>

            <p className="auth-footer text-center mt-4">

              Remember your password?

              <button
                type="button"
                className="switch-auth-btn"
                onClick={() => navigate("/")}
              >
                Login
              </button>

            </p>

          </form>

        </div>
      </div>
    </div>
  );
}

export default ResetPassword;