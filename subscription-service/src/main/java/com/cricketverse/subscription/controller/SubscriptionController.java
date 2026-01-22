package com.cricketverse.subscription.controller;

import com.cricketverse.common.dto.ApiResponse;
import com.cricketverse.subscription.dto.*;
import com.cricketverse.subscription.service.SubscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SubscriptionDto>>> getMySubscriptions(
            @RequestHeader("X-User-Id") String userId) {
        return ResponseEntity.ok(ApiResponse.success(subscriptionService.getUserSubscriptions(userId)));
    }

    @GetMapping("/teams")
    public ResponseEntity<ApiResponse<List<SubscriptionDto>>> getMyTeamSubscriptions(
            @RequestHeader("X-User-Id") String userId) {
        return ResponseEntity.ok(ApiResponse.success(subscriptionService.getUserTeamSubscriptions(userId)));
    }

    @GetMapping("/players")
    public ResponseEntity<ApiResponse<List<SubscriptionDto>>> getMyPlayerSubscriptions(
            @RequestHeader("X-User-Id") String userId) {
        return ResponseEntity.ok(ApiResponse.success(subscriptionService.getUserPlayerSubscriptions(userId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SubscriptionDto>> subscribe(
            @RequestHeader("X-User-Id") String userId,
            @Valid @RequestBody CreateSubscriptionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Subscribed successfully", subscriptionService.subscribe(userId, request)));
    }

    @PatchMapping("/{subscriptionId}/preferences")
    public ResponseEntity<ApiResponse<SubscriptionDto>> updatePreferences(
            @RequestHeader("X-User-Id") String userId,
            @PathVariable String subscriptionId,
            @RequestBody CreateSubscriptionRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Preferences updated",
                subscriptionService.updateNotificationPreferences(userId, subscriptionId, request)));
    }

    @DeleteMapping("/{subscriptionId}")
    public ResponseEntity<ApiResponse<Void>> unsubscribe(
            @RequestHeader("X-User-Id") String userId,
            @PathVariable String subscriptionId) {
        subscriptionService.unsubscribe(userId, subscriptionId);
        return ResponseEntity.ok(ApiResponse.success("Unsubscribed successfully", null));
    }

    @GetMapping("/count/{entityType}/{entityId}")
    public ResponseEntity<ApiResponse<Map<String, Long>>> getSubscriberCount(
            @PathVariable String entityType, @PathVariable String entityId) {
        long count = subscriptionService.getSubscriberCount(entityType, entityId);
        return ResponseEntity.ok(ApiResponse.success(Map.of("subscribers", count)));
    }
}
