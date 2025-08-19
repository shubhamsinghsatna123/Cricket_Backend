package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Team;


@Repository
public interface TeamRepo extends JpaRepository<Team, String> {

	@Query(value = "SELECT * FROM teams WHERE captain_phone = :mobile", nativeQuery = true)
	List<Team> findAllBycaptainPhone(Long mobile);


	boolean existsByTournamentIdAndCaptainPhone(String tournamentId, Long captainPhone);

	@Query(value = "SELECT * FROM teams WHERE ID = :id", nativeQuery = true)
	List<Team> findAllById(long id);

	@Query(value="DELETE FROM teams u WHERE u.captain_Phone = :mobile",nativeQuery = true)
	void deleteByMobile(Long mobile);



	Team findTopByOrderByIdDesc();


}
