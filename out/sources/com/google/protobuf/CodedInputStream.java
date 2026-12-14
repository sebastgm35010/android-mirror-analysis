package com.google.protobuf;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class CodedInputStream {
    private static final int BUFFER_SIZE = 4096;
    private static final int DEFAULT_RECURSION_LIMIT = 100;
    private static final int DEFAULT_SIZE_LIMIT = 67108864;
    private final byte[] buffer;
    private final boolean bufferIsImmutable;
    private int bufferPos;
    private int bufferSize;
    private int bufferSizeAfterLimit;
    private int currentLimit;
    private boolean enableAliasing;
    private final InputStream input;
    private int lastTag;
    private int recursionDepth;
    private int recursionLimit;
    private RefillCallback refillCallback;
    private int sizeLimit;
    private int totalBytesRetired;

    private interface RefillCallback {
        void onRefill();
    }

    private class SkippedDataSink implements RefillCallback {
        private ByteArrayOutputStream byteArrayStream;
        private int lastPos;

        private SkippedDataSink() {
            this.lastPos = CodedInputStream.this.bufferPos;
        }

        ByteBuffer getSkippedData() {
            ByteArrayOutputStream byteArrayOutputStream = this.byteArrayStream;
            if (byteArrayOutputStream == null) {
                return ByteBuffer.wrap(CodedInputStream.this.buffer, this.lastPos, CodedInputStream.this.bufferPos - this.lastPos);
            }
            byteArrayOutputStream.write(CodedInputStream.this.buffer, this.lastPos, CodedInputStream.this.bufferPos);
            return ByteBuffer.wrap(this.byteArrayStream.toByteArray());
        }

        @Override // com.google.protobuf.CodedInputStream.RefillCallback
        public void onRefill() {
            if (this.byteArrayStream == null) {
                this.byteArrayStream = new ByteArrayOutputStream();
            }
            this.byteArrayStream.write(CodedInputStream.this.buffer, this.lastPos, CodedInputStream.this.bufferPos - this.lastPos);
            this.lastPos = 0;
        }
    }

    private CodedInputStream(byte[] bArr, int i7, int i8, boolean z6) {
        this.enableAliasing = false;
        this.currentLimit = Integer.MAX_VALUE;
        this.recursionLimit = 100;
        this.sizeLimit = 67108864;
        this.refillCallback = null;
        this.buffer = bArr;
        this.bufferSize = i8 + i7;
        this.bufferPos = i7;
        this.totalBytesRetired = -i7;
        this.input = null;
        this.bufferIsImmutable = z6;
    }

    public static int decodeZigZag32(int i7) {
        return (-(i7 & 1)) ^ (i7 >>> 1);
    }

    public static long decodeZigZag64(long j7) {
        return (-(j7 & 1)) ^ (j7 >>> 1);
    }

    public static CodedInputStream newInstance(InputStream inputStream) {
        return new CodedInputStream(inputStream, 4096);
    }

    private byte[] readRawBytesSlowPath(int i7) throws IOException {
        if (i7 <= 0) {
            if (i7 == 0) {
                return Internal.EMPTY_BYTE_ARRAY;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i8 = this.totalBytesRetired;
        int i9 = this.bufferPos;
        int i10 = i8 + i9 + i7;
        if (i10 > this.sizeLimit) {
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }
        int i11 = this.currentLimit;
        if (i10 > i11) {
            skipRawBytes((i11 - i8) - i9);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        InputStream inputStream = this.input;
        if (inputStream == null) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i12 = this.bufferSize;
        int length = i12 - i9;
        this.totalBytesRetired = i8 + i12;
        this.bufferPos = 0;
        this.bufferSize = 0;
        int i13 = i7 - length;
        if (i13 < 4096 || i13 <= inputStream.available()) {
            byte[] bArr = new byte[i7];
            System.arraycopy(this.buffer, i9, bArr, 0, length);
            while (length < i7) {
                int i14 = this.input.read(bArr, length, i7 - length);
                if (i14 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.totalBytesRetired += i14;
                length += i14;
            }
            return bArr;
        }
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i13 > 0) {
            int iMin = Math.min(i13, 4096);
            byte[] bArr2 = new byte[iMin];
            int i15 = 0;
            while (i15 < iMin) {
                int i16 = this.input.read(bArr2, i15, iMin - i15);
                if (i16 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.totalBytesRetired += i16;
                i15 += i16;
            }
            i13 -= iMin;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i7];
        System.arraycopy(this.buffer, i9, bArr3, 0, length);
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    private void recomputeBufferSizeAfterLimit() {
        int i7 = this.bufferSize + this.bufferSizeAfterLimit;
        this.bufferSize = i7;
        int i8 = this.totalBytesRetired + i7;
        int i9 = this.currentLimit;
        if (i8 <= i9) {
            this.bufferSizeAfterLimit = 0;
            return;
        }
        int i10 = i8 - i9;
        this.bufferSizeAfterLimit = i10;
        this.bufferSize = i7 - i10;
    }

    private void refillBuffer(int i7) throws IOException {
        if (!tryRefillBuffer(i7)) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private void skipRawBytesSlowPath(int i7) throws IOException {
        if (i7 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i8 = this.totalBytesRetired;
        int i9 = this.bufferPos;
        int i10 = i8 + i9 + i7;
        int i11 = this.currentLimit;
        if (i10 > i11) {
            skipRawBytes((i11 - i8) - i9);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i12 = this.bufferSize;
        int i13 = i12 - i9;
        this.bufferPos = i12;
        refillBuffer(1);
        while (true) {
            int i14 = i7 - i13;
            int i15 = this.bufferSize;
            if (i14 <= i15) {
                this.bufferPos = i14;
                return;
            } else {
                i13 += i15;
                this.bufferPos = i15;
                refillBuffer(1);
            }
        }
    }

    private void skipRawVarint() throws IOException {
        int i7 = this.bufferSize;
        int i8 = this.bufferPos;
        if (i7 - i8 >= 10) {
            byte[] bArr = this.buffer;
            int i9 = 0;
            while (i9 < 10) {
                int i10 = i8 + 1;
                if (bArr[i8] >= 0) {
                    this.bufferPos = i10;
                    return;
                } else {
                    i9++;
                    i8 = i10;
                }
            }
        }
        skipRawVarintSlowPath();
    }

    private void skipRawVarintSlowPath() throws IOException {
        for (int i7 = 0; i7 < 10; i7++) {
            if (readRawByte() >= 0) {
                return;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    private boolean tryRefillBuffer(int i7) throws IOException {
        int i8 = this.bufferPos;
        if (i8 + i7 <= this.bufferSize) {
            throw new IllegalStateException("refillBuffer() called when " + i7 + " bytes were already available in buffer");
        }
        if (this.totalBytesRetired + i8 + i7 > this.currentLimit) {
            return false;
        }
        RefillCallback refillCallback = this.refillCallback;
        if (refillCallback != null) {
            refillCallback.onRefill();
        }
        if (this.input != null) {
            int i9 = this.bufferPos;
            if (i9 > 0) {
                int i10 = this.bufferSize;
                if (i10 > i9) {
                    byte[] bArr = this.buffer;
                    System.arraycopy(bArr, i9, bArr, 0, i10 - i9);
                }
                this.totalBytesRetired += i9;
                this.bufferSize -= i9;
                this.bufferPos = 0;
            }
            InputStream inputStream = this.input;
            byte[] bArr2 = this.buffer;
            int i11 = this.bufferSize;
            int i12 = inputStream.read(bArr2, i11, bArr2.length - i11);
            if (i12 == 0 || i12 < -1 || i12 > this.buffer.length) {
                throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + i12 + "\nThe InputStream implementation is buggy.");
            }
            if (i12 > 0) {
                this.bufferSize += i12;
                if ((this.totalBytesRetired + i7) - this.sizeLimit > 0) {
                    throw InvalidProtocolBufferException.sizeLimitExceeded();
                }
                recomputeBufferSizeAfterLimit();
                if (this.bufferSize >= i7) {
                    return true;
                }
                return tryRefillBuffer(i7);
            }
        }
        return false;
    }

    public void checkLastTagWas(int i7) throws InvalidProtocolBufferException {
        if (this.lastTag != i7) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public void enableAliasing(boolean z6) {
        this.enableAliasing = z6;
    }

    public int getBytesUntilLimit() {
        int i7 = this.currentLimit;
        if (i7 == Integer.MAX_VALUE) {
            return -1;
        }
        return i7 - (this.totalBytesRetired + this.bufferPos);
    }

    public int getLastTag() {
        return this.lastTag;
    }

    public int getTotalBytesRead() {
        return this.totalBytesRetired + this.bufferPos;
    }

    public boolean isAtEnd() throws IOException {
        return this.bufferPos == this.bufferSize && !tryRefillBuffer(1);
    }

    public void popLimit(int i7) {
        this.currentLimit = i7;
        recomputeBufferSizeAfterLimit();
    }

    public int pushLimit(int i7) throws InvalidProtocolBufferException {
        if (i7 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i8 = i7 + this.totalBytesRetired + this.bufferPos;
        int i9 = this.currentLimit;
        if (i8 > i9) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.currentLimit = i8;
        recomputeBufferSizeAfterLimit();
        return i9;
    }

    public boolean readBool() throws IOException {
        return readRawVarint64() != 0;
    }

    public byte[] readByteArray() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i7 = this.bufferSize;
        int i8 = this.bufferPos;
        if (rawVarint32 > i7 - i8 || rawVarint32 <= 0) {
            return readRawBytesSlowPath(rawVarint32);
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(this.buffer, i8, i8 + rawVarint32);
        this.bufferPos += rawVarint32;
        return bArrCopyOfRange;
    }

    public ByteBuffer readByteBuffer() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i7 = this.bufferSize;
        int i8 = this.bufferPos;
        if (rawVarint32 > i7 - i8 || rawVarint32 <= 0) {
            return rawVarint32 == 0 ? Internal.EMPTY_BYTE_BUFFER : ByteBuffer.wrap(readRawBytesSlowPath(rawVarint32));
        }
        ByteBuffer byteBufferSlice = (this.input == null && !this.bufferIsImmutable && this.enableAliasing) ? ByteBuffer.wrap(this.buffer, i8, rawVarint32).slice() : ByteBuffer.wrap(Arrays.copyOfRange(this.buffer, i8, i8 + rawVarint32));
        this.bufferPos += rawVarint32;
        return byteBufferSlice;
    }

    public ByteString readBytes() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i7 = this.bufferSize;
        int i8 = this.bufferPos;
        if (rawVarint32 > i7 - i8 || rawVarint32 <= 0) {
            return rawVarint32 == 0 ? ByteString.EMPTY : ByteString.wrap(readRawBytesSlowPath(rawVarint32));
        }
        ByteString byteStringWrap = (this.bufferIsImmutable && this.enableAliasing) ? ByteString.wrap(this.buffer, i8, rawVarint32) : ByteString.copyFrom(this.buffer, i8, rawVarint32);
        this.bufferPos += rawVarint32;
        return byteStringWrap;
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    public int readEnum() throws IOException {
        return readRawVarint32();
    }

    public int readFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    public void readGroup(int i7, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int i8 = this.recursionDepth;
        if (i8 >= this.recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        this.recursionDepth = i8 + 1;
        builder.mergeFrom(this, extensionRegistryLite);
        checkLastTagWas(WireFormat.makeTag(i7, 4));
        this.recursionDepth--;
    }

    public int readInt32() throws IOException {
        return readRawVarint32();
    }

    public long readInt64() throws IOException {
        return readRawVarint64();
    }

    public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int rawVarint32 = readRawVarint32();
        if (this.recursionDepth >= this.recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iPushLimit = pushLimit(rawVarint32);
        this.recursionDepth++;
        builder.mergeFrom(this, extensionRegistryLite);
        checkLastTagWas(0);
        this.recursionDepth--;
        popLimit(iPushLimit);
    }

    public byte readRawByte() throws IOException {
        if (this.bufferPos == this.bufferSize) {
            refillBuffer(1);
        }
        byte[] bArr = this.buffer;
        int i7 = this.bufferPos;
        this.bufferPos = i7 + 1;
        return bArr[i7];
    }

    public byte[] readRawBytes(int i7) throws IOException {
        int i8 = this.bufferPos;
        if (i7 > this.bufferSize - i8 || i7 <= 0) {
            return readRawBytesSlowPath(i7);
        }
        int i9 = i7 + i8;
        this.bufferPos = i9;
        return Arrays.copyOfRange(this.buffer, i8, i9);
    }

    public int readRawLittleEndian32() throws IOException {
        int i7 = this.bufferPos;
        if (this.bufferSize - i7 < 4) {
            refillBuffer(4);
            i7 = this.bufferPos;
        }
        byte[] bArr = this.buffer;
        this.bufferPos = i7 + 4;
        return ((bArr[i7 + 3] & 255) << 24) | (bArr[i7] & 255) | ((bArr[i7 + 1] & 255) << 8) | ((bArr[i7 + 2] & 255) << 16);
    }

    public long readRawLittleEndian64() throws IOException {
        int i7 = this.bufferPos;
        if (this.bufferSize - i7 < 8) {
            refillBuffer(8);
            i7 = this.bufferPos;
        }
        byte[] bArr = this.buffer;
        this.bufferPos = i7 + 8;
        return ((((long) bArr[i7 + 7]) & 255) << 56) | (((long) bArr[i7]) & 255) | ((((long) bArr[i7 + 1]) & 255) << 8) | ((((long) bArr[i7 + 2]) & 255) << 16) | ((((long) bArr[i7 + 3]) & 255) << 24) | ((((long) bArr[i7 + 4]) & 255) << 32) | ((((long) bArr[i7 + 5]) & 255) << 40) | ((((long) bArr[i7 + 6]) & 255) << 48);
    }

    public int readRawVarint32() throws IOException {
        int i7;
        int i8 = this.bufferPos;
        int i9 = this.bufferSize;
        if (i9 != i8) {
            byte[] bArr = this.buffer;
            int i10 = i8 + 1;
            byte b7 = bArr[i8];
            if (b7 >= 0) {
                this.bufferPos = i10;
                return b7;
            }
            if (i9 - i10 >= 9) {
                int i11 = i8 + 2;
                int i12 = (bArr[i10] << 7) ^ b7;
                if (i12 < 0) {
                    i7 = i12 ^ (-128);
                } else {
                    int i13 = i8 + 3;
                    int i14 = (bArr[i11] << 14) ^ i12;
                    if (i14 >= 0) {
                        i7 = i14 ^ 16256;
                    } else {
                        int i15 = i8 + 4;
                        int i16 = i14 ^ (bArr[i13] << 21);
                        if (i16 < 0) {
                            i7 = (-2080896) ^ i16;
                        } else {
                            i13 = i8 + 5;
                            byte b8 = bArr[i15];
                            int i17 = (i16 ^ (b8 << 28)) ^ 266354560;
                            if (b8 < 0) {
                                i15 = i8 + 6;
                                if (bArr[i13] < 0) {
                                    i13 = i8 + 7;
                                    if (bArr[i15] < 0) {
                                        i15 = i8 + 8;
                                        if (bArr[i13] < 0) {
                                            i13 = i8 + 9;
                                            if (bArr[i15] < 0) {
                                                int i18 = i8 + 10;
                                                if (bArr[i13] >= 0) {
                                                    i11 = i18;
                                                    i7 = i17;
                                                }
                                            }
                                        }
                                    }
                                }
                                i7 = i17;
                            }
                            i7 = i17;
                        }
                        i11 = i15;
                    }
                    i11 = i13;
                }
                this.bufferPos = i11;
                return i7;
            }
        }
        return (int) readRawVarint64SlowPath();
    }

    public long readRawVarint64() throws IOException {
        long j7;
        long j8;
        long j9;
        int i7 = this.bufferPos;
        int i8 = this.bufferSize;
        if (i8 != i7) {
            byte[] bArr = this.buffer;
            int i9 = i7 + 1;
            byte b7 = bArr[i7];
            if (b7 >= 0) {
                this.bufferPos = i9;
                return b7;
            }
            if (i8 - i9 >= 9) {
                int i10 = i7 + 2;
                int i11 = (bArr[i9] << 7) ^ b7;
                if (i11 < 0) {
                    j7 = i11 ^ (-128);
                } else {
                    int i12 = i7 + 3;
                    int i13 = (bArr[i10] << 14) ^ i11;
                    if (i13 >= 0) {
                        j7 = i13 ^ 16256;
                        i10 = i12;
                    } else {
                        int i14 = i7 + 4;
                        int i15 = i13 ^ (bArr[i12] << 21);
                        if (i15 < 0) {
                            long j10 = (-2080896) ^ i15;
                            i10 = i14;
                            j7 = j10;
                        } else {
                            long j11 = i15;
                            i10 = i7 + 5;
                            long j12 = j11 ^ (((long) bArr[i14]) << 28);
                            if (j12 >= 0) {
                                j9 = 266354560;
                            } else {
                                int i16 = i7 + 6;
                                long j13 = j12 ^ (((long) bArr[i10]) << 35);
                                if (j13 < 0) {
                                    j8 = -34093383808L;
                                } else {
                                    i10 = i7 + 7;
                                    j12 = j13 ^ (((long) bArr[i16]) << 42);
                                    if (j12 >= 0) {
                                        j9 = 4363953127296L;
                                    } else {
                                        i16 = i7 + 8;
                                        j13 = j12 ^ (((long) bArr[i10]) << 49);
                                        if (j13 < 0) {
                                            j8 = -558586000294016L;
                                        } else {
                                            i10 = i7 + 9;
                                            long j14 = (j13 ^ (((long) bArr[i16]) << 56)) ^ 71499008037633920L;
                                            if (j14 < 0) {
                                                int i17 = i7 + 10;
                                                if (bArr[i10] >= 0) {
                                                    i10 = i17;
                                                }
                                            }
                                            j7 = j14;
                                        }
                                    }
                                }
                                j7 = j13 ^ j8;
                                i10 = i16;
                            }
                            j7 = j12 ^ j9;
                        }
                    }
                }
                this.bufferPos = i10;
                return j7;
            }
        }
        return readRawVarint64SlowPath();
    }

    long readRawVarint64SlowPath() throws IOException {
        long j7 = 0;
        for (int i7 = 0; i7 < 64; i7 += 7) {
            byte rawByte = readRawByte();
            j7 |= ((long) (rawByte & Ascii.DEL)) << i7;
            if ((rawByte & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                return j7;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public int readSFixed32() throws IOException {
        return readRawLittleEndian32();
    }

    public long readSFixed64() throws IOException {
        return readRawLittleEndian64();
    }

    public int readSInt32() throws IOException {
        return decodeZigZag32(readRawVarint32());
    }

    public long readSInt64() throws IOException {
        return decodeZigZag64(readRawVarint64());
    }

    public String readString() throws IOException {
        int rawVarint32 = readRawVarint32();
        int i7 = this.bufferSize;
        int i8 = this.bufferPos;
        if (rawVarint32 <= i7 - i8 && rawVarint32 > 0) {
            String str = new String(this.buffer, i8, rawVarint32, Internal.UTF_8);
            this.bufferPos += rawVarint32;
            return str;
        }
        if (rawVarint32 == 0) {
            return "";
        }
        if (rawVarint32 > i7) {
            return new String(readRawBytesSlowPath(rawVarint32), Internal.UTF_8);
        }
        refillBuffer(rawVarint32);
        String str2 = new String(this.buffer, this.bufferPos, rawVarint32, Internal.UTF_8);
        this.bufferPos += rawVarint32;
        return str2;
    }

    public String readStringRequireUtf8() throws IOException {
        byte[] rawBytesSlowPath;
        int rawVarint32 = readRawVarint32();
        int i7 = this.bufferPos;
        int i8 = this.bufferSize;
        if (rawVarint32 <= i8 - i7 && rawVarint32 > 0) {
            rawBytesSlowPath = this.buffer;
            this.bufferPos = i7 + rawVarint32;
        } else {
            if (rawVarint32 == 0) {
                return "";
            }
            i7 = 0;
            if (rawVarint32 <= i8) {
                refillBuffer(rawVarint32);
                rawBytesSlowPath = this.buffer;
                this.bufferPos = rawVarint32;
            } else {
                rawBytesSlowPath = readRawBytesSlowPath(rawVarint32);
            }
        }
        if (Utf8.isValidUtf8(rawBytesSlowPath, i7, i7 + rawVarint32)) {
            return new String(rawBytesSlowPath, i7, rawVarint32, Internal.UTF_8);
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    public int readTag() throws IOException {
        if (isAtEnd()) {
            this.lastTag = 0;
            return 0;
        }
        int rawVarint32 = readRawVarint32();
        this.lastTag = rawVarint32;
        if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
            return this.lastTag;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public int readUInt32() throws IOException {
        return readRawVarint32();
    }

    public long readUInt64() throws IOException {
        return readRawVarint64();
    }

    @Deprecated
    public void readUnknownGroup(int i7, MessageLite.Builder builder) throws IOException {
        readGroup(i7, builder, (ExtensionRegistryLite) null);
    }

    public void resetSizeCounter() {
        this.totalBytesRetired = -this.bufferPos;
    }

    public int setRecursionLimit(int i7) {
        if (i7 >= 0) {
            int i8 = this.recursionLimit;
            this.recursionLimit = i7;
            return i8;
        }
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + i7);
    }

    public int setSizeLimit(int i7) {
        if (i7 >= 0) {
            int i8 = this.sizeLimit;
            this.sizeLimit = i7;
            return i8;
        }
        throw new IllegalArgumentException("Size limit cannot be negative: " + i7);
    }

    public boolean skipField(int i7) throws IOException {
        int tagWireType = WireFormat.getTagWireType(i7);
        if (tagWireType == 0) {
            skipRawVarint();
            return true;
        }
        if (tagWireType == 1) {
            skipRawBytes(8);
            return true;
        }
        if (tagWireType == 2) {
            skipRawBytes(readRawVarint32());
            return true;
        }
        if (tagWireType == 3) {
            skipMessage();
            checkLastTagWas(WireFormat.makeTag(WireFormat.getTagFieldNumber(i7), 4));
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        skipRawBytes(4);
        return true;
    }

    public void skipMessage() throws IOException {
        int tag;
        do {
            tag = readTag();
            if (tag == 0) {
                return;
            }
        } while (skipField(tag));
    }

    public void skipRawBytes(int i7) throws IOException {
        int i8 = this.bufferSize;
        int i9 = this.bufferPos;
        if (i7 > i8 - i9 || i7 < 0) {
            skipRawBytesSlowPath(i7);
        } else {
            this.bufferPos = i9 + i7;
        }
    }

    static CodedInputStream newInstance(InputStream inputStream, int i7) {
        return new CodedInputStream(inputStream, i7);
    }

    public static CodedInputStream newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public void skipMessage(CodedOutputStream codedOutputStream) throws IOException {
        int tag;
        do {
            tag = readTag();
            if (tag == 0) {
                return;
            }
        } while (skipField(tag, codedOutputStream));
    }

    public static CodedInputStream newInstance(byte[] bArr, int i7, int i8) {
        return newInstance(bArr, i7, i8, false);
    }

    static CodedInputStream newInstance(byte[] bArr, int i7, int i8, boolean z6) {
        CodedInputStream codedInputStream = new CodedInputStream(bArr, i7, i8, z6);
        try {
            codedInputStream.pushLimit(i8);
            return codedInputStream;
        } catch (InvalidProtocolBufferException e7) {
            throw new IllegalArgumentException(e7);
        }
    }

    public static CodedInputStream newInstance(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return newInstance(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byte[] bArr = new byte[byteBufferDuplicate.remaining()];
        byteBufferDuplicate.get(bArr);
        return newInstance(bArr);
    }

    public <T extends MessageLite> T readGroup(int i7, Parser<T> parser, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int i8 = this.recursionDepth;
        if (i8 < this.recursionLimit) {
            this.recursionDepth = i8 + 1;
            T partialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.makeTag(i7, 4));
            this.recursionDepth--;
            return partialFrom;
        }
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    public <T extends MessageLite> T readMessage(Parser<T> parser, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int rawVarint32 = readRawVarint32();
        if (this.recursionDepth < this.recursionLimit) {
            int iPushLimit = pushLimit(rawVarint32);
            this.recursionDepth++;
            T partialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.recursionDepth--;
            popLimit(iPushLimit);
            return partialFrom;
        }
        throw InvalidProtocolBufferException.recursionLimitExceeded();
    }

    public boolean skipField(int i7, CodedOutputStream codedOutputStream) throws IOException {
        int tagWireType = WireFormat.getTagWireType(i7);
        if (tagWireType == 0) {
            long int64 = readInt64();
            codedOutputStream.writeRawVarint32(i7);
            codedOutputStream.writeUInt64NoTag(int64);
            return true;
        }
        if (tagWireType == 1) {
            long rawLittleEndian64 = readRawLittleEndian64();
            codedOutputStream.writeRawVarint32(i7);
            codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
            return true;
        }
        if (tagWireType == 2) {
            ByteString bytes = readBytes();
            codedOutputStream.writeRawVarint32(i7);
            codedOutputStream.writeBytesNoTag(bytes);
            return true;
        }
        if (tagWireType == 3) {
            codedOutputStream.writeRawVarint32(i7);
            skipMessage(codedOutputStream);
            int iMakeTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(i7), 4);
            checkLastTagWas(iMakeTag);
            codedOutputStream.writeRawVarint32(iMakeTag);
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType == 5) {
            int rawLittleEndian32 = readRawLittleEndian32();
            codedOutputStream.writeRawVarint32(i7);
            codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
            return true;
        }
        throw InvalidProtocolBufferException.invalidWireType();
    }

    private CodedInputStream(InputStream inputStream, int i7) {
        this.enableAliasing = false;
        this.currentLimit = Integer.MAX_VALUE;
        this.recursionLimit = 100;
        this.sizeLimit = 67108864;
        this.refillCallback = null;
        this.buffer = new byte[i7];
        this.bufferPos = 0;
        this.totalBytesRetired = 0;
        this.input = inputStream;
        this.bufferIsImmutable = false;
    }

    static int readRawVarint32(InputStream inputStream) throws IOException {
        int i7 = inputStream.read();
        if (i7 != -1) {
            return readRawVarint32(i7, inputStream);
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int readRawVarint32(int i7, InputStream inputStream) throws IOException {
        if ((i7 & 128) == 0) {
            return i7;
        }
        int i8 = i7 & 127;
        int i9 = 7;
        while (i9 < 32) {
            int i10 = inputStream.read();
            if (i10 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            i8 |= (i10 & 127) << i9;
            if ((i10 & 128) == 0) {
                return i8;
            }
            i9 += 7;
        }
        while (i9 < 64) {
            int i11 = inputStream.read();
            if (i11 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if ((i11 & 128) == 0) {
                return i8;
            }
            i9 += 7;
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }
}
