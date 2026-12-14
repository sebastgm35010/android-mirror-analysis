package com.huawei.hms.scankit.aiscan.common;

/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f43810a;

    public u(h hVar) {
        this.f43810a = hVar;
    }

    public void a(int[] iArr, int i7) throws C0546a {
        i iVar = new i(this.f43810a, iArr);
        int[] iArr2 = new int[i7];
        boolean z6 = true;
        for (int i8 = 0; i8 < i7; i8++) {
            h hVar = this.f43810a;
            int iA = iVar.a(hVar.a(hVar.a() + i8));
            iArr2[(i7 - 1) - i8] = iA;
            if (iA != 0) {
                z6 = false;
            }
        }
        if (z6) {
            return;
        }
        i[] iVarArrA = a(this.f43810a.b(i7, 1), new i(this.f43810a, iArr2), i7);
        i iVar2 = iVarArrA[0];
        i iVar3 = iVarArrA[1];
        int[] iArrA = a(iVar2);
        int[] iArrA2 = a(iVar3, iArrA);
        for (int i9 = 0; i9 < iArrA.length; i9++) {
            int length = (iArr.length - 1) - this.f43810a.c(iArrA[i9]);
            if (length < 0) {
                throw C0546a.a("Bad error location");
            }
            iArr[length] = h.a(iArr[length], iArrA2[i9]);
        }
    }

    private i[] a(i iVar, i iVar2, int i7) throws C0546a {
        if (iVar.b() >= iVar2.b()) {
            iVar2 = iVar;
            iVar = iVar2;
        }
        i iVarD = this.f43810a.d();
        i iVar3 = iVarD;
        i iVarB = this.f43810a.b();
        while (iVar.b() >= i7 / 2) {
            if (!iVar.c()) {
                i iVarD2 = this.f43810a.d();
                int iB = this.f43810a.b(iVar.b(iVar.b()));
                while (iVar2.b() >= iVar.b() && !iVar2.c()) {
                    int iB2 = iVar2.b() - iVar.b();
                    int iC = this.f43810a.c(iVar2.b(iVar2.b()), iB);
                    iVarD2 = iVarD2.a(this.f43810a.b(iB2, iC));
                    iVar2 = iVar2.a(iVar.a(iB2, iC));
                }
                i iVarA = iVarD2.c(iVarB).a(iVar3);
                if (iVar2.b() >= iVar.b()) {
                    throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
                }
                i iVar4 = iVar2;
                iVar2 = iVar;
                iVar = iVar4;
                iVar3 = iVarB;
                iVarB = iVarA;
            } else {
                throw C0546a.a("r_{i-1} was zero");
            }
        }
        int iB3 = iVarB.b(0);
        if (iB3 != 0) {
            int iB4 = this.f43810a.b(iB3);
            return new i[]{iVarB.c(iB4), iVar.c(iB4)};
        }
        throw C0546a.a("sigmaTilde(0) was zero");
    }

    private int[] a(i iVar) throws C0546a {
        int iB = iVar.b();
        if (iB == 1) {
            return new int[]{iVar.b(1)};
        }
        int[] iArr = new int[iB];
        int i7 = 0;
        for (int i8 = 1; i8 < this.f43810a.c() && i7 < iB; i8++) {
            if (iVar.a(i8) == 0) {
                iArr[i7] = this.f43810a.b(i8);
                i7++;
            }
        }
        if (i7 == iB) {
            return iArr;
        }
        throw C0546a.a("Error locator degree does not match number of roots");
    }

    private int[] a(i iVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i7 = 0; i7 < length; i7++) {
            int iB = this.f43810a.b(iArr[i7]);
            int iC = 1;
            for (int i8 = 0; i8 < length; i8++) {
                if (i7 != i8) {
                    int iC2 = this.f43810a.c(iArr[i8], iB);
                    iC = this.f43810a.c(iC, (iC2 & 1) == 0 ? iC2 | 1 : iC2 & (-2));
                }
            }
            iArr2[i7] = this.f43810a.c(iVar.a(iB), this.f43810a.b(iC));
            if (this.f43810a.a() != 0) {
                iArr2[i7] = this.f43810a.c(iArr2[i7], iB);
            }
        }
        return iArr2;
    }
}
