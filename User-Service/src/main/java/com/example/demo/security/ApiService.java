package com.example.demo.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserData;
import com.example.demo.repo.UserRepo;

@Service
public class ApiService implements UserDetailsService {
	
	@Autowired
	private UserRepo userRepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<UserData> byEmailIgnoreCase = userRepo.findByEmailIgnoreCase(username);
		if(byEmailIgnoreCase.isEmpty()) {
			 try {
		            long mobile = Long.parseLong(username);
		            byEmailIgnoreCase= userRepo.findByMobile(mobile);
		        } catch (NumberFormatException e) {
		            throw new UsernameNotFoundException("Invalid email or mobile: " + username);
		        }
		}
		return new ApiPrinciple(byEmailIgnoreCase.get());
	}


}
