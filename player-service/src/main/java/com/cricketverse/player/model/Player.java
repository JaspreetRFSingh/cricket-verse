package com.cricketverse.player.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "players")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String fullName;

    private String displayName;
    private String profileImageUrl;
    private String nationality;
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private PlayerRole playerRole;

    @Enumerated(EnumType.STRING)
    private BattingStyle battingStyle;

    @Enumerated(EnumType.STRING)
    private BowlingStyle bowlingStyle;

    private String currentTeamId;
    private String currentTeamName;
    private String iccRankingBatting;
    private String iccRankingBowling;
    private String iccRankingAllRounder;

    @Column(columnDefinition = "TEXT")
    private String bio;

    private boolean isActive;
    private boolean isInternational;

    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum PlayerRole {
        BATSMAN, BOWLER, ALL_ROUNDER, WICKET_KEEPER, BOWLING_ALL_ROUNDER, BATTING_ALL_ROUNDER
    }

    public enum BattingStyle {
        RIGHT_HAND, LEFT_HAND
    }

    public enum BowlingStyle {
        RIGHT_ARM_FAST, LEFT_ARM_FAST, RIGHT_ARM_MEDIUM, LEFT_ARM_MEDIUM,
        RIGHT_ARM_OFF_SPIN, LEFT_ARM_ORTHODOX, RIGHT_ARM_LEG_SPIN, LEFT_ARM_WRIST_SPIN
    }
}
