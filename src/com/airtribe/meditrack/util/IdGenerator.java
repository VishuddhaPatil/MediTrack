package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

public final class IdGenerator {

    private static final AtomicInteger COUNTER = new AtomicInteger(1000);

    static {
        System.out.println("MediTrack ID Generator initialized.");
    }

    private IdGenerator() {
    }

    public static int generateId() {
        return COUNTER.incrementAndGet();
    }

    public static void ensureAtLeast(int existingId) {
        COUNTER.updateAndGet(current ->
                Math.max(current, existingId)
        );
    }
}