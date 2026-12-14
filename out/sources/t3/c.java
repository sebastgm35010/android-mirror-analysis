package t3;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f60215a = {'m', 'L', 'V', '6', 'J', '0', '=', 'u', 'A', 'p', 'H', '7', 'g', 'D', 'z', 't', 'w', 'a', 'K', 'l', 'Z', '5', '/', 'U', 'Q', 'X', 'q', 'j', 'f', 'P', 'S', 'h', 'R', 'o', 'G', 'i', 'B', 'n', 'Y', 'y', '9', 'c', 'b', '2', 'F', 'C', '8', '1', 'E', '3', 'k', 'd', '4', 'v', 'M', 'e', 'O', '+', 's', 'I', 'T', 'x', 'N', 'r', 'W'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f60216b = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 57, 0, 0, 0, 22, 5, 47, 43, 49, 52, 21, 3, 11, 46, 40, 0, 0, 0, 6, 0, 0, 0, 8, 36, 45, 13, 48, 44, 34, 10, 59, 4, 18, 1, 54, 62, 56, Ascii.GS, 24, 32, 30, 60, 23, 2, SignedBytes.MAX_POWER_OF_TWO, 25, 38, 20, 0, 0, 0, 0, 0, 0, 17, 42, 41, 51, 55, 28, 12, 31, 35, Ascii.ESC, 50, 19, 0, 37, 33, 9, Ascii.SUB, 63, 58, 15, 7, 53, 16, 61, 39, 14, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    public static byte[] a(byte[] bArr) {
        if (bArr == null || bArr.length % 4 != 0) {
            return new byte[0];
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8 += 4) {
            byte[] bArr3 = f60216b;
            byte b7 = bArr3[bArr[i8]];
            byte b8 = bArr3[bArr[i8 + 1]];
            byte b9 = bArr3[bArr[i8 + 2]];
            byte b10 = bArr3[bArr[i8 + 3]];
            int i9 = i7 + 1;
            bArr2[i7] = (byte) (((b7 << 2) | (b8 >> 4)) ^ 102);
            if (b9 != 64) {
                int i10 = i7 + 2;
                bArr2[i9] = (byte) (((b8 & 15) << 4) | (b9 >> 2));
                if (b10 != 64) {
                    i7 += 3;
                    bArr2[i10] = (byte) (b10 | ((b9 & 3) << 6));
                } else {
                    i7 = i10;
                }
            } else {
                i7 = i9;
            }
        }
        byte[] bArr4 = new byte[i7];
        System.arraycopy(bArr2, 0, bArr4, 0, i7);
        return bArr4;
    }

    public static byte[] b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        int length = bArr.length;
        int i7 = length % 3;
        int i8 = (i7 == 0 ? 0 : 4) + ((length / 3) * 4);
        char[] cArr = new char[i8];
        Arrays.fill(cArr, 0, i8, (char) 0);
        int i9 = 0;
        while (true) {
            if (!(i9 <= length + (-3)) || !(length >= 3)) {
                break;
            }
            byte b7 = bArr[i9];
            byte b8 = bArr[i9 + 1];
            byte b9 = bArr[i9 + 2];
            int i10 = (i9 / 3) * 4;
            char[] cArr2 = f60215a;
            int i11 = b7 ^ 102;
            cArr[i10] = cArr2[(i11 & 252) >> 2];
            cArr[i10 + 1] = cArr2[((i11 & 3) << 4) | ((b8 & 240) >> 4)];
            cArr[i10 + 2] = cArr2[((b8 & 15) << 2) | ((b9 & 192) >> 6)];
            cArr[i10 + 3] = cArr2[b9 & 63];
            i9 += 3;
        }
        if (i7 == 1) {
            byte b10 = bArr[i9];
            int i12 = (i9 / 3) * 4;
            char[] cArr3 = f60215a;
            int i13 = b10 ^ 102;
            cArr[i12] = cArr3[(i13 & 252) >> 2];
            cArr[i12 + 1] = cArr3[(i13 & 3) << 4];
            cArr[i12 + 2] = cArr3[64];
            cArr[i12 + 3] = cArr3[64];
        } else if (i7 == 2) {
            byte b11 = bArr[i9];
            byte b12 = bArr[i9 + 1];
            int i14 = (i9 / 3) * 4;
            char[] cArr4 = f60215a;
            int i15 = b11 ^ 102;
            cArr[i14] = cArr4[(i15 & 252) >> 2];
            cArr[i14 + 1] = cArr4[((i15 & 3) << 4) | ((b12 & 240) >> 4)];
            cArr[i14 + 2] = cArr4[(b12 & 15) << 2];
            cArr[i14 + 3] = cArr4[64];
        }
        return new String(cArr).getBytes();
    }
}
