package com.self.core.service;

import com.self.core.model.Tick;
import com.self.core.ports.in.StreamControlUseCase;
import com.self.core.ports.out.TickBroadcasterPort;
import com.self.core.ports.out.TickSourcePort;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class StreamManager implements StreamControlUseCase {

    private final TickSourcePort tickSourcePort;
    private final TickBroadcasterPort broadcaster;
    private final TickNormalizer normalizer;

    private final Set<String> activeSymbols = ConcurrentHashMap.newKeySet();
    private final ConcurrentMap<String, Boolean> subscriptions = new ConcurrentHashMap<>();

    public StreamManager(
            TickSourcePort tickSourcePort,
            TickBroadcasterPort broadcaster,
            TickNormalizer normalizer
    ) {
        this.tickSourcePort = tickSourcePort;
        this.broadcaster = broadcaster;
        this.normalizer = normalizer;
    }

    @Override
    public void start(String symbol) {
        String sym = normalize(symbol);

        // idempotent: don't double-subscribe
        if (subscriptions.putIfAbsent(sym, true) != null) {
            activeSymbols.add(sym);
            return;
        }

        tickSourcePort.subscribe(sym, (Tick tick) -> {
            Tick normalized = normalizer.normalize(tick);
            broadcaster.publish(normalized);
        });

        activeSymbols.add(sym);
    }

    @Override
    public void stop(String symbol) {
        String sym = normalize(symbol);

        if (subscriptions.remove(sym) == null) {
            activeSymbols.remove(sym);
            return;
        }

        tickSourcePort.unsubscribe(sym);
        activeSymbols.remove(sym);
    }

    @Override
    public Set<String> status() {
        return Collections.unmodifiableSet(activeSymbols);
    }

    private String normalize(String symbol) {
        if (symbol == null || symbol.isBlank()) throw new IllegalArgumentException("symbol cannot be null/blank");
        return symbol.trim().toUpperCase();
    }
}
