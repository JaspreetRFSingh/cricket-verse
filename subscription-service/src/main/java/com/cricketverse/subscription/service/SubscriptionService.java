package com.cricketverse.subscription.service;

import com.cricketverse.common.exception.DuplicateResourceException;
import com.cricketverse.common.exception.ResourceNotFoundException;
import com.cricketverse.subscription.dto.*;
import com.cricketverse.subscription.model.Subscription;
import com.cricketverse.subscription.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;

    public List<SubscriptionDto> getUserSubscriptions(String userId) {
        return subscriptionRepository.findByUserIdAndActiveTrue(userId).stream()
                .map(this::mapToDto).collect(Collectors.toList());
    }

    public List<SubscriptionDto> getUserTeamSubscriptions(String userId) {
        return subscriptionRepository.findByUserIdAndEntityTypeAndActiveTrue(userId, Subscription.EntityType.TEAM)
                .stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public List<SubscriptionDto> getUserPlayerSubscriptions(String userId) {
        return subscriptionRepository.findByUserIdAndEntityTypeAndActiveTrue(userId, Subscription.EntityType.PLAYER)
                .stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Transactional
    public SubscriptionDto subscribe(String userId, CreateSubscriptionRequest request) {
        Subscription.EntityType entityType = Subscription.EntityType.valueOf(request.getEntityType().toUpperCase());
        Optional<Subscription> existing = subscriptionRepository
                .findByUserIdAndEntityTypeAndEntityId(userId, entityType, request.getEntityId());

        if (existing.isPresent()) {
            Subscription sub = existing.get();
            if (sub.isActive()) {
                throw new DuplicateResourceException("Already subscribed to this " + entityType.name().toLowerCase());
            }
            // Reactivate inactive subscription instead of creating a new one
            sub.setActive(true);
            sub.setNotifyOnNews(request.isNotifyOnNews());
            sub.setNotifyOnScores(request.isNotifyOnScores());
            sub.setNotifyOnTransfers(request.isNotifyOnTransfers());
            sub.setNotifyOnMerchandise(request.isNotifyOnMerchandise());
            return mapToDto(subscriptionRepository.save(sub));
        }

        Subscription subscription = Subscription.builder()
                .userId(userId).entityType(entityType)
                .entityId(request.getEntityId()).entityName(request.getEntityName())
                .entityImageUrl(request.getEntityImageUrl())
                .notifyOnNews(request.isNotifyOnNews()).notifyOnScores(request.isNotifyOnScores())
                .notifyOnTransfers(request.isNotifyOnTransfers()).notifyOnMerchandise(request.isNotifyOnMerchandise())
                .tier(request.getTier() != null ? Subscription.SubscriptionTier.valueOf(request.getTier()) : Subscription.SubscriptionTier.FREE)
                .active(true).build();
        return mapToDto(subscriptionRepository.save(subscription));
    }

    @Transactional
    public void unsubscribe(String userId, String subscriptionId) {
        Subscription sub = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription", "id", subscriptionId));
        if (!sub.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized: Cannot modify another user's subscription");
        }
        sub.setActive(false);
        subscriptionRepository.save(sub);
    }

    @Transactional
    public SubscriptionDto updateNotificationPreferences(String userId, String subscriptionId,
                                                          CreateSubscriptionRequest request) {
        Subscription sub = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription", "id", subscriptionId));
        if (!sub.getUserId().equals(userId)) throw new RuntimeException("Unauthorized");
        sub.setNotifyOnNews(request.isNotifyOnNews());
        sub.setNotifyOnScores(request.isNotifyOnScores());
        sub.setNotifyOnTransfers(request.isNotifyOnTransfers());
        sub.setNotifyOnMerchandise(request.isNotifyOnMerchandise());
        return mapToDto(subscriptionRepository.save(sub));
    }

    public long getSubscriberCount(String entityType, String entityId) {
        return subscriptionRepository.countByEntityTypeAndEntityIdAndActiveTrue(
                Subscription.EntityType.valueOf(entityType.toUpperCase()), entityId);
    }

    public List<String> getSubscribedUserIdsForScores(String entityType, String entityId) {
        return subscriptionRepository.findScoreSubscribers(
                Subscription.EntityType.valueOf(entityType.toUpperCase()), entityId)
                .stream().map(Subscription::getUserId).collect(Collectors.toList());
    }

    private SubscriptionDto mapToDto(Subscription s) {
        return SubscriptionDto.builder()
                .id(s.getId()).userId(s.getUserId()).entityType(s.getEntityType().name())
                .entityId(s.getEntityId()).entityName(s.getEntityName()).entityImageUrl(s.getEntityImageUrl())
                .notifyOnNews(s.isNotifyOnNews()).notifyOnScores(s.isNotifyOnScores())
                .notifyOnTransfers(s.isNotifyOnTransfers()).notifyOnMerchandise(s.isNotifyOnMerchandise())
                .tier(s.getTier().name()).active(s.isActive()).subscribedAt(s.getSubscribedAt()).build();
    }
}
