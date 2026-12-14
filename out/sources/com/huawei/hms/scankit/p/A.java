package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: loaded from: classes5.dex */
public class A extends AbstractC0642v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f43954b = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f43955c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f43956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f43957e;

    public A(com.huawei.hms.scankit.aiscan.common.m mVar) {
        super(mVar);
        this.f43956d = f43954b;
        this.f43957e = new int[32];
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0642v
    public C0650x a(int i7, C0650x c0650x) throws C0546a {
        com.huawei.hms.scankit.aiscan.common.m mVarC = c();
        int iC = mVarC.c();
        if (c0650x == null || c0650x.d() < iC) {
            c0650x = new C0650x(iC);
        } else {
            c0650x.a();
        }
        a(iC);
        byte[] bArrA = mVarC.a(i7, this.f43956d);
        int[] iArr = this.f43957e;
        for (int i8 = 0; i8 < iC; i8++) {
            int i9 = (bArrA[i8] & 255) >> 3;
            iArr[i9] = iArr[i9] + 1;
        }
        int iA = a(iArr, false);
        if (iC < 3) {
            for (int i10 = 0; i10 < iC; i10++) {
                if ((bArrA[i10] & 255) < iA) {
                    c0650x.d(i10);
                }
            }
        } else {
            int i11 = 1;
            int i12 = bArrA[0] & 255;
            int i13 = bArrA[1] & 255;
            while (i11 < iC - 1) {
                int i14 = i11 + 1;
                int i15 = bArrA[i14] & 255;
                if ((((i13 * 4) - i12) - i15) / 2 < iA) {
                    c0650x.d(i11);
                }
                i12 = i13;
                i11 = i14;
                i13 = i15;
            }
        }
        return c0650x;
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0642v
    public C0654y a() throws C0546a {
        com.huawei.hms.scankit.aiscan.common.m mVarC = c();
        int iC = mVarC.c();
        int iA = mVarC.a();
        a(iC);
        int[] iArr = this.f43957e;
        for (int i7 = 1; i7 < 5; i7++) {
            byte[] bArrA = mVarC.a((iA * i7) / 5, this.f43956d);
            int i8 = (iC * 4) / 5;
            for (int i9 = iC / 5; i9 < i8; i9++) {
                int i10 = (bArrA[i9] & 255) >> 3;
                iArr[i10] = iArr[i10] + 1;
            }
        }
        int iA2 = a(iArr, true);
        byte[] bArrB = mVarC.b();
        int i11 = (iC + 31) / 32;
        int[] iArr2 = new int[i11 * iA];
        for (int i12 = 0; i12 < iA; i12++) {
            int i13 = i12 * iC;
            for (int i14 = 0; i14 < iC; i14++) {
                if ((bArrB[i13 + i14] & 255) < iA2) {
                    int i15 = (i12 * i11) + (i14 >> 5);
                    iArr2[i15] = iArr2[i15] | (1 << (i14 & 31));
                }
            }
        }
        return new C0654y(iC, iA, i11, iArr2);
    }

    @Override // com.huawei.hms.scankit.p.AbstractC0642v
    public AbstractC0642v a(com.huawei.hms.scankit.aiscan.common.m mVar) {
        return new A(mVar);
    }

    private void a(int i7) {
        if (this.f43956d.length < i7) {
            this.f43956d = new byte[i7];
        }
        for (int i8 = 0; i8 < 32; i8++) {
            this.f43957e[i8] = 0;
        }
    }

    private static int a(int[] iArr, boolean z6) throws C0546a {
        int length = iArr.length;
        boolean z7 = false;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            if (i11 > i7) {
                i9 = i10;
                i7 = i11;
            }
            if (i11 > i8) {
                i8 = i11;
            }
        }
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = i14 - i9;
            int i16 = iArr[i14] * i15 * i15;
            if (i16 > i13) {
                i12 = i14;
                i13 = i16;
            }
        }
        if (i9 <= i12) {
            int i17 = i9;
            i9 = i12;
            i12 = i17;
        }
        int i18 = i9 - i12;
        if (i18 <= length / 16) {
            throw C0546a.a();
        }
        int i19 = i9 - 1;
        int i20 = -1;
        int i21 = i19;
        while (i19 > i12) {
            int i22 = i19 - i12;
            int i23 = i22 * i22 * (i9 - i19) * (i8 - iArr[i19]);
            if (i23 > i20) {
                i21 = i19;
                i20 = i23;
            }
            i19--;
        }
        if (z6) {
            if (i21 < 10 && i20 < 100000 && i18 < 10) {
                z7 = true;
            }
            _a.f44305p = z7;
        }
        return i21 << 3;
    }
}
