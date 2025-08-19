package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Player;
import com.example.demo.repo.PlayerRepo;

@Service
public class PlayerService {
	
	@Autowired
	PlayerRepo playerRepo;

	public Player addData(Player player) {
		return playerRepo.save(player);
	}

	public List<Player> allId(long id) {
		return playerRepo.findAllById(id);
	}

	public void deleteData(Long id) {
		playerRepo.deleteByTeamId(id);
	}
	

}
