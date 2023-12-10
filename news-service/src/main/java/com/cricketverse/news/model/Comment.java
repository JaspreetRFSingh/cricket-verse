package com.cricketverse.news.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "article_id", nullable = false)
    @ToString.Exclude
    private Article article;

    private String userId;
    private String userName;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    private int likeCount;
    private String parentCommentId;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
