package com.cricketverse.gateway.config;

import org.springframework.cloud.gateway.filter.factory.FallbackHeadersGatewayFilterFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.*;
import reactor.core.publisher.Mono;

@Configuration
public class ResilienceConfig {

    @Bean
    public RouterFunction<ServerResponse> fallbackRoute() {
        return RouterFunctions.route(
                RequestPredicates.path("/fallback"),
                request -> ServerResponse.ok()
                        .body(Mono.just("{\"success\":false,\"message\":\"Service temporarily unavailable. Please try again later.\"}"),
                                String.class)
        );
    }
}
