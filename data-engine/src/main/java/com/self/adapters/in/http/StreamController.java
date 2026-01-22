package com.self.adapters.in.http;

import com.self.core.ports.in.StreamControlUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/stream")
public class StreamController {

    private final StreamControlUseCase streamControl;

    public StreamController(StreamControlUseCase streamControl) {
        this.streamControl = streamControl;
    }

    @PostMapping("/start")
    public ResponseEntity<Map<String, Object>> start(@RequestParam("symbol") String symbol) {
        streamControl.start(symbol);
        return ResponseEntity.ok(Map.of(
                "status", "started",
                "symbol", normalize(symbol),
                "active", streamControl.status()
        ));
    }

    @PostMapping("/stop")
    public ResponseEntity<Map<String, Object>> stop(@RequestParam("symbol") String symbol) {
        streamControl.stop(symbol);
        return ResponseEntity.ok(Map.of(
                "status", "stopped",
                "symbol", normalize(symbol),
                "active", streamControl.status()
        ));
    }

    @GetMapping("/status")
    public ResponseEntity<Set<String>> status() {
        return ResponseEntity.ok(streamControl.status());
    }

    private String normalize(String symbol) {
        return symbol == null ? null : symbol.trim().toUpperCase();
    }
}
