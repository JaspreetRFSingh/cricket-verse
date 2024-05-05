package com.cricketverse.common.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PollDto {
    private String id;
    private String question;
    private List<String> options;
    private Map<String, Long> votes;
    private long totalVotes;
    private String category;
    private String matchId;
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
}
