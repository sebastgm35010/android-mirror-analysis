package com.fasterxml.jackson.core.io;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class UTF32Reader extends BaseReader {
    protected final boolean _bigEndian;
    protected int _byteCount;
    protected int _charCount;
    protected final boolean _managedBuffers;
    protected char _surrogate;

    public UTF32Reader(IOContext iOContext, InputStream inputStream, byte[] bArr, int i7, int i8, boolean z6) {
        super(iOContext, inputStream, bArr, i7, i8);
        this._surrogate = (char) 0;
        this._charCount = 0;
        this._byteCount = 0;
        this._bigEndian = z6;
        this._managedBuffers = inputStream != null;
    }

    private boolean loadMore(int i7) throws IOException {
        int i8;
        this._byteCount += this._length - i7;
        if (i7 > 0) {
            if (this._ptr > 0) {
                for (int i9 = 0; i9 < i7; i9++) {
                    byte[] bArr = this._buffer;
                    bArr[i9] = bArr[this._ptr + i9];
                }
                this._ptr = 0;
            }
            this._length = i7;
        } else {
            this._ptr = 0;
            InputStream inputStream = this._in;
            int i10 = inputStream == null ? -1 : inputStream.read(this._buffer);
            if (i10 < 1) {
                this._length = 0;
                if (i10 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    return false;
                }
                reportStrangeStream();
            }
            this._length = i10;
        }
        while (true) {
            int i11 = this._length;
            if (i11 >= 4) {
                return true;
            }
            InputStream inputStream2 = this._in;
            if (inputStream2 == null) {
                i8 = -1;
            } else {
                byte[] bArr2 = this._buffer;
                i8 = inputStream2.read(bArr2, i11, bArr2.length - i11);
            }
            if (i8 < 1) {
                if (i8 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    reportUnexpectedEOF(this._length, 4);
                }
                reportStrangeStream();
            }
            this._length += i8;
        }
    }

    private void reportInvalid(int i7, int i8, String str) throws IOException {
        int i9 = (this._byteCount + this._ptr) - 1;
        throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(i7) + str + " at char #" + (this._charCount + i8) + ", byte #" + i9 + ")");
    }

    private void reportUnexpectedEOF(int i7, int i8) throws IOException {
        int i9 = this._byteCount + i7;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + i7 + ", needed " + i8 + ", at char #" + this._charCount + ", byte #" + i9 + ")");
    }

    @Override // com.fasterxml.jackson.core.io.BaseReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public /* bridge */ /* synthetic */ void close() throws IOException {
        super.close();
    }

    @Override // com.fasterxml.jackson.core.io.BaseReader, java.io.Reader
    public /* bridge */ /* synthetic */ int read() throws IOException {
        return super.read();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00cd A[LOOP:0: B:21:0x0031->B:40:0x00cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00be A[SYNTHETIC] */
    @Override // java.io.Reader
    public int read(char[] cArr, int i7, int i8) throws IOException {
        int i9;
        int i10;
        int i11;
        int i12;
        if (this._buffer == null) {
            return -1;
        }
        if (i8 < 1) {
            return i8;
        }
        if (i7 < 0 || i7 + i8 > cArr.length) {
            reportBounds(cArr, i7, i8);
        }
        int i13 = i8 + i7;
        char c7 = this._surrogate;
        if (c7 != 0) {
            i9 = i7 + 1;
            cArr[i7] = c7;
            this._surrogate = (char) 0;
        } else {
            int i14 = this._length - this._ptr;
            if (i14 < 4 && !loadMore(i14)) {
                return -1;
            }
            i9 = i7;
        }
        while (i9 < i13) {
            int i15 = this._ptr;
            if (this._bigEndian) {
                byte[] bArr = this._buffer;
                i10 = (bArr[i15] << 24) | ((bArr[i15 + 1] & 255) << 16) | ((bArr[i15 + 2] & 255) << 8);
                i11 = bArr[i15 + 3] & 255;
            } else {
                byte[] bArr2 = this._buffer;
                i10 = (bArr2[i15] & 255) | ((bArr2[i15 + 1] & 255) << 8) | ((bArr2[i15 + 2] & 255) << 16);
                i11 = bArr2[i15 + 3] << 24;
            }
            int i16 = i11 | i10;
            this._ptr = i15 + 4;
            if (i16 <= 65535) {
                i12 = i9 + 1;
                cArr[i9] = (char) i16;
                if (this._ptr >= this._length) {
                    i9 = i12;
                }
            } else {
                if (i16 > 1114111) {
                    reportInvalid(i16, i9 - i7, "(above " + Integer.toHexString(1114111) + ") ");
                }
                int i17 = i16 - 65536;
                i12 = i9 + 1;
                cArr[i9] = (char) ((i17 >> 10) + 55296);
                i16 = 56320 | (i17 & AnalyticsListener.EVENT_DRM_KEYS_LOADED);
                if (i12 >= i13) {
                    this._surrogate = (char) i16;
                } else {
                    i9 = i12;
                    i12 = i9 + 1;
                    cArr[i9] = (char) i16;
                    if (this._ptr >= this._length) {
                        i9 = i12;
                    }
                }
            }
            i9 = i12;
            break;
        }
        int i18 = i9 - i7;
        this._charCount += i18;
        return i18;
    }
}
