package okio;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f59201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f59202b;

    static {
        i.a aVar = i.f59222i0;
        f59201a = aVar.d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").s();
        f59202b = aVar.d("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").s();
    }

    public static final byte[] a(String decodeBase64ToArray) {
        int i7;
        char cCharAt;
        Intrinsics.j(decodeBase64ToArray, "$this$decodeBase64ToArray");
        int length = decodeBase64ToArray.length();
        while (length > 0 && ((cCharAt = decodeBase64ToArray.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i8 = (int) ((((long) length) * 6) / 8);
        byte[] bArr = new byte[i8];
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt2 = decodeBase64ToArray.charAt(i12);
            if ('A' <= cCharAt2 && 'Z' >= cCharAt2) {
                i7 = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && 'z' >= cCharAt2) {
                i7 = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && '9' >= cCharAt2) {
                i7 = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i7 = 62;
            } else {
                if (cCharAt2 == '/' || cCharAt2 == '_') {
                    i7 = 63;
                } else if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                    return null;
                }
            }
            i10 = (i10 << 6) | i7;
            i9++;
            if (i9 % 4 == 0) {
                bArr[i11] = (byte) (i10 >> 16);
                int i13 = i11 + 2;
                bArr[i11 + 1] = (byte) (i10 >> 8);
                i11 += 3;
                bArr[i13] = (byte) i10;
            }
        }
        int i14 = i9 % 4;
        if (i14 == 1) {
            return null;
        }
        if (i14 == 2) {
            bArr[i11] = (byte) ((i10 << 12) >> 16);
            i11++;
        } else if (i14 == 3) {
            int i15 = i10 << 6;
            int i16 = i11 + 1;
            bArr[i11] = (byte) (i15 >> 16);
            i11 += 2;
            bArr[i16] = (byte) (i15 >> 8);
        }
        if (i11 == i8) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
        Intrinsics.i(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        return bArrCopyOf;
    }

    public static final String b(byte[] encodeBase64, byte[] map) {
        Intrinsics.j(encodeBase64, "$this$encodeBase64");
        Intrinsics.j(map, "map");
        byte[] bArr = new byte[((encodeBase64.length + 2) / 3) * 4];
        int length = encodeBase64.length - (encodeBase64.length % 3);
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            byte b7 = encodeBase64[i7];
            int i9 = i7 + 2;
            byte b8 = encodeBase64[i7 + 1];
            i7 += 3;
            byte b9 = encodeBase64[i9];
            bArr[i8] = map[(b7 & 255) >> 2];
            bArr[i8 + 1] = map[((b7 & 3) << 4) | ((b8 & 255) >> 4)];
            int i10 = i8 + 3;
            bArr[i8 + 2] = map[((b8 & 15) << 2) | ((b9 & 255) >> 6)];
            i8 += 4;
            bArr[i10] = map[b9 & 63];
        }
        int length2 = encodeBase64.length - length;
        if (length2 == 1) {
            byte b10 = encodeBase64[i7];
            bArr[i8] = map[(b10 & 255) >> 2];
            bArr[i8 + 1] = map[(b10 & 3) << 4];
            byte b11 = (byte) 61;
            bArr[i8 + 2] = b11;
            bArr[i8 + 3] = b11;
        } else if (length2 == 2) {
            int i11 = i7 + 1;
            byte b12 = encodeBase64[i7];
            byte b13 = encodeBase64[i11];
            bArr[i8] = map[(b12 & 255) >> 2];
            bArr[i8 + 1] = map[((b12 & 3) << 4) | ((b13 & 255) >> 4)];
            bArr[i8 + 2] = map[(b13 & 15) << 2];
            bArr[i8 + 3] = (byte) 61;
        }
        return b.b(bArr);
    }

    public static /* synthetic */ String c(byte[] bArr, byte[] bArr2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            bArr2 = f59201a;
        }
        return b(bArr, bArr2);
    }
}
