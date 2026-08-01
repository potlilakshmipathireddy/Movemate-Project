package com.example.demo.entity;

public class BasicInfo {

	private String name;
	private String email;
	private String mobileNumber;
	private String roles; // Added roles field

	// Updated constructor to accept roles
	public BasicInfo(String name, String email, String mobileNumber, String roles) {
		this.name = name;
		this.email = email;
		this.mobileNumber = mobileNumber;
		this.roles = roles;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getRoles() {
		return roles;
	}

	public void setRoles(String roles) {
		this.roles = roles;
	}
}