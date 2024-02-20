package com.cricketverse.notification.service;

import com.cricketverse.common.event.NotificationEvent;
import com.cricketverse.notification.model.Notification;
import com.cricketverse.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {

    private final NotificationRepository notificationRepository;

    @KafkaListener(topics = {"team-updates", "player-transfers", "score-updates", "news-published"}, groupId = "notification-group")
    public void handleNotificationEvent(NotificationEvent event) {
        log.info("Received notification event: {}", event.getEventType());
        Notification notification = Notification.builder()
                .userId(event.getTargetUserId())
                .title(event.getTitle())
                .message(event.getMessage())
                .type(mapEventType(event.getEventType()))
                .sourceService(event.getSourceService())
                .referenceId(event.getEventId())
                .read(false)
                .build();
        notificationRepository.save(notification);
    }

    public Page<Notification> getUserNotifications(String userId, Pageable pageable) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable);
    }

    public Page<Notification> getUnreadNotifications(String userId, Pageable pageable) {
        return notificationRepository.findByUserIdAndReadFalseOrderByCreatedAtDesc(userId, pageable);
    }

    public long getUnreadCount(String userId) {
        return notificationRepository.countByUserIdAndReadFalse(userId);
    }

    @Transactional
    public void markAsRead(String notificationId) {
        notificationRepository.findById(notificationId).ifPresent(n -> {
            n.setRead(true);
            n.setReadAt(LocalDateTime.now());
            notificationRepository.save(n);
        });
    }

    @Transactional
    public void markAllAsRead(String userId) {
        notificationRepository.findByUserIdAndReadFalseOrderByCreatedAtDesc(userId, Pageable.unpaged())
                .forEach(n -> {
                    n.setRead(true);
                    n.setReadAt(LocalDateTime.now());
                    notificationRepository.save(n);
                });
    }

    private Notification.NotificationType mapEventType(String eventType) {
        try { return Notification.NotificationType.valueOf(eventType); }
        catch (Exception e) { return Notification.NotificationType.SYSTEM; }
    }
}
