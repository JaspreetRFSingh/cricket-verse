package com.cricketverse.livescore.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "matches")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    private MatchFormat format;

    private String team1Id;
    private String team1Name;
    private String team1LogoUrl;
    private String team2Id;
    private String team2Name;
    private String team2LogoUrl;

    private String venue;
    private String city;
    private LocalDateTime matchDate;

    @Enumerated(EnumType.STRING)
    private MatchStatus status;

    private String tossWinner;
    private String tossDecision;

    private int team1Score;
    private int team1Wickets;
    private double team1Overs;
    private int team2Score;
    private int team2Wickets;
    private double team2Overs;

    private String currentInnings;
    private String currentBatsmanId;
    private String currentBatsmanName;
    private int currentBatsmanRuns;
    private int currentBatsmanBalls;
    private String currentBowlerId;
    private String currentBowlerName;
    private String currentBowlerFigures;
    private double currentRunRate;
    private double requiredRunRate;

    private String result;
    private String manOfTheMatch;
    private String seriesName;

    @Column(columnDefinition = "TEXT")
    private String lastBallCommentary;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum MatchFormat { TEST, ODI, T20I, T20, IPL, DOMESTIC }
    public enum MatchStatus { UPCOMING, LIVE, INNINGS_BREAK, COMPLETED, ABANDONED, DELAYED }
}
