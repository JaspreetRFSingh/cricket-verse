package com.cricketverse.team.service;

import com.cricketverse.common.config.KafkaTopics;
import com.cricketverse.common.event.NotificationEvent;
import com.cricketverse.common.event.TeamUpdateEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class TeamEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishTeamUpdate(String teamId, String teamName, String updateType,
                                   String title, String content) {
        TeamUpdateEvent event = TeamUpdateEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .teamId(teamId)
                .teamName(teamName)
                .updateType(updateType)
                .title(title)
                .content(content)
                .timestamp(LocalDateTime.now())
                .build();

        kafkaTemplate.send(KafkaTopics.TEAM_UPDATES, teamId, event);
        log.info("Published team update event for team: {}", teamName);
    }

    public void publishNotification(String targetUserId, String title, String message,
                                     String teamId) {
        NotificationEvent event = NotificationEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .eventType("TEAM_UPDATE")
                .sourceService("team-service")
                .targetUserId(targetUserId)
                .title(title)
                .message(message)
                .metadata(Map.of("teamId", teamId))
                .createdAt(LocalDateTime.now())
                .build();

        kafkaTemplate.send(KafkaTopics.TEAM_UPDATES, event);
    }
}
