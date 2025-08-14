package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Match;
import com.example.demo.service.MatchService;

@RestController
@RequestMapping("/match")
@CrossOrigin(origins = "*")
public class MatchController {
	@Autowired
	MatchService matchService;
	
	@PostMapping("/register")
	public Match addMatch(@RequestBody Match match) {
		return matchService.setMatch(match);
	}
	
	@GetMapping("/fetch")
	public List<Match> setAllMatch() {
		return matchService.allMatch();
	}
	

}
