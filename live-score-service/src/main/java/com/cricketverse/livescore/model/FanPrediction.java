package com.cricketverse.livescore.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "fan_predictions", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"matchId", "userId"})
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FanPrediction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String matchId;
    private String userId;
    private String predictedWinner;
    private int predictedMargin;
    private String predictionType;

    @CreationTimestamp
    private LocalDateTime predictedAt;
}
