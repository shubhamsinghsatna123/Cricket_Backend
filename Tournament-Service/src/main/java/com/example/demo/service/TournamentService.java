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

	public String generateTournamentId() {
	    String prefix = "TRN";
	    int baseNumber = 1000;
	    Tournament lastTournament = tournamentRepo.findTopByOrderByIdDesc();
	    if (lastTournament == null) {
	        return prefix + (baseNumber + 1);
	    }
	    String lastId = lastTournament.getId(); // ✅ fetch the ID field
	    try {
	        int lastNumber = Integer.parseInt(lastId.replace(prefix, "").trim());
	        return prefix + (lastNumber + 1);
	    } catch (NumberFormatException e) {
	        return prefix + (baseNumber + 1);
	    }
	}

	public Tournament addData(Tournament tournament) {
		String newTournamentId = generateTournamentId();
		tournament.setId(newTournamentId);
		return tournamentRepo.save(tournament);
	}

	public List<Tournament> allData() {
		return tournamentRepo.findAll();
	}

	public Optional<Tournament> allsingleData(String id) {
		return tournamentRepo.findById(id);
	}

	public List<Tournament> allMobileData(Long mobile) {
		return tournamentRepo.findAllByOrganizerPhone(mobile);
	}

}
