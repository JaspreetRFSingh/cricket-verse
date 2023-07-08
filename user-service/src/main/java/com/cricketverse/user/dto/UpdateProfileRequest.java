package com.cricketverse.user.dto;

import lombok.Data;

import java.util.Set;

@Data
public class UpdateProfileRequest {
    private String displayName;
    private String avatarUrl;
    private String bio;
    private String country;
    private String favoriteTeamId;
    private Set<String> preferences;
}
