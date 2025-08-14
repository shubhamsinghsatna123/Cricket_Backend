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
	

	public String addTeam(Team team) {
//        boolean nameExists = teamRepo.existsByTournamentIdAndCaptainNameIgnoreCase(
//                team.getTournamentId(),
//                team.getCaptainName()
//        );

        boolean phoneExists = teamRepo.existsByTournamentIdAndCaptainPhone(
                team.getTournamentId(),
                team.getCaptainPhone()
        );

//        if (nameExists || phoneExists) {
//            return "CAPTAIN_ALREADY_REGISTERED";
//        }
        if ( phoneExists) {
            return "CAPTAIN_ALREADY_REGISTERED";
        }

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
			playerClient.delete1(t.getId());
		}
	    userClient.deleteCaptain(mobile);
	    teamRepo.deleteByMobile(mobile);
	}


}
