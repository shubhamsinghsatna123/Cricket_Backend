package com.example.demo.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "players")
public class Player {

    @Id
    private String id;

    private String teamId;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    private Role role;

    private Integer jerseyNumber;
    private String phone;

    public enum Role {
        BATSMAN, BOWLER, ALLROUNDER, WICKET_KEEPER
    }
}
