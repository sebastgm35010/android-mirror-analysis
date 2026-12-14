package androidx.emoji2.text.flatbuffer;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ArrayReadWriteBuf implements ReadWriteBuf {
    private byte[] buffer;
    private int writePos;

    public ArrayReadWriteBuf() {
        this(10);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public byte[] data() {
        return this.buffer;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public byte get(int i7) {
        return this.buffer[i7];
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public boolean getBoolean(int i7) {
        return this.buffer[i7] != 0;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public double getDouble(int i7) {
        return Double.longBitsToDouble(getLong(i7));
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public float getFloat(int i7) {
        return Float.intBitsToFloat(getInt(i7));
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public int getInt(int i7) {
        byte[] bArr = this.buffer;
        return (bArr[i7] & 255) | (bArr[i7 + 3] << 24) | ((bArr[i7 + 2] & 255) << 16) | ((bArr[i7 + 1] & 255) << 8);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public long getLong(int i7) {
        byte[] bArr = this.buffer;
        int i8 = i7 + 6;
        return (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i8]) & 255) << 48) | (((long) bArr[i7 + 7]) << 56);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public short getShort(int i7) {
        byte[] bArr = this.buffer;
        return (short) ((bArr[i7] & 255) | (bArr[i7 + 1] << 8));
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public String getString(int i7, int i8) {
        return Utf8Safe.decodeUtf8Array(this.buffer, i7, i8);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf, androidx.emoji2.text.flatbuffer.ReadBuf
    public int limit() {
        return this.writePos;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void put(byte[] bArr, int i7, int i8) {
        set(this.writePos, bArr, i7, i8);
        this.writePos += i8;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putBoolean(boolean z6) {
        setBoolean(this.writePos, z6);
        this.writePos++;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putDouble(double d7) {
        setDouble(this.writePos, d7);
        this.writePos += 8;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putFloat(float f7) {
        setFloat(this.writePos, f7);
        this.writePos += 4;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putInt(int i7) {
        setInt(this.writePos, i7);
        this.writePos += 4;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putLong(long j7) {
        setLong(this.writePos, j7);
        this.writePos += 8;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void putShort(short s6) {
        setShort(this.writePos, s6);
        this.writePos += 2;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public boolean requestCapacity(int i7) {
        byte[] bArr = this.buffer;
        if (bArr.length > i7) {
            return true;
        }
        int length = bArr.length;
        this.buffer = Arrays.copyOf(bArr, length + (length >> 1));
        return true;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void set(int i7, byte b7) {
        requestCapacity(i7 + 1);
        this.buffer[i7] = b7;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setBoolean(int i7, boolean z6) {
        set(i7, z6 ? (byte) 1 : (byte) 0);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setDouble(int i7, double d7) {
        requestCapacity(i7 + 8);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d7);
        int i8 = (int) jDoubleToRawLongBits;
        byte[] bArr = this.buffer;
        bArr[i7] = (byte) (i8 & 255);
        bArr[i7 + 1] = (byte) ((i8 >> 8) & 255);
        bArr[i7 + 2] = (byte) ((i8 >> 16) & 255);
        bArr[i7 + 3] = (byte) ((i8 >> 24) & 255);
        int i9 = (int) (jDoubleToRawLongBits >> 32);
        bArr[i7 + 4] = (byte) (i9 & 255);
        bArr[i7 + 5] = (byte) ((i9 >> 8) & 255);
        bArr[i7 + 6] = (byte) ((i9 >> 16) & 255);
        bArr[i7 + 7] = (byte) ((i9 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setFloat(int i7, float f7) {
        requestCapacity(i7 + 4);
        int iFloatToRawIntBits = Float.floatToRawIntBits(f7);
        byte[] bArr = this.buffer;
        bArr[i7] = (byte) (iFloatToRawIntBits & 255);
        bArr[i7 + 1] = (byte) ((iFloatToRawIntBits >> 8) & 255);
        bArr[i7 + 2] = (byte) ((iFloatToRawIntBits >> 16) & 255);
        bArr[i7 + 3] = (byte) ((iFloatToRawIntBits >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setInt(int i7, int i8) {
        requestCapacity(i7 + 4);
        byte[] bArr = this.buffer;
        bArr[i7] = (byte) (i8 & 255);
        bArr[i7 + 1] = (byte) ((i8 >> 8) & 255);
        bArr[i7 + 2] = (byte) ((i8 >> 16) & 255);
        bArr[i7 + 3] = (byte) ((i8 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setLong(int i7, long j7) {
        requestCapacity(i7 + 8);
        int i8 = (int) j7;
        byte[] bArr = this.buffer;
        bArr[i7] = (byte) (i8 & 255);
        bArr[i7 + 1] = (byte) ((i8 >> 8) & 255);
        bArr[i7 + 2] = (byte) ((i8 >> 16) & 255);
        bArr[i7 + 3] = (byte) ((i8 >> 24) & 255);
        int i9 = (int) (j7 >> 32);
        bArr[i7 + 4] = (byte) (i9 & 255);
        bArr[i7 + 5] = (byte) ((i9 >> 8) & 255);
        bArr[i7 + 6] = (byte) ((i9 >> 16) & 255);
        bArr[i7 + 7] = (byte) ((i9 >> 24) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void setShort(int i7, short s6) {
        requestCapacity(i7 + 2);
        byte[] bArr = this.buffer;
        bArr[i7] = (byte) (s6 & 255);
        bArr[i7 + 1] = (byte) ((s6 >> 8) & 255);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public int writePosition() {
        return this.writePos;
    }

    public ArrayReadWriteBuf(int i7) {
        this(new byte[i7]);
    }

    public ArrayReadWriteBuf(byte[] bArr) {
        this.buffer = bArr;
        this.writePos = 0;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void put(byte b7) {
        set(this.writePos, b7);
        this.writePos++;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadWriteBuf
    public void set(int i7, byte[] bArr, int i8, int i9) {
        requestCapacity((i9 - i8) + i7);
        System.arraycopy(bArr, i8, this.buffer, i7, i9);
    }

    public ArrayReadWriteBuf(byte[] bArr, int i7) {
        this.buffer = bArr;
        this.writePos = i7;
    }
}
