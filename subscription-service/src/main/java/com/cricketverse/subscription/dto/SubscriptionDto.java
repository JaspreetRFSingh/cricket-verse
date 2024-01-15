package com.cricketverse.subscription.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionDto {
    private String id;
    private String userId;
    private String entityType;
    private String entityId;
    private String entityName;
    private String entityImageUrl;
    private boolean notifyOnNews;
    private boolean notifyOnScores;
    private boolean notifyOnTransfers;
    private boolean notifyOnMerchandise;
    private String tier;
    private boolean active;
    private LocalDateTime subscribedAt;
}
