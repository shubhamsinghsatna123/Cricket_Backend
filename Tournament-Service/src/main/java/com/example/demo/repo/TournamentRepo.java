package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Tournament;

@Repository
public interface TournamentRepo extends JpaRepository<Tournament, Long> {

	@Query(value = "SELECT * FROM tournaments WHERE ORGANIZER_PHONE = :mobile", nativeQuery = true)
	List<Tournament> findAllByOrganizerPhone(Long mobile);


}
