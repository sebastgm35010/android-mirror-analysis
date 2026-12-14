package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;
import java.util.Formatter;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.la, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0604la {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0580fa f44487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0608ma[] f44488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0588ha f44489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f44490d;

    C0604la(C0580fa c0580fa, C0588ha c0588ha) {
        this.f44487a = c0580fa;
        int iA = c0580fa.a();
        this.f44490d = iA;
        this.f44489c = c0588ha;
        this.f44488b = new C0608ma[iA + 2];
    }

    private void a(C0608ma c0608ma) throws C0546a {
        if (c0608ma != null) {
            try {
                ((C0612na) c0608ma).a(this.f44487a);
            } catch (ClassCastException unused) {
                throw C0546a.a();
            }
        }
    }

    private int f() {
        int iG = g();
        if (iG == 0) {
            return 0;
        }
        for (int i7 = 1; i7 < this.f44490d + 1; i7++) {
            C0592ia[] c0592iaArrB = this.f44488b[i7].b();
            for (int i8 = 0; i8 < c0592iaArrB.length; i8++) {
                C0592ia c0592ia = c0592iaArrB[i8];
                if (c0592ia != null && !c0592ia.g()) {
                    a(i7, i8, c0592iaArrB);
                }
            }
        }
        return iG;
    }

    private int g() {
        h();
        return i() + j();
    }

    private void h() {
        C0608ma[] c0608maArr = this.f44488b;
        C0608ma c0608ma = c0608maArr[0];
        if (c0608ma == null || c0608maArr[this.f44490d + 1] == null) {
            return;
        }
        C0592ia[] c0592iaArrB = c0608ma.b();
        C0592ia[] c0592iaArrB2 = this.f44488b[this.f44490d + 1].b();
        for (int i7 = 0; i7 < c0592iaArrB.length; i7++) {
            C0592ia c0592ia = c0592iaArrB[i7];
            if (c0592ia != null && c0592iaArrB2[i7] != null && c0592ia.c() == c0592iaArrB2[i7].c()) {
                for (int i8 = 1; i8 <= this.f44490d; i8++) {
                    C0592ia c0592ia2 = this.f44488b[i8].b()[i7];
                    if (c0592ia2 != null) {
                        c0592ia2.b(c0592iaArrB[i7].c());
                        if (!c0592ia2.g()) {
                            this.f44488b[i8].b()[i7] = null;
                        }
                    }
                }
            }
        }
    }

    private int i() {
        C0608ma c0608ma = this.f44488b[0];
        if (c0608ma == null) {
            return 0;
        }
        C0592ia[] c0592iaArrB = c0608ma.b();
        int i7 = 0;
        for (int i8 = 0; i8 < c0592iaArrB.length; i8++) {
            C0592ia c0592ia = c0592iaArrB[i8];
            if (c0592ia != null) {
                int iC = c0592ia.c();
                int iA = 0;
                for (int i9 = 1; i9 < this.f44490d + 1 && iA < 2; i9++) {
                    C0592ia c0592ia2 = this.f44488b[i9].b()[i8];
                    if (c0592ia2 != null) {
                        iA = a(iC, iA, c0592ia2);
                        if (!c0592ia2.g()) {
                            i7++;
                        }
                    }
                }
            }
        }
        return i7;
    }

    private int j() {
        C0608ma c0608ma = this.f44488b[this.f44490d + 1];
        if (c0608ma == null) {
            return 0;
        }
        C0592ia[] c0592iaArrB = c0608ma.b();
        int i7 = 0;
        for (int i8 = 0; i8 < c0592iaArrB.length; i8++) {
            C0592ia c0592ia = c0592iaArrB[i8];
            if (c0592ia != null) {
                int iC = c0592ia.c();
                int iA = 0;
                for (int i9 = this.f44490d + 1; i9 > 0 && iA < 2; i9--) {
                    C0592ia c0592ia2 = this.f44488b[i9].b()[i8];
                    if (c0592ia2 != null) {
                        iA = a(iC, iA, c0592ia2);
                        if (!c0592ia2.g()) {
                            i7++;
                        }
                    }
                }
            }
        }
        return i7;
    }

    int b() {
        return this.f44487a.b();
    }

    int c() {
        return this.f44487a.c();
    }

    C0588ha d() {
        return this.f44489c;
    }

    C0608ma[] e() throws C0546a {
        a(this.f44488b[0]);
        a(this.f44488b[this.f44490d + 1]);
        int i7 = 928;
        while (true) {
            int iF = f();
            if (iF <= 0 || iF >= i7) {
                break;
            }
            i7 = iF;
        }
        return this.f44488b;
    }

    public String toString() {
        C0608ma[] c0608maArr = this.f44488b;
        C0608ma c0608ma = c0608maArr[0];
        if (c0608ma == null) {
            c0608ma = c0608maArr[this.f44490d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i7 = 0; i7 < c0608ma.b().length; i7++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i7));
                for (int i8 = 0; i8 < this.f44490d + 2; i8++) {
                    C0608ma c0608ma2 = this.f44488b[i8];
                    if (c0608ma2 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        C0592ia c0592ia = c0608ma2.b()[i7];
                        if (c0592ia == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(c0592ia.c()), Integer.valueOf(c0592ia.e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        formatter.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }

    private static int a(int i7, int i8, C0592ia c0592ia) {
        if (c0592ia == null || c0592ia.g()) {
            return i8;
        }
        if (!c0592ia.a(i7)) {
            return i8 + 1;
        }
        c0592ia.b(i7);
        return 0;
    }

    private void a(int i7, int i8, C0592ia[] c0592iaArr) {
        C0592ia c0592ia = c0592iaArr[i8];
        C0592ia[] c0592iaArrB = this.f44488b[i7 - 1].b();
        C0608ma c0608ma = this.f44488b[i7 + 1];
        C0592ia[] c0592iaArrB2 = c0608ma != null ? c0608ma.b() : c0592iaArrB;
        C0592ia[] c0592iaArr2 = new C0592ia[14];
        c0592iaArr2[2] = c0592iaArrB[i8];
        c0592iaArr2[3] = c0592iaArrB2[i8];
        if (i8 > 0) {
            int i9 = i8 - 1;
            c0592iaArr2[0] = c0592iaArr[i9];
            c0592iaArr2[4] = c0592iaArrB[i9];
            c0592iaArr2[5] = c0592iaArrB2[i9];
        }
        if (i8 > 1) {
            int i10 = i8 - 2;
            c0592iaArr2[8] = c0592iaArr[i10];
            c0592iaArr2[10] = c0592iaArrB[i10];
            c0592iaArr2[11] = c0592iaArrB2[i10];
        }
        if (i8 < c0592iaArr.length - 1) {
            int i11 = i8 + 1;
            c0592iaArr2[1] = c0592iaArr[i11];
            c0592iaArr2[6] = c0592iaArrB[i11];
            c0592iaArr2[7] = c0592iaArrB2[i11];
        }
        if (i8 < c0592iaArr.length - 2) {
            int i12 = i8 + 2;
            c0592iaArr2[9] = c0592iaArr[i12];
            c0592iaArr2[12] = c0592iaArrB[i12];
            c0592iaArr2[13] = c0592iaArrB2[i12];
        }
        for (int i13 = 0; i13 < 14 && !a(c0592ia, c0592iaArr2[i13]); i13++) {
        }
    }

    private static boolean a(C0592ia c0592ia, C0592ia c0592ia2) {
        if (c0592ia2 == null || !c0592ia2.g() || c0592ia2.a() != c0592ia.a()) {
            return false;
        }
        c0592ia.b(c0592ia2.c());
        return true;
    }

    int a() {
        return this.f44490d;
    }

    void a(C0588ha c0588ha) {
        this.f44489c = c0588ha;
    }

    void a(int i7, C0608ma c0608ma) {
        this.f44488b[i7] = c0608ma;
    }

    C0608ma a(int i7) {
        return this.f44488b[i7];
    }
}
