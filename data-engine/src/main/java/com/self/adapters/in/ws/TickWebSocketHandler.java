package com.self.adapters.in.ws;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.net.URI;
import java.util.Map;

@Component
public class TickWebSocketHandler extends TextWebSocketHandler {

    private final TickSessionRegistry registry;

    public TickWebSocketHandler(TickSessionRegistry registry) {
        this.registry = registry;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String symbol = extractSymbol(session.getUri());

        if (symbol == null || symbol.isBlank()) {
            session.close(CloseStatus.BAD_DATA);
            return;
        }

        String sym = symbol.trim().toUpperCase();
        session.getAttributes().put("symbol", sym);
        registry.add(sym, session);

        session.sendMessage(new TextMessage("{\"type\":\"connected\",\"symbol\":\"" + sym + "\"}"));
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        Object symObj = session.getAttributes().get("symbol");
        if (symObj instanceof String sym) {
            registry.remove(sym, session);
        }
    }

    // optional: ignore inbound client messages (we only push)
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) {
        // no-op
    }

    private String extractSymbol(URI uri) {
        if (uri == null) return null;
        String query = uri.getQuery(); // e.g. "symbol=NIFTY"
        if (query == null) return null;

        Map<String, String> params = parseQuery(query);
        return params.get("symbol");
    }

    private Map<String, String> parseQuery(String query) {
        // tiny parser to avoid extra libs
        java.util.HashMap<String, String> map = new java.util.HashMap<>();
        for (String pair : query.split("&")) {
            int idx = pair.indexOf('=');
            if (idx <= 0) continue;
            String key = pair.substring(0, idx);
            String val = pair.substring(idx + 1);
            map.put(key, java.net.URLDecoder.decode(val, java.nio.charset.StandardCharsets.UTF_8));
        }
        return map;
    }
}
