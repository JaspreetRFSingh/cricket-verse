package com.cricketverse.common.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScoreUpdateEvent {

    private String matchId;
    private String battingTeam;
    private String bowlingTeam;
    private int runs;
    private int wickets;
    private double overs;
    private String currentBatsman;
    private String currentBowler;
    private String lastBallEvent;
    private String matchStatus;
    private LocalDateTime timestamp;
}
