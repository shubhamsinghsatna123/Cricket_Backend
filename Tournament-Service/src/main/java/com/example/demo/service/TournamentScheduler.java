package com.example.demo.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.repo.TournamentRepo;

import java.time.LocalDate;

@Component
public class TournamentScheduler {

    private  TournamentRepo repo;

    @Scheduled(cron = "0 0 0 * * ?")
    public void autoUpdateStartDates() {
        LocalDate today = LocalDate.now();
        repo.updateStartDates(today);
        System.out.println("Auto-updated tournaments with today's date: " + today);
    }
}
