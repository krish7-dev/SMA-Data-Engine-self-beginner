package com.self.core.model;

public final class Tick {
    private final Instrument instrument;
    private final double price;
    private final long epochMillis;

    public Tick(Instrument instrument, double price, long epochMillis) {
        if (instrument == null) throw new IllegalArgumentException("instrument cannot be null");
        this.instrument = instrument;
        this.price = price;
        this.epochMillis = epochMillis;
    }

    public Instrument instrument() {
        return instrument;
    }

    public double price() {
        return price;
    }

    public long epochMillis() {
        return epochMillis;
    }
}
