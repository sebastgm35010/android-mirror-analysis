package androidx.emoji2.text.flatbuffer;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class Utf8Safe extends Utf8 {

    static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int i7, int i8) {
            super("Unpaired surrogate at index " + i7 + " of " + i8);
        }
    }

    private static int computeEncodedLength(CharSequence charSequence) {
        int length = charSequence.length();
        int i7 = 0;
        while (i7 < length && charSequence.charAt(i7) < 128) {
            i7++;
        }
        int iEncodedLengthGeneral = length;
        while (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt >= 2048) {
                iEncodedLengthGeneral += encodedLengthGeneral(charSequence, i7);
                break;
            }
            iEncodedLengthGeneral += (127 - cCharAt) >>> 31;
            i7++;
        }
        if (iEncodedLengthGeneral >= length) {
            return iEncodedLengthGeneral;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iEncodedLengthGeneral) + 4294967296L));
    }

    public static String decodeUtf8Array(byte[] bArr, int i7, int i8) {
        if ((i7 | i8 | ((bArr.length - i7) - i8)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i7), Integer.valueOf(i8)));
        }
        int i9 = i7 + i8;
        char[] cArr = new char[i8];
        int i10 = 0;
        while (i7 < i9) {
            byte b7 = bArr[i7];
            if (!Utf8.DecodeUtil.isOneByte(b7)) {
                break;
            }
            i7++;
            Utf8.DecodeUtil.handleOneByte(b7, cArr, i10);
            i10++;
        }
        int i11 = i10;
        while (i7 < i9) {
            int i12 = i7 + 1;
            byte b8 = bArr[i7];
            if (Utf8.DecodeUtil.isOneByte(b8)) {
                int i13 = i11 + 1;
                Utf8.DecodeUtil.handleOneByte(b8, cArr, i11);
                while (i12 < i9) {
                    byte b9 = bArr[i12];
                    if (!Utf8.DecodeUtil.isOneByte(b9)) {
                        break;
                    }
                    i12++;
                    Utf8.DecodeUtil.handleOneByte(b9, cArr, i13);
                    i13++;
                }
                i11 = i13;
                i7 = i12;
            } else if (Utf8.DecodeUtil.isTwoBytes(b8)) {
                if (i12 >= i9) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                i7 += 2;
                Utf8.DecodeUtil.handleTwoBytes(b8, bArr[i12], cArr, i11);
                i11++;
            } else if (Utf8.DecodeUtil.isThreeBytes(b8)) {
                if (i12 >= i9 - 1) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                int i14 = i7 + 2;
                i7 += 3;
                Utf8.DecodeUtil.handleThreeBytes(b8, bArr[i12], bArr[i14], cArr, i11);
                i11++;
            } else {
                if (i12 >= i9 - 2) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                byte b10 = bArr[i12];
                int i15 = i7 + 3;
                byte b11 = bArr[i7 + 2];
                i7 += 4;
                Utf8.DecodeUtil.handleFourBytes(b8, b10, b11, bArr[i15], cArr, i11);
                i11 += 2;
            }
        }
        return new String(cArr, 0, i11);
    }

    public static String decodeUtf8Buffer(ByteBuffer byteBuffer, int i7, int i8) {
        if ((i7 | i8 | ((byteBuffer.limit() - i7) - i8)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i7), Integer.valueOf(i8)));
        }
        int i9 = i7 + i8;
        char[] cArr = new char[i8];
        int i10 = 0;
        while (i7 < i9) {
            byte b7 = byteBuffer.get(i7);
            if (!Utf8.DecodeUtil.isOneByte(b7)) {
                break;
            }
            i7++;
            Utf8.DecodeUtil.handleOneByte(b7, cArr, i10);
            i10++;
        }
        int i11 = i10;
        while (i7 < i9) {
            int i12 = i7 + 1;
            byte b8 = byteBuffer.get(i7);
            if (Utf8.DecodeUtil.isOneByte(b8)) {
                int i13 = i11 + 1;
                Utf8.DecodeUtil.handleOneByte(b8, cArr, i11);
                while (i12 < i9) {
                    byte b9 = byteBuffer.get(i12);
                    if (!Utf8.DecodeUtil.isOneByte(b9)) {
                        break;
                    }
                    i12++;
                    Utf8.DecodeUtil.handleOneByte(b9, cArr, i13);
                    i13++;
                }
                i11 = i13;
                i7 = i12;
            } else if (Utf8.DecodeUtil.isTwoBytes(b8)) {
                if (i12 >= i9) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                i7 += 2;
                Utf8.DecodeUtil.handleTwoBytes(b8, byteBuffer.get(i12), cArr, i11);
                i11++;
            } else if (Utf8.DecodeUtil.isThreeBytes(b8)) {
                if (i12 >= i9 - 1) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                int i14 = i7 + 2;
                i7 += 3;
                Utf8.DecodeUtil.handleThreeBytes(b8, byteBuffer.get(i12), byteBuffer.get(i14), cArr, i11);
                i11++;
            } else {
                if (i12 >= i9 - 2) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                byte b10 = byteBuffer.get(i12);
                int i15 = i7 + 3;
                byte b11 = byteBuffer.get(i7 + 2);
                i7 += 4;
                Utf8.DecodeUtil.handleFourBytes(b8, b10, b11, byteBuffer.get(i15), cArr, i11);
                i11 += 2;
            }
        }
        return new String(cArr, 0, i11);
    }

    private static int encodeUtf8Array(CharSequence charSequence, byte[] bArr, int i7, int i8) {
        int i9;
        int i10;
        char cCharAt;
        int length = charSequence.length();
        int i11 = i8 + i7;
        int i12 = 0;
        while (i12 < length && (i10 = i12 + i7) < i11 && (cCharAt = charSequence.charAt(i12)) < 128) {
            bArr[i10] = (byte) cCharAt;
            i12++;
        }
        if (i12 == length) {
            return i7 + length;
        }
        int i13 = i7 + i12;
        while (i12 < length) {
            char cCharAt2 = charSequence.charAt(i12);
            if (cCharAt2 < 128 && i13 < i11) {
                bArr[i13] = (byte) cCharAt2;
                i13++;
            } else if (cCharAt2 < 2048 && i13 <= i11 - 2) {
                int i14 = i13 + 1;
                bArr[i13] = (byte) ((cCharAt2 >>> 6) | 960);
                i13 += 2;
                bArr[i14] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i13 > i11 - 3) {
                    if (i13 > i11 - 4) {
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i9 = i12 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i9)))) {
                            throw new UnpairedSurrogateException(i12, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i13);
                    }
                    int i15 = i12 + 1;
                    if (i15 != charSequence.length()) {
                        char cCharAt3 = charSequence.charAt(i15);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i13] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            bArr[i13 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i16 = i13 + 3;
                            bArr[i13 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i13 += 4;
                            bArr[i16] = (byte) ((codePoint & 63) | 128);
                            i12 = i15;
                        } else {
                            i12 = i15;
                        }
                    }
                    throw new UnpairedSurrogateException(i12 - 1, length);
                }
                bArr[i13] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i17 = i13 + 2;
                bArr[i13 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i13 += 3;
                bArr[i17] = (byte) ((cCharAt2 & '?') | 128);
            }
            i12++;
        }
        return i13;
    }

    private static void encodeUtf8Buffer(CharSequence charSequence, ByteBuffer byteBuffer) {
        int length = charSequence.length();
        int iPosition = byteBuffer.position();
        int i7 = 0;
        while (i7 < length) {
            try {
                char cCharAt = charSequence.charAt(i7);
                if (cCharAt >= 128) {
                    break;
                }
                byteBuffer.put(iPosition + i7, (byte) cCharAt);
                i7++;
            } catch (IndexOutOfBoundsException unused) {
            }
        }
        if (i7 == length) {
            byteBuffer.position(iPosition + i7);
            return;
        }
        iPosition += i7;
        while (i7 < length) {
            char cCharAt2 = charSequence.charAt(i7);
            if (cCharAt2 < 128) {
                byteBuffer.put(iPosition, (byte) cCharAt2);
            } else if (cCharAt2 < 2048) {
                int i8 = iPosition + 1;
                try {
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> 6) | PsExtractor.AUDIO_STREAM));
                    byteBuffer.put(i8, (byte) ((cCharAt2 & '?') | 128));
                    iPosition = i8;
                } catch (IndexOutOfBoundsException unused2) {
                    iPosition = i8;
                }
            } else {
                if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                    int i9 = i7 + 1;
                    if (i9 != length) {
                        try {
                            char cCharAt3 = charSequence.charAt(i9);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                int i10 = iPosition + 1;
                                try {
                                    byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    int i11 = iPosition + 2;
                                    try {
                                        byteBuffer.put(i10, (byte) (((codePoint >>> 12) & 63) | 128));
                                        iPosition += 3;
                                        byteBuffer.put(i11, (byte) (((codePoint >>> 6) & 63) | 128));
                                        byteBuffer.put(iPosition, (byte) ((codePoint & 63) | 128));
                                        i7 = i9;
                                    } catch (IndexOutOfBoundsException unused3) {
                                        i7 = i9;
                                        iPosition = i11;
                                    }
                                } catch (IndexOutOfBoundsException unused4) {
                                    iPosition = i10;
                                    i7 = i9;
                                }
                            } else {
                                i7 = i9;
                            }
                        } catch (IndexOutOfBoundsException unused5) {
                        }
                        i7 = i9;
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i7) + " at index " + (byteBuffer.position() + Math.max(i7, (iPosition - byteBuffer.position()) + 1)));
                    }
                    throw new UnpairedSurrogateException(i7, length);
                }
                int i12 = iPosition + 1;
                byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> '\f') | 224));
                iPosition += 2;
                byteBuffer.put(i12, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                byteBuffer.put(iPosition, (byte) ((cCharAt2 & '?') | 128));
            }
            i7++;
            iPosition++;
        }
        byteBuffer.position(iPosition);
    }

    private static int encodedLengthGeneral(CharSequence charSequence, int i7) {
        int length = charSequence.length();
        int i8 = 0;
        while (i7 < length) {
            char cCharAt = charSequence.charAt(i7);
            if (cCharAt < 2048) {
                i8 += (127 - cCharAt) >>> 31;
            } else {
                i8 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i7) < 65536) {
                        throw new UnpairedSurrogateException(i7, length);
                    }
                    i7++;
                }
            }
            i7++;
        }
        return i8;
    }

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public String decodeUtf8(ByteBuffer byteBuffer, int i7, int i8) throws IllegalArgumentException {
        return byteBuffer.hasArray() ? decodeUtf8Array(byteBuffer.array(), byteBuffer.arrayOffset() + i7, i8) : decodeUtf8Buffer(byteBuffer, i7, i8);
    }

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public void encodeUtf8(CharSequence charSequence, ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            encodeUtf8Buffer(charSequence, byteBuffer);
        } else {
            int iArrayOffset = byteBuffer.arrayOffset();
            byteBuffer.position(encodeUtf8Array(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
        }
    }

    @Override // androidx.emoji2.text.flatbuffer.Utf8
    public int encodedLength(CharSequence charSequence) {
        return computeEncodedLength(charSequence);
    }
}
