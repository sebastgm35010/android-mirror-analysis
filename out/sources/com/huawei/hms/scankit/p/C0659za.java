package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C0659za {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0654y f44627a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f44630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f44631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f44632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f44633g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.huawei.hms.scankit.aiscan.common.A f44635i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<C0655ya> f44628b = new ArrayList(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f44634h = new int[3];

    C0659za(C0654y c0654y, int i7, int i8, int i9, int i10, float f7, com.huawei.hms.scankit.aiscan.common.A a7) {
        this.f44627a = c0654y;
        this.f44629c = i7;
        this.f44630d = i8;
        this.f44631e = i9;
        this.f44632f = i10;
        this.f44633g = f7;
        this.f44635i = a7;
    }

    C0655ya a() throws C0546a {
        C0655ya c0655yaA;
        int i7 = this.f44629c;
        int i8 = this.f44632f;
        int i9 = this.f44631e + i7;
        int i10 = this.f44630d + (i8 / 2);
        int[] iArr = new int[3];
        for (int i11 = 0; i11 < i8; i11++) {
            int i12 = ((i11 & 1) == 0 ? (i11 + 1) / 2 : -((i11 + 1) / 2)) + i10;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i13 = i7;
            while (i13 < i9 && !this.f44627a.b(i13, i12)) {
                i13++;
            }
            C0655ya c0655yaA2 = a(i12, i13, i9, iArr);
            if (c0655yaA2 != null) {
                return c0655yaA2;
            }
            if (a(iArr) && (c0655yaA = a(iArr, i12, i9)) != null) {
                return c0655yaA;
            }
        }
        if (this.f44628b.isEmpty()) {
            throw C0546a.a();
        }
        return this.f44628b.get(0);
    }

    private C0655ya a(int i7, int i8, int i9, int[] iArr) {
        C0655ya c0655yaA;
        int i10 = 0;
        while (i8 < i9) {
            if (!this.f44627a.b(i8, i7)) {
                if (i10 == 1) {
                    i10++;
                }
                iArr[i10] = iArr[i10] + 1;
            } else if (i10 == 1) {
                iArr[1] = iArr[1] + 1;
            } else if (i10 == 2) {
                if (a(iArr) && (c0655yaA = a(iArr, i7, i8)) != null) {
                    return c0655yaA;
                }
                iArr[0] = iArr[2];
                iArr[1] = 1;
                iArr[2] = 0;
                i10 = 1;
            } else {
                i10++;
                iArr[i10] = iArr[i10] + 1;
            }
            i8++;
        }
        return null;
    }

    private static float a(int[] iArr, int i7) {
        return (i7 - iArr[2]) - (iArr[1] / 2.0f);
    }

    private boolean a(int[] iArr) {
        float f7 = this.f44633g;
        float f8 = (3.0f * f7) / 4.0f;
        for (int i7 = 0; i7 < 3; i7++) {
            if (Math.abs(f7 - iArr[i7]) >= f8) {
                return false;
            }
        }
        return true;
    }

    private float a(int i7, int i8, int i9, int i10) {
        int i11;
        C0654y c0654y = this.f44627a;
        int iB = c0654y.b();
        int[] iArr = this.f44634h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i12 = i7;
        while (i12 >= 0 && c0654y.b(i8, i12)) {
            int i13 = iArr[1];
            if (i13 > i9) {
                break;
            }
            iArr[1] = i13 + 1;
            i12--;
        }
        if (i12 < 0 || iArr[1] > i9) {
            return Float.NaN;
        }
        while (i12 >= 0 && !c0654y.b(i8, i12)) {
            int i14 = iArr[0];
            if (i14 > i9) {
                break;
            }
            iArr[0] = i14 + 1;
            i12--;
        }
        if (iArr[0] > i9) {
            return Float.NaN;
        }
        int i15 = i7 + 1;
        while (i15 < iB && c0654y.b(i8, i15)) {
            int i16 = iArr[1];
            if (i16 > i9) {
                break;
            }
            iArr[1] = i16 + 1;
            i15++;
        }
        if (i15 == iB || iArr[1] > i9) {
            return Float.NaN;
        }
        while (i15 < iB && !c0654y.b(i8, i15)) {
            int i17 = iArr[2];
            if (i17 > i9) {
                break;
            }
            iArr[2] = i17 + 1;
            i15++;
        }
        int i18 = iArr[2];
        if (i18 <= i9 && (i11 = iArr[0] + iArr[1] + i18) < i10 * 3 && i11 * 3 > i10 && a(iArr)) {
            return a(iArr, i15);
        }
        return Float.NaN;
    }

    private C0655ya a(int[] iArr, int i7, int i8) {
        int i9 = iArr[0] + iArr[1] + iArr[2];
        float fA = a(iArr, i8);
        float fA2 = a(i7, (int) fA, iArr[1] * 3, i9);
        if (Float.isNaN(fA2)) {
            return null;
        }
        float f7 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (C0655ya c0655ya : this.f44628b) {
            if (c0655ya.a(f7, fA2, fA)) {
                return c0655ya.b(fA2, fA, f7);
            }
        }
        C0655ya c0655ya2 = new C0655ya(fA, fA2, f7);
        this.f44628b.add(c0655ya2);
        com.huawei.hms.scankit.aiscan.common.A a7 = this.f44635i;
        if (a7 == null) {
            return null;
        }
        a7.a(c0655ya2);
        return null;
    }
}
