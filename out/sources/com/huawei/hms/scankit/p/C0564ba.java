package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0564ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f44317a = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f44318b = new int[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f44319c = new StringBuilder();

    C0564ba() {
    }

    com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, int[] iArr) throws C0546a {
        StringBuilder sb = this.f44319c;
        sb.setLength(0);
        float f7 = i7;
        return new com.huawei.hms.scankit.aiscan.common.x(sb.toString(), null, new com.huawei.hms.scankit.aiscan.common.z[]{new com.huawei.hms.scankit.aiscan.common.z((iArr[0] + iArr[1]) / 2.0f, f7), new com.huawei.hms.scankit.aiscan.common.z(a(c0650x, iArr, sb), f7)}, BarcodeFormat.UPC_EAN_EXTENSION);
    }

    private int a(C0650x c0650x, int[] iArr, StringBuilder sb) throws C0546a {
        int[] iArr2 = this.f44318b;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iD = c0650x.d();
        int iC = iArr[1];
        int i7 = 0;
        for (int i8 = 0; i8 < 5 && iC < iD; i8++) {
            int iA = AbstractC0572da.a(c0650x, iArr2, iC, AbstractC0572da.f44348e);
            sb.append((char) ((iA % 10) + 48));
            for (int i9 : iArr2) {
                iC += i9;
            }
            if (iA >= 10) {
                i7 |= 1 << (4 - i8);
            }
            if (i8 != 4) {
                iC = c0650x.c(c0650x.b(iC));
            }
        }
        if (sb.length() == 5) {
            if (a(sb.toString()) == a(i7)) {
                return iC;
            }
            throw C0546a.a();
        }
        throw C0546a.a();
    }

    private static int a(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i7 = length - 2; i7 >= 0; i7 -= 2) {
            iCharAt += charSequence.charAt(i7) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i8 = length - 1; i8 >= 0; i8 -= 2) {
            iCharAt2 += charSequence.charAt(i8) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    private static int a(int i7) throws C0546a {
        for (int i8 = 0; i8 < 10; i8++) {
            if (i7 == f44317a[i8]) {
                return i8;
            }
        }
        throw C0546a.a();
    }
}
