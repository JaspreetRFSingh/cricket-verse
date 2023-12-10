package com.cricketverse.news.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentDto {
    private String id;
    private String articleId;
    private String userId;
    private String userName;
    private String content;
    private int likeCount;
    private String parentCommentId;
    private LocalDateTime createdAt;
}
