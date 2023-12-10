package com.cricketverse.news.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "articles")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, unique = true)
    private String slug;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(columnDefinition = "TEXT")
    private String summary;

    private String coverImageUrl;
    private String authorId;
    private String authorName;

    @Enumerated(EnumType.STRING)
    private ArticleCategory category;

    @Enumerated(EnumType.STRING)
    private ArticleStatus status;

    @ElementCollection
    @CollectionTable(name = "article_tags", joinColumns = @JoinColumn(name = "article_id"))
    @Column(name = "tag")
    private Set<String> tags = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "article_team_refs", joinColumns = @JoinColumn(name = "article_id"))
    @Column(name = "team_id")
    private Set<String> relatedTeamIds = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "article_player_refs", joinColumns = @JoinColumn(name = "article_id"))
    @Column(name = "player_id")
    private Set<String> relatedPlayerIds = new HashSet<>();

    private int viewCount;
    private int likeCount;
    private int commentCount;
    private boolean featured;

    private LocalDateTime publishedAt;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public enum ArticleCategory {
        MATCH_PREVIEW, MATCH_REVIEW, TRANSFER_NEWS, AUCTION_NEWS, ANALYSIS,
        INTERVIEW, OPINION, BREAKING_NEWS, FEATURE, STATISTICS
    }

    public enum ArticleStatus {
        DRAFT, PUBLISHED, ARCHIVED
    }
}
