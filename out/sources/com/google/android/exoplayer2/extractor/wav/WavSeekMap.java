package com.google.android.exoplayer2.extractor.wav;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
final class WavSeekMap implements SeekMap {
    private final long blockCount;
    private final long durationUs;
    private final long firstBlockPosition;
    private final int framesPerBlock;
    private final WavFormat wavFormat;

    public WavSeekMap(WavFormat wavFormat, int i7, long j7, long j8) {
        this.wavFormat = wavFormat;
        this.framesPerBlock = i7;
        this.firstBlockPosition = j7;
        long j9 = (j8 - j7) / ((long) wavFormat.blockSize);
        this.blockCount = j9;
        this.durationUs = blockIndexToTimeUs(j9);
    }

    private long blockIndexToTimeUs(long j7) {
        return Util.scaleLargeTimestamp(j7 * ((long) this.framesPerBlock), 1000000L, this.wavFormat.frameRateHz);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j7) {
        long jConstrainValue = Util.constrainValue((((long) this.wavFormat.frameRateHz) * j7) / (((long) this.framesPerBlock) * 1000000), 0L, this.blockCount - 1);
        long j8 = this.firstBlockPosition + (((long) this.wavFormat.blockSize) * jConstrainValue);
        long jBlockIndexToTimeUs = blockIndexToTimeUs(jConstrainValue);
        SeekPoint seekPoint = new SeekPoint(jBlockIndexToTimeUs, j8);
        if (jBlockIndexToTimeUs >= j7 || jConstrainValue == this.blockCount - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        long j9 = jConstrainValue + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(blockIndexToTimeUs(j9), this.firstBlockPosition + (((long) this.wavFormat.blockSize) * j9)));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
