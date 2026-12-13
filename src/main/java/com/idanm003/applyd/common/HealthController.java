package com.idanm003.applyd.common;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/api/health")
public class HealthController {
    public record HealthResponse(String status, String service, Instant timestamp) {}

    @GetMapping
    public HealthResponse health() {
        return new HealthResponse("UP", "applyd-api", Instant.now());
    }
}
