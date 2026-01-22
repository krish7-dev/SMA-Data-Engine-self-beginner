package com.self.core.service;

import com.self.core.model.Tick;

public class PassThroughTickNormalizer implements TickNormalizer {
    @Override
    public Tick normalize(Tick tick) {
        return tick;
    }
}
