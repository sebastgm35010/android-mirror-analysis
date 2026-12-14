package com.google.android.exoplayer2.util;

/* JADX INFO: loaded from: classes3.dex */
public final class ParsableNalUnitBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    private byte[] data;

    public ParsableNalUnitBitArray(byte[] bArr, int i7, int i8) {
        reset(bArr, i7, i8);
    }

    private void assertValidOffset() {
        int i7;
        int i8 = this.byteOffset;
        Assertions.checkState(i8 >= 0 && (i8 < (i7 = this.byteLimit) || (i8 == i7 && this.bitOffset == 0)));
    }

    private int readExpGolombCodeNum() {
        int i7 = 0;
        while (!readBit()) {
            i7++;
        }
        return ((1 << i7) - 1) + (i7 > 0 ? readBits(i7) : 0);
    }

    private boolean shouldSkipByte(int i7) {
        if (2 <= i7 && i7 < this.byteLimit) {
            byte[] bArr = this.data;
            if (bArr[i7] == 3 && bArr[i7 - 2] == 0 && bArr[i7 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean canReadBits(int i7) {
        int i8 = this.byteOffset;
        int i9 = i7 / 8;
        int i10 = i8 + i9;
        int i11 = (this.bitOffset + i7) - (i9 * 8);
        if (i11 > 7) {
            i10++;
            i11 -= 8;
        }
        while (true) {
            i8++;
            if (i8 > i10 || i10 >= this.byteLimit) {
                break;
            }
            if (shouldSkipByte(i8)) {
                i10++;
                i8 += 2;
            }
        }
        int i12 = this.byteLimit;
        if (i10 >= i12) {
            return i10 == i12 && i11 == 0;
        }
        return true;
    }

    public boolean canReadExpGolombCodedNum() {
        int i7 = this.byteOffset;
        int i8 = this.bitOffset;
        int i9 = 0;
        while (this.byteOffset < this.byteLimit && !readBit()) {
            i9++;
        }
        boolean z6 = this.byteOffset == this.byteLimit;
        this.byteOffset = i7;
        this.bitOffset = i8;
        return !z6 && canReadBits((i9 * 2) + 1);
    }

    public boolean readBit() {
        boolean z6 = (this.data[this.byteOffset] & (128 >> this.bitOffset)) != 0;
        skipBit();
        return z6;
    }

    public int readBits(int i7) {
        int i8;
        this.bitOffset += i7;
        int i9 = 0;
        while (true) {
            i8 = this.bitOffset;
            int i10 = 2;
            if (i8 <= 8) {
                break;
            }
            int i11 = i8 - 8;
            this.bitOffset = i11;
            byte[] bArr = this.data;
            int i12 = this.byteOffset;
            i9 |= (bArr[i12] & 255) << i11;
            if (!shouldSkipByte(i12 + 1)) {
                i10 = 1;
            }
            this.byteOffset = i12 + i10;
        }
        byte[] bArr2 = this.data;
        int i13 = this.byteOffset;
        int i14 = ((-1) >>> (32 - i7)) & (i9 | ((bArr2[i13] & 255) >> (8 - i8)));
        if (i8 == 8) {
            this.bitOffset = 0;
            this.byteOffset = i13 + (shouldSkipByte(i13 + 1) ? 2 : 1);
        }
        assertValidOffset();
        return i14;
    }

    public int readSignedExpGolombCodedInt() {
        int expGolombCodeNum = readExpGolombCodeNum();
        return (expGolombCodeNum % 2 == 0 ? -1 : 1) * ((expGolombCodeNum + 1) / 2);
    }

    public int readUnsignedExpGolombCodedInt() {
        return readExpGolombCodeNum();
    }

    public void reset(byte[] bArr, int i7, int i8) {
        this.data = bArr;
        this.byteOffset = i7;
        this.byteLimit = i8;
        this.bitOffset = 0;
        assertValidOffset();
    }

    public void skipBit() {
        int i7 = this.bitOffset + 1;
        this.bitOffset = i7;
        if (i7 == 8) {
            this.bitOffset = 0;
            int i8 = this.byteOffset;
            this.byteOffset = i8 + (shouldSkipByte(i8 + 1) ? 2 : 1);
        }
        assertValidOffset();
    }

    public void skipBits(int i7) {
        int i8 = this.byteOffset;
        int i9 = i7 / 8;
        int i10 = i8 + i9;
        this.byteOffset = i10;
        int i11 = this.bitOffset + (i7 - (i9 * 8));
        this.bitOffset = i11;
        if (i11 > 7) {
            this.byteOffset = i10 + 1;
            this.bitOffset = i11 - 8;
        }
        while (true) {
            i8++;
            if (i8 > this.byteOffset) {
                assertValidOffset();
                return;
            } else if (shouldSkipByte(i8)) {
                this.byteOffset++;
                i8 += 2;
            }
        }
    }
}
