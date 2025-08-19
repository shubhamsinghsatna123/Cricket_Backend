package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "teams")
public class Team {

    @Id
    private String id;

    private String tournamentId;

    @Column(nullable = false)
    private String teamname;

    private String logoUrl;
    private String city;
    private String captainName;
    private Long captainPhone;
}
