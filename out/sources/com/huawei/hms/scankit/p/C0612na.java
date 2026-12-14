package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.na, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0612na extends C0608ma {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f44503c;

    C0612na(C0588ha c0588ha, boolean z6) {
        super(c0588ha);
        this.f44503c = z6;
    }

    private void b(C0580fa c0580fa) {
        C0588ha c0588haA = a();
        com.huawei.hms.scankit.aiscan.common.z zVarG = this.f44503c ? c0588haA.g() : c0588haA.h();
        com.huawei.hms.scankit.aiscan.common.z zVarA = this.f44503c ? c0588haA.a() : c0588haA.b();
        int iC = c((int) zVarA.c());
        C0592ia[] c0592iaArrB = b();
        int iC2 = -1;
        int i7 = 0;
        int iMax = 1;
        for (int iC3 = c((int) zVarG.c()); iC3 < iC; iC3++) {
            C0592ia c0592ia = c0592iaArrB[iC3];
            if (c0592ia != null) {
                c0592ia.h();
                int iC4 = c0592ia.c() - iC2;
                if (iC4 == 0) {
                    i7++;
                } else {
                    if (iC4 == 1) {
                        iMax = Math.max(iMax, i7);
                        iC2 = c0592ia.c();
                    } else if (c0592ia.c() >= c0580fa.c()) {
                        c0592iaArrB[iC3] = null;
                    } else {
                        iC2 = c0592ia.c();
                    }
                    i7 = 1;
                }
            }
        }
    }

    private void f() {
        for (C0592ia c0592ia : b()) {
            if (c0592ia != null) {
                c0592ia.h();
            }
        }
    }

    void a(C0580fa c0580fa) throws C0546a {
        C0592ia[] c0592iaArrB = b();
        f();
        a(c0592iaArrB, c0580fa);
        C0588ha c0588haA = a();
        com.huawei.hms.scankit.aiscan.common.z zVarG = this.f44503c ? c0588haA.g() : c0588haA.h();
        com.huawei.hms.scankit.aiscan.common.z zVarA = this.f44503c ? c0588haA.a() : c0588haA.b();
        int iC = c((int) zVarG.c());
        int iC2 = c((int) zVarA.c());
        int iC3 = -1;
        int i7 = 0;
        int iMax = 1;
        while (iC < iC2) {
            C0592ia c0592ia = c0592iaArrB[iC];
            if (c0592ia != null) {
                int iC4 = c0592ia.c() - iC3;
                if (iC4 == 0) {
                    i7++;
                } else {
                    if (iC4 == 1) {
                        iMax = Math.max(iMax, i7);
                        iC3 = c0592ia.c();
                    } else if (iC4 < 0 || c0592ia.c() >= c0580fa.c() || iC4 > iC) {
                        c0592iaArrB[iC] = null;
                    } else {
                        if (iMax > 2) {
                            iC4 *= iMax - 2;
                        }
                        boolean z6 = iC4 >= iC;
                        for (int i8 = 1; i8 <= iC4 && !z6; i8++) {
                            z6 = c0592iaArrB[iC - i8] != null;
                        }
                        if (z6) {
                            c0592iaArrB[iC] = null;
                        } else {
                            iC3 = c0592ia.c();
                        }
                    }
                    i7 = 1;
                }
            }
            iC++;
        }
    }

    C0580fa c() throws C0546a {
        C0592ia[] c0592iaArrB = b();
        C0584ga c0584ga = new C0584ga();
        C0584ga c0584ga2 = new C0584ga();
        C0584ga c0584ga3 = new C0584ga();
        C0584ga c0584ga4 = new C0584ga();
        for (C0592ia c0592ia : c0592iaArrB) {
            if (c0592ia != null) {
                c0592ia.h();
                int iE = c0592ia.e() % 30;
                int iC = c0592ia.c();
                if (!this.f44503c) {
                    iC += 2;
                }
                int i7 = iC % 3;
                if (i7 == 0) {
                    c0584ga2.a((iE * 3) + 1);
                } else if (i7 == 1) {
                    c0584ga4.a(iE / 3);
                    c0584ga3.a(iE % 3);
                } else {
                    if (i7 != 2) {
                        throw C0546a.a();
                    }
                    c0584ga.a(iE + 1);
                }
            }
        }
        if (c0584ga.a().length == 0 || c0584ga2.a().length == 0 || c0584ga3.a().length == 0 || c0584ga4.a().length == 0 || c0584ga.a()[0] < 1 || c0584ga2.a()[0] + c0584ga3.a()[0] < 3 || c0584ga2.a()[0] + c0584ga3.a()[0] > 90) {
            return null;
        }
        C0580fa c0580fa = new C0580fa(c0584ga.a()[0], c0584ga2.a()[0], c0584ga3.a()[0], c0584ga4.a()[0]);
        a(c0592iaArrB, c0580fa);
        return c0580fa;
    }

    int[] d() throws C0546a {
        int iC;
        C0580fa c0580faC = c();
        if (c0580faC == null) {
            return null;
        }
        b(c0580faC);
        int iC2 = c0580faC.c();
        int[] iArr = new int[iC2];
        for (C0592ia c0592ia : b()) {
            if (c0592ia != null && (iC = c0592ia.c()) < iC2) {
                iArr[iC] = iArr[iC] + 1;
            }
        }
        return iArr;
    }

    boolean e() {
        return this.f44503c;
    }

    @Override // com.huawei.hms.scankit.p.C0608ma
    public String toString() {
        return "IsLeft: " + this.f44503c + '\n' + super.toString();
    }

    private void a(C0592ia[] c0592iaArr, C0580fa c0580fa) throws C0546a {
        for (int i7 = 0; i7 < c0592iaArr.length; i7++) {
            C0592ia c0592ia = c0592iaArr[i7];
            if (c0592ia != null) {
                int iE = c0592ia.e() % 30;
                int iC = c0592ia.c();
                if (iC > c0580fa.c()) {
                    c0592iaArr[i7] = null;
                } else {
                    if (!this.f44503c) {
                        iC += 2;
                    }
                    int i8 = iC % 3;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 == 2) {
                                if (iE + 1 != c0580fa.a()) {
                                    c0592iaArr[i7] = null;
                                }
                            } else {
                                throw C0546a.a();
                            }
                        } else if (iE / 3 != c0580fa.b() || iE % 3 != c0580fa.d()) {
                            c0592iaArr[i7] = null;
                        }
                    } else if ((iE * 3) + 1 != c0580fa.e()) {
                        c0592iaArr[i7] = null;
                    }
                }
            }
        }
    }
}
