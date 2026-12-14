package org.apache.mina.util;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.common.primitives.UnsignedBytes;
import java.security.InvalidParameterException;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes8.dex */
public class Base64 {
    static final int BASELENGTH = 255;
    static final int CHUNK_SIZE = 76;
    static final int EIGHTBIT = 8;
    static final int FOURBYTE = 4;
    static final int LOOKUPLENGTH = 64;
    static final byte PAD = 61;
    static final int SIGN = -128;
    static final int SIXTEENBIT = 16;
    static final int TWENTYFOURBITGROUP = 24;
    static final byte[] CHUNK_SEPARATOR = HttpProxyConstants.CRLF.getBytes();
    private static byte[] base64Alphabet = new byte[255];
    private static byte[] lookUpBase64Alphabet = new byte[64];

    static {
        int i7 = 0;
        for (int i8 = 0; i8 < 255; i8++) {
            base64Alphabet[i8] = -1;
        }
        for (int i9 = 90; i9 >= 65; i9--) {
            base64Alphabet[i9] = (byte) (i9 - 65);
        }
        for (int i10 = 122; i10 >= 97; i10--) {
            base64Alphabet[i10] = (byte) (i10 - 71);
        }
        for (int i11 = 57; i11 >= 48; i11--) {
            base64Alphabet[i11] = (byte) (i11 + 4);
        }
        byte[] bArr = base64Alphabet;
        bArr[43] = 62;
        bArr[47] = 63;
        for (int i12 = 0; i12 <= 25; i12++) {
            lookUpBase64Alphabet[i12] = (byte) (i12 + 65);
        }
        int i13 = 26;
        int i14 = 0;
        while (i13 <= 51) {
            lookUpBase64Alphabet[i13] = (byte) (i14 + 97);
            i13++;
            i14++;
        }
        int i15 = 52;
        while (i15 <= 61) {
            lookUpBase64Alphabet[i15] = (byte) (i7 + 48);
            i15++;
            i7++;
        }
        byte[] bArr2 = lookUpBase64Alphabet;
        bArr2[62] = 43;
        bArr2[63] = 47;
    }

