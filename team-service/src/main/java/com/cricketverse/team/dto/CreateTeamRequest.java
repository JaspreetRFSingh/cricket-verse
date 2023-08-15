package com.cricketverse.team.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateTeamRequest {
    @NotBlank(message = "Team name is required")
    private String name;
    @NotBlank(message = "Short name is required")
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
}
