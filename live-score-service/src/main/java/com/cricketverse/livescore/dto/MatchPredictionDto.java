package com.cricketverse.livescore.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatchPredictionDto {
    private String matchId;
    private String team1Name;
    private String team2Name;
    private double team1WinProbability;
    private double team2WinProbability;
    private double drawProbability;
    private String predictionBasis;
    private int totalPredictions;
    private int team1FanVotes;
    private int team2FanVotes;
}
