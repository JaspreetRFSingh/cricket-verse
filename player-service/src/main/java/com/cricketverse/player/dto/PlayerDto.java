package com.cricketverse.player.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerDto {
    private String id;
    private String fullName;
    private String displayName;
    private String profileImageUrl;
    private String nationality;
    private LocalDate dateOfBirth;
    private String playerRole;
    private String battingStyle;
    private String bowlingStyle;
    private String currentTeamId;
    private String currentTeamName;
    private String bio;
    private boolean active;
    private boolean international;
}
