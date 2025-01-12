package com.cricketverse.common.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FantasyPointsConfig {
    private int runPoints;
    private int boundaryBonus;
    private int sixBonus;
    private int halfCenturyBonus;
    private int centuryBonus;
    private int wicketPoints;
    private int maidenOverPoints;
    private int catchPoints;
    private int stumpingPoints;
    private int runOutPoints;
    private int duckPenalty;

    public static FantasyPointsConfig defaultConfig() {
        return FantasyPointsConfig.builder()
                .runPoints(1).boundaryBonus(1).sixBonus(2)
                .halfCenturyBonus(20).centuryBonus(50)
                .wicketPoints(25).maidenOverPoints(12)
                .catchPoints(8).stumpingPoints(12)
                .runOutPoints(6).duckPenalty(-5)
                .build();
    }
}
