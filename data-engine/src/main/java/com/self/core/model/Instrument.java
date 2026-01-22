package com.self.core.model;

import java.util.Objects;

public final class Instrument {
    private final String symbol;

    public Instrument(String symbol) {
        if (symbol == null || symbol.isBlank()) {
            throw new IllegalArgumentException("symbol cannot be null/blank");
        }
        this.symbol = symbol.trim().toUpperCase();
    }

    public String symbol() {
        return symbol;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Instrument that)) return false;
        return Objects.equals(symbol, that.symbol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(symbol);
    }

    @Override
    public String toString() {
        return "Instrument{symbol='" + symbol + "'}";
    }
}
