package com.cricketverse.subscription.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "subscriptions", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"userId", "entityType", "entityId"})
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EntityType entityType;

    @Column(nullable = false)
    private String entityId;

    private String entityName;
    private String entityImageUrl;

    private boolean notifyOnNews;
    private boolean notifyOnScores;
    private boolean notifyOnTransfers;
    private boolean notifyOnMerchandise;

    @Enumerated(EnumType.STRING)
    private SubscriptionTier tier;

    private boolean active;

    @CreationTimestamp
    private LocalDateTime subscribedAt;

    public enum EntityType { TEAM, PLAYER }
    public enum SubscriptionTier { FREE, PREMIUM, VIP }
}
