package com.example.demo.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "tournaments")
public class Tournament {

    @Id
    private String id;

    @Column(nullable = false)
    private String tournamentsname;

    private String description;
    private String logoUrl;
    private String city;
    private LocalDate startDate;
    private LocalDate endDate;
    private String organizerName;
    private Long organizerPhone;
    private LocalDateTime createdAt;
	
}
