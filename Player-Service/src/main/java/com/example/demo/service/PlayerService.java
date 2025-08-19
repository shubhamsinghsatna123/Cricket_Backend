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
	
	public String generatePlayerId() {
	    String prefix = "PLY";
	    int baseNumber = 1000;

	    String lastId = playerRepo.findTopId(); // ✅ now works
	    if (lastId == null) {
	        return prefix + (baseNumber + 1);
	    }
	    try {
	        int lastNumber = Integer.parseInt(lastId.replace(prefix, "").trim());
	        return prefix + (lastNumber + 1);
	    } catch (NumberFormatException e) {
	        return prefix + (baseNumber + 1);
	    }
	}
	

	public Player addData(Player player) {
	    player.setId(generatePlayerId());
	    return playerRepo.save(player);
	}

	public List<Player> allId(String id) {
		return playerRepo.findAllById(id);
	}

	public boolean deleteData(String teamid) {
		int deleteByTeamId = playerRepo.deleteByTeamId(teamid);
		return deleteByTeamId > 0;
	}
	

}
