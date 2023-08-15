package com.cricketverse.team.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeamDto {
    private String id;
    private String name;
    private String shortName;
    private String logoUrl;
    private String bannerUrl;
    private String teamType;
    private String franchise;
    private String homeGround;
    private String coach;
    private String captain;
    private String country;
    private String description;
    private int ranking;
    private int totalMatches;
    private int wins;
    private int losses;
    private int draws;
}
