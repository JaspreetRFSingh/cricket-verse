package com.cricketverse.news.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "poll_votes_record", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"pollId", "userId"})
})
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PollVote {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String pollId;
    private String userId;
    private String selectedOption;

    @CreationTimestamp
    private LocalDateTime votedAt;
}
