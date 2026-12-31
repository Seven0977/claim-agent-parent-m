package com.claim.common.resilience;

import java.util.function.Supplier;

public final class ResilientReads {

    private ResilientReads() {
    }

    public static <T> T failOpen(Supplier<T> read, T fallback) {
        try {
            return read.get();
        } catch (RuntimeException ex) {
            return fallback;
        }
    }
}
