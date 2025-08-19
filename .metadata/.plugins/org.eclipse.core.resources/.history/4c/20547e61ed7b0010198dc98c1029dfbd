package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.UserData;
import com.example.demo.entity.UserRes;
import com.example.demo.jwt.JwtUtil;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*")
public class UserController {
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	UserService userService;
	
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody UserData userData) {
		String registration = userService.registration(userData);
		switch (registration) {
		case "SUCCESS":
			return ResponseEntity.ok("User saved successfully");
		case "DUPLICATE_EMAIL":
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
		case "DUPLICATE_MOBILE":
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Mobile number already exists");
		case "INVALID_MOBILE_LENGTH":
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Mobile number length should be 10 ");
		default:
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
		}
	}
	
	@PostMapping("/login")
	public Map<String, Object> login(@RequestBody UserData userData) {
		UserData login = userService.getLogin(userData);
		UserRes userDto=new UserRes();
		String token = jwtUtil.generateToken(login.getEmail());
		UserRes map = mapper.map(login, userDto.getClass());
		 Map<String, Object> response = new HashMap<>();
		    response.put("Data", map);
		    response.put("Token", token);
		return response;
	}
	
	@GetMapping("/captain")
	public List<UserData> getByRol() {
		return userService.roleCaptain();
	}
	
	@DeleteMapping("/delete10/{mobile}")
	public ResponseEntity<Void> deleteCaptain(@PathVariable Long mobile) {
	    userService.deleteTeam(mobile);
	    return ResponseEntity.noContent().build();
	}


}
