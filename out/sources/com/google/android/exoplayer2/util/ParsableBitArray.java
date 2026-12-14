package com.google.android.exoplayer2.util;

import androidx.core.view.MotionEventCompat;
import com.google.common.base.Charsets;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class ParsableBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    public byte[] data;

    public ParsableBitArray() {
        this.data = Util.EMPTY_BYTE_ARRAY;
    }

    private void assertValidOffset() {
        int i7;
        int i8 = this.byteOffset;
        Assertions.checkState(i8 >= 0 && (i8 < (i7 = this.byteLimit) || (i8 == i7 && this.bitOffset == 0)));
    }

    public int bitsLeft() {
        return ((this.byteLimit - this.byteOffset) * 8) - this.bitOffset;
    }

    public void byteAlign() {
        if (this.bitOffset == 0) {
            return;
        }
        this.bitOffset = 0;
        this.byteOffset++;
        assertValidOffset();
    }

    public int getBytePosition() {
        Assertions.checkState(this.bitOffset == 0);
        return this.byteOffset;
    }

    public int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }

    public void putInt(int i7, int i8) {
        if (i8 < 32) {
            i7 &= (1 << i8) - 1;
        }
        int iMin = Math.min(8 - this.bitOffset, i8);
        int i9 = this.bitOffset;
        int i10 = (8 - i9) - iMin;
        int i11 = (MotionEventCompat.ACTION_POINTER_INDEX_MASK >> i9) | ((1 << i10) - 1);
        byte[] bArr = this.data;
        int i12 = this.byteOffset;
        byte b7 = (byte) (i11 & bArr[i12]);
        bArr[i12] = b7;
        int i13 = i8 - iMin;
        bArr[i12] = (byte) (b7 | ((i7 >>> i13) << i10));
        int i14 = i12 + 1;
        while (i13 > 8) {
            this.data[i14] = (byte) (i7 >>> (i13 - 8));
            i13 -= 8;
            i14++;
        }
        int i15 = 8 - i13;
        byte[] bArr2 = this.data;
        byte b8 = (byte) (bArr2[i14] & ((1 << i15) - 1));
        bArr2[i14] = b8;
        bArr2[i14] = (byte) (((i7 & ((1 << i13) - 1)) << i15) | b8);
        skipBits(i8);
        assertValidOffset();
    }

    public boolean readBit() {
        boolean z6 = (this.data[this.byteOffset] & (128 >> this.bitOffset)) != 0;
        skipBit();
        return z6;
    }

    public int readBits(int i7) {
        int i8;
        if (i7 == 0) {
            return 0;
        }
        this.bitOffset += i7;
        int i9 = 0;
        while (true) {
            i8 = this.bitOffset;
            if (i8 <= 8) {
                break;
            }
            int i10 = i8 - 8;
            this.bitOffset = i10;
            byte[] bArr = this.data;
            int i11 = this.byteOffset;
            this.byteOffset = i11 + 1;
            i9 |= (bArr[i11] & 255) << i10;
        }
        byte[] bArr2 = this.data;
        int i12 = this.byteOffset;
        int i13 = ((-1) >>> (32 - i7)) & (i9 | ((bArr2[i12] & 255) >> (8 - i8)));
        if (i8 == 8) {
            this.bitOffset = 0;
            this.byteOffset = i12 + 1;
        }
        assertValidOffset();
        return i13;
    }

    public long readBitsToLong(int i7) {
        return i7 <= 32 ? Util.toUnsignedLong(readBits(i7)) : Util.toLong(readBits(i7 - 32), readBits(32));
    }

    public void readBytes(byte[] bArr, int i7, int i8) {
        Assertions.checkState(this.bitOffset == 0);
        System.arraycopy(this.data, this.byteOffset, bArr, i7, i8);
        this.byteOffset += i8;
        assertValidOffset();
    }

    public String readBytesAsString(int i7) {
        return readBytesAsString(i7, Charsets.UTF_8);
    }

    public void reset(byte[] bArr) {
        reset(bArr, bArr.length);
    }

    public void setPosition(int i7) {
        int i8 = i7 / 8;
        this.byteOffset = i8;
        this.bitOffset = i7 - (i8 * 8);
        assertValidOffset();
    }

    public void skipBit() {
        int i7 = this.bitOffset + 1;
        this.bitOffset = i7;
        if (i7 == 8) {
            this.bitOffset = 0;
            this.byteOffset++;
        }
        assertValidOffset();
    }

    public void skipBits(int i7) {
        int i8 = i7 / 8;
        int i9 = this.byteOffset + i8;
        this.byteOffset = i9;
        int i10 = this.bitOffset + (i7 - (i8 * 8));
        this.bitOffset = i10;
        if (i10 > 7) {
            this.byteOffset = i9 + 1;
            this.bitOffset = i10 - 8;
        }
        assertValidOffset();
    }

    public void skipBytes(int i7) {
        Assertions.checkState(this.bitOffset == 0);
        this.byteOffset += i7;
        assertValidOffset();
    }

    public String readBytesAsString(int i7, Charset charset) {
        byte[] bArr = new byte[i7];
        readBytes(bArr, 0, i7);
        return new String(bArr, charset);
    }

    public void reset(ParsableByteArray parsableByteArray) {
        reset(parsableByteArray.getData(), parsableByteArray.limit());
        setPosition(parsableByteArray.getPosition() * 8);
    }

    public ParsableBitArray(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public ParsableBitArray(byte[] bArr, int i7) {
        this.data = bArr;
        this.byteLimit = i7;
    }

    public void reset(byte[] bArr, int i7) {
        this.data = bArr;
        this.byteOffset = 0;
        this.bitOffset = 0;
        this.byteLimit = i7;
    }

    public void readBits(byte[] bArr, int i7, int i8) {
        int i9 = (i8 >> 3) + i7;
        while (i7 < i9) {
            byte[] bArr2 = this.data;
            int i10 = this.byteOffset;
            int i11 = i10 + 1;
            this.byteOffset = i11;
            byte b7 = bArr2[i10];
            int i12 = this.bitOffset;
            byte b8 = (byte) (b7 << i12);
            bArr[i7] = b8;
            bArr[i7] = (byte) (((255 & bArr2[i11]) >> (8 - i12)) | b8);
            i7++;
        }
        int i13 = i8 & 7;
        if (i13 == 0) {
            return;
        }
        byte b9 = (byte) (bArr[i9] & (255 >> i13));
        bArr[i9] = b9;
        int i14 = this.bitOffset;
        if (i14 + i13 > 8) {
            byte[] bArr3 = this.data;
            int i15 = this.byteOffset;
            this.byteOffset = i15 + 1;
            bArr[i9] = (byte) (b9 | ((bArr3[i15] & 255) << i14));
            this.bitOffset = i14 - 8;
        }
        int i16 = this.bitOffset + i13;
        this.bitOffset = i16;
        byte[] bArr4 = this.data;
        int i17 = this.byteOffset;
        bArr[i9] = (byte) (((byte) (((255 & bArr4[i17]) >> (8 - i16)) << (8 - i13))) | bArr[i9]);
        if (i16 == 8) {
            this.bitOffset = 0;
            this.byteOffset = i17 + 1;
        }
        assertValidOffset();
    }
}
