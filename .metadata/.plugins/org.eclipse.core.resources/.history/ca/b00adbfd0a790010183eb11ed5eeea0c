package com.example.demo.controller;

import java.util.List;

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

import com.example.demo.entity.Team;
//import com.example.demo.service.PlayerClient;
import com.example.demo.service.TeamService;

@RestController
@RequestMapping("/team")
@CrossOrigin(origins = "*")
public class TeamController {
	
	@Autowired
	TeamService teamService;
	

	
	@PostMapping("/add")
    public ResponseEntity<String> addTeam(@RequestBody Team team) {
        String result = teamService.addTeam(team);
        if ("CAPTAIN_ALREADY_REGISTERED".equals(result)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                                 .body("Captain already registered in this tournament");
        }
        return ResponseEntity.ok("Team added successfully");
    }

	@GetMapping("/fetch")
	public List<Team> getAllData() {
		return teamService.allData();
	}
	
	@GetMapping("/fetchbymobile")
	public List<Team> getAllData(@RequestParam Long mobile) {
		return teamService.allData(mobile);
	}
	@GetMapping("/fetchbyid")
	public List<Team> getAllId(@RequestParam long id){
		return teamService.allId(id);
	}
	@DeleteMapping("/delete10")
	public String delete1(@RequestParam Long mobile) {
//		List<Team> allData = teamService.allData(mobile);
//		for(Team team:allData) {
//			playerClient.delete1(team.getId());
//		}
		teamService.deletCaptain10(mobile);
		return "Done";
	}
	
}
