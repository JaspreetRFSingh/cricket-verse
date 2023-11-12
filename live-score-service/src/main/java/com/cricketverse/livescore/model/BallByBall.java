package com.cricketverse.livescore.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ball_by_ball")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BallByBall {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String matchId;
    private int innings;
    private int overNumber;
    private int ballNumber;
    private String batsmanName;
    private String bowlerName;
    private int runs;
    private boolean isWicket;
    private String wicketType;
    private boolean isExtra;
    private String extraType;
    private int extraRuns;

    @Column(columnDefinition = "TEXT")
    private String commentary;

    private LocalDateTime timestamp;
}
