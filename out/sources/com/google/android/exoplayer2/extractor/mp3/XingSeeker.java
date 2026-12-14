package com.google.android.exoplayer2.extractor.mp3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes3.dex */
final class XingSeeker implements Seeker {
    private static final String TAG = "XingSeeker";
    private final long dataEndPosition;
    private final long dataSize;
    private final long dataStartPosition;
    private final long durationUs;

    @Nullable
    private final long[] tableOfContents;
    private final int xingFrameSize;

    private XingSeeker(long j7, int i7, long j8) {
        this(j7, i7, j8, -1L, null);
    }

    @Nullable
    public static XingSeeker create(long j7, long j8, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int unsignedIntToInt;
        int i7 = header.samplesPerFrame;
        int i8 = header.sampleRate;
        int i9 = parsableByteArray.readInt();
        if ((i9 & 1) != 1 || (unsignedIntToInt = parsableByteArray.readUnsignedIntToInt()) == 0) {
            return null;
        }
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(unsignedIntToInt, ((long) i7) * 1000000, i8);
        if ((i9 & 6) != 6) {
            return new XingSeeker(j8, header.frameSize, jScaleLargeTimestamp);
        }
        long unsignedInt = parsableByteArray.readUnsignedInt();
        long[] jArr = new long[100];
        for (int i10 = 0; i10 < 100; i10++) {
            jArr[i10] = parsableByteArray.readUnsignedByte();
        }
        if (j7 != -1) {
            long j9 = j8 + unsignedInt;
            if (j7 != j9) {
                Log.w(TAG, "XING data size mismatch: " + j7 + SearchAddress.SEPARATOR + j9);
            }
        }
        return new XingSeeker(j8, header.frameSize, jScaleLargeTimestamp, unsignedInt, jArr);
    }

    private long getTimeUsForTableIndex(int i7) {
        return (this.durationUs * ((long) i7)) / 100;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getDataEndPosition() {
        return this.dataEndPosition;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.durationUs;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j7) {
        if (!isSeekable()) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.dataStartPosition + ((long) this.xingFrameSize)));
        }
        long jConstrainValue = Util.constrainValue(j7, 0L, this.durationUs);
        double d7 = (jConstrainValue * 100.0d) / this.durationUs;
        double d8 = 0.0d;
        if (d7 > 0.0d) {
            if (d7 >= 100.0d) {
                d8 = 256.0d;
            } else {
                int i7 = (int) d7;
                long[] jArr = (long[]) Assertions.checkStateNotNull(this.tableOfContents);
                double d9 = jArr[i7];
                d8 = d9 + ((d7 - ((double) i7)) * ((i7 == 99 ? 256.0d : jArr[i7 + 1]) - d9));
            }
        }
        return new SeekMap.SeekPoints(new SeekPoint(jConstrainValue, this.dataStartPosition + Util.constrainValue(Math.round((d8 / 256.0d) * this.dataSize), this.xingFrameSize, this.dataSize - 1)));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j7) {
        long j8 = j7 - this.dataStartPosition;
        if (!isSeekable() || j8 <= this.xingFrameSize) {
            return 0L;
        }
        long[] jArr = (long[]) Assertions.checkStateNotNull(this.tableOfContents);
        double d7 = (j8 * 256.0d) / this.dataSize;
        int iBinarySearchFloor = Util.binarySearchFloor(jArr, (long) d7, true, true);
        long timeUsForTableIndex = getTimeUsForTableIndex(iBinarySearchFloor);
        long j9 = jArr[iBinarySearchFloor];
        int i7 = iBinarySearchFloor + 1;
        long timeUsForTableIndex2 = getTimeUsForTableIndex(i7);
        long j10 = iBinarySearchFloor == 99 ? 256L : jArr[i7];
        return timeUsForTableIndex + Math.round((j9 == j10 ? 0.0d : (d7 - j9) / (j10 - j9)) * (timeUsForTableIndex2 - timeUsForTableIndex));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return this.tableOfContents != null;
    }

    private XingSeeker(long j7, int i7, long j8, long j9, @Nullable long[] jArr) {
        this.dataStartPosition = j7;
        this.xingFrameSize = i7;
        this.durationUs = j8;
        this.tableOfContents = jArr;
        this.dataSize = j9;
        this.dataEndPosition = j9 != -1 ? j7 + j9 : -1L;
    }
}
