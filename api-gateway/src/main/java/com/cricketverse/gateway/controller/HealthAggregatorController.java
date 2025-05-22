package com.cricketverse.gateway.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/health")
@RequiredArgsConstructor
public class HealthAggregatorController {

    private final DiscoveryClient discoveryClient;

    @GetMapping
    public ResponseEntity<Map<String, Object>> aggregatedHealth() {
        Map<String, Object> health = new LinkedHashMap<>();
        health.put("status", "UP");
        health.put("gateway", "RUNNING");

        Map<String, Object> services = new LinkedHashMap<>();
        discoveryClient.getServices().forEach(serviceId -> {
            List<ServiceInstance> instances = discoveryClient.getInstances(serviceId);
            services.put(serviceId, Map.of(
                    "instances", instances.size(),
                    "urls", instances.stream().map(i -> i.getUri().toString()).collect(Collectors.toList())
            ));
        });
        health.put("services", services);
        return ResponseEntity.ok(health);
    }
}