    public static byte[] decodeBase64(byte[] bArr) {
        byte[] bArrDiscardNonBase64 = discardNonBase64(bArr);
        if (bArrDiscardNonBase64.length == 0) {
            return new byte[0];
        }
        int length = bArrDiscardNonBase64.length / 4;
        int length2 = bArrDiscardNonBase64.length;
        while (bArrDiscardNonBase64[length2 - 1] == 61) {
            length2--;
            if (length2 == 0) {
                return new byte[0];
            }
        }
        byte[] bArr2 = new byte[length2 - length];
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = i8 * 4;
            byte b7 = bArrDiscardNonBase64[i9 + 2];
            byte b8 = bArrDiscardNonBase64[i9 + 3];
            byte[] bArr3 = base64Alphabet;
            byte b9 = bArr3[bArrDiscardNonBase64[i9]];
            byte b10 = bArr3[bArrDiscardNonBase64[i9 + 1]];
            if (b7 != 61 && b8 != 61) {
                byte b11 = bArr3[b7];
                byte b12 = bArr3[b8];
                bArr2[i7] = (byte) ((b9 << 2) | (b10 >> 4));
                bArr2[i7 + 1] = (byte) (((b10 & 15) << 4) | ((b11 >> 2) & 15));
                bArr2[i7 + 2] = (byte) ((b11 << 6) | b12);
            } else if (b7 == 61) {
                bArr2[i7] = (byte) ((b10 >> 4) | (b9 << 2));
            } else if (b8 == 61) {
                byte b13 = bArr3[b7];
                bArr2[i7] = (byte) ((b9 << 2) | (b10 >> 4));
                bArr2[i7 + 1] = (byte) (((b10 & 15) << 4) | ((b13 >> 2) & 15));
            }
            i7 += 3;
        }
        return bArr2;
    }

    static byte[] discardNonBase64(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int i7 = 0;
        for (int i8 = 0; i8 < bArr.length; i8++) {
            if (isBase64(bArr[i8])) {
                bArr2[i7] = bArr[i8];
                i7++;
            }
        }
        byte[] bArr3 = new byte[i7];
        System.arraycopy(bArr2, 0, bArr3, 0, i7);
        return bArr3;
    }

    static byte[] discardWhitespace(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int i7 = 0;
        for (byte b7 : bArr) {
            if (b7 != 9 && b7 != 10 && b7 != 13 && b7 != 32) {
                bArr2[i7] = b7;
                i7++;
            }
        }
        byte[] bArr3 = new byte[i7];
        System.arraycopy(bArr2, 0, bArr3, 0, i7);
        return bArr3;
    }

    public static byte[] encodeBase64(byte[] bArr) {
        return encodeBase64(bArr, false);
    }

    public static byte[] encodeBase64Chunked(byte[] bArr) {
        return encodeBase64(bArr, true);
    }

    public static boolean isArrayByteBase64(byte[] bArr) {
        byte[] bArrDiscardWhitespace = discardWhitespace(bArr);
        if (bArrDiscardWhitespace.length == 0) {
            return true;
        }
        for (byte b7 : bArrDiscardWhitespace) {
            if (!isBase64(b7)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isBase64(byte b7) {
        return b7 == 61 || base64Alphabet[b7] != -1;
    }

    public Object decode(Object obj) {
        if (obj instanceof byte[]) {
            return decode((byte[]) obj);
        }
        throw new InvalidParameterException("Parameter supplied to Base64 decode is not a byte[]");
    }

    public Object encode(Object obj) {
        if (obj instanceof byte[]) {
            return encode((byte[]) obj);
        }
        throw new InvalidParameterException("Parameter supplied to Base64 encode is not a byte[]");
    }

    public static byte[] encodeBase64(byte[] bArr, boolean z6) {
        int iCeil;
        int length = bArr.length * 8;
        int i7 = length % 24;
        int i8 = length / 24;
        int length2 = i7 != 0 ? (i8 + 1) * 4 : i8 * 4;
        if (z6) {
            byte[] bArr2 = CHUNK_SEPARATOR;
            iCeil = bArr2.length == 0 ? 0 : (int) Math.ceil(length2 / 76.0f);
            length2 += bArr2.length * iCeil;
        } else {
            iCeil = 0;
        }
        byte[] bArr3 = new byte[length2];
        int i9 = 0;
        int length3 = 0;
        int i10 = 0;
        int length4 = 76;
        while (i9 < i8) {
            int i11 = i9 * 3;
            byte b7 = bArr[i11];
            byte b8 = bArr[i11 + 1];
            byte b9 = bArr[i11 + 2];
            byte b10 = (byte) (b8 & 15);
            byte b11 = (byte) (b7 & 3);
            int i12 = b7 & UnsignedBytes.MAX_POWER_OF_TWO;
            int i13 = b7 >> 2;
            if (i12 != 0) {
                i13 ^= PsExtractor.AUDIO_STREAM;
            }
            byte b12 = (byte) i13;
            int i14 = b8 & UnsignedBytes.MAX_POWER_OF_TWO;
            int i15 = b8 >> 4;
            if (i14 != 0) {
                i15 ^= PsExtractor.VIDEO_STREAM_MASK;
            }
            byte b13 = (byte) i15;
            int i16 = b9 >> 6;
            if ((b9 & UnsignedBytes.MAX_POWER_OF_TWO) != 0) {
                i16 ^= 252;
            }
            byte b14 = (byte) i16;
            byte[] bArr4 = lookUpBase64Alphabet;
            bArr3[length3] = bArr4[b12];
            bArr3[length3 + 1] = bArr4[(b11 << 4) | b13];
            bArr3[length3 + 2] = bArr4[(b10 << 2) | b14];
            bArr3[length3 + 3] = bArr4[b9 & 63];
            length3 += 4;
            if (z6 && length3 == length4) {
                byte[] bArr5 = CHUNK_SEPARATOR;
                System.arraycopy(bArr5, 0, bArr3, length3, bArr5.length);
                int i17 = i10 + 1;
                length4 = (bArr5.length * i17) + ((i10 + 2) * 76);
                length3 += bArr5.length;
                i10 = i17;
            }
            i9++;
        }
        int i18 = i9 * 3;
        if (i7 == 8) {
            byte b15 = bArr[i18];
            byte b16 = (byte) (b15 & 3);
            int i19 = b15 & UnsignedBytes.MAX_POWER_OF_TWO;
            int i20 = b15 >> 2;
            if (i19 != 0) {
                i20 ^= PsExtractor.AUDIO_STREAM;
            }
            byte b17 = (byte) i20;
            byte[] bArr6 = lookUpBase64Alphabet;
            bArr3[length3] = bArr6[b17];
            bArr3[length3 + 1] = bArr6[b16 << 4];
            bArr3[length3 + 2] = PAD;
            bArr3[length3 + 3] = PAD;
        } else if (i7 == 16) {
            byte b18 = bArr[i18];
            byte b19 = bArr[i18 + 1];
            byte b20 = (byte) (b19 & 15);
            byte b21 = (byte) (b18 & 3);
            int i21 = b18 & UnsignedBytes.MAX_POWER_OF_TWO;
            int i22 = b18 >> 2;
            if (i21 != 0) {
                i22 ^= PsExtractor.AUDIO_STREAM;
            }
            byte b22 = (byte) i22;
            int i23 = b19 & UnsignedBytes.MAX_POWER_OF_TWO;
            int i24 = b19 >> 4;
            if (i23 != 0) {
                i24 ^= PsExtractor.VIDEO_STREAM_MASK;
            }
            byte b23 = (byte) i24;
            byte[] bArr7 = lookUpBase64Alphabet;
            bArr3[length3] = bArr7[b22];
            bArr3[length3 + 1] = bArr7[b23 | (b21 << 4)];
            bArr3[length3 + 2] = bArr7[b20 << 2];
            bArr3[length3 + 3] = PAD;
        }
        if (z6 && i10 < iCeil) {
            byte[] bArr8 = CHUNK_SEPARATOR;
            System.arraycopy(bArr8, 0, bArr3, length2 - bArr8.length, bArr8.length);
        }
        return bArr3;
    }

    public byte[] decode(byte[] bArr) {
        return decodeBase64(bArr);
    }

    public byte[] encode(byte[] bArr) {
        return encodeBase64(bArr, false);
    }
}
