package com.cricketverse.player.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "player_stats")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerStats {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    @Enumerated(EnumType.STRING)
    private MatchFormat format;

    private int matches;
    private int innings;
    private int runs;
    private int notOuts;
    private double battingAverage;
    private double strikeRate;
    private int hundreds;
    private int fifties;
    private int highestScore;
    private int ballsFaced;

    private int wickets;
    private double bowlingAverage;
    private double economyRate;
    private int bowlingInnings;
    private String bestBowling;
    private int fiveWickets;

    private int catches;
    private int stumpings;
    private int runOuts;

    public enum MatchFormat {
        TEST, ODI, T20I, IPL, DOMESTIC
    }
}
