package com.google.api.client.util;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class ExponentialBackOff implements BackOff {
    public static final int DEFAULT_INITIAL_INTERVAL_MILLIS = 500;
    public static final int DEFAULT_MAX_ELAPSED_TIME_MILLIS = 900000;
    public static final int DEFAULT_MAX_INTERVAL_MILLIS = 60000;
    public static final double DEFAULT_MULTIPLIER = 1.5d;
    public static final double DEFAULT_RANDOMIZATION_FACTOR = 0.5d;
    private int currentIntervalMillis;
    private final int initialIntervalMillis;
    private final int maxElapsedTimeMillis;
    private final int maxIntervalMillis;
    private final double multiplier;
    private final NanoClock nanoClock;
    private final double randomizationFactor;
    long startTimeNanos;

    public static class Builder {
        int initialIntervalMillis = 500;
        double randomizationFactor = 0.5d;
        double multiplier = 1.5d;
        int maxIntervalMillis = 60000;
        int maxElapsedTimeMillis = 900000;
        NanoClock nanoClock = NanoClock.SYSTEM;

        public ExponentialBackOff build() {
            return new ExponentialBackOff(this);
        }

        public final int getInitialIntervalMillis() {
            return this.initialIntervalMillis;
        }

        public final int getMaxElapsedTimeMillis() {
            return this.maxElapsedTimeMillis;
        }

        public final int getMaxIntervalMillis() {
            return this.maxIntervalMillis;
        }

        public final double getMultiplier() {
            return this.multiplier;
        }

        public final NanoClock getNanoClock() {
            return this.nanoClock;
        }

        public final double getRandomizationFactor() {
            return this.randomizationFactor;
        }

        public Builder setInitialIntervalMillis(int i7) {
            this.initialIntervalMillis = i7;
            return this;
        }

        public Builder setMaxElapsedTimeMillis(int i7) {
            this.maxElapsedTimeMillis = i7;
            return this;
        }

        public Builder setMaxIntervalMillis(int i7) {
            this.maxIntervalMillis = i7;
            return this;
        }

        public Builder setMultiplier(double d7) {
            this.multiplier = d7;
            return this;
        }

        public Builder setNanoClock(NanoClock nanoClock) {
            this.nanoClock = (NanoClock) Preconditions.checkNotNull(nanoClock);
            return this;
        }

        public Builder setRandomizationFactor(double d7) {
            this.randomizationFactor = d7;
            return this;
        }
    }

    public ExponentialBackOff() {
        this(new Builder());
    }

    static int getRandomValueFromInterval(double d7, double d8, int i7) {
        double d9 = i7;
        double d10 = d7 * d9;
        double d11 = d9 - d10;
        return (int) (d11 + (d8 * (((d9 + d10) - d11) + 1.0d)));
    }

    private void incrementCurrentInterval() {
        int i7 = this.currentIntervalMillis;
        double d7 = i7;
        int i8 = this.maxIntervalMillis;
        double d8 = this.multiplier;
        if (d7 >= ((double) i8) / d8) {
            this.currentIntervalMillis = i8;
        } else {
            this.currentIntervalMillis = (int) (((double) i7) * d8);
        }
    }

    public final int getCurrentIntervalMillis() {
        return this.currentIntervalMillis;
    }

    public final long getElapsedTimeMillis() {
        return (this.nanoClock.nanoTime() - this.startTimeNanos) / 1000000;
    }

    public final int getInitialIntervalMillis() {
        return this.initialIntervalMillis;
    }

    public final int getMaxElapsedTimeMillis() {
        return this.maxElapsedTimeMillis;
    }

    public final int getMaxIntervalMillis() {
        return this.maxIntervalMillis;
    }

    public final double getMultiplier() {
        return this.multiplier;
    }

    public final double getRandomizationFactor() {
        return this.randomizationFactor;
    }

    @Override // com.google.api.client.util.BackOff
    public long nextBackOffMillis() throws IOException {
        if (getElapsedTimeMillis() > this.maxElapsedTimeMillis) {
            return -1L;
        }
        int randomValueFromInterval = getRandomValueFromInterval(this.randomizationFactor, Math.random(), this.currentIntervalMillis);
        incrementCurrentInterval();
        return randomValueFromInterval;
    }

    @Override // com.google.api.client.util.BackOff
    public final void reset() {
        this.currentIntervalMillis = this.initialIntervalMillis;
        this.startTimeNanos = this.nanoClock.nanoTime();
    }

    protected ExponentialBackOff(Builder builder) {
        int i7 = builder.initialIntervalMillis;
        this.initialIntervalMillis = i7;
        double d7 = builder.randomizationFactor;
        this.randomizationFactor = d7;
        double d8 = builder.multiplier;
        this.multiplier = d8;
        int i8 = builder.maxIntervalMillis;
        this.maxIntervalMillis = i8;
        int i9 = builder.maxElapsedTimeMillis;
        this.maxElapsedTimeMillis = i9;
        this.nanoClock = builder.nanoClock;
        Preconditions.checkArgument(i7 > 0);
        Preconditions.checkArgument(0.0d <= d7 && d7 < 1.0d);
        Preconditions.checkArgument(d8 >= 1.0d);
        Preconditions.checkArgument(i8 >= i7);
        Preconditions.checkArgument(i9 > 0);
        reset();
    }
}
