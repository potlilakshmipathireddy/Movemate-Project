import React, { useEffect, useState } from "react";
import "./Account.css";
import {
  FaUserCircle,
  FaEnvelope,
  FaPhone,
  FaMapMarkerAlt,
  FaLanguage,
  FaUtensils,
  FaWallet,
  FaBriefcase,
  FaBirthdayCake,
  FaVenusMars,
  FaEdit,
  FaArrowRight,
  FaUserCheck,
  FaTimes
} from "react-icons/fa";

function Account() {
  const [profile, setProfile] = useState(null);
  const [loading, setLoading] = useState(true);
  const [isEditing, setIsEditing] = useState(false);

  const [formData, setFormData] = useState({
    fullName: "",
    age: "",
    gender: "",
    currentCity: "",
    preferredCity: "",
    preferredLanguage: "",
    foodPreference: "",
    budgetRange: "",
    purposeOfStay: "",
  });

  useEffect(() => {
    fetchProfile();
  }, []);

  const fetchProfile = async () => {
    const token = localStorage.getItem("accessToken");

    if (!token) {
      alert("Please Login");
      return;
    }

    try {
      const response = await fetch("http://localhost:8080/auth/user/getProfile", {
        method: "GET",
        headers: {
          Authorization: `Bearer ${token}`,
        },
      });

      const data = await response.json();
      setProfile(data);
      populateForm(data);
    } catch (err) {
      console.error("Fetch profile error:", err);
      populateForm({});
    } finally {
      setLoading(false);
    }
  };

  // Helper to populate form fields safely
  const populateForm = (data) => {
    setFormData({
      fullName: data?.fullName || "",
      age: data?.age || "",
      gender: data?.gender || "",
      currentCity: data?.currentCity || "",
      preferredCity: data?.preferredCity || "",
      preferredLanguage: data?.preferredLanguage || "",
      foodPreference: data?.foodPreference || "",
      budgetRange: data?.budgetRange || "",
      purposeOfStay: data?.purposeOfStay || "",
    });
  };

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleCustomSelect = (name, value) => {
    if (!isEditing) return;
    setFormData({
      ...formData,
      [name]: value,
    });
  };

  const handleDiscard = () => {
    populateForm(profile); // Resets form values back to saved profile data
    setIsEditing(false);
  };

  const handleUpdate = async (e) => {
    if (e) e.preventDefault();
    const token = localStorage.getItem("accessToken");

    try {
      const response = await fetch("http://localhost:8080/auth/user/updateProfile", {
        method: "PUT",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Bearer ${token}`,
        },
        body: JSON.stringify(formData),
      });

      const message = await response.text();
      alert(message);

      if (response.ok) {
        setProfile((prev) => ({ ...prev, ...formData }));
        setIsEditing(false);
      }
    } catch (err) {
      console.error("Update profile error:", err);
      alert("Profile Update Failed");
    }
  };

  if (loading) {
    return (
      <div className="premium-loader-container">
        <div className="premium-spinner"></div>
        <p>Syncing Profile Metrics...</p>
      </div>
    );
  }

  return (
    <div className="premium-profile-workspace">
      <div className="workspace-container">
        
        {/* Profile Hero Header Panel */}
        <div className="workspace-hero-card">
          <div className="hero-identity">
            <div className="avatar-glow-ring">
              <FaUserCircle />
            </div>
            <div className="identity-text">
              <span className="badge-tag">Account Workspace</span>
              <h1>{profile?.fullName || "User Account"}</h1>
              <p className="user-email">
                <FaEnvelope className="inline-icon" /> {profile?.user?.email || "No authenticated email"}
              </p>
            </div>
          </div>
          
          {!isEditing && (
            <button type="button" className="premium-edit-trigger" onClick={() => setIsEditing(true)}>
              <FaEdit /> Customize Profile
            </button>
          )}
        </div>

        {/* Primary Interactive Form Workspace */}
        <form onSubmit={handleUpdate} className="workspace-form">
          <div className="form-sections-grid">
            
            {/* Core Metrics Section Card */}
            <div className="section-card-wrapper">
              <h3 className="section-card-title"><FaUserCheck /> Identity Metrics</h3>
              
              <div className="input-field-block">
                <label htmlFor="fullName">Full Legal Name</label>
                <input
                  id="fullName"
                  type="text"
                  name="fullName"
                  value={formData.fullName}
                  onChange={handleChange}
                  disabled={!isEditing}
                  placeholder="E.g. Jane Doe"
                  className="modern-textbox"
                />
              </div>

              <div className="input-field-block">
                <label>Bound Email Address</label>
                <input type="email" value={profile?.user?.email || ""} disabled className="modern-textbox readonly" />
              </div>

              <div className="input-field-block">
                <label>Verified Mobile Path</label>
                <input type="text" value={profile?.user?.mobileNumber || "Not Linked"} disabled className="modern-textbox readonly" />
              </div>
            </div>

            {/* Demographics Card */}
            <div className="section-card-wrapper">
              <h3 className="section-card-title"><FaBirthdayCake /> Demographic Configurations</h3>
              
              <div className="input-field-block">
                <label htmlFor="age">Chronological Age</label>
                <select id="age" name="age" value={formData.age} onChange={handleChange} disabled={!isEditing} className="modern-select">
                  <option value="">Select Age Parameters</option>
                  {Array.from({ length: 45 }, (_, i) => i + 18).map((yr) => (
                    <option key={yr} value={yr}>{yr} Years Old</option>
                  ))}
                </select>
              </div>

              <div className="input-field-block">
                <label><FaVenusMars /> Gender Identification</label>
                <div className="interactive-chip-grid">
                  {["Male", "Female", "Other", "Prefer not to say"].map((g) => (
                    <button
                      type="button"
                      key={g}
                      className={`ui-choice-chip ${formData.gender === g ? "active" : ""} ${!isEditing ? "disabled" : ""}`}
                      onClick={() => handleCustomSelect("gender", g)}
                      disabled={!isEditing}
                    >
                      {g}
                    </button>
                  ))}
                </div>
              </div>
            </div>

            {/* Logistics & Navigation Card */}
            <div className="section-card-wrapper full-width-span">
              <h3 className="section-card-title"><FaMapMarkerAlt /> Spatial Logistics</h3>
              <div className="two-column-inner-grid">
                <div className="input-field-block">
                  <label htmlFor="currentCity">Current Base City</label>
                  <select id="currentCity" name="currentCity" value={formData.currentCity} onChange={handleChange} disabled={!isEditing} className="modern-select">
                    <option value="">Choose active city location</option>
                    <option value="Hyderabad">Hyderabad</option>
                    <option value="Bangalore">Bangalore</option>
                    <option value="Mumbai">Mumbai</option>
                    <option value="Delhi">Delhi</option>
                  </select>
                </div>
                <div className="input-field-block">
                  <label htmlFor="preferredCity">Destination Target (Preferred City)</label>
                  <select id="preferredCity" name="preferredCity" value={formData.preferredCity} onChange={handleChange} disabled={!isEditing} className="modern-select">
                    <option value="">Choose structural target city</option>
                    <option value="Hyderabad">Hyderabad</option>
                    <option value="Bangalore">Bangalore</option>
                    <option value="Mumbai">Mumbai</option>
                    <option value="Delhi">Delhi</option>
                  </select>
                </div>
              </div>
            </div>

            {/* Lifestyle Parameter Matrices Card */}
            <div className="section-card-wrapper">
              <h3 className="section-card-title sub-green"><FaUtensils /> Sustenance Matrices</h3>
              <div className="interactive-chip-stack">
                {["Vegetarian", "Non-Vegetarian", ].map((food) => (
                  <button
                    type="button"
                    key={food}
                    className={`ui-choice-chip stack-mode glow-green ${formData.foodPreference === food ? "active" : ""} ${!isEditing ? "disabled" : ""}`}
                    onClick={() => handleCustomSelect("foodPreference", food)}
                    disabled={!isEditing}
                  >
                    {food}
                  </button>
                ))}
              </div>
            </div>

            {/* Finance Architecture Matrices Card */}
            <div className="section-card-wrapper">
              <h3 className="section-card-title sub-orange"><FaWallet /> Budget Allocations</h3>
              <div className="interactive-chip-stack">
                {[
                  { label: "Under ₹5,000", value: "Under 5k" },
                  { label: "₹5,000 - ₹10,000", value: "5k-10k" },
                  { label: "₹10,000 - ₹15,000", value: "10k-15k" },
                  { label: "Above ₹15,000", value: "Above 15k" },
                ].map((b) => (
                  <button
                    type="button"
                    key={b.value}
                    className={`ui-choice-chip stack-mode glow-orange ${formData.budgetRange === b.value ? "active" : ""} ${!isEditing ? "disabled" : ""}`}
                    onClick={() => handleCustomSelect("budgetRange", b.value)}
                    disabled={!isEditing}
                  >
                    {b.label}
                  </button>
                ))}
              </div>
            </div>

            {/* Communication & Intent Vectors */}
            <div className="section-card-wrapper full-width-span">
              <h3 className="section-card-title sub-purple"><FaBriefcase /> Focus Objectives</h3>
              <div className="two-column-inner-grid items-center">
                <div className="input-field-block">
                  <label htmlFor="preferredLanguage"><FaLanguage /> Functional Dialect</label>
                  <select id="preferredLanguage" name="preferredLanguage" value={formData.preferredLanguage} onChange={handleChange} disabled={!isEditing} className="modern-select">
                    <option value="">Assign primary speech dialect</option>
                    <option value="English">English Dialect</option>
                    <option value="Hindi">Hindi Dialect</option>
                    <option value="Telugu">Telugu Dialect</option>
                  </select>
                </div>
                <div className="input-field-block">
                  <label>Primary Mission Target (Purpose of Stay)</label>
                  <div className="interactive-chip-grid">
                    {["Study", "Job", "Internship", "Business", "Other"].map((p) => (
                      <button
                        type="button"
                        key={p}
                        className={`ui-choice-chip glow-purple ${formData.purposeOfStay === p ? "active" : ""} ${!isEditing ? "disabled" : ""}`}
                        onClick={() => handleCustomSelect("purposeOfStay", p)}
                        disabled={!isEditing}
                      >
                        {p}
                      </button>
                    ))}
                  </div>
                </div>
              </div>
            </div>

          </div>

          {/* Action Hub Drawer */}
          {isEditing && (
            <div className="workspace-actions-hub">
              <button type="button" className="text-discard-btn" onClick={handleDiscard}>
                <FaTimes /> Discard Alterations
              </button>
              <button type="submit" className="neon-commit-btn">
                Commit Modifications <FaArrowRight />
              </button>
            </div>
          )}
        </form>
      </div>
    </div>
  );
}

export default Account;