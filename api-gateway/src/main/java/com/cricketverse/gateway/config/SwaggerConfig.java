package com.cricketverse.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.*;

/**
 * Aggregated API documentation configuration.
 * Individual service docs available at each service port.
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public Map<String, String> apiDocEndpoints() {
        Map<String, String> endpoints = new LinkedHashMap<>();
        endpoints.put("user-service", "/api/v1/users");
        endpoints.put("team-service", "/api/v1/teams");
        endpoints.put("player-service", "/api/v1/players");
        endpoints.put("merchandise-service", "/api/v1/merchandise");
        endpoints.put("live-score-service", "/api/v1/live-scores");
        endpoints.put("news-service", "/api/v1/news");
        endpoints.put("subscription-service", "/api/v1/subscriptions");
        endpoints.put("notification-service", "/api/v1/notifications");
        return endpoints;
    }
}
