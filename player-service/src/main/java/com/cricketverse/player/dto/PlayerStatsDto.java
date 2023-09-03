package com.cricketverse.player.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerStatsDto {
    private String id;
    private String playerId;
    private String format;
    private int matches;
    private int innings;
    private int runs;
    private double battingAverage;
    private double strikeRate;
    private int hundreds;
    private int fifties;
    private int highestScore;
    private int wickets;
    private double bowlingAverage;
    private double economyRate;
    private String bestBowling;
    private int catches;
    private int stumpings;
}
