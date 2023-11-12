package com.cricketverse.livescore.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScoreUpdateDto {
    private String matchId;
    private String battingTeam;
    private int runs;
    private int wickets;
    private double overs;
    private String currentBatsmanName;
    private int currentBatsmanRuns;
    private String currentBowlerName;
    private String commentary;
    private double runRate;
}
