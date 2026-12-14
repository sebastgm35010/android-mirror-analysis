package com.google.android.libraries.navigation.internal.adh;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
final class ep extends eo {
    @Override // com.google.android.libraries.navigation.internal.adh.eo
    public final int a(String str, byte[] bArr, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        char cCharAt;
        int length = str.length();
        int i12 = 0;
        while (true) {
            i9 = i7 + i8;
            if (i12 >= length || (i11 = i12 + i7) >= i9 || (cCharAt = str.charAt(i12)) >= 128) {
                break;
            }
            bArr[i11] = (byte) cCharAt;
            i12++;
        }
        if (i12 == length) {
            return i7 + length;
        }
        int i13 = i7 + i12;
        while (i12 < length) {
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 128 && i13 < i9) {
                bArr[i13] = (byte) cCharAt2;
                i13++;
            } else if (cCharAt2 < 2048 && i13 <= i9 - 2) {
                bArr[i13] = (byte) ((cCharAt2 >>> 6) | 960);
                bArr[i13 + 1] = (byte) ((cCharAt2 & '?') | 128);
                i13 += 2;
            } else {
                if ((cCharAt2 >= 55296 && cCharAt2 <= 57343) || i13 > i9 - 3) {
                    if (i13 > i9 - 4) {
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343 && ((i10 = i12 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i10)))) {
                            throw new eq(i12, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i13);
                    }
                    int i14 = i12 + 1;
                    if (i14 != str.length()) {
                        char cCharAt3 = str.charAt(i14);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i13] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            int i15 = i13 + 3;
                            bArr[i13 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            bArr[i13 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i13 += 4;
                            bArr[i15] = (byte) ((codePoint & 63) | 128);
                            i12 = i14;
                        } else {
                            i12 = i14;
                        }
                    }
                    throw new eq(i12 - 1, length);
                }
                int i16 = i13 + 1;
                int i17 = i13 + 2;
                bArr[i13] = (byte) ((cCharAt2 >>> '\f') | 480);
                i13 += 3;
                bArr[i16] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                bArr[i17] = (byte) ((cCharAt2 & '?') | 128);
            }
            i12++;
        }
        return i13;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.eo
    public final String b(byte[] bArr, int i7, int i8) throws cc {
        int i9;
        int length = bArr.length;
        if ((((length - i7) - i8) | i7 | i8) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i7), Integer.valueOf(i8)));
        }
        int i10 = i7 + i8;
        char[] cArr = new char[i8];
        int i11 = 0;
        while (i7 < i10) {
            byte b7 = bArr[i7];
            if (!en.e(b7)) {
                break;
            }
            i7++;
            en.b(b7, cArr, i11);
            i11++;
        }
        int i12 = i11;
        while (i7 < i10) {
            int i13 = i7 + 1;
            byte b8 = bArr[i7];
            if (en.e(b8)) {
                en.b(b8, cArr, i12);
                i12++;
                i7 = i13;
                while (i7 < i10) {
                    byte b9 = bArr[i7];
                    if (!en.e(b9)) {
                        break;
                    }
                    i7++;
                    en.b(b9, cArr, i12);
                    i12++;
                }
            } else {
                if (en.g(b8)) {
                    if (i13 >= i10) {
                        throw new cc("Protocol message had invalid UTF-8.");
                    }
                    i9 = i12 + 1;
                    i7 += 2;
                    en.d(b8, bArr[i13], cArr, i12);
                } else if (en.f(b8)) {
                    if (i13 >= i10 - 1) {
                        throw new cc("Protocol message had invalid UTF-8.");
                    }
                    i9 = i12 + 1;
                    int i14 = i7 + 2;
                    i7 += 3;
                    en.c(b8, bArr[i13], bArr[i14], cArr, i12);
                } else {
                    if (i13 >= i10 - 2) {
                        throw new cc("Protocol message had invalid UTF-8.");
                    }
                    byte b10 = bArr[i13];
                    int i15 = i7 + 3;
                    byte b11 = bArr[i7 + 2];
                    i7 += 4;
                    en.a(b8, b10, b11, bArr[i15], cArr, i12);
                    i12 += 2;
                }
                i12 = i9;
            }
        }
        return new String(cArr, 0, i12);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.eo
    public final String c(ByteBuffer byteBuffer, int i7, int i8) throws cc {
        return eo.d(byteBuffer, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.eo
    public final int e(byte[] bArr, int i7, int i8) {
        while (i7 < i8 && bArr[i7] >= 0) {
            i7++;
        }
        if (i7 >= i8) {
            return 0;
        }
        while (i7 < i8) {
            int i9 = i7 + 1;
            byte b7 = bArr[i7];
            if (b7 < 0) {
                if (b7 < -32) {
                    if (i9 >= i8) {
                        return b7;
                    }
                    if (b7 >= -62) {
                        i7 += 2;
                        if (bArr[i9] > -65) {
                        }
                    }
                    return -1;
                }
                if (b7 >= -16) {
                    if (i9 >= i8 - 2) {
                        return er.f(bArr, i9, i8);
                    }
                    int i10 = i7 + 2;
                    byte b8 = bArr[i9];
                    if (b8 <= -65 && (((b7 << 28) + (b8 + 112)) >> 30) == 0) {
                        int i11 = i7 + 3;
                        if (bArr[i10] <= -65) {
                            i7 += 4;
                            if (bArr[i11] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i9 >= i8 - 1) {
                    return er.f(bArr, i9, i8);
                }
                int i12 = i7 + 2;
                byte b9 = bArr[i9];
                if (b9 <= -65 && ((b7 != -32 || b9 >= -96) && (b7 != -19 || b9 < -96))) {
                    i7 += 3;
                    if (bArr[i12] > -65) {
                    }
                }
                return -1;
            }
            i7 = i9;
        }
        return 0;
    }
}
