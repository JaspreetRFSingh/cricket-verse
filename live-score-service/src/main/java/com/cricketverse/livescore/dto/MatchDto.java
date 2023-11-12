package com.cricketverse.livescore.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatchDto {
    private String id;
    private String title;
    private String format;
    private String team1Id;
    private String team1Name;
    private String team1LogoUrl;
    private String team2Id;
    private String team2Name;
    private String team2LogoUrl;
    private String venue;
    private String city;
    private LocalDateTime matchDate;
    private String status;
    private String tossWinner;
    private String tossDecision;
    private int team1Score;
    private int team1Wickets;
    private double team1Overs;
    private int team2Score;
    private int team2Wickets;
    private double team2Overs;
    private String currentBatsmanName;
    private int currentBatsmanRuns;
    private int currentBatsmanBalls;
    private String currentBowlerName;
    private String currentBowlerFigures;
    private double currentRunRate;
    private double requiredRunRate;
    private String result;
    private String manOfTheMatch;
    private String seriesName;
    private String lastBallCommentary;
}
