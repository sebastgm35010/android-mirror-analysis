package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.util.BufferRecycler;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes3.dex */
public final class JsonStringEncoder {
    private static final int INT_0 = 48;
    private static final int INT_BACKSLASH = 92;
    private static final int INT_U = 117;
    private static final int SURR1_FIRST = 55296;
    private static final int SURR1_LAST = 56319;
    private static final int SURR2_FIRST = 56320;
    private static final int SURR2_LAST = 57343;
    protected ByteArrayBuilder _byteBuilder;
    protected final char[] _quoteBuffer = {'\\', 0, '0', '0', 0, 0};
    protected TextBuffer _textBuffer;
    private static final char[] HEX_CHARS = CharTypes.copyHexChars();
    private static final byte[] HEX_BYTES = CharTypes.copyHexBytes();
    protected static final ThreadLocal<SoftReference<JsonStringEncoder>> _threadEncoder = new ThreadLocal<>();

    private int _appendByteEscape(int i7, int i8, ByteArrayBuilder byteArrayBuilder, int i9) {
        byteArrayBuilder.setCurrentSegmentLength(i9);
        byteArrayBuilder.append(92);
        if (i8 < 0) {
            byteArrayBuilder.append(117);
            if (i7 > 255) {
                byte[] bArr = HEX_BYTES;
                byteArrayBuilder.append(bArr[i7 >> 12]);
                byteArrayBuilder.append(bArr[(i7 >> 8) & 15]);
                i7 &= 255;
            } else {
                byteArrayBuilder.append(48);
                byteArrayBuilder.append(48);
            }
            byte[] bArr2 = HEX_BYTES;
            byteArrayBuilder.append(bArr2[i7 >> 4]);
            byteArrayBuilder.append(bArr2[i7 & 15]);
        } else {
            byteArrayBuilder.append((byte) i8);
        }
        return byteArrayBuilder.getCurrentSegmentLength();
    }

    private int _appendNamedEscape(int i7, char[] cArr) {
        cArr[1] = (char) i7;
        return 2;
    }

    private int _appendNumericEscape(int i7, char[] cArr) {
        cArr[1] = 'u';
        char[] cArr2 = HEX_CHARS;
        cArr[4] = cArr2[i7 >> 4];
        cArr[5] = cArr2[i7 & 15];
        return 6;
    }

