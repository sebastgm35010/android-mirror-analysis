package com.huawei.hms.scankit.aiscan.common;

import com.huawei.hms.scankit.p.C0654y;

/* JADX INFO: loaded from: classes5.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0654y f43679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f43680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f43681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f43682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f43683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f43684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f43685g;

    public F(C0654y c0654y) throws C0546a {
        this(c0654y, 10, c0654y.d() / 2, c0654y.b() / 2);
    }

    private z[] b(int[] iArr) throws C0546a {
        int i7 = iArr[1] - iArr[0];
        z zVarA = null;
        z zVarA2 = null;
        for (int i8 = 1; zVarA2 == null && i8 < i7; i8++) {
            int i9 = iArr[0];
            int i10 = iArr[3];
            zVarA2 = a(i9, i10 - i8, i9 + i8, i10);
        }
        if (zVarA2 == null) {
            throw C0546a.a();
        }
        z zVarA3 = null;
        for (int i11 = 1; zVarA3 == null && i11 < i7; i11++) {
            int i12 = iArr[0];
            int i13 = iArr[2];
            zVarA3 = a(i12, i13 + i11, i12 + i11, i13);
        }
        if (zVarA3 == null) {
            throw C0546a.a();
        }
        z zVarA4 = null;
        for (int i14 = 1; zVarA4 == null && i14 < i7; i14++) {
            int i15 = iArr[1];
            int i16 = iArr[2];
            zVarA4 = a(i15, i16 + i14, i15 - i14, i16);
        }
        if (zVarA4 == null) {
            throw C0546a.a();
        }
        for (int i17 = 1; zVarA == null && i17 < i7; i17++) {
            int i18 = iArr[1];
            int i19 = iArr[3];
            zVarA = a(i18, i19 - i17, i18 - i17, i19);
        }
        if (zVarA != null) {
            return a(zVarA, zVarA2, zVarA4, zVarA3);
        }
        throw C0546a.a();
    }

    private void c(int[] iArr) {
        while (true) {
            int i7 = iArr[0];
            if (i7 < 0) {
                return;
            }
            boolean zA = a(iArr[2], iArr[3], i7, false);
            if (zA) {
                iArr[0] = iArr[0] - 1;
                iArr[5] = 1;
                iArr[9] = 1;
            } else if (iArr[9] != 1) {
                iArr[0] = iArr[0] - 1;
            }
            if (!zA && iArr[9] == 1) {
                return;
            }
        }
    }

    private void d(int[] iArr) {
        while (true) {
            int i7 = iArr[1];
            if (i7 >= this.f43681c) {
                return;
            }
            boolean zA = a(iArr[2], iArr[3], i7, false);
            if (zA) {
                iArr[1] = iArr[1] + 1;
                iArr[5] = 1;
                iArr[7] = 1;
            } else if (iArr[7] != 1) {
                iArr[1] = iArr[1] + 1;
            }
            if (!zA && iArr[7] == 1) {
                return;
            }
        }
    }

    private void e(int[] iArr) {
        while (true) {
            int i7 = iArr[2];
            if (i7 < 0) {
                return;
            }
            boolean zA = a(iArr[0], iArr[1], i7, true);
            if (zA) {
                iArr[2] = iArr[2] - 1;
                iArr[5] = 1;
                iArr[10] = 1;
            } else if (iArr[10] != 1) {
                iArr[2] = iArr[2] - 1;
            }
            if (!zA && iArr[10] == 1) {
                return;
            }
        }
    }

    public z[] a() throws C0546a {
        int[] iArr = {this.f43682d, this.f43683e, this.f43685g, this.f43684f, 0, 1, 0, 0, 0, 0, 0};
        while (iArr[5] == 1) {
            iArr[5] = 0;
            d(iArr);
            if (iArr[1] >= this.f43681c) {
                iArr[4] = 1;
                break;
            }
            a(iArr);
            if (iArr[3] >= this.f43680b) {
                iArr[4] = 1;
                break;
            }
            c(iArr);
            if (iArr[0] < 0) {
                iArr[4] = 1;
                break;
            }
            e(iArr);
            if (iArr[2] < 0) {
                iArr[4] = 1;
                break;
            }
            if (iArr[5] == 1) {
                iArr[6] = 1;
            }
        }
        if (iArr[4] == 1 || iArr[6] != 1) {
            throw C0546a.a();
        }
        return b(iArr);
    }

    public F(C0654y c0654y, int i7, int i8, int i9) throws C0546a {
        this.f43679a = c0654y;
        int iB = c0654y.b();
        this.f43680b = iB;
        int iD = c0654y.d();
        this.f43681c = iD;
        int i10 = i7 / 2;
        int i11 = i8 - i10;
        this.f43682d = i11;
        int i12 = i8 + i10;
        this.f43683e = i12;
        int i13 = i9 - i10;
        this.f43685g = i13;
        int i14 = i9 + i10;
        this.f43684f = i14;
        if (i13 < 0 || i11 < 0 || i14 >= iB || i12 >= iD) {
            throw C0546a.a();
        }
    }

    private void a(int[] iArr) {
        while (true) {
            int i7 = iArr[3];
            if (i7 >= this.f43680b) {
                return;
            }
            boolean zA = a(iArr[0], iArr[1], i7, true);
            if (zA) {
                iArr[3] = iArr[3] + 1;
                iArr[5] = 1;
                iArr[8] = 1;
            } else if (iArr[8] != 1) {
                iArr[3] = iArr[3] + 1;
            }
            if (!zA && iArr[8] == 1) {
                return;
            }
        }
    }

    private z a(float f7, float f8, float f9, float f10) {
        int iA = n.a(n.a(f7, f8, f9, f10));
        float f11 = iA;
        float f12 = (f9 - f7) / f11;
        float f13 = (f10 - f8) / f11;
        for (int i7 = 0; i7 < iA; i7++) {
            float f14 = i7;
            int iA2 = n.a((f14 * f12) + f7);
            int iA3 = n.a((f14 * f13) + f8);
            if (this.f43679a.b(iA2, iA3)) {
                return new z(iA2, iA3);
            }
        }
        return null;
    }

    private z[] a(z zVar, z zVar2, z zVar3, z zVar4) {
        float fB = zVar.b();
        float fC = zVar.c();
        float fB2 = zVar2.b();
        float fC2 = zVar2.c();
        float fB3 = zVar3.b();
        float fC3 = zVar3.c();
        float fB4 = zVar4.b();
        float fC4 = zVar4.c();
        if (fB < this.f43681c / 2.0f) {
            return new z[]{new z(fB4 - 1.0f, fC4 + 1.0f), new z(fB2 + 1.0f, fC2 + 1.0f), new z(fB3 - 1.0f, fC3 - 1.0f), new z(fB + 1.0f, fC - 1.0f)};
        }
        return new z[]{new z(fB4 + 1.0f, fC4 + 1.0f), new z(fB2 + 1.0f, fC2 - 1.0f), new z(fB3 - 1.0f, fC3 + 1.0f), new z(fB - 1.0f, fC - 1.0f)};
    }

    private boolean a(int i7, int i8, int i9, boolean z6) {
        if (z6) {
            while (i7 <= i8) {
                if (this.f43679a.b(i7, i9)) {
                    return true;
                }
                i7++;
            }
            return false;
        }
        while (i7 <= i8) {
            if (this.f43679a.b(i9, i7)) {
                return true;
            }
            i7++;
        }
        return false;
    }
}
