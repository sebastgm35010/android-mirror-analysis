package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: loaded from: classes5.dex */
public final class U extends AbstractC0572da {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f44230h = new int[4];

    private int b(C0650x c0650x, int[] iArr, int i7, int[][] iArr2) throws C0546a {
        Y.a(c0650x, i7, iArr);
        int length = iArr2.length;
        float f7 = 0.43f;
        int i8 = -1;
        for (int i9 = 0; i9 < length; i9++) {
            float fA = Y.a(iArr, iArr2[i9], 0.7f);
            if (fA < f7) {
                i8 = i9;
                f7 = fA;
            }
        }
        if (i8 >= 0) {
            return i8;
        }
        throw C0546a.a();
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    public boolean a(int i7, int i8, C0650x c0650x) {
        return c0650x.a(i8, ((int) (((double) (i8 - i7)) * 1.5d)) + i8, false, true);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    protected int a(C0650x c0650x, int[] iArr, StringBuilder sb) throws C0546a {
        int[] iArr2 = this.f44230h;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iD = c0650x.d();
        int i7 = iArr[1];
        for (int i8 = 0; i8 < 4 && i7 < iD; i8++) {
            sb.append((char) (b(c0650x, iArr2, i7, AbstractC0572da.f44347d) + 48));
            for (int i9 : iArr2) {
                i7 += i9;
            }
        }
        int i10 = AbstractC0572da.a(c0650x, i7, true, AbstractC0572da.f44345b)[1];
        for (int i11 = 0; i11 < 4 && i10 < iD; i11++) {
            sb.append((char) (b(c0650x, iArr2, i10, AbstractC0572da.f44347d) + 48));
            for (int i12 : iArr2) {
                i10 += i12;
            }
        }
        return i10;
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    BarcodeFormat a() {
        return BarcodeFormat.EAN_8;
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0572da
    boolean a(int[] iArr, int[] iArr2) throws C0546a {
        int i7 = iArr[1];
        int i8 = iArr[0];
        double d7 = ((double) (i7 - i8)) / 3.0d;
        int i9 = iArr2[1];
        int i10 = iArr2[0];
        return ((double) Math.abs(((int) Math.round(((double) (i9 - i8)) / (((double) ((i9 - i10) + (i7 - i8))) / 6.0d))) + (-67))) <= 6.7d && Math.abs(1.0d - (d7 / (((double) (i9 - i10)) / 3.0d))) < 0.2d;
    }
}
