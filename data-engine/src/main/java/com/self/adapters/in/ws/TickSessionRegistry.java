package com.self.adapters.in.ws;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

@Component
public class TickSessionRegistry {

    private final ConcurrentHashMap<String, CopyOnWriteArraySet<WebSocketSession>> bySymbol = new ConcurrentHashMap<>();

    public void add(String symbol, WebSocketSession session) {
        bySymbol.computeIfAbsent(symbol, s -> new CopyOnWriteArraySet<>()).add(session);
    }

    public void remove(String symbol, WebSocketSession session) {
        Set<WebSocketSession> set = bySymbol.get(symbol);
        if (set == null) return;

        set.remove(session);
        if (set.isEmpty()) {
            bySymbol.remove(symbol);
        }
    }

    public Set<WebSocketSession> getSessions(String symbol) {
        return bySymbol.getOrDefault(symbol, new CopyOnWriteArraySet<>());
    }
}
