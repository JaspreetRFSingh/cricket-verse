package com.cricketverse.team.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateTeamUpdateRequest {
    @NotBlank(message = "Title is required")
    private String title;
    @NotBlank(message = "Content is required")
    private String content;
    private String updateType;
    private String relatedPlayerId;
    private String relatedPlayerName;
    private String sourceUrl;
}
