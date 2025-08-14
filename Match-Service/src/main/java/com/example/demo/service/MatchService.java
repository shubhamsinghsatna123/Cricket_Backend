package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Match;
import com.example.demo.repo.MatchRepo;

@Service
public class MatchService {
	
	@Autowired
	MatchRepo matchRepo;
	

	public Match setMatch(Match match) {
		return matchRepo.save(match);
	}
	
	public List<Match> allMatch() {
	return matchRepo.findAll();
	}



}
