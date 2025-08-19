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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.UserData;
import com.example.demo.entity.UserRes;
import com.example.demo.jwt.JwtUtil;
import com.example.demo.service.UserService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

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
	
//	@PostMapping("/login")
//	public Map<String, Object> login(@RequestBody UserData userData,HttpServletResponse http) {
//		UserData login = userService.getLogin(userData);
//		UserRes userDto=new UserRes();
//		String token = jwtUtil.generateToken(login.getEmail());
//		UserRes map = mapper.map(login, userDto.getClass());
//		 Map<String, Object> response = new HashMap<>();
//		    response.put("Data", map);
//		    response.put("Token", token);
//		    Cookie ck = new Cookie("JWT", token);
//		    ck.setHttpOnly(true);
////		    ck.setSecure(true);
//		    ck.setPath("/");
//		    ck.setMaxAge(15*60);
//		    http.addCookie(ck);
//		return response;
//	}
	
	@PostMapping("/login")
	public Map<String, Object> login(@RequestBody UserData userData,
	                                 HttpServletResponse response) {
	    UserData login = userService.getLogin(userData);
	    String token = jwtUtil.generateToken(login.getEmail());
	    UserRes userDto=new UserRes();
	    UserRes map = mapper.map(login, userDto.getClass());
	    Cookie cookie = new Cookie("JWT", token);
	    cookie.setHttpOnly(true);
	    cookie.setSecure(true); // only over HTTPS
	    cookie.setPath("/");
	    cookie.setMaxAge(15 * 60); // 15 min
	    response.addCookie(cookie);

	    Map<String, Object> resp = new HashMap<>();
	    resp.put("token", token);
	    resp.put("Data", map);
	    return resp;
	}

	
	@GetMapping("/captain")
	public List<UserData> getByRol() {
		return userService.roleCaptain();
	}
	
	@DeleteMapping("/delete10")
    public ResponseEntity<String> deleteCaptain(@RequestParam Long mobile) {
        boolean deleted = userService.deleteTeam(mobile);

        if (deleted) {
            return ResponseEntity.ok("Deleted Successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No record found for given mobile");
        }
    }


}
