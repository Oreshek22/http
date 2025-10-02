package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.time.Duration;
import java.time.Instant;

@Service
public class AppUptimeService {
    private final Instant started = Instant.now();

    public String uptime() {
        Duration d = Duration.between(started, Instant.now());
        long h = d.toHours();
        long m = d.minusHours(h).toMinutes();
        return String.format("%dh %02dm", h, m);
    }
}
