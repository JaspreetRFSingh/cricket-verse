package com.cricketverse.news.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.Set;

@Data
public class CreateArticleRequest {
    @NotBlank private String title;
    @NotBlank private String content;
    private String summary;
    private String coverImageUrl;
    @NotBlank private String category;
    private Set<String> tags;
    private Set<String> relatedTeamIds;
    private Set<String> relatedPlayerIds;
    private boolean featured;
    private boolean publishImmediately;
}
