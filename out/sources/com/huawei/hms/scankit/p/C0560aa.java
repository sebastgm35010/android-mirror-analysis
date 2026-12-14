package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0560aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f44312a = new int[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringBuilder f44313b = new StringBuilder();

    C0560aa() {
    }

    com.huawei.hms.scankit.aiscan.common.x a(int i7, C0650x c0650x, int[] iArr) throws C0546a {
        StringBuilder sb = this.f44313b;
        sb.setLength(0);
        float f7 = i7;
        return new com.huawei.hms.scankit.aiscan.common.x(sb.toString(), null, new com.huawei.hms.scankit.aiscan.common.z[]{new com.huawei.hms.scankit.aiscan.common.z((iArr[0] + iArr[1]) / 2.0f, f7), new com.huawei.hms.scankit.aiscan.common.z(a(c0650x, iArr, sb), f7)}, BarcodeFormat.UPC_EAN_EXTENSION);
    }

    private int a(C0650x c0650x, int[] iArr, StringBuilder sb) throws C0546a {
        int[] iArr2 = this.f44312a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iD = c0650x.d();
        int iC = iArr[1];
        int i7 = 0;
        for (int i8 = 0; i8 < 2 && iC < iD; i8++) {
            int iA = AbstractC0572da.a(c0650x, iArr2, iC, AbstractC0572da.f44348e);
            sb.append((char) ((iA % 10) + 48));
            for (int i9 : iArr2) {
                iC += i9;
            }
            if (iA >= 10) {
                i7 |= 1 << (1 - i8);
            }
            if (i8 != 1) {
                iC = c0650x.c(c0650x.b(iC));
            }
        }
        if (sb.length() == 2) {
            try {
                if (Integer.parseInt(sb.toString()) % 4 == i7) {
                    return iC;
                }
                throw C0546a.a();
            } catch (NumberFormatException unused) {
                throw C0546a.a();
            }
        }
        throw C0546a.a();
    }
}
