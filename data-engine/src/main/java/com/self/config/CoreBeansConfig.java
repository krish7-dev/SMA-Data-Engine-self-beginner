package com.self.config;

import com.self.core.ports.in.StreamControlUseCase;
import com.self.core.ports.out.TickBroadcasterPort;
import com.self.core.ports.out.TickSourcePort;
import com.self.core.service.PassThroughTickNormalizer;
import com.self.core.service.StreamManager;
import com.self.core.service.TickNormalizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CoreBeansConfig {

    @Bean
    public TickNormalizer tickNormalizer() {
        return new PassThroughTickNormalizer();
    }

    @Bean
    public StreamControlUseCase streamControlUseCase(
            TickSourcePort tickSourcePort,
            TickBroadcasterPort tickBroadcasterPort,
            TickNormalizer tickNormalizer
    ) {
        return new StreamManager(tickSourcePort, tickBroadcasterPort, tickNormalizer);
    }
}
