package com.example.demo.entity;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "shu_matches")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long tournamentId;
    private Long teamAId;
    private Long teamBId;

    private LocalDateTime scheduledAt;
    private String venue;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String result;

    public enum Status {
        SCHEDULED, COMPLETED, CANCELLED
    }
}
