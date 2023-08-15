package com.cricketverse.team.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamUpdateDto {
    private String id;
    private String teamId;
    private String teamName;
    private String title;
    private String content;
    private String updateType;
    private String relatedPlayerId;
    private String relatedPlayerName;
    private String sourceUrl;
    private LocalDateTime publishedAt;
}
