package com.huawei.hms.scankit.aiscan.common;

import com.huawei.hms.scankit.p.C0646w;
import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;

/* JADX INFO: loaded from: classes5.dex */
public class k {
    public static int a(int i7, int i8, int i9) {
        if (i7 >= i8) {
            return i8;
        }
        return i7 <= i9 ? i9 : i7;
    }

    public static C0646w a(C0646w c0646w) {
        int iE = c0646w.e();
        int iC = c0646w.c();
        byte[] bArrD = c0646w.d();
        byte[] bArr = new byte[iE * iC];
        for (int i7 = 0; i7 < iC; i7++) {
            for (int i8 = 0; i8 < iE; i8++) {
                bArr[(((i8 * iC) + iC) - i7) - 1] = bArrD[(i7 * iE) + i8];
            }
        }
        return new C0646w(new com.huawei.hms.scankit.p.B(new r(bArr, iC, iE, 0, 0, iC, iE, false)));
    }

    public static C0646w a(C0646w c0646w, float f7) {
        if (f7 == 1.0f) {
            return c0646w;
        }
        int iC = c0646w.c();
        int iE = c0646w.e();
        int i7 = (int) (iE / f7);
        int i8 = (int) (iC / f7);
        byte[] bArrD = c0646w.d();
        int i9 = i7 * i8;
        byte[] bArr = new byte[i9];
        int i10 = 0;
        int i11 = 0;
        while (i11 < i9) {
            double dA = a(i11 % i7, i7 - 1, i10) * f7;
            double dA2 = a(i11 / i7, i8 - 1, i10) * f7;
            double dFloor = Math.floor(dA);
            int i12 = i11;
            double dFloor2 = Math.floor(dA2);
            double d7 = dA - dFloor;
            double d8 = dA2 - dFloor2;
            int i13 = iE - 1;
            int i14 = i9;
            int iA = a((int) dFloor, i13, 0);
            int i15 = iC - 1;
            int iA2 = a((int) dFloor2, i15, 0);
            int i16 = iA2 * iE;
            int i17 = iC;
            int i18 = i7;
            double d9 = 1.0d - d7;
            double d10 = 1.0d - d8;
            int i19 = iA + 1;
            byte[] bArr2 = bArr;
            int i20 = iA2 + 1;
            bArr2[i12] = (byte) (((int) ((((double) (bArrD[i16 + iA] & 255)) * d9 * d10) + (((double) (bArrD[i16 + a(i19, i13, 0)] & 255)) * d7 * d10) + (((double) (bArrD[(a(i20, i15, 0) * iE) + iA] & 255)) * d9 * d8) + (((double) (bArrD[(a(i20, i15, 0) * iE) + a(i19, i13, 0)] & 255)) * d7 * d8))) & 255);
            i11 = i12 + 1;
            i10 = 0;
            i9 = i14;
            i7 = i18;
            iC = i17;
            i8 = i8;
            bArr = bArr2;
        }
        return new C0646w(new com.huawei.hms.scankit.p.B(new r(bArr, i7, i8, 0, 0, i7, i8, false)));
    }

    public static C0646w a(boolean z6, C0646w c0646w, float f7) {
        if (f7 == 1.0f) {
            return c0646w;
        }
        int iC = c0646w.c();
        int iE = c0646w.e();
        int i7 = (int) (iE / f7);
        int i8 = (int) (iC / f7);
        return new C0646w(new com.huawei.hms.scankit.p.B(new r(LoadOpencvJNIUtil.imageResize(c0646w.d(), iC, iE, i8, i7), i7, i8, 0, 0, i7, i8, false)));
    }
}
