package com.example.demo.controller;

import java.util.List;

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

import com.example.demo.entity.Player;
import com.example.demo.service.PlayerService;

@RestController
@RequestMapping("/player")
@CrossOrigin(origins = "*")
public class PlayerController {
	
	@Autowired
	PlayerService playerService;
	
	@PostMapping("/register")
	public Player addPlayer(@RequestBody Player player) {
		return playerService.addData(player);
	}
	
	@GetMapping("/fetchByTeamId/{id}")
	public List<Player> getAllId(@PathVariable String id){
		return playerService.allId(id);
	}
	
	@DeleteMapping("/delete101/{teamid}")
    public ResponseEntity<String> deletePlayer(@PathVariable String teamid) {
        boolean deleted = playerService.deleteData(teamid);

        if (deleted) {
            return ResponseEntity.ok("Players deleted successfully for team_id = " + teamid);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                 .body("No players found for team_id = " + teamid);
        }
    }

}
