package com.fasterxml.jackson.core.io;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public final class UTF8Writer extends Writer {
    static final int SURR1_FIRST = 55296;
    static final int SURR1_LAST = 56319;
    static final int SURR2_FIRST = 56320;
    static final int SURR2_LAST = 57343;
    protected final IOContext _context;
    OutputStream _out;
    byte[] _outBuffer;
    final int _outBufferEnd;
    int _outPtr;
    int _surrogate = 0;

    public UTF8Writer(IOContext iOContext, OutputStream outputStream) {
        this._context = iOContext;
        this._out = outputStream;
        byte[] bArrAllocWriteEncodingBuffer = iOContext.allocWriteEncodingBuffer();
        this._outBuffer = bArrAllocWriteEncodingBuffer;
        this._outBufferEnd = bArrAllocWriteEncodingBuffer.length - 4;
        this._outPtr = 0;
    }

    private int convertSurrogate(int i7) throws IOException {
        int i8 = this._surrogate;
        this._surrogate = 0;
        if (i7 >= SURR2_FIRST && i7 <= SURR2_LAST) {
            return ((i8 - SURR1_FIRST) << 10) + 65536 + (i7 - SURR2_FIRST);
        }
        throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i8) + ", second 0x" + Integer.toHexString(i7) + "; illegal combination");
    }

    private void throwIllegal(int i7) throws IOException {
        if (i7 > 1114111) {
            throw new IOException("Illegal character point (0x" + Integer.toHexString(i7) + ") to output; max is 0x10FFFF as per RFC 4627");
        }
        if (i7 < SURR1_FIRST) {
            throw new IOException("Illegal character point (0x" + Integer.toHexString(i7) + ") to output");
        }
        if (i7 <= SURR1_LAST) {
            throw new IOException("Unmatched first part of surrogate pair (0x" + Integer.toHexString(i7) + ")");
        }
        throw new IOException("Unmatched second part of surrogate pair (0x" + Integer.toHexString(i7) + ")");
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OutputStream outputStream = this._out;
        if (outputStream != null) {
            int i7 = this._outPtr;
            if (i7 > 0) {
                outputStream.write(this._outBuffer, 0, i7);
                this._outPtr = 0;
            }
            OutputStream outputStream2 = this._out;
            this._out = null;
            byte[] bArr = this._outBuffer;
            if (bArr != null) {
                this._outBuffer = null;
                this._context.releaseWriteEncodingBuffer(bArr);
            }
            outputStream2.close();
            int i8 = this._surrogate;
            this._surrogate = 0;
            if (i8 > 0) {
                throwIllegal(i8);
            }
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = this._out;
        if (outputStream != null) {
            int i7 = this._outPtr;
            if (i7 > 0) {
                outputStream.write(this._outBuffer, 0, i7);
                this._outPtr = 0;
            }
            this._out.flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c7) throws IOException {
        write(c7);
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i7, int i8) throws IOException {
        if (i8 < 2) {
            if (i8 == 1) {
                write(cArr[i7]);
                return;
            }
            return;
        }
        if (this._surrogate > 0) {
            i8--;
            write(convertSurrogate(cArr[i7]));
            i7++;
        }
        int i9 = this._outPtr;
        byte[] bArr = this._outBuffer;
        int i10 = this._outBufferEnd;
        int i11 = i8 + i7;
        while (i7 < i11) {
            if (i9 >= i10) {
                this._out.write(bArr, 0, i9);
                i9 = 0;
            }
            int i12 = i7 + 1;
            char c7 = cArr[i7];
            if (c7 < 128) {
                int i13 = i9 + 1;
                bArr[i9] = (byte) c7;
                int i14 = i11 - i12;
                int i15 = i10 - i13;
                if (i14 > i15) {
                    i14 = i15;
                }
                int i16 = i14 + i12;
                while (true) {
                    i7 = i12;
                    i9 = i13;
                    if (i7 >= i16) {
                        continue;
                    } else {
                        i12 = i7 + 1;
                        c7 = cArr[i7];
                        if (c7 < 128) {
                            i13 = i9 + 1;
                            bArr[i9] = (byte) c7;
                        }
                    }
                }
            }
            if (c7 < 2048) {
                int i17 = i9 + 1;
                bArr[i9] = (byte) ((c7 >> 6) | PsExtractor.AUDIO_STREAM);
                i9 += 2;
                bArr[i17] = (byte) ((c7 & '?') | 128);
            } else if (c7 < SURR1_FIRST || c7 > SURR2_LAST) {
                bArr[i9] = (byte) ((c7 >> '\f') | 224);
                int i18 = i9 + 2;
                bArr[i9 + 1] = (byte) (((c7 >> 6) & 63) | 128);
                i9 += 3;
                bArr[i18] = (byte) ((c7 & '?') | 128);
            } else {
                if (c7 > SURR1_LAST) {
                    this._outPtr = i9;
                    throwIllegal(c7);
                }
                this._surrogate = c7;
                if (i12 >= i11) {
                    break;
                }
                i7 = i12 + 1;
                int iConvertSurrogate = convertSurrogate(cArr[i12]);
                if (iConvertSurrogate > 1114111) {
                    this._outPtr = i9;
                    throwIllegal(iConvertSurrogate);
                }
                bArr[i9] = (byte) ((iConvertSurrogate >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                bArr[i9 + 1] = (byte) (((iConvertSurrogate >> 12) & 63) | 128);
                int i19 = i9 + 3;
                bArr[i9 + 2] = (byte) (((iConvertSurrogate >> 6) & 63) | 128);
                i9 += 4;
                bArr[i19] = (byte) ((iConvertSurrogate & 63) | 128);
            }
            i7 = i12;
        }
        this._outPtr = i9;
    }

    @Override // java.io.Writer
    public void write(int i7) throws IOException {
        int i8;
        if (this._surrogate > 0) {
            i7 = convertSurrogate(i7);
        } else if (i7 >= SURR1_FIRST && i7 <= SURR2_LAST) {
            if (i7 > SURR1_LAST) {
                throwIllegal(i7);
            }
            this._surrogate = i7;
            return;
        }
        int i9 = this._outPtr;
        if (i9 >= this._outBufferEnd) {
            this._out.write(this._outBuffer, 0, i9);
            this._outPtr = 0;
        }
        if (i7 < 128) {
            byte[] bArr = this._outBuffer;
            int i10 = this._outPtr;
            this._outPtr = i10 + 1;
            bArr[i10] = (byte) i7;
            return;
        }
        int i11 = this._outPtr;
        if (i7 < 2048) {
            byte[] bArr2 = this._outBuffer;
            int i12 = i11 + 1;
            bArr2[i11] = (byte) ((i7 >> 6) | PsExtractor.AUDIO_STREAM);
            i8 = i11 + 2;
            bArr2[i12] = (byte) ((i7 & 63) | 128);
        } else if (i7 <= 65535) {
            byte[] bArr3 = this._outBuffer;
            bArr3[i11] = (byte) ((i7 >> 12) | 224);
            int i13 = i11 + 2;
            bArr3[i11 + 1] = (byte) (((i7 >> 6) & 63) | 128);
            i8 = i11 + 3;
            bArr3[i13] = (byte) ((i7 & 63) | 128);
        } else {
            if (i7 > 1114111) {
                throwIllegal(i7);
            }
            byte[] bArr4 = this._outBuffer;
            bArr4[i11] = (byte) ((i7 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            bArr4[i11 + 1] = (byte) (((i7 >> 12) & 63) | 128);
            int i14 = i11 + 3;
            bArr4[i11 + 2] = (byte) (((i7 >> 6) & 63) | 128);
            i8 = i11 + 4;
            bArr4[i14] = (byte) ((i7 & 63) | 128);
        }
        this._outPtr = i8;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        write(str, 0, str.length());
    }

    @Override // java.io.Writer
    public void write(String str, int i7, int i8) throws IOException {
        if (i8 < 2) {
            if (i8 == 1) {
                write(str.charAt(i7));
                return;
            }
            return;
        }
        if (this._surrogate > 0) {
            i8--;
            write(convertSurrogate(str.charAt(i7)));
            i7++;
        }
        int i9 = this._outPtr;
        byte[] bArr = this._outBuffer;
        int i10 = this._outBufferEnd;
        int i11 = i8 + i7;
        while (i7 < i11) {
            if (i9 >= i10) {
                this._out.write(bArr, 0, i9);
                i9 = 0;
            }
            int i12 = i7 + 1;
            char cCharAt = str.charAt(i7);
            if (cCharAt < 128) {
                int i13 = i9 + 1;
                bArr[i9] = (byte) cCharAt;
                int i14 = i11 - i12;
                int i15 = i10 - i13;
                if (i14 > i15) {
                    i14 = i15;
                }
                int i16 = i14 + i12;
                while (true) {
                    i7 = i12;
                    i9 = i13;
                    if (i7 >= i16) {
                        continue;
                    } else {
                        i12 = i7 + 1;
                        cCharAt = str.charAt(i7);
                        if (cCharAt < 128) {
                            i13 = i9 + 1;
                            bArr[i9] = (byte) cCharAt;
                        }
                    }
                }
            }
            if (cCharAt < 2048) {
                int i17 = i9 + 1;
                bArr[i9] = (byte) ((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
                i9 += 2;
                bArr[i17] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt >= SURR1_FIRST && cCharAt <= SURR2_LAST) {
                if (cCharAt > SURR1_LAST) {
                    this._outPtr = i9;
                    throwIllegal(cCharAt);
                }
                this._surrogate = cCharAt;
                if (i12 >= i11) {
                    break;
                }
                i7 = i12 + 1;
                int iConvertSurrogate = convertSurrogate(str.charAt(i12));
                if (iConvertSurrogate > 1114111) {
                    this._outPtr = i9;
                    throwIllegal(iConvertSurrogate);
                }
                bArr[i9] = (byte) ((iConvertSurrogate >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                bArr[i9 + 1] = (byte) (((iConvertSurrogate >> 12) & 63) | 128);
                int i18 = i9 + 3;
                bArr[i9 + 2] = (byte) (((iConvertSurrogate >> 6) & 63) | 128);
                i9 += 4;
                bArr[i18] = (byte) ((iConvertSurrogate & 63) | 128);
            } else {
                bArr[i9] = (byte) ((cCharAt >> '\f') | 224);
                int i19 = i9 + 2;
                bArr[i9 + 1] = (byte) (((cCharAt >> 6) & 63) | 128);
                i9 += 3;
                bArr[i19] = (byte) ((cCharAt & '?') | 128);
            }
            i7 = i12;
        }
        this._outPtr = i9;
    }
}
