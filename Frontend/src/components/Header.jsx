import React from 'react';
import { FaSearch, FaBell, FaUser, FaMicrophone } from "react-icons/fa";
import { Link, NavLink } from 'react-router-dom';
import "bootstrap/dist/css/bootstrap.min.css";
import "bootstrap-icons/font/bootstrap-icons.css";
import "./Header.css";

const Header = () => {
  return (
    <nav className="header-navbar navbar navbar-expand-lg sticky-top">
      <div className="container-fluid header-container px-3 px-md-4">
        
        {/* Brand / Left Section */}
        <div className="d-flex align-items-center">
          <Link to="/" className="navbar-logo-link d-flex align-items-center me-4">
            <div className="logo-icon-box me-2">
              <i className="bi bi-cpu-fill logo-gradient-icon"></i>
            </div>
            <span className="logo-text">NEXUS</span>
          </Link>
          
          {/* Main Navigation Links */}
          <div className="d-none d-md-flex align-items-center gap-2">
            <NavLink to="/" className={({ isActive }) => `nav-premium-link ${isActive ? 'active' : ''}`}>
              <i className="bi bi-house-door me-2"></i>Home
            </NavLink>
          </div>
        </div>

        {/* Center Section: Advanced Search Bar */}
        <form className="header-search-form mx-auto d-none d-lg-block">
          <div className="search-input-group">
            <span className="search-icon-addon">
              <FaSearch />
            </span>
            <input 
              type="text" 
              className="search-field" 
              placeholder="Search dashboards, analytics, projects..." 
            />
            <Link to="/voice-search" className="voice-search-trigger" title="Voice Search">
              <FaMicrophone />
            </Link>
          </div>
        </form>

        {/* Right Section: Action Controls */}
        <div className="d-flex align-items-center gap-3">
          
          {/* Small Screen Search Toggle Button */}
          <button className="icon-btn-utility d-lg-none" aria-label="Search">
            <FaSearch />
          </button>

          {/* Voice Search Utility Button for tablet view */}
          <Link to="/voice-search" className="icon-btn-utility d-lg-none" title="Voice Search">
            <FaMicrophone />
          </Link>

          {/* Notifications Utility Button with Active Glowing Badge */}
          <Link to="/notifications" className="icon-btn-utility position-relative" title="Notifications">
            <FaBell />
            <span className="notification-glowing-badge"></span>
          </Link>

          {/* User Profile Dropdown / Container */}
          <Link to="/profile" className="profile-trigger-wrapper d-flex align-items-center gap-2 ms-1">
            <div className="avatar-placeholder">
              <FaUser />
            </div>
            <span className="profile-name d-none d-sm-inline">Account</span>
          </Link>
          
        </div>

      </div>
    </nav>
  );
};

export default Header;