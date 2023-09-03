package com.cricketverse.player.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class CreatePlayerRequest {
    @NotBlank(message = "Full name is required")
    private String fullName;
    private String displayName;
    private String profileImageUrl;
    @NotBlank(message = "Nationality is required")
    private String nationality;
    private LocalDate dateOfBirth;
    private String playerRole;
    private String battingStyle;
    private String bowlingStyle;
    private String currentTeamId;
    private String currentTeamName;
    private String bio;
}
