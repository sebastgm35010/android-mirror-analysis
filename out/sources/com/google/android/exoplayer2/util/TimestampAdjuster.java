package com.google.android.exoplayer2.util;

import androidx.annotation.GuardedBy;
import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: classes3.dex */
public final class TimestampAdjuster {
    private static final long MAX_PTS_PLUS_ONE = 8589934592L;
    public static final long MODE_NO_OFFSET = Long.MAX_VALUE;
    public static final long MODE_SHARED = 9223372036854775806L;

    @GuardedBy("this")
    private long firstSampleTimestampUs;

    @GuardedBy("this")
    private long lastUnadjustedTimestampUs;
    private final ThreadLocal<Long> nextSampleTimestampUs = new ThreadLocal<>();

    @GuardedBy("this")
    private long timestampOffsetUs;

    public TimestampAdjuster(long j7) {
        reset(j7);
    }

    public static long ptsToUs(long j7) {
        return (j7 * 1000000) / 90000;
    }

    public static long usToNonWrappedPts(long j7) {
        return (j7 * 90000) / 1000000;
    }

    public static long usToWrappedPts(long j7) {
        return usToNonWrappedPts(j7) % MAX_PTS_PLUS_ONE;
    }

    public synchronized long adjustSampleTimestamp(long j7) {
        if (j7 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        try {
            if (this.timestampOffsetUs == C.TIME_UNSET) {
                long jLongValue = this.firstSampleTimestampUs;
                if (jLongValue == MODE_SHARED) {
                    jLongValue = ((Long) Assertions.checkNotNull(this.nextSampleTimestampUs.get())).longValue();
                }
                this.timestampOffsetUs = jLongValue - j7;
                notifyAll();
            }
            this.lastUnadjustedTimestampUs = j7;
            return j7 + this.timestampOffsetUs;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long adjustTsTimestamp(long j7) {
        if (j7 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        try {
            long j8 = this.lastUnadjustedTimestampUs;
            if (j8 != C.TIME_UNSET) {
                long jUsToNonWrappedPts = usToNonWrappedPts(j8);
                long j9 = (4294967296L + jUsToNonWrappedPts) / MAX_PTS_PLUS_ONE;
                long j10 = ((j9 - 1) * MAX_PTS_PLUS_ONE) + j7;
                j7 += j9 * MAX_PTS_PLUS_ONE;
                if (Math.abs(j10 - jUsToNonWrappedPts) < Math.abs(j7 - jUsToNonWrappedPts)) {
                    j7 = j10;
                }
            }
            return adjustSampleTimestamp(ptsToUs(j7));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long getFirstSampleTimestampUs() {
        long j7;
        j7 = this.firstSampleTimestampUs;
        if (j7 == Long.MAX_VALUE || j7 == MODE_SHARED) {
            j7 = C.TIME_UNSET;
        }
        return j7;
    }

    public synchronized long getLastAdjustedTimestampUs() {
        long j7;
        try {
            j7 = this.lastUnadjustedTimestampUs;
        } catch (Throwable th) {
            throw th;
        }
        return j7 != C.TIME_UNSET ? j7 + this.timestampOffsetUs : getFirstSampleTimestampUs();
    }

    public synchronized long getTimestampOffsetUs() {
        return this.timestampOffsetUs;
    }

    public synchronized void reset(long j7) {
        this.firstSampleTimestampUs = j7;
        this.timestampOffsetUs = j7 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.lastUnadjustedTimestampUs = C.TIME_UNSET;
    }

    public synchronized void sharedInitializeOrWait(boolean z6, long j7) throws InterruptedException {
        try {
            Assertions.checkState(this.firstSampleTimestampUs == MODE_SHARED);
            if (this.timestampOffsetUs != C.TIME_UNSET) {
                return;
            }
            if (z6) {
                this.nextSampleTimestampUs.set(Long.valueOf(j7));
            } else {
                while (this.timestampOffsetUs == C.TIME_UNSET) {
                    wait();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
