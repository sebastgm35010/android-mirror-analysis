package com.google.android.libraries.navigation.internal.aex;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f18955a = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f18956b = new byte[0];

    public static void a(byte[] bArr, int i7, int i8) {
        com.google.android.libraries.navigation.internal.aew.a.b(bArr.length, i7, i8);
    }

    public static void b(byte[] bArr, int i7, int i8, y yVar, byte[] bArr2) {
        int i9 = i8 - i7;
        if (i9 >= 16) {
            if (bArr2 == null) {
                bArr2 = Arrays.copyOf(bArr, i8);
            }
            int i10 = (i7 + i8) >>> 1;
            b(bArr2, i7, i10, yVar, bArr);
            b(bArr2, i10, i8, yVar, bArr);
            if (yVar.a(bArr2[i10 - 1], bArr2[i10]) <= 0) {
                System.arraycopy(bArr2, i7, bArr, i7, i9);
                return;
            }
            int i11 = i7;
            int i12 = i10;
            while (i7 < i8) {
                if (i12 >= i8 || (i11 < i10 && yVar.a(bArr2[i11], bArr2[i12]) <= 0)) {
                    bArr[i7] = bArr2[i11];
                    i11++;
                } else {
                    bArr[i7] = bArr2[i12];
                    i12++;
                }
                i7++;
            }
            return;
        }
        int i13 = i7;
        while (true) {
            int i14 = i13 + 1;
            if (i14 >= i8) {
                return;
            }
            byte b7 = bArr[i14];
            byte b8 = bArr[i13];
            int i15 = i14;
            while (yVar.a(b7, b8) < 0) {
                bArr[i15] = b8;
                int i16 = i15 - 1;
                if (i7 == i16) {
                    i15 = i16;
                    break;
                } else {
                    byte b9 = bArr[i15 - 2];
                    i15 = i16;
                    b8 = b9;
                }
            }
            bArr[i15] = b7;
            i13 = i14;
        }
    }

    public static void c(byte[] bArr, int i7, y yVar) {
        b(bArr, 0, i7, yVar, null);
    }

    public static void d(byte[] bArr, int i7) {
        Arrays.sort(bArr, 0, i7);
    }
}
