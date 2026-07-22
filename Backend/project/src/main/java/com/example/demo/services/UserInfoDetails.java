 package com.example.demo.services;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.demo.entity.UserInfo;

public class UserInfoDetails implements UserDetails {

    private String username; 
    private String password;
    private UserInfo user;
    private List<GrantedAuthority> authorities;
	

    public UserInfoDetails(UserInfo userInfo) {
        this.username = userInfo.getEmail(); 
        this.password = userInfo.getPassword();
        this.user = userInfo;
        this.authorities = List.of(((String) userInfo.getRoles()).split(","))
                .stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
    	return user.isEnabled();
    }
    

	@Override
	public String getPassword() {
		return password;
	}
}