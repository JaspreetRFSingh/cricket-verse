package com.cricketverse.subscription.repository;

import com.cricketverse.subscription.model.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, String> {
    List<Subscription> findByUserIdAndActiveTrue(String userId);
    List<Subscription> findByUserIdAndEntityTypeAndActiveTrue(String userId, Subscription.EntityType entityType);
    Optional<Subscription> findByUserIdAndEntityTypeAndEntityId(String userId, Subscription.EntityType entityType, String entityId);
    List<Subscription> findByEntityTypeAndEntityIdAndActiveTrue(Subscription.EntityType entityType, String entityId);

    @Query("SELECT s FROM Subscription s WHERE s.entityType = :entityType AND s.entityId = :entityId " +
           "AND s.active = true AND s.notifyOnScores = true")
    List<Subscription> findScoreSubscribers(Subscription.EntityType entityType, String entityId);

    @Query("SELECT s FROM Subscription s WHERE s.entityType = :entityType AND s.entityId = :entityId " +
           "AND s.active = true AND s.notifyOnNews = true")
    List<Subscription> findNewsSubscribers(Subscription.EntityType entityType, String entityId);

    long countByEntityTypeAndEntityIdAndActiveTrue(Subscription.EntityType entityType, String entityId);
}
