package com.google.android.exoplayer2.extractor.mp3;

import android.util.Pair;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
final class MlltSeeker implements Seeker {
    private final long durationUs;
    private final long[] referencePositions;
    private final long[] referenceTimesMs;

    private MlltSeeker(long[] jArr, long[] jArr2, long j7) {
        this.referencePositions = jArr;
        this.referenceTimesMs = jArr2;
        this.durationUs = j7 == C.TIME_UNSET ? Util.msToUs(jArr2[jArr2.length - 1]) : j7;
    }

    public static MlltSeeker create(long j7, MlltFrame mlltFrame, long j8) {
        int length = mlltFrame.bytesDeviations.length;
        int i7 = length + 1;
        long[] jArr = new long[i7];
        long[] jArr2 = new long[i7];
        jArr[0] = j7;
        long j9 = 0;
        jArr2[0] = 0;
        for (int i8 = 1; i8 <= length; i8++) {
            int i9 = i8 - 1;
            j7 += (long) (mlltFrame.bytesBetweenReference + mlltFrame.bytesDeviations[i9]);
            j9 += (long) (mlltFrame.millisecondsBetweenReference + mlltFrame.millisecondsDeviations[i9]);
            jArr[i8] = j7;
            jArr2[i8] = j9;
        }
        return new MlltSeeker(jArr, jArr2, j8);
    }

    private static Pair<Long, Long> linearlyInterpolate(long j7, long[] jArr, long[] jArr2) {
        int iBinarySearchFloor = Util.binarySearchFloor(jArr, j7, true, true);
        long j8 = jArr[iBinarySearchFloor];
        long j9 = jArr2[iBinarySearchFloor];
        int i7 = iBinarySearchFloor + 1;
        if (i7 == jArr.length) {
            return Pair.create(Long.valueOf(j8), Long.valueOf(j9));
        }
        long j10 = jArr[i7];
        return Pair.create(Long.valueOf(j7), Long.valueOf(((long) ((j10 == j8 ? 0.0d : (j7 - j8) / (j10 - j8)) * (jArr2[i7] - j9))) + j9));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getDataEndPosition() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j7) {
        Pair<Long, Long> pairLinearlyInterpolate = linearlyInterpolate(Util.usToMs(Util.constrainValue(j7, 0L, this.durationUs)), this.referenceTimesMs, this.referencePositions);
        return new SeekMap.SeekPoints(new SeekPoint(Util.msToUs(((Long) pairLinearlyInterpolate.first).longValue()), ((Long) pairLinearlyInterpolate.second).longValue()));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j7) {
        return Util.msToUs(((Long) linearlyInterpolate(j7, this.referencePositions, this.referenceTimesMs).second).longValue());
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
