package com.example.demo.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.Tournament;

@Repository
public interface TournamentRepo extends JpaRepository<Tournament, String> {

	@Query(value = "SELECT * FROM tournaments WHERE ORGANIZER_PHONE = :mobile", nativeQuery = true)
	List<Tournament> findAllByOrganizerPhone(Long mobile);
	
	@Modifying
    @Transactional
    @Query(value="UPDATE tournaments t SET t.startDate = :today " +
           "WHERE t.startDate < :today AND t.endDate >= :today",nativeQuery = true)
    void updateStartDates(LocalDate today);


	Tournament findTopByOrderByIdDesc();



}
