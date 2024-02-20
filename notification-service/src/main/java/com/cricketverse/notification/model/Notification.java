package com.cricketverse.notification.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    private NotificationType type;

    private String sourceService;
    private String referenceId;
    private String referenceUrl;
    private boolean read;

    @CreationTimestamp
    private LocalDateTime createdAt;
    private LocalDateTime readAt;

    public enum NotificationType {
        SCORE_UPDATE, MATCH_START, MATCH_END, WICKET, MILESTONE,
        TEAM_NEWS, PLAYER_TRANSFER, AUCTION_UPDATE,
        ARTICLE_PUBLISHED, MERCHANDISE_OFFER, SYSTEM
    }
}
