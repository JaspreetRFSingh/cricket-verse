package com.cricketverse.team.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "teams")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(unique = true, nullable = false)
    private String name;

    @Column(unique = true, nullable = false)
    private String shortName;

    private String logoUrl;
    private String bannerUrl;

    @Enumerated(EnumType.STRING)
    private TeamType teamType;

    private String franchise;
    private String homeGround;
    private String coach;
    private String captain;
    private String country;

    @Column(columnDefinition = "TEXT")
    private String description;

    private int ranking;
    private int totalMatches;
    private int wins;
    private int losses;
    private int draws;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TeamUpdate> updates = new ArrayList<>();

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum TeamType {
        NATIONAL, FRANCHISE, CLUB
    }
}
