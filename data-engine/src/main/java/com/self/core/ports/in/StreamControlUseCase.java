package com.self.core.ports.in;

import java.util.Set;

public interface StreamControlUseCase {
    void start(String symbol);
    void stop(String symbol);
    Set<String> status();
}
