package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Tournament;
import com.example.demo.repo.TournamentRepo;

@Service
public class TournamentService {
	
	@Autowired
	TournamentRepo tournamentRepo;

	public Tournament addData(Tournament tournament) {
		Tournament save = tournamentRepo.save(tournament);
		return save;
	}

	public List<Tournament> allData() {
		return	tournamentRepo.findAll();
	}

	public Optional<Tournament> allsingleData(Long id) {
		return tournamentRepo.findById(id);
	}

	public List<Tournament> allMobileData(Long mobile) {
	    return tournamentRepo.findAllByOrganizerPhone(mobile);
	}

	
	

}
