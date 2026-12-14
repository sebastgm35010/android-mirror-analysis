package com.google.android.exoplayer2.extractor.mp3;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes3.dex */
final class VbriSeeker implements Seeker {
    private static final String TAG = "VbriSeeker";
    private final long dataEndPosition;
    private final long durationUs;
    private final long[] positions;
    private final long[] timesUs;

    private VbriSeeker(long[] jArr, long[] jArr2, long j7, long j8) {
        this.timesUs = jArr;
        this.positions = jArr2;
        this.durationUs = j7;
        this.dataEndPosition = j8;
    }

    @Nullable
    public static VbriSeeker create(long j7, long j8, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int unsignedByte;
        parsableByteArray.skipBytes(10);
        int i7 = parsableByteArray.readInt();
        if (i7 <= 0) {
            return null;
        }
        int i8 = header.sampleRate;
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(i7, ((long) (i8 >= 32000 ? 1152 : 576)) * 1000000, i8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        int unsignedShort3 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(2);
        long j9 = j8 + ((long) header.frameSize);
        long[] jArr = new long[unsignedShort];
        long[] jArr2 = new long[unsignedShort];
        int i9 = 0;
        long j10 = j8;
        while (i9 < unsignedShort) {
            int i10 = unsignedShort2;
            long j11 = j9;
            jArr[i9] = (((long) i9) * jScaleLargeTimestamp) / ((long) unsignedShort);
            jArr2[i9] = Math.max(j10, j11);
            if (unsignedShort3 == 1) {
                unsignedByte = parsableByteArray.readUnsignedByte();
            } else if (unsignedShort3 == 2) {
                unsignedByte = parsableByteArray.readUnsignedShort();
            } else if (unsignedShort3 == 3) {
                unsignedByte = parsableByteArray.readUnsignedInt24();
            } else {
                if (unsignedShort3 != 4) {
                    return null;
                }
                unsignedByte = parsableByteArray.readUnsignedIntToInt();
            }
            j10 += ((long) unsignedByte) * ((long) i10);
            i9++;
            jArr = jArr;
            unsignedShort2 = i10;
            j9 = j11;
        }
        long[] jArr3 = jArr;
        if (j7 != -1 && j7 != j10) {
            Log.w(TAG, "VBRI data size mismatch: " + j7 + SearchAddress.SEPARATOR + j10);
        }
        return new VbriSeeker(jArr3, jArr2, jScaleLargeTimestamp, j10);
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
        int iBinarySearchFloor = Util.binarySearchFloor(this.timesUs, j7, true, true);
        SeekPoint seekPoint = new SeekPoint(this.timesUs[iBinarySearchFloor], this.positions[iBinarySearchFloor]);
        if (seekPoint.timeUs >= j7 || iBinarySearchFloor == this.timesUs.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i7 = iBinarySearchFloor + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.timesUs[i7], this.positions[i7]));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j7) {
        return this.timesUs[Util.binarySearchFloor(this.positions, j7, true, true)];
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
