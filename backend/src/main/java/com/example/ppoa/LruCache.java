package com.example.ppoa;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/** PP-005: fixed-capacity least-recently-used cache with O(1) get and put. */
public final class LruCache<K, V> {
    private final Map<K, V> map;

    public LruCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        // accessOrder=true moves an entry to the end on every get/put.
        this.map = new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                return size() > capacity;
            }
        };
    }

    public Optional<V> get(K key) {
        return Optional.ofNullable(map.get(key));
    }

    public void put(K key, V value) {
        map.put(key, value);
    }

    public int size() {
        return map.size();
    }
}
