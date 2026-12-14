package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.C;

/* JADX INFO: loaded from: classes3.dex */
public class ConstantBitrateSeekMap implements SeekMap {
    private final boolean allowSeeksIfLengthUnknown;
    private final int bitrate;
    private final long dataSize;
    private final long durationUs;
    private final long firstFrameBytePosition;
    private final int frameSize;
    private final long inputLength;

    public ConstantBitrateSeekMap(long j7, long j8, int i7, int i8) {
        this(j7, j8, i7, i8, false);
    }

    private long getFramePositionForTimeUs(long j7) {
        long j8 = (j7 * ((long) this.bitrate)) / 8000000;
        int i7 = this.frameSize;
        long jMin = (j8 / ((long) i7)) * ((long) i7);
        long j9 = this.dataSize;
        if (j9 != -1) {
            jMin = Math.min(jMin, j9 - ((long) i7));
        }
        return this.firstFrameBytePosition + Math.max(jMin, 0L);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j7) {
        if (this.dataSize == -1 && !this.allowSeeksIfLengthUnknown) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.firstFrameBytePosition));
        }
        long framePositionForTimeUs = getFramePositionForTimeUs(j7);
        long timeUsAtPosition = getTimeUsAtPosition(framePositionForTimeUs);
        SeekPoint seekPoint = new SeekPoint(timeUsAtPosition, framePositionForTimeUs);
        if (this.dataSize != -1 && timeUsAtPosition < j7) {
            int i7 = this.frameSize;
            if (((long) i7) + framePositionForTimeUs < this.inputLength) {
                long j8 = framePositionForTimeUs + ((long) i7);
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(getTimeUsAtPosition(j8), j8));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    public long getTimeUsAtPosition(long j7) {
        return getTimeUsAtPosition(j7, this.firstFrameBytePosition, this.bitrate);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return this.dataSize != -1 || this.allowSeeksIfLengthUnknown;
    }

    public ConstantBitrateSeekMap(long j7, long j8, int i7, int i8, boolean z6) {
        this.inputLength = j7;
        this.firstFrameBytePosition = j8;
        this.frameSize = i8 == -1 ? 1 : i8;
        this.bitrate = i7;
        this.allowSeeksIfLengthUnknown = z6;
        if (j7 == -1) {
            this.dataSize = -1L;
            this.durationUs = C.TIME_UNSET;
        } else {
            this.dataSize = j7 - j8;
            this.durationUs = getTimeUsAtPosition(j7, j8, i7);
        }
    }

    private static long getTimeUsAtPosition(long j7, long j8, int i7) {
        return (Math.max(0L, j7 - j8) * 8000000) / ((long) i7);
    }
}
