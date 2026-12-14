package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: loaded from: classes5.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0654y f44033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.huawei.hms.scankit.aiscan.common.F f44034b;

    public I(C0654y c0654y) throws C0546a {
        this.f44033a = c0654y;
        this.f44034b = new com.huawei.hms.scankit.aiscan.common.F(c0654y);
    }

    private com.huawei.hms.scankit.aiscan.common.z[] b(com.huawei.hms.scankit.aiscan.common.z[] zVarArr) {
        com.huawei.hms.scankit.aiscan.common.z zVar = zVarArr[0];
        com.huawei.hms.scankit.aiscan.common.z zVar2 = zVarArr[1];
        com.huawei.hms.scankit.aiscan.common.z zVar3 = zVarArr[3];
        com.huawei.hms.scankit.aiscan.common.z zVar4 = zVarArr[2];
        int iA = a(zVar, zVar2);
        int iA2 = a(zVar2, zVar3);
        int iA3 = a(zVar3, zVar4);
        int iA4 = a(zVar4, zVar);
        com.huawei.hms.scankit.aiscan.common.z[] zVarArr2 = {zVar4, zVar, zVar2, zVar3};
        if (iA > iA2) {
            zVarArr2[0] = zVar;
            zVarArr2[1] = zVar2;
            zVarArr2[2] = zVar3;
            zVarArr2[3] = zVar4;
            iA = iA2;
        }
        if (iA > iA3) {
            zVarArr2[0] = zVar2;
            zVarArr2[1] = zVar3;
            zVarArr2[2] = zVar4;
            zVarArr2[3] = zVar;
        } else {
            iA3 = iA;
        }
        if (iA3 > iA4) {
            zVarArr2[0] = zVar3;
            zVarArr2[1] = zVar4;
            zVarArr2[2] = zVar;
            zVarArr2[3] = zVar2;
        }
        return zVarArr2;
    }

    private com.huawei.hms.scankit.aiscan.common.z[] c(com.huawei.hms.scankit.aiscan.common.z[] zVarArr) {
        com.huawei.hms.scankit.aiscan.common.z zVar = zVarArr[0];
        com.huawei.hms.scankit.aiscan.common.z zVar2 = zVarArr[1];
        com.huawei.hms.scankit.aiscan.common.z zVar3 = zVarArr[2];
        com.huawei.hms.scankit.aiscan.common.z zVar4 = zVarArr[3];
        int iA = (a(zVar, zVar4) + 1) * 4;
        if (a(a(zVar2, zVar3, iA), zVar) < a(a(zVar3, zVar2, iA), zVar4)) {
            zVarArr[0] = zVar;
            zVarArr[1] = zVar2;
            zVarArr[2] = zVar3;
            zVarArr[3] = zVar4;
        } else {
            zVarArr[0] = zVar2;
            zVarArr[1] = zVar3;
            zVarArr[2] = zVar4;
            zVarArr[3] = zVar;
        }
        return zVarArr;
    }

    private com.huawei.hms.scankit.aiscan.common.z[] d(com.huawei.hms.scankit.aiscan.common.z[] zVarArr) {
        com.huawei.hms.scankit.aiscan.common.z zVar = zVarArr[0];
        com.huawei.hms.scankit.aiscan.common.z zVar2 = zVarArr[1];
        com.huawei.hms.scankit.aiscan.common.z zVar3 = zVarArr[2];
        com.huawei.hms.scankit.aiscan.common.z zVar4 = zVarArr[3];
        int iA = a(zVar, zVar4) + 1;
        com.huawei.hms.scankit.aiscan.common.z zVarA = a(zVar, zVar2, (a(zVar3, zVar4) + 1) * 4);
        com.huawei.hms.scankit.aiscan.common.z zVarA2 = a(zVar3, zVar2, iA * 4);
        int iA2 = a(zVarA, zVar4);
        int i7 = iA2 + 1;
        int iA3 = a(zVarA2, zVar4);
        int i8 = iA3 + 1;
        if ((i7 & 1) == 1) {
            i7 = iA2 + 2;
        }
        if ((i8 & 1) == 1) {
            i8 = iA3 + 2;
        }
        float fB = (((zVar.b() + zVar2.b()) + zVar3.b()) + zVar4.b()) / 4.0f;
        float fC = (((zVar.c() + zVar2.c()) + zVar3.c()) + zVar4.c()) / 4.0f;
        com.huawei.hms.scankit.aiscan.common.z zVarA3 = a(zVar, fB, fC);
        com.huawei.hms.scankit.aiscan.common.z zVarA4 = a(zVar2, fB, fC);
        com.huawei.hms.scankit.aiscan.common.z zVarA5 = a(zVar3, fB, fC);
        com.huawei.hms.scankit.aiscan.common.z zVarA6 = a(zVar4, fB, fC);
        int i9 = i8 * 4;
        int i10 = i7 * 4;
        return new com.huawei.hms.scankit.aiscan.common.z[]{a(a(zVarA3, zVarA4, i9), zVarA6, i10), a(a(zVarA4, zVarA3, i9), zVarA5, i10), a(a(zVarA5, zVarA6, i9), zVarA4, i10), a(a(zVarA6, zVarA5, i9), zVarA3, i10)};
    }

    public com.huawei.hms.scankit.aiscan.common.g a() throws C0546a {
        int iMax;
        int i7;
        com.huawei.hms.scankit.aiscan.common.z[] zVarArrC = c(b(this.f44034b.a()));
        com.huawei.hms.scankit.aiscan.common.z zVarA = a(zVarArrC);
        zVarArrC[3] = zVarA;
        if (zVarA == null) {
            throw C0546a.a();
        }
        com.huawei.hms.scankit.aiscan.common.z[] zVarArrD = d(zVarArrC);
        com.huawei.hms.scankit.aiscan.common.z zVar = zVarArrD[0];
        com.huawei.hms.scankit.aiscan.common.z zVar2 = zVarArrD[1];
        com.huawei.hms.scankit.aiscan.common.z zVar3 = zVarArrD[2];
        com.huawei.hms.scankit.aiscan.common.z zVar4 = zVarArrD[3];
        int iA = a(zVar, zVar4);
        int i8 = iA + 1;
        int iA2 = a(zVar3, zVar4);
        int i9 = iA2 + 1;
        if ((i8 & 1) == 1) {
            i8 = iA + 2;
        }
        if ((i9 & 1) == 1) {
            i9 = iA2 + 2;
        }
        if (i8 * 4 >= i9 * 7 || i9 * 4 >= i8 * 7) {
            iMax = i8;
            i7 = i9;
        } else {
            iMax = Math.max(i8, i9);
            i7 = iMax;
        }
        return new com.huawei.hms.scankit.aiscan.common.g(a(this.f44033a, zVar, zVar2, zVar3, zVar4, iMax, i7), new com.huawei.hms.scankit.aiscan.common.z[]{zVar, zVar2, zVar3, zVar4});
    }

    private static com.huawei.hms.scankit.aiscan.common.z a(com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2, int i7) {
        float f7 = i7 + 1;
        return new com.huawei.hms.scankit.aiscan.common.z(zVar.b() + ((zVar2.b() - zVar.b()) / f7), zVar.c() + ((zVar2.c() - zVar.c()) / f7));
    }

    private static com.huawei.hms.scankit.aiscan.common.z a(com.huawei.hms.scankit.aiscan.common.z zVar, float f7, float f8) {
        float fB = zVar.b();
        float fC = zVar.c();
        return new com.huawei.hms.scankit.aiscan.common.z(fB < f7 ? fB - 1.0f : fB + 1.0f, fC < f8 ? fC - 1.0f : fC + 1.0f);
    }

    private com.huawei.hms.scankit.aiscan.common.z a(com.huawei.hms.scankit.aiscan.common.z[] zVarArr) {
        com.huawei.hms.scankit.aiscan.common.z zVar = zVarArr[0];
        com.huawei.hms.scankit.aiscan.common.z zVar2 = zVarArr[1];
        com.huawei.hms.scankit.aiscan.common.z zVar3 = zVarArr[2];
        com.huawei.hms.scankit.aiscan.common.z zVar4 = zVarArr[3];
        int iA = a(zVar, zVar4);
        com.huawei.hms.scankit.aiscan.common.z zVarA = a(zVar, zVar2, (a(zVar2, zVar4) + 1) * 4);
        com.huawei.hms.scankit.aiscan.common.z zVarA2 = a(zVar3, zVar2, (iA + 1) * 4);
        int iA2 = a(zVarA, zVar4);
        int iA3 = a(zVarA2, zVar4);
        float f7 = iA2 + 1;
        com.huawei.hms.scankit.aiscan.common.z zVar5 = new com.huawei.hms.scankit.aiscan.common.z(zVar4.b() + ((zVar3.b() - zVar2.b()) / f7), zVar4.c() + ((zVar3.c() - zVar2.c()) / f7));
        float f8 = iA3 + 1;
        com.huawei.hms.scankit.aiscan.common.z zVar6 = new com.huawei.hms.scankit.aiscan.common.z(zVar4.b() + ((zVar.b() - zVar2.b()) / f8), zVar4.c() + ((zVar.c() - zVar2.c()) / f8));
        if (a(zVar5)) {
            return (a(zVar6) && a(zVarA, zVar5) + a(zVarA2, zVar5) <= a(zVarA, zVar6) + a(zVarA2, zVar6)) ? zVar6 : zVar5;
        }
        if (a(zVar6)) {
            return zVar6;
        }
        return null;
    }

    private boolean a(com.huawei.hms.scankit.aiscan.common.z zVar) {
        return zVar.b() >= 0.0f && zVar.b() < ((float) this.f44033a.d()) && zVar.c() > 0.0f && zVar.c() < ((float) this.f44033a.b());
    }

    private static C0654y a(C0654y c0654y, com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2, com.huawei.hms.scankit.aiscan.common.z zVar3, com.huawei.hms.scankit.aiscan.common.z zVar4, int i7, int i8) throws C0546a {
        float f7 = i7 - 0.5f;
        float f8 = i8 - 0.5f;
        return com.huawei.hms.scankit.aiscan.common.j.a().a(c0654y, i7, i8, 0.5f, 0.5f, f7, 0.5f, f7, f8, 0.5f, f8, zVar.b(), zVar.c(), zVar4.b(), zVar4.c(), zVar3.b(), zVar3.c(), zVar2.b(), zVar2.c());
    }

    private int a(com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2) {
        int i7;
        boolean z6;
        I i8 = this;
        int iB = (int) zVar.b();
        int iC = (int) zVar.c();
        int iB2 = (int) zVar2.b();
        int iC2 = (int) zVar2.c();
        boolean z7 = Math.abs(iC2 - iC) > Math.abs(iB2 - iB);
        if (!z7) {
            iC = iB;
            iB = iC;
            iC2 = iB2;
            iB2 = iC2;
        }
        int iAbs = Math.abs(iC2 - iC);
        int iAbs2 = Math.abs(iB2 - iB);
        int i9 = (-iAbs) / 2;
        int i10 = iB < iB2 ? 1 : -1;
        int i11 = iC < iC2 ? 1 : -1;
        boolean zB = i8.f44033a.b(z7 ? iB : iC, z7 ? iC : iB);
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (iC != iC2) {
            boolean zB2 = i8.f44033a.b(z7 ? iB : iC, z7 ? iC : iB);
            i12++;
            if (zB2 != zB) {
                i7 = iC2;
                z6 = z7;
                if (i12 > Math.ceil(((double) i13) / 1.5d)) {
                    i14++;
                    i13 -= (i13 - i12) / i14;
                    zB = zB2;
                    i12 = 0;
                }
            } else {
                i7 = iC2;
                z6 = z7;
            }
            i9 += iAbs2;
            if (i9 > 0) {
                if (iB == iB2) {
                    break;
                }
                iB += i10;
                i9 -= iAbs;
            }
            iC += i11;
            i8 = this;
            z7 = z6;
            iC2 = i7;
        }
        return i14;
    }
}
