package com.example.ppoa;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.function.LongSupplier;

/** PP-008: thread-safe sliding-window-log rate limiter, at most maxRequests per window per key. */
public final class RateLimiter {
    public record Config(int maxRequests, long windowMillis) {
        public Config {
            if (maxRequests <= 0 || windowMillis <= 0) {
                throw new IllegalArgumentException("limits must be positive");
            }
        }
    }

    private final Config config;
    private final LongSupplier clock;
    private final Map<String, Deque<Long>> log = new HashMap<>();

    public RateLimiter(Config config, LongSupplier clockMillis) {
        this.config = config;
        this.clock = clockMillis;
    }

    public synchronized boolean allow(String key) {
        long now = clock.getAsLong();
        Deque<Long> times = log.computeIfAbsent(key, k -> new ArrayDeque<>());
        while (!times.isEmpty() && times.peekFirst() <= now - config.windowMillis()) {
            times.pollFirst();
        }
        if (times.size() >= config.maxRequests()) {
            return false;
        }
        times.addLast(now);
        return true;
    }
}
