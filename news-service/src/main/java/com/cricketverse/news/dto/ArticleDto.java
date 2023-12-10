package com.cricketverse.news.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleDto {
    private String id;
    private String title;
    private String slug;
    private String content;
    private String summary;
    private String coverImageUrl;
    private String authorId;
    private String authorName;
    private String category;
    private String status;
    private Set<String> tags;
    private Set<String> relatedTeamIds;
    private Set<String> relatedPlayerIds;
    private int viewCount;
    private int likeCount;
    private int commentCount;
    private boolean featured;
    private LocalDateTime publishedAt;
}
