package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0638u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f44575a = {3808, 476, 2107, 1799};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0654y f44576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f44577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f44580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f44581g;

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.u$a */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f44583b;

        a(int i7, int i8) {
            this.f44582a = i7;
            this.f44583b = i8;
        }

        com.huawei.hms.scankit.aiscan.common.z c() {
            return new com.huawei.hms.scankit.aiscan.common.z(this.f44582a, this.f44583b);
        }

        public String toString() {
            return "<" + this.f44582a + ' ' + this.f44583b + '>';
        }

        int a() {
            return this.f44582a;
        }

        int b() {
            return this.f44583b;
        }
    }

    public C0638u(C0654y c0654y) {
        this.f44576b = c0654y;
    }

    private a b() {
        com.huawei.hms.scankit.aiscan.common.z zVarC;
        com.huawei.hms.scankit.aiscan.common.z zVar;
        com.huawei.hms.scankit.aiscan.common.z zVar2;
        com.huawei.hms.scankit.aiscan.common.z zVar3;
        com.huawei.hms.scankit.aiscan.common.z zVarC2;
        com.huawei.hms.scankit.aiscan.common.z zVarC3;
        com.huawei.hms.scankit.aiscan.common.z zVarC4;
        com.huawei.hms.scankit.aiscan.common.z zVarC5;
        try {
            com.huawei.hms.scankit.aiscan.common.z[] zVarArrA = new com.huawei.hms.scankit.aiscan.common.F(this.f44576b).a();
            zVar2 = zVarArrA[0];
            zVar3 = zVarArrA[1];
            zVar = zVarArrA[2];
            zVarC = zVarArrA[3];
        } catch (C0546a unused) {
            int iD = this.f44576b.d() / 2;
            int iB = this.f44576b.b() / 2;
            int i7 = iD + 7;
            int i8 = iB - 7;
            com.huawei.hms.scankit.aiscan.common.z zVarC6 = a(new a(i7, i8), false, 1, -1).c();
            int i9 = iB + 7;
            com.huawei.hms.scankit.aiscan.common.z zVarC7 = a(new a(i7, i9), false, 1, 1).c();
            int i10 = iD - 7;
            com.huawei.hms.scankit.aiscan.common.z zVarC8 = a(new a(i10, i9), false, -1, 1).c();
            zVarC = a(new a(i10, i8), false, -1, -1).c();
            zVar = zVarC8;
            zVar2 = zVarC6;
            zVar3 = zVarC7;
        }
        int iA = com.huawei.hms.scankit.aiscan.common.n.a((((zVar2.b() + zVarC.b()) + zVar3.b()) + zVar.b()) / 4.0f);
        int iA2 = com.huawei.hms.scankit.aiscan.common.n.a((((zVar2.c() + zVarC.c()) + zVar3.c()) + zVar.c()) / 4.0f);
        try {
            com.huawei.hms.scankit.aiscan.common.z[] zVarArrA2 = new com.huawei.hms.scankit.aiscan.common.F(this.f44576b, 15, iA, iA2).a();
            zVarC2 = zVarArrA2[0];
            zVarC3 = zVarArrA2[1];
            zVarC4 = zVarArrA2[2];
            zVarC5 = zVarArrA2[3];
        } catch (C0546a unused2) {
            int i11 = iA + 7;
            int i12 = iA2 - 7;
            zVarC2 = a(new a(i11, i12), false, 1, -1).c();
            int i13 = iA2 + 7;
            zVarC3 = a(new a(i11, i13), false, 1, 1).c();
            int i14 = iA - 7;
            zVarC4 = a(new a(i14, i13), false, -1, 1).c();
            zVarC5 = a(new a(i14, i12), false, -1, -1).c();
        }
        return new a(com.huawei.hms.scankit.aiscan.common.n.a((((zVarC2.b() + zVarC5.b()) + zVarC3.b()) + zVarC4.b()) / 4.0f), com.huawei.hms.scankit.aiscan.common.n.a((((zVarC2.c() + zVarC5.c()) + zVarC3.c()) + zVarC4.c()) / 4.0f));
    }

    public C0623q a(boolean z6) throws C0546a {
        com.huawei.hms.scankit.aiscan.common.z[] zVarArrA = a(b());
        if (z6) {
            com.huawei.hms.scankit.aiscan.common.z zVar = zVarArrA[0];
            zVarArrA[0] = zVarArrA[2];
            zVarArrA[2] = zVar;
        }
        a(zVarArrA);
        C0654y c0654y = this.f44576b;
        int i7 = this.f44581g;
        return new C0623q(a(c0654y, zVarArrA[i7 % 4], zVarArrA[(i7 + 1) % 4], zVarArrA[(i7 + 2) % 4], zVarArrA[(i7 + 3) % 4]), b(zVarArrA), this.f44577c, this.f44579e, this.f44578d);
    }

    private void a(com.huawei.hms.scankit.aiscan.common.z[] zVarArr) throws C0546a {
        long j7;
        long j8;
        if (a(zVarArr[0]) && a(zVarArr[1]) && a(zVarArr[2]) && a(zVarArr[3])) {
            int i7 = this.f44580f * 2;
            int[] iArr = {a(zVarArr[0], zVarArr[1], i7), a(zVarArr[1], zVarArr[2], i7), a(zVarArr[2], zVarArr[3], i7), a(zVarArr[3], zVarArr[0], i7)};
            this.f44581g = a(iArr, i7);
            long j9 = 0;
            for (int i8 = 0; i8 < 4; i8++) {
                int i9 = iArr[(this.f44581g + i8) % 4];
                if (this.f44577c) {
                    j7 = j9 << 7;
                    j8 = (i9 >> 1) & 127;
                } else {
                    j7 = j9 << 10;
                    j8 = ((i9 >> 2) & 992) + ((i9 >> 1) & 31);
                }
                j9 = j7 + j8;
            }
            int iA = a(j9, this.f44577c);
            if (this.f44577c) {
                this.f44578d = (iA >> 6) + 1;
                this.f44579e = (iA & 63) + 1;
                return;
            } else {
                this.f44578d = (iA >> 11) + 1;
                this.f44579e = (iA & 2047) + 1;
                return;
            }
        }
        throw C0546a.a();
    }

    private com.huawei.hms.scankit.aiscan.common.z[] b(com.huawei.hms.scankit.aiscan.common.z[] zVarArr) {
        return a(zVarArr, this.f44580f * 2, a());
    }

    private boolean b(a aVar, a aVar2, a aVar3, a aVar4) {
        a aVar5 = new a(aVar.a() - 3, aVar.b() + 3);
        a aVar6 = new a(aVar2.a() - 3, aVar2.b() - 3);
        a aVar7 = new a(aVar3.a() + 3, aVar3.b() - 3);
        a aVar8 = new a(aVar4.a() + 3, aVar4.b() + 3);
        int iB = b(aVar8, aVar5);
        return iB != 0 && b(aVar5, aVar6) == iB && b(aVar6, aVar7) == iB && b(aVar7, aVar8) == iB;
    }

    private static int a(int[] iArr, int i7) throws C0546a {
        int i8 = 0;
        for (int i9 : iArr) {
            i8 = (i8 << 3) + ((i9 >> (i7 - 2)) << 1) + (i9 & 1);
        }
        int i10 = ((i8 & 1) << 11) + (i8 >> 1);
        for (int i11 = 0; i11 < 4; i11++) {
            if (Integer.bitCount(f44575a[i11] ^ i10) <= 2) {
                return i11;
            }
        }
        throw C0546a.a();
    }

    private static int a(long j7, boolean z6) throws C0546a {
        int i7;
        int i8;
        if (z6) {
            i7 = 7;
            i8 = 2;
        } else {
            i7 = 10;
            i8 = 4;
        }
        int i9 = i7 - i8;
        int[] iArr = new int[i7];
        for (int i10 = i7 - 1; i10 >= 0; i10--) {
            iArr[i10] = ((int) j7) & 15;
            j7 >>= 4;
        }
        try {
            new com.huawei.hms.scankit.aiscan.common.u(com.huawei.hms.scankit.aiscan.common.h.f43743d).a(iArr, i9);
            int i11 = 0;
            for (int i12 = 0; i12 < i8; i12++) {
                i11 = (i11 << 4) + iArr[i12];
            }
            return i11;
        } catch (C0546a unused) {
            throw C0546a.a();
        }
    }

    private int b(a aVar, a aVar2) {
        float fA = a(aVar, aVar2);
        float fA2 = (aVar2.a() - aVar.a()) / fA;
        float fB = (aVar2.b() - aVar.b()) / fA;
        float fA3 = aVar.a();
        float fB2 = aVar.b();
        boolean zB = this.f44576b.b(aVar.a(), aVar.b());
        int iCeil = (int) Math.ceil(fA);
        int i7 = 0;
        for (int i8 = 0; i8 < iCeil; i8++) {
            fA3 += fA2;
            fB2 += fB;
            if (this.f44576b.b(com.huawei.hms.scankit.aiscan.common.n.a(fA3), com.huawei.hms.scankit.aiscan.common.n.a(fB2)) != zB) {
                i7++;
            }
        }
        float f7 = i7 / fA;
        if (f7 <= 0.1f || f7 >= 0.9f) {
            return (f7 <= 0.1f) == zB ? 1 : -1;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private com.huawei.hms.scankit.aiscan.common.z[] a(a aVar) throws C0546a {
        int i7;
        int i8;
        int i9 = 1;
        this.f44580f = 1;
        a aVar2 = aVar;
        a aVar3 = aVar2;
        a aVar4 = aVar3;
        a aVar5 = aVar4;
        boolean z6 = true;
        while (true) {
            if (this.f44580f >= 9) {
                i7 = i9;
                break;
            }
            a aVarA = a(aVar5, z6, i9, -1);
            a aVarA2 = a(aVar4, z6, i9, i9);
            a aVarA3 = a(aVar3, z6, -1, i9);
            a aVarA4 = a(aVar2, z6, -1, -1);
            if (this.f44580f > 2) {
                double dA = (a(aVarA4, aVarA) * this.f44580f) / (a(aVar2, aVar5) * (this.f44580f + 2));
                if (dA < 0.75d || dA > 1.25d || !a(aVarA, aVarA2, aVarA3, aVarA4) || (!b(aVarA, aVarA2, aVarA3, aVarA4) && ((i8 = this.f44580f) == 5 || i8 == 7))) {
                    i7 = 1;
                    break;
                }
            }
            z6 = !z6;
            this.f44580f++;
            aVar2 = aVarA4;
            aVar5 = aVarA;
            aVar4 = aVarA2;
            aVar3 = aVarA3;
            i9 = 1;
        }
        int i10 = this.f44580f;
        if (i10 != 5 && i10 != 7) {
            throw C0546a.a();
        }
        this.f44577c = i10 == 5 ? i7 : 0;
        com.huawei.hms.scankit.aiscan.common.z[] zVarArr = {new com.huawei.hms.scankit.aiscan.common.z(aVar5.a() + 0.5f, aVar5.b() - 0.5f), new com.huawei.hms.scankit.aiscan.common.z(aVar4.a() + 0.5f, aVar4.b() + 0.5f), new com.huawei.hms.scankit.aiscan.common.z(aVar3.a() - 0.5f, aVar3.b() + 0.5f), new com.huawei.hms.scankit.aiscan.common.z(aVar2.a() - 0.5f, aVar2.b() - 0.5f)};
        int i11 = this.f44580f * 2;
        return a(zVarArr, i11 - 3, i11);
    }

    private C0654y a(C0654y c0654y, com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2, com.huawei.hms.scankit.aiscan.common.z zVar3, com.huawei.hms.scankit.aiscan.common.z zVar4) throws C0546a {
        com.huawei.hms.scankit.aiscan.common.j jVarA = com.huawei.hms.scankit.aiscan.common.j.a();
        int iA = a();
        float f7 = iA / 2.0f;
        float f8 = this.f44580f;
        float f9 = f7 - f8;
        float f10 = f7 + f8;
        return jVarA.a(c0654y, iA, iA, f9, f9, f10, f9, f10, f10, f9, f10, zVar.b(), zVar.c(), zVar2.b(), zVar2.c(), zVar3.b(), zVar3.c(), zVar4.b(), zVar4.c());
    }

    private int a(com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2, int i7) {
        float fA = a(zVar, zVar2);
        float f7 = fA / i7;
        float fB = zVar.b();
        float fC = zVar.c();
        float fB2 = ((zVar2.b() - zVar.b()) * f7) / fA;
        float fC2 = (f7 * (zVar2.c() - zVar.c())) / fA;
        int i8 = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            float f8 = i9;
            if (this.f44576b.b(com.huawei.hms.scankit.aiscan.common.n.a((f8 * fB2) + fB), com.huawei.hms.scankit.aiscan.common.n.a((f8 * fC2) + fC))) {
                i8 |= 1 << ((i7 - i9) - 1);
            }
        }
        return i8;
    }

    private boolean a(a aVar, a aVar2, a aVar3, a aVar4) {
        a aVar5 = new a((int) Math.ceil((((aVar.f44582a + aVar2.f44582a) + aVar3.f44582a) + aVar4.f44582a) / 4.0f), (int) Math.ceil((((aVar.f44583b + aVar2.f44583b) + aVar3.f44583b) + aVar4.f44583b) / 4.0f));
        float fA = a(aVar5, aVar);
        float fA2 = a(aVar5, aVar2);
        float fA3 = a(aVar5, aVar3);
        float fA4 = a(aVar5, aVar4);
        double d7 = fA / fA2;
        if (d7 <= 0.75d || d7 >= 1.25d) {
            return false;
        }
        double d8 = fA / fA3;
        if (d8 <= 0.75d || d8 >= 1.25d) {
            return false;
        }
        double d9 = fA / fA4;
        return d9 > 0.75d && d9 < 1.25d;
    }

    private a a(a aVar, boolean z6, int i7, int i8) {
        int iA = aVar.a() + i7;
        int iB = aVar.b();
        while (true) {
            iB += i8;
            if (!a(iA, iB) || this.f44576b.b(iA, iB) != z6) {
                break;
            }
            iA += i7;
        }
        int i9 = iA - i7;
        int i10 = iB - i8;
        while (a(i9, i10) && this.f44576b.b(i9, i10) == z6) {
            i9 += i7;
        }
        int i11 = i9 - i7;
        while (a(i11, i10) && this.f44576b.b(i11, i10) == z6) {
            i10 += i8;
        }
        return new a(i11, i10 - i8);
    }

    private static com.huawei.hms.scankit.aiscan.common.z[] a(com.huawei.hms.scankit.aiscan.common.z[] zVarArr, int i7, int i8) {
        float f7 = i8 / (i7 * 2.0f);
        float fB = zVarArr[0].b() - zVarArr[2].b();
        float fC = zVarArr[0].c() - zVarArr[2].c();
        float fB2 = (zVarArr[0].b() + zVarArr[2].b()) / 2.0f;
        float fC2 = (zVarArr[0].c() + zVarArr[2].c()) / 2.0f;
        float f8 = fB * f7;
        float f9 = fC * f7;
        com.huawei.hms.scankit.aiscan.common.z zVar = new com.huawei.hms.scankit.aiscan.common.z(fB2 + f8, fC2 + f9);
        com.huawei.hms.scankit.aiscan.common.z zVar2 = new com.huawei.hms.scankit.aiscan.common.z(fB2 - f8, fC2 - f9);
        float fB3 = zVarArr[1].b() - zVarArr[3].b();
        float fC3 = zVarArr[1].c() - zVarArr[3].c();
        float fB4 = (zVarArr[1].b() + zVarArr[3].b()) / 2.0f;
        float fC4 = (zVarArr[1].c() + zVarArr[3].c()) / 2.0f;
        float f10 = fB3 * f7;
        float f11 = f7 * fC3;
        return new com.huawei.hms.scankit.aiscan.common.z[]{zVar, new com.huawei.hms.scankit.aiscan.common.z(fB4 + f10, fC4 + f11), zVar2, new com.huawei.hms.scankit.aiscan.common.z(fB4 - f10, fC4 - f11)};
    }

    private boolean a(int i7, int i8) {
        return i7 >= 0 && i7 < this.f44576b.d() && i8 > 0 && i8 < this.f44576b.b();
    }

    private boolean a(com.huawei.hms.scankit.aiscan.common.z zVar) {
        return a(com.huawei.hms.scankit.aiscan.common.n.a(zVar.b()), com.huawei.hms.scankit.aiscan.common.n.a(zVar.c()));
    }

    private static float a(a aVar, a aVar2) {
        return com.huawei.hms.scankit.aiscan.common.n.a(aVar.a(), aVar.b(), aVar2.a(), aVar2.b());
    }

    private static float a(com.huawei.hms.scankit.aiscan.common.z zVar, com.huawei.hms.scankit.aiscan.common.z zVar2) {
        return com.huawei.hms.scankit.aiscan.common.n.a(zVar.b(), zVar.c(), zVar2.b(), zVar2.c());
    }

    private int a() {
        if (this.f44577c) {
            return (this.f44578d * 4) + 11;
        }
        int i7 = this.f44578d;
        return i7 <= 4 ? (i7 * 4) + 15 : (i7 * 4) + ((((i7 - 4) / 8) + 1) * 2) + 15;
    }
}
