package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class ParsableByteArray {
    private byte[] data;
    private int limit;
    private int position;

    public ParsableByteArray() {
        this.data = Util.EMPTY_BYTE_ARRAY;
    }

    public int bytesLeft() {
        return this.limit - this.position;
    }

    public int capacity() {
        return this.data.length;
    }

    public void ensureCapacity(int i7) {
        if (i7 > capacity()) {
            this.data = Arrays.copyOf(this.data, i7);
        }
    }

    public byte[] getData() {
        return this.data;
    }

    public int getPosition() {
        return this.position;
    }

    public int limit() {
        return this.limit;
    }

    public char peekChar() {
        byte[] bArr = this.data;
        int i7 = this.position;
        return (char) ((bArr[i7 + 1] & 255) | ((bArr[i7] & 255) << 8));
    }

    public int peekUnsignedByte() {
        return this.data[this.position] & 255;
    }

    public void readBytes(ParsableBitArray parsableBitArray, int i7) {
        readBytes(parsableBitArray.data, 0, i7);
        parsableBitArray.setPosition(0);
    }

    @Nullable
    public String readDelimiterTerminatedString(char c7) {
        if (bytesLeft() == 0) {
            return null;
        }
        int i7 = this.position;
        while (i7 < this.limit && this.data[i7] != c7) {
            i7++;
        }
        byte[] bArr = this.data;
        int i8 = this.position;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr, i8, i7 - i8);
        this.position = i7;
        if (i7 < this.limit) {
            this.position = i7 + 1;
        }
        return strFromUtf8Bytes;
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    public int readInt() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24);
        int i9 = i7 + 3;
        int i10 = i8 | ((bArr[i7 + 2] & 255) << 8);
        this.position = i7 + 4;
        return (bArr[i9] & 255) | i10;
    }

    public int readInt24() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 2;
        int i9 = ((bArr[i7 + 1] & 255) << 8) | (((bArr[i7] & 255) << 24) >> 8);
        this.position = i7 + 3;
        return (bArr[i8] & 255) | i9;
    }

    @Nullable
    public String readLine() {
        if (bytesLeft() == 0) {
            return null;
        }
        int i7 = this.position;
        while (i7 < this.limit && !Util.isLinebreak(this.data[i7])) {
            i7++;
        }
        int i8 = this.position;
        if (i7 - i8 >= 3) {
            byte[] bArr = this.data;
            if (bArr[i8] == -17 && bArr[i8 + 1] == -69 && bArr[i8 + 2] == -65) {
                this.position = i8 + 3;
            }
        }
        byte[] bArr2 = this.data;
        int i9 = this.position;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(bArr2, i9, i7 - i9);
        this.position = i7;
        int i10 = this.limit;
        if (i7 == i10) {
            return strFromUtf8Bytes;
        }
        byte[] bArr3 = this.data;
        if (bArr3[i7] == 13) {
            int i11 = i7 + 1;
            this.position = i11;
            if (i11 == i10) {
                return strFromUtf8Bytes;
            }
        }
        int i12 = this.position;
        if (bArr3[i12] == 10) {
            this.position = i12 + 1;
        }
        return strFromUtf8Bytes;
    }

    public int readLittleEndianInt() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = ((bArr[i7 + 1] & 255) << 8) | (bArr[i7] & 255);
        int i9 = i7 + 3;
        int i10 = i8 | ((bArr[i7 + 2] & 255) << 16);
        this.position = i7 + 4;
        return ((bArr[i9] & 255) << 24) | i10;
    }

    public int readLittleEndianInt24() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 2;
        int i9 = ((bArr[i7 + 1] & 255) << 8) | (bArr[i7] & 255);
        this.position = i7 + 3;
        return ((bArr[i8] & 255) << 16) | i9;
    }

    public long readLittleEndianLong() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 7;
        long j7 = (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48);
        this.position = i7 + 8;
        return ((((long) bArr[i8]) & 255) << 56) | j7;
    }

    public short readLittleEndianShort() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 1;
        int i9 = bArr[i7] & 255;
        this.position = i7 + 2;
        return (short) (((bArr[i8] & 255) << 8) | i9);
    }

    public long readLittleEndianUnsignedInt() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 3;
        long j7 = (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16);
        this.position = i7 + 4;
        return ((((long) bArr[i8]) & 255) << 24) | j7;
    }

    public int readLittleEndianUnsignedInt24() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 2;
        int i9 = ((bArr[i7 + 1] & 255) << 8) | (bArr[i7] & 255);
        this.position = i7 + 3;
        return ((bArr[i8] & 255) << 16) | i9;
    }

    public int readLittleEndianUnsignedIntToInt() {
        int littleEndianInt = readLittleEndianInt();
        if (littleEndianInt >= 0) {
            return littleEndianInt;
        }
        throw new IllegalStateException("Top bit not zero: " + littleEndianInt);
    }

    public int readLittleEndianUnsignedShort() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 1;
        int i9 = bArr[i7] & 255;
        this.position = i7 + 2;
        return ((bArr[i8] & 255) << 8) | i9;
    }

    public long readLong() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 7;
        long j7 = ((((long) bArr[i7]) & 255) << 56) | ((((long) bArr[i7 + 1]) & 255) << 48) | ((((long) bArr[i7 + 2]) & 255) << 40) | ((((long) bArr[i7 + 3]) & 255) << 32) | ((((long) bArr[i7 + 4]) & 255) << 24) | ((((long) bArr[i7 + 5]) & 255) << 16) | ((((long) bArr[i7 + 6]) & 255) << 8);
        this.position = i7 + 8;
        return (((long) bArr[i8]) & 255) | j7;
    }

    public String readNullTerminatedString(int i7) {
        if (i7 == 0) {
            return "";
        }
        int i8 = this.position;
        int i9 = (i8 + i7) - 1;
        String strFromUtf8Bytes = Util.fromUtf8Bytes(this.data, i8, (i9 >= this.limit || this.data[i9] != 0) ? i7 : i7 - 1);
        this.position += i7;
        return strFromUtf8Bytes;
    }

    public short readShort() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 1;
        int i9 = (bArr[i7] & 255) << 8;
        this.position = i7 + 2;
        return (short) ((bArr[i8] & 255) | i9);
    }

    public String readString(int i7) {
        return readString(i7, Charsets.UTF_8);
    }

    public int readSynchSafeInt() {
        return (readUnsignedByte() << 21) | (readUnsignedByte() << 14) | (readUnsignedByte() << 7) | readUnsignedByte();
    }

    public int readUnsignedByte() {
        byte[] bArr = this.data;
        int i7 = this.position;
        this.position = i7 + 1;
        return bArr[i7] & 255;
    }

    public int readUnsignedFixedPoint1616() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = (bArr[i7 + 1] & 255) | ((bArr[i7] & 255) << 8);
        this.position = i7 + 4;
        return i8;
    }

    public long readUnsignedInt() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 3;
        long j7 = ((((long) bArr[i7]) & 255) << 24) | ((((long) bArr[i7 + 1]) & 255) << 16) | ((((long) bArr[i7 + 2]) & 255) << 8);
        this.position = i7 + 4;
        return (((long) bArr[i8]) & 255) | j7;
    }

    public int readUnsignedInt24() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 2;
        int i9 = ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7] & 255) << 16);
        this.position = i7 + 3;
        return (bArr[i8] & 255) | i9;
    }

    public int readUnsignedIntToInt() {
        int i7 = readInt();
        if (i7 >= 0) {
            return i7;
        }
        throw new IllegalStateException("Top bit not zero: " + i7);
    }

    public long readUnsignedLongToLong() {
        long j7 = readLong();
        if (j7 >= 0) {
            return j7;
        }
        throw new IllegalStateException("Top bit not zero: " + j7);
    }

    public int readUnsignedShort() {
        byte[] bArr = this.data;
        int i7 = this.position;
        int i8 = i7 + 1;
        int i9 = (bArr[i7] & 255) << 8;
        this.position = i7 + 2;
        return (bArr[i8] & 255) | i9;
    }

    public long readUtf8EncodedLong() {
        int i7;
        int i8;
        long j7 = this.data[this.position];
        int i9 = 7;
        while (true) {
            if (i9 >= 0) {
                int i10 = 1 << i9;
                if ((((long) i10) & j7) == 0) {
                    if (i9 < 6) {
                        j7 &= (long) (i10 - 1);
                        i8 = 7 - i9;
                        break;
                    }
                    if (i9 == 7) {
                        i8 = 1;
                        break;
                    }
                } else {
                    i9--;
                }
            }
            i8 = 0;
            break;
        }
        if (i8 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j7);
        }
        for (i7 = 1; i7 < i8; i7++) {
            byte b7 = this.data[this.position + i7];
            if ((b7 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j7);
            }
            j7 = (j7 << 6) | ((long) (b7 & 63));
        }
        this.position += i8;
        return j7;
    }

    public void reset(int i7) {
        reset(capacity() < i7 ? new byte[i7] : this.data, i7);
    }

    public void setLimit(int i7) {
        Assertions.checkArgument(i7 >= 0 && i7 <= this.data.length);
        this.limit = i7;
    }

    public void setPosition(int i7) {
        Assertions.checkArgument(i7 >= 0 && i7 <= this.limit);
        this.position = i7;
    }

    public void skipBytes(int i7) {
        setPosition(this.position + i7);
    }

    public String readString(int i7, Charset charset) {
        String str = new String(this.data, this.position, i7, charset);
        this.position += i7;
        return str;
    }

    public void reset(byte[] bArr) {
        reset(bArr, bArr.length);
    }

    public ParsableByteArray(int i7) {
        this.data = new byte[i7];
        this.limit = i7;
    }

    public void readBytes(byte[] bArr, int i7, int i8) {
        System.arraycopy(this.data, this.position, bArr, i7, i8);
        this.position += i8;
    }

    public void reset(byte[] bArr, int i7) {
        this.data = bArr;
        this.limit = i7;
        this.position = 0;
    }

    public void readBytes(ByteBuffer byteBuffer, int i7) {
        byteBuffer.put(this.data, this.position, i7);
        this.position += i7;
    }

    public ParsableByteArray(byte[] bArr) {
        this.data = bArr;
        this.limit = bArr.length;
    }

    @Nullable
    public String readNullTerminatedString() {
        return readDelimiterTerminatedString((char) 0);
    }

    public ParsableByteArray(byte[] bArr, int i7) {
        this.data = bArr;
        this.limit = i7;
    }
}
