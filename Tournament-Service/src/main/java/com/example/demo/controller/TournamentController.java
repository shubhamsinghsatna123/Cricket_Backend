package com.example.demo.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Tournament;
import com.example.demo.service.TournamentService;

@RestController
@RequestMapping("/tournament")
@CrossOrigin(origins = "http://localhost:3000")
public class TournamentController {
	
	@Autowired
	TournamentService tournamentService;
	
	
	@PostMapping("/register")
	public ResponseEntity<String> addTournament(@RequestBody Tournament  tournament) {
		LocalDate today = LocalDate.now();
		if (tournament.getStartDate().isBefore(today)) {
	        return ResponseEntity.badRequest().body("Start date cannot be in the past");
	    }
	    if (tournament.getEndDate().isBefore(tournament.getStartDate())) {
	        return ResponseEntity.badRequest().body("End date cannot be before start date");
	    }
		tournament.setCreatedAt(LocalDateTime.now());
		 tournamentService.addData(tournament);
		 return ResponseEntity.ok("Tournament created successfully");
	}
	
	@GetMapping("/fetch")
	public List<Tournament> getAllData() {
		return tournamentService.allData();
	}
	@GetMapping("/fetch/{id}")
	public Tournament getData(@PathVariable String id) {
		return tournamentService.allsingleData(id).get();
	}
	@GetMapping("/fetchmobile")
	public List<Tournament> getAllDataMobile(@RequestParam Long mobile) {
	    return tournamentService.allMobileData(mobile);
	}


}
