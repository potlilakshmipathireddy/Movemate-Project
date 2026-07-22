import React, { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import { 
  User, Mail, Phone, Calendar, Users, MapPin, Building, 
  UtensilsCrossed, Globe, Wallet, Briefcase, ArrowRight, LogOut 
} from "lucide-react";
import "./CreateProfile.css"; 

function CreateProfile() {
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    fullName: "",
    email: "",
    mobileNumber: "",
    age: "",
    gender: "",
    currentCity: "",
    preferredCity: "",
    foodPreference: "",
    preferredLanguage: "",
    budgetRange: "",
    purposeOfStay: "",
  });

  const [errors, setErrors] = useState({});

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({ ...prev, [name]: value }));
    if (errors[name]) {
      setErrors((prev) => ({ ...prev, [name]: "" }));
    }
  };

  useEffect(() => {
    const fetchBasicInfo = async () => {
      const token = localStorage.getItem("accessToken");
      try {
        const response = await fetch("http://localhost:8080/auth/user/basicinfo", {
          headers: { Authorization: "Bearer " + token },
        });

        if (response.ok) {
          const data = await response.json();
          setFormData((prev) => ({
            ...prev,
            fullName: data.name || "",
            email: data.email || "",
            mobileNumber: data.mobileNumber || "",
          }));
        }
      } catch (error) {
        console.error("Error fetching basic info:", error);
      }
    };
    fetchBasicInfo();
  }, []);

  const handleLogout = () => {
    localStorage.removeItem("accessToken");
    navigate("/login");
  };

  const validateForm = () => {
    let tempErrors = {};
    if (!formData.age) tempErrors.age = "Age is required";
    if (!formData.gender) tempErrors.gender = "Gender is required";
    if (!formData.currentCity) tempErrors.currentCity = "Current city is required";
    if (!formData.preferredCity) tempErrors.preferredCity = "Preferred city is required";
    if (!formData.foodPreference) tempErrors.foodPreference = "Food preference is required";
    if (!formData.preferredLanguage) tempErrors.preferredLanguage = "Language preference is required";
    if (!formData.budgetRange) tempErrors.budgetRange = "Budget range is required";
    if (!formData.purposeOfStay) tempErrors.purposeOfStay = "Purpose of stay is required";

    setErrors(tempErrors);
    return Object.keys(tempErrors).length === 0;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!validateForm()) return;

    const token = localStorage.getItem("accessToken");
    try {
      const response = await fetch("http://localhost:8080/auth/user/createProfile", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Authorization: "Bearer " + token,
        },
        body: JSON.stringify(formData),
      });

      if (!response.ok) throw new Error(await response.text());
      navigate("/dashboard");
    } catch (err) {
      alert(err.message);
    }
  };

  const cities = ["Mumbai", "Delhi", "Bengaluru", "Hyderabad", "Pune"];
  const foodOptions = [
    { value: "Vegetarian", label: " Vegetarian" },
    { value: "Non Vegetarian", label: " Non-Vegetarian" },
    
  ];
  const budgetOptions = [
    { value: "Below 5000", label: "Under ₹5k" },
    { value: "5000-10000", label: "₹5k - ₹10k" },
    { value: "10000-15000", label: "₹10k - ₹15k" },
    { value: "Above 15000", label: "₹15k+" }
  ];

  return (
    <div className="premium-canvas">
      {/* Background radial soft lights */}
      <div className="glow-sphere glow-1"></div>
      <div className="glow-sphere glow-2"></div>

      <div className="premium-window">
        {/* Glass Header */}
        <div className="premium-header">
          <div>
            <span className="premium-badge">Onboarding Sequence</span>
            <h1 className="premium-title">Setup your profile</h1>
            <p className="premium-subtitle">Tailor your preferences to build your verified custom dashboard identity.</p>
          </div>
          <button type="button" onClick={handleLogout} className="premium-btn-logout">
            <LogOut size={14} /> Close Session
          </button>
        </div>

        <form onSubmit={handleSubmit} className="premium-form">
          
          {/* Section: Basic Metrics */}
          <div className="premium-card">
            <div className="card-header-accent">
              <User size={15} className="text-neon-blue" />
              <h2>Identity Credentials</h2>
            </div>
            
            <div className="premium-grid-3">
              <div className="premium-field">
                <label><User size={12} /> Full Name</label>
                <input type="text" value={formData.fullName} readOnly className="premium-input input-readonly" />
              </div>
              <div className="premium-field">
                <label><Mail size={12} /> Email Axis</label>
                <input type="email" value={formData.email} readOnly className="premium-input input-readonly" />
              </div>
              <div className="premium-field">
                <label><Phone size={12} /> Verified Contact</label>
                <input type="text" value={formData.mobileNumber} readOnly className="premium-input input-readonly" />
              </div>
            </div>

            <div className="premium-grid-2 mt-4">
              <div className="premium-field">
                <label><Calendar size={12} /> Chronological Age</label>
                <select name="age" value={formData.age} onChange={handleChange} className={`premium-select ${errors.age ? "error-ring" : ""}`}>
                  <option value="">Select current age</option>
                  {Array.from({ length: 83 }, (_, i) => i + 18).map((age) => (
                    <option key={age} value={age.toString()}>{age}</option>
                  ))}
                </select>
                {errors.age && <p className="field-error">{errors.age}</p>}
              </div>

              <div className="premium-field">
                <label><Users size={12} /> Gender Framework</label>
                <div className="tile-inline-grid">
                  {["Male", "Female", "Other"].map((g) => {
                    const isActive = formData.gender === g;
                    return (
                      <label key={g} className={`premium-tile ${isActive ? "active-blue" : ""} ${errors.gender ? "error-ring" : ""}`}>
                        <input type="radio" name="gender" value={g} checked={isActive} onChange={handleChange} />
                        <span>{g}</span>
                      </label>
                    );
                  })}
                </div>
                {errors.gender && <p className="field-error">{errors.gender}</p>}
              </div>
            </div>
          </div>

          {/* Section: Geographic Metrics */}
          <div className="premium-card">
            <div className="card-header-accent">
              <MapPin size={15} className="text-neon-purple" />
              <h2>Geographic Framework</h2>
            </div>
            <div className="premium-grid-2">
              <div className="premium-field">
                <label><Building size={12} /> Current Anchor City</label>
                <select name="currentCity" value={formData.currentCity} onChange={handleChange} className={`premium-select ${errors.currentCity ? "error-ring" : ""}`}>
                  <option value="">Select origin point</option>
                  {cities.map((city) => <option key={city} value={city}>{city}</option>)}
                </select>
                {errors.currentCity && <p className="field-error">{errors.currentCity}</p>}
              </div>

              <div className="premium-field">
                <label><MapPin size={12} /> Target Destination City</label>
                <select name="preferredCity" value={formData.preferredCity} onChange={handleChange} className={`premium-select ${errors.preferredCity ? "error-ring" : ""}`}>
                  <option value="">Select transit point</option>
                  {cities.map((city) => <option key={city} value={city}>{city}</option>)}
                </select>
                {errors.preferredCity && <p className="field-error">{errors.preferredCity}</p>}
              </div>
            </div>
          </div>

          {/* Section: Interactive Preferences Matrix */}
          <div className="premium-grid-3">
            
            <div className="premium-card flex-col">
              <label className="section-micro-label"><UtensilsCrossed size={13} /> Dietary Ecosystem</label>
              <div className="tile-vertical-stack mt-2">
                {foodOptions.map((item) => {
                  const isActive = formData.foodPreference === item.value;
                  return (
                    <label key={item.value} className={`premium-tile justify-left ${isActive ? "active-emerald" : ""}`}>
                      <input type="radio" name="foodPreference" value={item.value} checked={isActive} onChange={handleChange} />
                      <span>{item.label}</span>
                    </label>
                  );
                })}
              </div>
              {errors.foodPreference && <p className="field-error">{errors.foodPreference}</p>}
            </div>

            <div className="premium-card flex-col justify-between">
              <div>
                <label className="section-micro-label"><Globe size={13} /> Linguistic System</label>
                <select name="preferredLanguage" value={formData.preferredLanguage} onChange={handleChange} className={`premium-select mt-2 ${errors.preferredLanguage ? "error-ring" : ""}`}>
                  <option value="">Select language</option>
                  {["English", "Hindi", "Telugu", "Kannada"].map((lang) => (
                    <option key={lang} value={lang}>{lang}</option>
                  ))}
                </select>
                {errors.preferredLanguage && <p className="field-error">{errors.preferredLanguage}</p>}
              </div>
              <p className="card-micro-notice">Secondary nodes can be loaded within configuration filters later.</p>
            </div>

            <div className="premium-card flex-col">
              <label className="section-micro-label"><Wallet size={13} /> Allocated Monthly Capital</label>
              <div className="tile-vertical-stack mt-2">
                {budgetOptions.map((item) => {
                  const isActive = formData.budgetRange === item.value;
                  return (
                    <label key={item.value} className={`premium-tile justify-left ${isActive ? "active-amber" : ""}`}>
                      <input type="radio" name="budgetRange" value={item.value} checked={isActive} onChange={handleChange} />
                      <span>{item.label}</span>
                    </label>
                  );
                })}
              </div>
              {errors.budgetRange && <p className="field-error">{errors.budgetRange}</p>}
            </div>

          </div>

          {/* Section: Intention Context */}
          <div className="premium-card">
            <label className="section-micro-label mb-2"><Briefcase size={13} /> Primary Operational Purpose</label>
            <div className="tile-row-5">
              {["Study", "Job", "Internship", "Business", "Other"].map((purpose) => {
                const isActive = formData.purposeOfStay === purpose;
                return (
                  <label key={purpose} className={`premium-tile ${isActive ? "active-purple" : ""}`}>
                    <input type="radio" name="purposeOfStay" value={purpose} checked={isActive} onChange={handleChange} />
                    <span>{purpose}</span>
                  </label>
                );
              })}
            </div>
            {errors.purposeOfStay && <p className="field-error">{errors.purposeOfStay}</p>}
          </div>

          {/* Complete Submission Matrix */}
          <div className="premium-footer">
            <button type="submit" className="premium-submit-btn">
              Synchronize Configuration <ArrowRight size={15} />
            </button>
            <p className="footer-notice">Data modifications remain structurally flexible across active dashboard operations.</p>
          </div>

        </form>
      </div>
    </div>
  );
}

export default CreateProfile;