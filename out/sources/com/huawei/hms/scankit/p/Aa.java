package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;

/* JADX INFO: loaded from: classes5.dex */
final class Aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0654y f43958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Ya f43959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Ua f43960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f43961d;

    Aa(C0654y c0654y) throws C0546a {
        int iB = c0654y.b();
        if (iB < 21 || (iB & 3) != 1) {
            throw C0546a.a();
        }
        this.f43958a = c0654y;
    }

    private int a(int i7, int i8, int i9) {
        return this.f43961d ? this.f43958a.b(i8, i7) : this.f43958a.b(i7, i8) ? (i9 << 1) | 1 : i9 << 1;
    }

    byte[] b() throws C0546a {
        Ua uaC = c();
        Ya yaD = d();
        Ka ka = Ka.values()[uaC.a()];
        int iB = this.f43958a.b();
        ka.a(this.f43958a, iB);
        C0654y c0654yA = yaD.a();
        byte[] bArr = new byte[yaD.d()];
        int i7 = iB - 1;
        boolean z6 = true;
        int i8 = i7;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i8 > 0) {
            if (i8 == 6) {
                i8--;
            }
            for (int i12 = 0; i12 < iB; i12++) {
                int i13 = z6 ? i7 - i12 : i12;
                for (int i14 = 0; i14 < 2; i14++) {
                    int i15 = i8 - i14;
                    if (!c0654yA.b(i15, i13)) {
                        i11++;
                        i10 <<= 1;
                        if (this.f43958a.b(i15, i13)) {
                            i10 |= 1;
                        }
                        if (i11 == 8) {
                            bArr[i9] = (byte) i10;
                            i9++;
                            i10 = 0;
                            i11 = 0;
                        }
                    }
                }
            }
            z6 = !z6;
            i8 -= 2;
        }
        if (i9 == yaD.d()) {
            return bArr;
        }
        throw C0546a.a();
    }

    Ua c() throws C0546a {
        Ua ua = this.f43960c;
        if (ua != null) {
            return ua;
        }
        int iA = 0;
        int iA2 = 0;
        for (int i7 = 0; i7 < 6; i7++) {
            iA2 = a(i7, 8, iA2);
        }
        int iA3 = a(8, 7, a(8, 8, a(7, 8, iA2)));
        for (int i8 = 5; i8 >= 0; i8--) {
            iA3 = a(8, i8, iA3);
        }
        int iB = this.f43958a.b();
        int i9 = iB - 7;
        for (int i10 = iB - 1; i10 >= i9; i10--) {
            iA = a(8, i10, iA);
        }
        for (int i11 = iB - 8; i11 < iB; i11++) {
            iA = a(i11, 8, iA);
        }
        Ua uaA = Ua.a(iA3, iA);
        this.f43960c = uaA;
        if (uaA != null) {
            return uaA;
        }
        throw C0546a.a();
    }

    Ya d() throws C0546a {
        Ya ya = this.f43959b;
        if (ya != null) {
            return ya;
        }
        int iB = this.f43958a.b();
        int i7 = (iB - 17) / 4;
        if (i7 <= 6) {
            return Ya.c(i7);
        }
        int i8 = iB - 11;
        int iA = 0;
        int iA2 = 0;
        for (int i9 = 5; i9 >= 0; i9--) {
            for (int i10 = iB - 9; i10 >= i8; i10--) {
                iA2 = a(i10, i9, iA2);
            }
        }
        Ya yaA = Ya.a(iA2);
        if (yaA != null && yaA.c() == iB) {
            this.f43959b = yaA;
            return yaA;
        }
        for (int i11 = 5; i11 >= 0; i11--) {
            for (int i12 = iB - 9; i12 >= i8; i12--) {
                iA = a(i11, i12, iA);
            }
        }
        Ya yaA2 = Ya.a(iA);
        if (yaA2 == null || yaA2.c() != iB) {
            throw C0546a.a();
        }
        this.f43959b = yaA2;
        return yaA2;
    }

    void e() {
        if (this.f43960c == null) {
            return;
        }
        Ka.values()[this.f43960c.a()].a(this.f43958a, this.f43958a.b());
    }

    void a(boolean z6) {
        this.f43959b = null;
        this.f43960c = null;
        this.f43961d = z6;
    }

    void a() {
        int i7 = 0;
        while (i7 < this.f43958a.d()) {
            int i8 = i7 + 1;
            for (int i9 = i8; i9 < this.f43958a.b(); i9++) {
                if (this.f43958a.b(i7, i9) != this.f43958a.b(i9, i7)) {
                    this.f43958a.a(i9, i7);
                    this.f43958a.a(i7, i9);
                }
            }
            i7 = i8;
        }
    }
}
