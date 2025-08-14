package com.example.demo.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.demo.entity.UserData;

public class ApiPrinciple implements UserDetails {

	
	private static final long serialVersionUID = 1L;
	
	
	private final UserData userData;

	public ApiPrinciple(UserData userData) {
		this.userData=userData;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(new SimpleGrantedAuthority(userData.getRole()));
	}

	@Override
	public String getPassword() {
		return userData.getPassword();
	}

	@Override
	public String getUsername() {
		return userData.getEmail();
	}

}
