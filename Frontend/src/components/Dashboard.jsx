import React, { useEffect, useState } from "react";
import Header from "./Header";
import { Link, useLocation, useNavigate } from "react-router-dom";
import {
  FaHome,
  FaUser,
  FaCog,
  FaEnvelope,
  FaQuestionCircle,
  FaSignOutAlt,
  FaShieldAlt,
  FaUsers,
  FaStar,
  FaWallet,
  FaMapMarkerAlt,
} from "react-icons/fa";
import "./Dashboard.css";

function Dashboard() {
  const location = useLocation();
  const navigate = useNavigate();

  const [userData, setUserData] = useState("");

  const menuItems = [
    { name: "Dashboard", path: "/dashboard", icon: <FaHome /> },
    { name: "Account", path: "/Account", icon: <FaUser /> },
    { name: "Settings", path: "/settings", icon: <FaCog /> },
    { name: "Contact", path: "/contact", icon: <FaEnvelope /> },
    { name: "Help", path: "/help", icon: <FaQuestionCircle /> },
  ];

  useEffect(() => {
    const token = localStorage.getItem("accessToken");

    if (!token) {
      navigate("/");
      return;
    }

    fetch("http://localhost:8080/auth/user/userProfile", {
      method: "GET",
      headers: {
        Authorization: "Bearer " + token,
      },
    })
      .then((res) => {
        if (res.status === 401 || res.status === 403) {
          localStorage.removeItem("accessToken");
          localStorage.removeItem("refreshToken");
          navigate("/");
          throw new Error("Unauthorized");
        }

        return res.text();
      })
      .then((data) => {
        setUserData(data);
      })
      .catch((err) => console.log(err));
  }, [navigate]);

  const handleLogout = async () => {
    try {
      const refreshToken = localStorage.getItem("refreshToken");

      if (refreshToken) {
        await fetch("http://localhost:8080/auth/logout", {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify({
            refreshToken: refreshToken,
          }),
        });
      }
    } catch (error) {
      console.log(error);
    } finally {
      localStorage.removeItem("accessToken");
      localStorage.removeItem("refreshToken");
      navigate("/");
    }
  };

  return (
    <div className="dashboard-wrapper">
      <Header />

      <div className="d-flex main-content-layout">

        {/* Sidebar */}

        <aside className="sidebar-container">

          <div className="sidebar-brand">
            <i className="bi bi-cpu-fill brand-logo-icon"></i>
            <span className="brand-name">Sahara</span>
          </div>

          <nav className="sidebar-menu">

            {menuItems.map((item, index) => (

              <Link
                key={index}
                to={item.path}
                className={`sidebar-link ${
                  location.pathname.toLowerCase() ===
                  item.path.toLowerCase()
                    ? "active"
                    : ""
                }`}
              >
                <span className="link-icon">
                  {item.icon}
                </span>

                <span className="link-text">
                  {item.name}
                </span>

              </Link>

            ))}

          </nav>

          <button
            onClick={handleLogout}
            className="btn-sidebar-logout"
          >
            <FaSignOutAlt className="me-2" />
            Logout
          </button>

        </aside>

        {/* Main Content */}

        <main className="dashboard-feed">

          <div className="feed-header mb-4">

            <h1 className="welcome-title">
              Welcome Back,
              <span className="highlight-text">
                {" "}
                {userData || "Explorer"}
              </span>
              !
            </h1>

            <p className="welcome-subtitle">
              Here's what's happening with your connections today.
            </p>

          </div>
                    {/* Stats Analytics Row */}

          <div className="analytics-grid mb-4">

            {[
              {
                icon: <FaHome />,
                title: "Accommodations",
                value: "3",
                color: "#3b82f6",
              },
              {
                icon: <FaUsers />,
                title: "Matches Found",
                value: "24",
                color: "#4ade80",
              },
              {
                icon: <FaStar />,
                title: "Your Rating",
                value: "4.8",
                color: "#fbbf24",
              },
              {
                icon: <FaWallet />,
                title: "Monthly Expenses",
                value: "$45.50",
                color: "#a78bfa",
              },
            ].map((item, i) => (

              <div key={i} className="analytics-card">

                <div
                  className="card-icon-frame"
                  style={{
                    color: item.color,
                    backgroundColor: `${item.color}15`,
                  }}
                >
                  {item.icon}
                </div>

                <div className="card-data">
                  <span className="data-title">{item.title}</span>
                  <h3 className="data-value">{item.value}</h3>
                </div>

              </div>

            ))}

          </div>

          {/* Quick Actions */}

          <div className="section-block mb-4">

            <h2 className="section-title mb-3">
              Quick Actions
            </h2>

            <div className="actions-grid">

              {[
                {
                  label: "Find your Safe Stay",
                  icon: <FaShieldAlt />,
                  gradient:
                    "linear-gradient(135deg,#3b82f6,#1d4ed8)",
                },
                {
                  label: "Find Compatible Person",
                  icon: <FaUsers />,
                  gradient:
                    "linear-gradient(135deg,#10b981,#059669)",
                },
                {
                  label: "Meet Local Guides",
                  icon: <FaMapMarkerAlt />,
                  gradient:
                    "linear-gradient(135deg,#f59e0b,#d97706)",
                },
                {
                  label: "Manage your Expenses",
                  icon: <FaWallet />,
                  gradient:
                    "linear-gradient(135deg,#8b5cf6,#7c3aed)",
                },
              ].map((btn, i) => (

                <button
                  key={i}
                  className="action-neon-btn"
                  style={{
                    "--btn-grad": btn.gradient,
                  }}
                >
                  <span className="action-btn-icon">
                    {btn.icon}
                  </span>

                  {btn.label}

                </button>

              ))}

            </div>

          </div>

          {/* Recent Activity */}

          <div className="section-block">

            <h2 className="section-title mb-3">
              Recent Activity
            </h2>

            <div className="timeline-card">

              {[
                {
                  category: "Accommodation",
                  detail: "Sunrise PG House",
                  time: "2 days ago",
                  tagColor: "#3b82f6",
                },
                {
                  category: "Roommate Match Found",
                  detail: "John Doe matched with you",
                  time: "3 days ago",
                  tagColor: "#4ade80",
                },
                {
                  category: "Review Received",
                  detail: "Sarah gave you 5 stars",
                  time: "1 day ago",
                  tagColor: "#fbbf24",
                },
              ].map((activity, i) => (

                <div
                  key={i}
                  className="timeline-item"
                >

                  <div
                    className="timeline-indicator"
                    style={{
                      backgroundColor: activity.tagColor,
                      boxShadow: `0 0 10px ${activity.tagColor}`,
                    }}
                  ></div>

                  <div className="timeline-info">

                    <p className="timeline-head">
                      <strong>{activity.category}</strong>
                      {" — "}
                      <span className="timeline-detail">
                        {activity.detail}
                      </span>
                    </p>

                    <span className="timeline-timestamp">
                      {activity.time}
                    </span>

                  </div>

                </div>

              ))}

            </div>

          </div>

        </main>

      </div>

    </div>
  );
}

export default Dashboard;