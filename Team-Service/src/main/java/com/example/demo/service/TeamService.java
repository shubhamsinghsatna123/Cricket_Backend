package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Team;
import com.example.demo.repo.TeamRepo;



@Service
public class TeamService {
	
	@Autowired
	TeamRepo teamRepo;
	
	@Autowired
	UserClient userClient;
	@Autowired
	PlayerClient playerClient;
	
	
	public String generateTeamId() {
	    String prefix = "TM";
	    int baseNumber = 1000;

	    Team lastTeam = teamRepo.findTopByOrderByIdDesc(); // entity, not string
	    if (lastTeam == null) {
	        return prefix + (baseNumber + 1);
	    }

	    String lastId = lastTeam.getId(); // ✅ extract the ID string from entity
	    try {
	        int lastNumber = Integer.parseInt(lastId.replace(prefix, "").trim());
	        return prefix + (lastNumber + 1);
	    } catch (NumberFormatException e) {
	        return prefix + (baseNumber + 1);
	    }
	}


	public String addTeam(Team team) {
        boolean phoneExists = teamRepo.existsByTournamentIdAndCaptainPhone(
        		
                team.getTournamentId(),
                team.getCaptainPhone()
        );
        
        if ( phoneExists) {
            return "CAPTAIN_ALREADY_REGISTERED";
        }
        team.setId(generateTeamId());
        teamRepo.save(team);
        return "SUCCESS";
    }
	
	
	public List<Team> allData() {
		return teamRepo.findAll();
	}

	public List<Team> allData(Long mobile) {
		List<Team> a=teamRepo.findAllBycaptainPhone(mobile);
		return a;
	}


	public List<Team> allId(long id) {
		return teamRepo.findAllById(id);
	}


	public void deletCaptain10(Long mobile) {
		List<Team> a=teamRepo.findAllBycaptainPhone(mobile);
		for(Team t:a) {
			playerClient.deleteAll1(t.getId());
		}
	    userClient.deleteCaptain(mobile);
	    teamRepo.deleteByMobile(mobile);
	}


}
