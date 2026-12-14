package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
public final class SeekParameters {
    public static final SeekParameters CLOSEST_SYNC;
    public static final SeekParameters DEFAULT;
    public static final SeekParameters EXACT;
    public static final SeekParameters NEXT_SYNC;
    public static final SeekParameters PREVIOUS_SYNC;
    public final long toleranceAfterUs;
    public final long toleranceBeforeUs;

    static {
        SeekParameters seekParameters = new SeekParameters(0L, 0L);
        EXACT = seekParameters;
        CLOSEST_SYNC = new SeekParameters(Long.MAX_VALUE, Long.MAX_VALUE);
        PREVIOUS_SYNC = new SeekParameters(Long.MAX_VALUE, 0L);
        NEXT_SYNC = new SeekParameters(0L, Long.MAX_VALUE);
        DEFAULT = seekParameters;
    }

    public SeekParameters(long j7, long j8) {
        Assertions.checkArgument(j7 >= 0);
        Assertions.checkArgument(j8 >= 0);
        this.toleranceBeforeUs = j7;
        this.toleranceAfterUs = j8;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekParameters.class != obj.getClass()) {
            return false;
        }
        SeekParameters seekParameters = (SeekParameters) obj;
        return this.toleranceBeforeUs == seekParameters.toleranceBeforeUs && this.toleranceAfterUs == seekParameters.toleranceAfterUs;
    }

    public int hashCode() {
        return (((int) this.toleranceBeforeUs) * 31) + ((int) this.toleranceAfterUs);
    }

    public long resolveSeekPositionUs(long j7, long j8, long j9) {
        long j10 = this.toleranceBeforeUs;
        if (j10 == 0 && this.toleranceAfterUs == 0) {
            return j7;
        }
        long jSubtractWithOverflowDefault = Util.subtractWithOverflowDefault(j7, j10, Long.MIN_VALUE);
        long jAddWithOverflowDefault = Util.addWithOverflowDefault(j7, this.toleranceAfterUs, Long.MAX_VALUE);
        boolean z6 = false;
        boolean z7 = jSubtractWithOverflowDefault <= j8 && j8 <= jAddWithOverflowDefault;
        if (jSubtractWithOverflowDefault <= j9 && j9 <= jAddWithOverflowDefault) {
            z6 = true;
        }
        if (z7 && z6) {
            return Math.abs(j8 - j7) <= Math.abs(j9 - j7) ? j8 : j9;
        }
        if (z7) {
            return j8;
        }
        return z6 ? j9 : jSubtractWithOverflowDefault;
    }
}
