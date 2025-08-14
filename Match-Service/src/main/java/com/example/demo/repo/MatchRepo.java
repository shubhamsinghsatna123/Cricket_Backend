package com.example.demo.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Match;
@Repository
public interface MatchRepo extends JpaRepository<Match, Long> {


}
