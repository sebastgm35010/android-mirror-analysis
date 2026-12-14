package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes5.dex */
@Beta
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public abstract class RateLimiter {

    @CheckForNull
    private volatile Object mutexDoNotUseDirectly;
    private final SleepingStopwatch stopwatch;

    static abstract class SleepingStopwatch {
        protected SleepingStopwatch() {
        }

        public static SleepingStopwatch createFromSystemTimer() {
            return new SleepingStopwatch() { // from class: com.google.common.util.concurrent.RateLimiter.SleepingStopwatch.1
                final Stopwatch stopwatch = Stopwatch.createStarted();

                @Override // com.google.common.util.concurrent.RateLimiter.SleepingStopwatch
                protected long readMicros() {
                    return this.stopwatch.elapsed(TimeUnit.MICROSECONDS);
                }

                @Override // com.google.common.util.concurrent.RateLimiter.SleepingStopwatch
                protected void sleepMicrosUninterruptibly(long j7) {
                    if (j7 > 0) {
                        Uninterruptibles.sleepUninterruptibly(j7, TimeUnit.MICROSECONDS);
                    }
                }
            };
        }

        protected abstract long readMicros();

        protected abstract void sleepMicrosUninterruptibly(long j7);
    }

    RateLimiter(SleepingStopwatch sleepingStopwatch) {
        this.stopwatch = (SleepingStopwatch) Preconditions.checkNotNull(sleepingStopwatch);
    }

    private boolean canAcquire(long j7, long j8) {
        return queryEarliestAvailable(j7) - j8 <= j7;
    }

    private static void checkPermits(int i7) {
        Preconditions.checkArgument(i7 > 0, "Requested permits (%s) must be positive", i7);
    }

    public static RateLimiter create(double d7) {
        return create(d7, SleepingStopwatch.createFromSystemTimer());
    }

    private Object mutex() {
        Object obj = this.mutexDoNotUseDirectly;
        if (obj == null) {
            synchronized (this) {
                try {
                    obj = this.mutexDoNotUseDirectly;
                    if (obj == null) {
                        obj = new Object();
                        this.mutexDoNotUseDirectly = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }

    @CanIgnoreReturnValue
    public double acquire() {
        return acquire(1);
    }

    abstract double doGetRate();

    abstract void doSetRate(double d7, long j7);

    public final double getRate() {
        double dDoGetRate;
        synchronized (mutex()) {
            dDoGetRate = doGetRate();
        }
        return dDoGetRate;
    }

    abstract long queryEarliestAvailable(long j7);

    final long reserve(int i7) {
        long jReserveAndGetWaitLength;
        checkPermits(i7);
        synchronized (mutex()) {
            jReserveAndGetWaitLength = reserveAndGetWaitLength(i7, this.stopwatch.readMicros());
        }
        return jReserveAndGetWaitLength;
    }

    final long reserveAndGetWaitLength(int i7, long j7) {
        return Math.max(reserveEarliestAvailable(i7, j7) - j7, 0L);
    }

    abstract long reserveEarliestAvailable(int i7, long j7);

    public final void setRate(double d7) {
        Preconditions.checkArgument(d7 > 0.0d && !Double.isNaN(d7), "rate must be positive");
        synchronized (mutex()) {
            doSetRate(d7, this.stopwatch.readMicros());
        }
    }

    public String toString() {
        return String.format(Locale.ROOT, "RateLimiter[stableRate=%3.1fqps]", Double.valueOf(getRate()));
    }

    public boolean tryAcquire(long j7, TimeUnit timeUnit) {
        return tryAcquire(1, j7, timeUnit);
    }

    @VisibleForTesting
    static RateLimiter create(double d7, SleepingStopwatch sleepingStopwatch) {
        SmoothRateLimiter.SmoothBursty smoothBursty = new SmoothRateLimiter.SmoothBursty(sleepingStopwatch, 1.0d);
        smoothBursty.setRate(d7);
        return smoothBursty;
    }

    @CanIgnoreReturnValue
    public double acquire(int i7) {
        long jReserve = reserve(i7);
        this.stopwatch.sleepMicrosUninterruptibly(jReserve);
        return (jReserve * 1.0d) / TimeUnit.SECONDS.toMicros(1L);
    }

    public boolean tryAcquire(int i7) {
        return tryAcquire(i7, 0L, TimeUnit.MICROSECONDS);
    }

    public boolean tryAcquire() {
        return tryAcquire(1, 0L, TimeUnit.MICROSECONDS);
    }

    public static RateLimiter create(double d7, long j7, TimeUnit timeUnit) {
        Preconditions.checkArgument(j7 >= 0, "warmupPeriod must not be negative: %s", j7);
        return create(d7, j7, timeUnit, 3.0d, SleepingStopwatch.createFromSystemTimer());
    }

    public boolean tryAcquire(int i7, long j7, TimeUnit timeUnit) {
        long jMax = Math.max(timeUnit.toMicros(j7), 0L);
        checkPermits(i7);
        synchronized (mutex()) {
            try {
                long micros = this.stopwatch.readMicros();
                if (!canAcquire(micros, jMax)) {
                    return false;
                }
                this.stopwatch.sleepMicrosUninterruptibly(reserveAndGetWaitLength(i7, micros));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    static RateLimiter create(double d7, long j7, TimeUnit timeUnit, double d8, SleepingStopwatch sleepingStopwatch) {
        SmoothRateLimiter.SmoothWarmingUp smoothWarmingUp = new SmoothRateLimiter.SmoothWarmingUp(sleepingStopwatch, j7, timeUnit, d8);
        smoothWarmingUp.setRate(d7);
        return smoothWarmingUp;
    }
}
