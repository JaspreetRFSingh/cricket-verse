package com.cricketverse.common.event;

import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamUpdateEvent {
    private String eventId;
    private String teamId;
    private String teamName;
    private String updateType;
    private String title;
    private String content;
    private String relatedPlayerId;
    private String relatedPlayerName;
    private LocalDateTime timestamp;
}
