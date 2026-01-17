package com.cricketverse.livescore.websocket;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
@Slf4j
public class WebSocketEventListener {

    private final ConcurrentHashMap<String, String> activeSessions = new ConcurrentHashMap<>();
    private final AtomicInteger connectionCount = new AtomicInteger(0);

    @EventListener
    public void handleWebSocketConnect(SessionConnectedEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        String sessionId = accessor.getSessionId();
        activeSessions.put(sessionId, sessionId);
        int count = connectionCount.incrementAndGet();
        log.info("WebSocket connected: session={}, active={}", sessionId, count);
    }

    @EventListener
    public void handleWebSocketDisconnect(SessionDisconnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        String sessionId = accessor.getSessionId();
        activeSessions.remove(sessionId);
        int count = connectionCount.decrementAndGet();
        log.info("WebSocket disconnected: session={}, active={}", sessionId, count);
    }

    public int getActiveConnectionCount() {
        return connectionCount.get();
    }
}
