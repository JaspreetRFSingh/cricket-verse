package com.cricketverse.common.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationEvent {

    private String eventId;
    private String eventType;
    private String sourceService;
    private String targetUserId;
    private String title;
    private String message;
    private Map<String, String> metadata;
    private LocalDateTime createdAt;

    public enum EventType {
        TEAM_UPDATE,
        PLAYER_TRANSFER,
        AUCTION_UPDATE,
        SCORE_UPDATE,
        MATCH_START,
        MATCH_END,
        NEWS_PUBLISHED,
        MERCHANDISE_OFFER,
        SUBSCRIPTION_CONFIRMED
    }
}
