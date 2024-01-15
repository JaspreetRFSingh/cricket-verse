package com.cricketverse.subscription.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateSubscriptionRequest {
    @NotBlank private String entityType;
    @NotBlank private String entityId;
    private String entityName;
    private String entityImageUrl;
    private boolean notifyOnNews = true;
    private boolean notifyOnScores = true;
    private boolean notifyOnTransfers = true;
    private boolean notifyOnMerchandise = false;
    private String tier;
}
