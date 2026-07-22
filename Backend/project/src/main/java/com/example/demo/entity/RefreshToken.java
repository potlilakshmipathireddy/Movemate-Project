package com.example.demo.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="refresh_tokens")
public class RefreshToken {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	
	@Column(nullable=false ,unique= true)
	private String token;
	
	@Column(nullable=false)
	private Instant expiryDate;
	 
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn( name = "user_id",referencedColumnName = "id",unique = true)
	private UserInfo user;
	
public RefreshToken()
{
	
}

public RefreshToken(Long id, String token, Instant expiryDate, UserInfo user) {
	super();
	this.id = id;
	this.token = token;
	this.expiryDate = expiryDate;
	this.user = user;
}

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getToken() {
	return token;
}

public void setToken(String token) {
	this.token = token;
}

public Instant getExpiryDate() {
	return expiryDate;
}

public void setExpiryDate(Instant expiryDate) {
	this.expiryDate = expiryDate;
}

public UserInfo getUser() {
	return user;
}

public void setUser(UserInfo user) {
	this.user = user;
}


    

}
