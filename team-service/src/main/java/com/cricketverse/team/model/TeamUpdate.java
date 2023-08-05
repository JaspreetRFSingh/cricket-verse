package com.cricketverse.team.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "team_updates")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamUpdate {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    @ToString.Exclude
    private Team team;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Enumerated(EnumType.STRING)
    private UpdateType updateType;

    private String relatedPlayerId;
    private String relatedPlayerName;
    private String sourceUrl;

    @CreationTimestamp
    private LocalDateTime publishedAt;

    public enum UpdateType {
        TRANSFER, AUCTION, INJURY, SQUAD_ANNOUNCEMENT, CONTRACT,
        COACHING_CHANGE, VENUE_UPDATE, GENERAL
    }
}
