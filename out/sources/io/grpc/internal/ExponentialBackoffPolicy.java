package io.grpc.internal;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public final class ExponentialBackoffPolicy implements BackoffPolicy {
    private Random random = new Random();
    private long initialBackoffNanos = TimeUnit.SECONDS.toNanos(1);
    private long maxBackoffNanos = TimeUnit.MINUTES.toNanos(2);
    private double multiplier = 1.6d;
    private double jitter = 0.2d;
    private long nextBackoffNanos = this.initialBackoffNanos;

    public static final class Provider implements BackoffPolicy.Provider {
        @Override // io.grpc.internal.BackoffPolicy.Provider
        public BackoffPolicy get() {
            return new ExponentialBackoffPolicy();
        }
    }

    private long uniformRandom(double d7, double d8) {
        Preconditions.checkArgument(d8 >= d7);
        return (long) ((this.random.nextDouble() * (d8 - d7)) + d7);
    }

    @Override // io.grpc.internal.BackoffPolicy
    public long nextBackoffNanos() {
        long j7 = this.nextBackoffNanos;
        double d7 = j7;
        this.nextBackoffNanos = Math.min((long) (this.multiplier * d7), this.maxBackoffNanos);
        double d8 = this.jitter;
        return j7 + uniformRandom((-d8) * d7, d8 * d7);
    }

    @VisibleForTesting
    ExponentialBackoffPolicy setInitialBackoffNanos(long j7) {
        this.initialBackoffNanos = j7;
        return this;
    }

    @VisibleForTesting
    ExponentialBackoffPolicy setJitter(double d7) {
        this.jitter = d7;
        return this;
    }

    @VisibleForTesting
    ExponentialBackoffPolicy setMaxBackoffNanos(long j7) {
        this.maxBackoffNanos = j7;
        return this;
    }

    @VisibleForTesting
    ExponentialBackoffPolicy setMultiplier(double d7) {
        this.multiplier = d7;
        return this;
    }

    @VisibleForTesting
    ExponentialBackoffPolicy setRandom(Random random) {
        this.random = random;
        return this;
    }
}
