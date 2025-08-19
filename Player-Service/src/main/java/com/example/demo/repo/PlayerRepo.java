package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.Player;
@Repository
public interface PlayerRepo extends JpaRepository<Player, String>{

	@Query(value = "SELECT * FROM players WHERE TEAM_ID = :id", nativeQuery = true)
	List<Player> findAllById(String id);

	@Modifying
	@Transactional
	@Query(value="DELETE FROM players WHERE team_id = :id", nativeQuery = true)
	int deleteByTeamId(@Param("id") String id);

	@Query(value = "SELECT id FROM (SELECT id FROM players ORDER BY id DESC) WHERE ROWNUM = 1", nativeQuery = true)
	String findTopId();




}