    private int _convertSurrogate(int i7, int i8) {
        if (i8 >= SURR2_FIRST && i8 <= SURR2_LAST) {
            return ((i7 - SURR1_FIRST) << 10) + 65536 + (i8 - SURR2_FIRST);
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i7) + ", second 0x" + Integer.toHexString(i8) + "; illegal combination");
    }

    private void _throwIllegalSurrogate(int i7) {
        if (i7 > 1114111) {
            throw new IllegalArgumentException("Illegal character point (0x" + Integer.toHexString(i7) + ") to output; max is 0x10FFFF as per RFC 4627");
        }
        if (i7 < SURR1_FIRST) {
            throw new IllegalArgumentException("Illegal character point (0x" + Integer.toHexString(i7) + ") to output");
        }
        if (i7 <= SURR1_LAST) {
            throw new IllegalArgumentException("Unmatched first part of surrogate pair (0x" + Integer.toHexString(i7) + ")");
        }
        throw new IllegalArgumentException("Unmatched second part of surrogate pair (0x" + Integer.toHexString(i7) + ")");
    }

    public static JsonStringEncoder getInstance() {
        ThreadLocal<SoftReference<JsonStringEncoder>> threadLocal = _threadEncoder;
        SoftReference<JsonStringEncoder> softReference = threadLocal.get();
        JsonStringEncoder jsonStringEncoder = softReference == null ? null : softReference.get();
        if (jsonStringEncoder != null) {
            return jsonStringEncoder;
        }
        JsonStringEncoder jsonStringEncoder2 = new JsonStringEncoder();
        threadLocal.set(new SoftReference<>(jsonStringEncoder2));
        return jsonStringEncoder2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dc A[SYNTHETIC] */
    public byte[] encodeAsUTF8(String str) {
        int i7;
        int i8;
        ByteArrayBuilder byteArrayBuilder = this._byteBuilder;
        if (byteArrayBuilder == null) {
            byteArrayBuilder = new ByteArrayBuilder((BufferRecycler) null);
            this._byteBuilder = byteArrayBuilder;
        }
        int length = str.length();
        byte[] bArrResetAndGetFirstSegment = byteArrayBuilder.resetAndGetFirstSegment();
        int length2 = bArrResetAndGetFirstSegment.length;
        int i9 = 0;
        int i10 = 0;
        loop0: while (i9 < length) {
            int i11 = i9 + 1;
            char cCharAt = str.charAt(i9);
            while (cCharAt <= 127) {
                if (i10 >= length2) {
                    bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                    length2 = bArrResetAndGetFirstSegment.length;
                    i10 = 0;
                }
                int i12 = i10 + 1;
                bArrResetAndGetFirstSegment[i10] = (byte) cCharAt;
                if (i11 >= length) {
                    i10 = i12;
                    break loop0;
                }
                char cCharAt2 = str.charAt(i11);
                i11++;
                cCharAt = cCharAt2;
                i10 = i12;
            }
            if (i10 >= length2) {
                bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                length2 = bArrResetAndGetFirstSegment.length;
                i10 = 0;
            }
            if (cCharAt < 2048) {
                i7 = i10 + 1;
                bArrResetAndGetFirstSegment[i10] = (byte) ((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
            } else {
                if (cCharAt < SURR1_FIRST || cCharAt > SURR2_LAST) {
                    int i13 = i10 + 1;
                    bArrResetAndGetFirstSegment[i10] = (byte) ((cCharAt >> '\f') | 224);
                    if (i13 >= length2) {
                        bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                        length2 = bArrResetAndGetFirstSegment.length;
                        i13 = 0;
                    }
                    bArrResetAndGetFirstSegment[i13] = (byte) (((cCharAt >> 6) & 63) | 128);
                    i7 = i13 + 1;
                } else {
                    if (cCharAt > SURR1_LAST) {
                        _throwIllegalSurrogate(cCharAt);
                    }
                    if (i11 >= length) {
                        _throwIllegalSurrogate(cCharAt);
                    }
                    int i14 = i11 + 1;
                    int i_convertSurrogate = _convertSurrogate(cCharAt, str.charAt(i11));
                    if (i_convertSurrogate > 1114111) {
                        _throwIllegalSurrogate(i_convertSurrogate);
                    }
                    int i15 = i10 + 1;
                    bArrResetAndGetFirstSegment[i10] = (byte) ((i_convertSurrogate >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                    if (i15 >= length2) {
                        bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                        length2 = bArrResetAndGetFirstSegment.length;
                        i15 = 0;
                    }
                    int i16 = i15 + 1;
                    bArrResetAndGetFirstSegment[i15] = (byte) (((i_convertSurrogate >> 12) & 63) | 128);
                    if (i16 >= length2) {
                        bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                        length2 = bArrResetAndGetFirstSegment.length;
                        i16 = 0;
                    }
                    int i17 = i16 + 1;
                    bArrResetAndGetFirstSegment[i16] = (byte) (((i_convertSurrogate >> 6) & 63) | 128);
                    i8 = i_convertSurrogate;
                    i9 = i14;
                    i7 = i17;
                }
                if (i7 >= length2) {
                    bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                    length2 = bArrResetAndGetFirstSegment.length;
                    i7 = 0;
                }
                bArrResetAndGetFirstSegment[i7] = (byte) ((i8 & 63) | 128);
                i10 = i7 + 1;
            }
            i8 = cCharAt;
            i9 = i11;
            if (i7 >= length2) {
                bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                length2 = bArrResetAndGetFirstSegment.length;
                i7 = 0;
            }
            bArrResetAndGetFirstSegment[i7] = (byte) ((i8 & 63) | 128);
            i10 = i7 + 1;
        }
        return this._byteBuilder.completeAndCoalesce(i10);
    }

    public char[] quoteAsString(String str) {
        TextBuffer textBuffer = this._textBuffer;
        if (textBuffer == null) {
            textBuffer = new TextBuffer(null);
            this._textBuffer = textBuffer;
        }
        char[] cArrEmptyAndGetCurrentSegment = textBuffer.emptyAndGetCurrentSegment();
        int[] iArr = CharTypes.get7BitOutputEscapes();
        int length = iArr.length;
        int length2 = str.length();
        int i7 = 0;
        int i8 = 0;
        loop0: while (i7 < length2) {
            while (true) {
                char cCharAt = str.charAt(i7);
                if (cCharAt >= length || iArr[cCharAt] == 0) {
                    if (i8 >= cArrEmptyAndGetCurrentSegment.length) {
                        cArrEmptyAndGetCurrentSegment = textBuffer.finishCurrentSegment();
                        i8 = 0;
                    }
                    int i9 = i8 + 1;
                    cArrEmptyAndGetCurrentSegment[i8] = cCharAt;
                    i7++;
                    if (i7 >= length2) {
                        i8 = i9;
                        break loop0;
                    }
                    i8 = i9;
                }
            }
            int i10 = i7 + 1;
            char cCharAt2 = str.charAt(i7);
            int i11 = iArr[cCharAt2];
            int i_appendNumericEscape = i11 < 0 ? _appendNumericEscape(cCharAt2, this._quoteBuffer) : _appendNamedEscape(i11, this._quoteBuffer);
            int i12 = i8 + i_appendNumericEscape;
            if (i12 > cArrEmptyAndGetCurrentSegment.length) {
                int length3 = cArrEmptyAndGetCurrentSegment.length - i8;
                if (length3 > 0) {
                    System.arraycopy(this._quoteBuffer, 0, cArrEmptyAndGetCurrentSegment, i8, length3);
                }
                cArrEmptyAndGetCurrentSegment = textBuffer.finishCurrentSegment();
                int i13 = i_appendNumericEscape - length3;
                System.arraycopy(this._quoteBuffer, length3, cArrEmptyAndGetCurrentSegment, 0, i13);
                i8 = i13;
            } else {
                System.arraycopy(this._quoteBuffer, 0, cArrEmptyAndGetCurrentSegment, i8, i_appendNumericEscape);
                i8 = i12;
            }
            i7 = i10;
        }
        textBuffer.setCurrentLength(i8);
        return textBuffer.contentsAsArray();
    }

    public byte[] quoteAsUTF8(String str) {
        int i7;
        int i8;
        int i9;
        ByteArrayBuilder byteArrayBuilder = this._byteBuilder;
        if (byteArrayBuilder == null) {
            byteArrayBuilder = new ByteArrayBuilder((BufferRecycler) null);
            this._byteBuilder = byteArrayBuilder;
        }
        int length = str.length();
        byte[] bArrResetAndGetFirstSegment = byteArrayBuilder.resetAndGetFirstSegment();
        int i10 = 0;
        int i_appendByteEscape = 0;
        loop0: while (i10 < length) {
            int[] iArr = CharTypes.get7BitOutputEscapes();
            while (true) {
                char cCharAt = str.charAt(i10);
                if (cCharAt > 127 || iArr[cCharAt] != 0) {
                    break;
                }
                if (i_appendByteEscape >= bArrResetAndGetFirstSegment.length) {
                    bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                    i_appendByteEscape = 0;
                }
                int i11 = i_appendByteEscape + 1;
                bArrResetAndGetFirstSegment[i_appendByteEscape] = (byte) cCharAt;
                i10++;
                if (i10 >= length) {
                    i_appendByteEscape = i11;
                    break loop0;
                }
                i_appendByteEscape = i11;
            }
            if (i_appendByteEscape >= bArrResetAndGetFirstSegment.length) {
                bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                i_appendByteEscape = 0;
            }
            int i12 = i10 + 1;
            char cCharAt2 = str.charAt(i10);
            if (cCharAt2 <= 127) {
                i_appendByteEscape = _appendByteEscape(cCharAt2, iArr[cCharAt2], byteArrayBuilder, i_appendByteEscape);
                bArrResetAndGetFirstSegment = byteArrayBuilder.getCurrentSegment();
            } else {
                if (cCharAt2 <= 2047) {
                    i9 = i_appendByteEscape + 1;
                    bArrResetAndGetFirstSegment[i_appendByteEscape] = (byte) ((cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                    i8 = (cCharAt2 & '?') | 128;
                } else {
                    if (cCharAt2 < SURR1_FIRST || cCharAt2 > SURR2_LAST) {
                        int i13 = i_appendByteEscape + 1;
                        bArrResetAndGetFirstSegment[i_appendByteEscape] = (byte) ((cCharAt2 >> '\f') | 224);
                        if (i13 >= bArrResetAndGetFirstSegment.length) {
                            bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                            i13 = 0;
                        }
                        bArrResetAndGetFirstSegment[i13] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                        i7 = i13 + 1;
                        i8 = (cCharAt2 & '?') | 128;
                    } else {
                        if (cCharAt2 > SURR1_LAST) {
                            _throwIllegalSurrogate(cCharAt2);
                        }
                        if (i12 >= length) {
                            _throwIllegalSurrogate(cCharAt2);
                        }
                        int i14 = i10 + 2;
                        int i_convertSurrogate = _convertSurrogate(cCharAt2, str.charAt(i12));
                        if (i_convertSurrogate > 1114111) {
                            _throwIllegalSurrogate(i_convertSurrogate);
                        }
                        int i15 = i_appendByteEscape + 1;
                        bArrResetAndGetFirstSegment[i_appendByteEscape] = (byte) ((i_convertSurrogate >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        if (i15 >= bArrResetAndGetFirstSegment.length) {
                            bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                            i15 = 0;
                        }
                        int i16 = i15 + 1;
                        bArrResetAndGetFirstSegment[i15] = (byte) (((i_convertSurrogate >> 12) & 63) | 128);
                        if (i16 >= bArrResetAndGetFirstSegment.length) {
                            bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                            i16 = 0;
                        }
                        int i17 = i16 + 1;
                        bArrResetAndGetFirstSegment[i16] = (byte) (((i_convertSurrogate >> 6) & 63) | 128);
                        i8 = (i_convertSurrogate & 63) | 128;
                        i7 = i17;
                        i12 = i14;
                    }
                    i9 = i7;
                }
                if (i9 >= bArrResetAndGetFirstSegment.length) {
                    bArrResetAndGetFirstSegment = byteArrayBuilder.finishCurrentSegment();
                    i9 = 0;
                }
                bArrResetAndGetFirstSegment[i9] = (byte) i8;
                i_appendByteEscape = i9 + 1;
            }
            i10 = i12;
        }
        return this._byteBuilder.completeAndCoalesce(i_appendByteEscape);
    }
}
