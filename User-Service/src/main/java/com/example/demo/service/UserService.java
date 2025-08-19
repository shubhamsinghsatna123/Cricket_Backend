package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserData;
import com.example.demo.repo.UserRepo;

import jakarta.transaction.Transactional;

@Service
public class UserService {
	
	

	private final UserRepo userRepo;

	@Autowired
	private AuthenticationManager authenticationManager;

	public UserService(UserRepo userRepo) {
		this.userRepo = userRepo;
	}

	// Registration
	BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	@Transactional(rollbackOn = Exception.class)
	public String registration(UserData userData) {
		Optional<UserData> em = userRepo.findByEmailIgnoreCase(userData.getEmail());
		Optional<UserData> mb = userRepo.findByMobile(userData.getMobile());
		if (em.isPresent()) {
			return "DUPLICATE_EMAIL";
		}
		if (mb.isPresent()) {
			return "DUPLICATE_MOBILE";
		}
		if (String.valueOf(userData.getMobile()).length() != 10) {
			return "INVALID_MOBILE_LENGTH";
		}
		userData.setRole(userData.getRole().toUpperCase());
		userData.setPassword(encoder.encode(userData.getPassword()));
		userRepo.save(userData);
		return "SUCCESS";
	}

	// Login
	public UserData getLogin(UserData loginHandler) throws AuthenticationException {
		String identifier = loginHandler.getEmail();
		if (identifier == null || identifier.trim().isEmpty()) {
			if (loginHandler.getMobile() != null) {
				identifier = String.valueOf(loginHandler.getMobile());
			} else {
				throw new BadCredentialsException("Email or Mobile must be provided");
			}
		}
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(identifier, loginHandler.getPassword()));

		if (authentication.isAuthenticated()) {
			Optional<UserData> customer;
			if (identifier.contains("@")) {
				customer = userRepo.findByEmailIgnoreCase(identifier);
			} else {
				customer = userRepo.findByMobile(Long.parseLong(identifier));
			}
			return customer.orElseThrow(() -> new BadCredentialsException("User not found"));
		}
		return null;
	}

	public List<UserData> roleCaptain() {
	List<UserData>li=	userRepo.findAllByRole_Captain();
	return li;
	}

	public boolean deleteTeam(Long mobile) {
        int deleted = userRepo.deleteByMobile(mobile);  // returns number of rows deleted
        return deleted > 0;  // true if at least one row deleted
    }

}
