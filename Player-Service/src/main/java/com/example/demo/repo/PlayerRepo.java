package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Player;
@Repository
public interface PlayerRepo extends JpaRepository<Player, Long>{

	@Query(value = "SELECT * FROM players WHERE TEAM_ID = :id", nativeQuery = true)
	List<Player> findAllById(long id);

	
	@Query(value="DELETE FROM players WHERE team_id = :id", nativeQuery = true)
	List<Player> deleteByTeamId(@Param("id") Long id);


}
