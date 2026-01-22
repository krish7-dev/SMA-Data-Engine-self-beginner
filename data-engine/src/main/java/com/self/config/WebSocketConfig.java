package com.self.config;

import com.self.adapters.in.ws.TickWebSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final TickWebSocketHandler tickWebSocketHandler;

    public WebSocketConfig(TickWebSocketHandler tickWebSocketHandler) {
        this.tickWebSocketHandler = tickWebSocketHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(tickWebSocketHandler, "/ws/ticks")
                .setAllowedOrigins(
                        "http://localhost:5173",
                        "http://127.0.0.1:5173"
                );
    }
}
