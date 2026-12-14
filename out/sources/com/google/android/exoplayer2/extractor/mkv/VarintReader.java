package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class VarintReader {
    private static final int STATE_BEGIN_READING = 0;
    private static final int STATE_READ_CONTENTS = 1;
    private static final long[] VARINT_LENGTH_MASKS = {128, 64, 32, 16, 8, 4, 2, 1};
    private int length;
    private final byte[] scratch = new byte[8];
    private int state;

    public static long assembleVarint(byte[] bArr, int i7, boolean z6) {
        long j7 = ((long) bArr[0]) & 255;
        if (z6) {
            j7 &= ~VARINT_LENGTH_MASKS[i7 - 1];
        }
        for (int i8 = 1; i8 < i7; i8++) {
            j7 = (j7 << 8) | (((long) bArr[i8]) & 255);
        }
        return j7;
    }

    public static int parseUnsignedVarintLength(int i7) {
        int i8 = 0;
        while (true) {
            long[] jArr = VARINT_LENGTH_MASKS;
            if (i8 >= jArr.length) {
                return -1;
            }
            if ((jArr[i8] & ((long) i7)) != 0) {
                return i8 + 1;
            }
            i8++;
        }
    }

    public int getLastLength() {
        return this.length;
    }

    public long readUnsignedVarint(ExtractorInput extractorInput, boolean z6, boolean z7, int i7) throws IOException {
        if (this.state == 0) {
            if (!extractorInput.readFully(this.scratch, 0, 1, z6)) {
                return -1L;
            }
            int unsignedVarintLength = parseUnsignedVarintLength(this.scratch[0] & 255);
            this.length = unsignedVarintLength;
            if (unsignedVarintLength == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.state = 1;
        }
        int i8 = this.length;
        if (i8 > i7) {
            this.state = 0;
            return -2L;
        }
        if (i8 != 1) {
            extractorInput.readFully(this.scratch, 1, i8 - 1);
        }
        this.state = 0;
        return assembleVarint(this.scratch, this.length, z7);
    }

    public void reset() {
        this.state = 0;
        this.length = 0;
    }
}
