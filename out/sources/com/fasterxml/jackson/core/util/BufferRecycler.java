package com.fasterxml.jackson.core.util;

/* JADX INFO: loaded from: classes3.dex */
public class BufferRecycler {
    public static final int DEFAULT_WRITE_CONCAT_BUFFER_LEN = 2000;
    protected final byte[][] _byteBuffers = new byte[ByteBufferType.values().length][];
    protected final char[][] _charBuffers = new char[CharBufferType.values().length][];

    public enum ByteBufferType {
        READ_IO_BUFFER(4000),
        WRITE_ENCODING_BUFFER(4000),
        WRITE_CONCAT_BUFFER(2000),
        BASE64_CODEC_BUFFER(2000);

        protected final int size;

        ByteBufferType(int i7) {
            this.size = i7;
        }
    }

    public enum CharBufferType {
        TOKEN_BUFFER(2000),
        CONCAT_BUFFER(2000),
        TEXT_BUFFER(200),
        NAME_COPY_BUFFER(200);

        protected final int size;

        CharBufferType(int i7) {
            this.size = i7;
        }
    }

    private byte[] balloc(int i7) {
        return new byte[i7];
    }

    private char[] calloc(int i7) {
        return new char[i7];
    }

    public final byte[] allocByteBuffer(ByteBufferType byteBufferType) {
        int iOrdinal = byteBufferType.ordinal();
        byte[][] bArr = this._byteBuffers;
        byte[] bArr2 = bArr[iOrdinal];
        if (bArr2 == null) {
            return balloc(byteBufferType.size);
        }
        bArr[iOrdinal] = null;
        return bArr2;
    }

    public final char[] allocCharBuffer(CharBufferType charBufferType) {
        return allocCharBuffer(charBufferType, 0);
    }

    public final void releaseByteBuffer(ByteBufferType byteBufferType, byte[] bArr) {
        this._byteBuffers[byteBufferType.ordinal()] = bArr;
    }

    public final void releaseCharBuffer(CharBufferType charBufferType, char[] cArr) {
        this._charBuffers[charBufferType.ordinal()] = cArr;
    }

    public final char[] allocCharBuffer(CharBufferType charBufferType, int i7) {
        int i8 = charBufferType.size;
        if (i8 > i7) {
            i7 = i8;
        }
        int iOrdinal = charBufferType.ordinal();
        char[][] cArr = this._charBuffers;
        char[] cArr2 = cArr[iOrdinal];
        if (cArr2 == null || cArr2.length < i7) {
            return calloc(i7);
        }
        cArr[iOrdinal] = null;
        return cArr2;
    }
}
