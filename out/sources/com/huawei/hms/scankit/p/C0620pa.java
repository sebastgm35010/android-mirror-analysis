package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.pa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0620pa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0624qa f44528a = C0624qa.f44534a;

    public int a(int[] iArr, int i7, int[] iArr2) throws C0546a {
        C0627ra c0627ra = new C0627ra(this.f44528a, iArr);
        int[] iArr3 = new int[i7];
        boolean z6 = false;
        for (int i8 = i7; i8 > 0; i8--) {
            int iA = c0627ra.a(this.f44528a.a(i8));
            iArr3[i7 - i8] = iA;
            if (iA != 0) {
                z6 = true;
            }
        }
        if (!z6) {
            return 0;
        }
        C0627ra c0627raA = this.f44528a.a();
        if (iArr2 != null) {
            for (int i9 : iArr2) {
                int iA2 = this.f44528a.a((iArr.length - 1) - i9);
                C0624qa c0624qa = this.f44528a;
                c0627raA = c0627raA.b(new C0627ra(c0624qa, new int[]{c0624qa.d(0, iA2), 1}));
            }
        }
        C0627ra[] c0627raArrA = a(this.f44528a.b(i7, 1), new C0627ra(this.f44528a, iArr3), i7);
        C0627ra c0627ra2 = c0627raArrA[0];
        C0627ra c0627ra3 = c0627raArrA[1];
        int[] iArrA = a(c0627ra2);
        int[] iArrA2 = a(c0627ra3, c0627ra2, iArrA);
        for (int i10 = 0; i10 < iArrA.length; i10++) {
            int length = (iArr.length - 1) - this.f44528a.c(iArrA[i10]);
            if (length < 0) {
                throw C0546a.a();
            }
            iArr[length] = this.f44528a.d(iArr[length], iArrA2[i10]);
        }
        return iArrA.length;
    }

    private C0627ra[] a(C0627ra c0627ra, C0627ra c0627ra2, int i7) throws C0546a {
        if (c0627ra.a() >= c0627ra2.a()) {
            c0627ra2 = c0627ra;
            c0627ra = c0627ra2;
        }
        C0627ra c0627raC = this.f44528a.c();
        C0627ra c0627ra3 = c0627raC;
        C0627ra c0627raA = this.f44528a.a();
        while (c0627ra.a() >= i7 / 2) {
            if (!c0627ra.b()) {
                C0627ra c0627raC2 = this.f44528a.c();
                int iB = this.f44528a.b(c0627ra.b(c0627ra.a()));
                while (c0627ra2.a() >= c0627ra.a() && !c0627ra2.b()) {
                    int iA = c0627ra2.a() - c0627ra.a();
                    int iC = this.f44528a.c(c0627ra2.b(c0627ra2.a()), iB);
                    c0627raC2 = c0627raC2.a(this.f44528a.b(iA, iC));
                    c0627ra2 = c0627ra2.c(c0627ra.a(iA, iC));
                }
                C0627ra c0627raC3 = c0627raC2.b(c0627raA).c(c0627ra3).c();
                C0627ra c0627ra4 = c0627ra2;
                c0627ra2 = c0627ra;
                c0627ra = c0627ra4;
                c0627ra3 = c0627raA;
                c0627raA = c0627raC3;
            } else {
                throw C0546a.a();
            }
        }
        int iB2 = c0627raA.b(0);
        if (iB2 != 0) {
            int iB3 = this.f44528a.b(iB2);
            return new C0627ra[]{c0627raA.c(iB3), c0627ra.c(iB3)};
        }
        throw C0546a.a();
    }

    private int[] a(C0627ra c0627ra) throws C0546a {
        int iA = c0627ra.a();
        int[] iArr = new int[iA];
        int i7 = 0;
        for (int i8 = 1; i8 < this.f44528a.b() && i7 < iA; i8++) {
            if (c0627ra.a(i8) == 0) {
                iArr[i7] = this.f44528a.b(i8);
                i7++;
            }
        }
        if (i7 == iA) {
            return iArr;
        }
        throw C0546a.a();
    }

    private int[] a(C0627ra c0627ra, C0627ra c0627ra2, int[] iArr) {
        int iA = c0627ra2.a();
        int[] iArr2 = new int[iA];
        for (int i7 = 1; i7 <= iA; i7++) {
            iArr2[iA - i7] = this.f44528a.c(i7, c0627ra2.b(i7));
        }
        C0627ra c0627ra3 = new C0627ra(this.f44528a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            int iB = this.f44528a.b(iArr[i8]);
            iArr3[i8] = this.f44528a.c(this.f44528a.d(0, c0627ra.a(iB)), this.f44528a.b(c0627ra3.a(iB)));
        }
        return iArr3;
    }
}
