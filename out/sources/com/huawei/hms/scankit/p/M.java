package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.C0546a;
import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static N f44106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C0646w f44107b;

    public static List<L> a(boolean z6, C0646w c0646w, int i7, boolean z7) {
        int iE = c0646w.e();
        int iC = c0646w.c();
        byte[] bArrB = c0646w.a().c().b();
        N n6 = new N();
        f44106a = n6;
        n6.a(z6, bArrB, iC, iE, i7, z7);
        return f44106a.f44111a;
    }

    public static boolean a(boolean z6, C0646w c0646w, L l6) throws C0546a {
        float fI;
        int iE = c0646w.e();
        int iC = c0646w.c();
        float[] fArr = {l6.j(), l6.k(), l6.f(), l6.c()};
        if (z6) {
            l6.f44094n = Math.max(l6.m(), l6.l());
            l6.f44095o = Math.min(l6.m(), l6.l());
            fI = l6.i();
            if (l6.g() == 11.0f || l6.g() == 0.0f) {
                fI = 0.0f;
            }
            l6.f44102v = Math.max(fArr[2], fArr[3]);
            l6.f44098r = (int) Math.max(((double) fArr[0]) - (((double) fArr[2]) * 0.5d), 0.0d);
            l6.f44099s = (int) Math.max(((double) fArr[1]) - (((double) fArr[3]) * 0.5d), 0.0d);
        } else {
            fI = l6.i();
            l6.f44102v = Math.max(fArr[2], fArr[3]);
            l6.f44098r = (int) l6.d();
            l6.f44099s = (int) l6.e();
        }
        l6.f44096p = Math.min(iE - l6.f44098r, (int) fArr[2]);
        int iMin = Math.min(iC - l6.f44099s, (int) fArr[3]);
        l6.f44097q = iMin;
        int i7 = l6.f44096p;
        if (i7 > 0 && iMin > 0) {
            C0646w c0646wA = c0646w.a(l6.f44098r, l6.f44099s, i7, iMin);
            f44107b = c0646wA;
            a(c0646wA, fI, l6, fArr);
            return true;
        }
        throw C0546a.a("crop_w <= 0 || crop_h <= 0");
    }

    private static void a(C0646w c0646w, float f7, L l6, float[] fArr) {
        float fMin;
        float fMax;
        float radians = (float) Math.toRadians(f7);
        double d7 = radians;
        int iAbs = (int) ((((double) l6.f44096p) * Math.abs(Math.sin(d7))) + (((double) l6.f44097q) * Math.abs(Math.cos(d7))));
        int iAbs2 = (int) ((((double) l6.f44097q) * Math.abs(Math.sin(d7))) + (((double) l6.f44096p) * Math.abs(Math.cos(d7))));
        float[] fArr2 = l6.f44093m;
        fArr2[0] = iAbs2 * 0.5f;
        fArr2[1] = iAbs * 0.5f;
        fArr2[2] = (iAbs2 - l6.f44096p) * 0.5f;
        fArr2[3] = (iAbs - l6.f44097q) * 0.5f;
        fArr2[4] = radians;
        if (f7 == 0.0f) {
            l6.f44100t = 0;
            l6.f44101u = 0;
            l6.f44092l = c0646w;
            return;
        }
        C0646w c0646w2 = new C0646w(new A(new com.huawei.hms.scankit.aiscan.common.r(LoadOpencvJNIUtil.imageRotate(c0646w.a().c().b(), l6.f44097q, l6.f44096p, iAbs, iAbs2, f7, 1.0d), iAbs2, iAbs, 0, 0, iAbs2, iAbs, false)));
        if ((l6.g() == 3.0f || l6.g() == 4.0f) && c0646w2.c() > c0646w2.e()) {
            fMin = Math.min(fArr[2], fArr[3]);
            fMax = Math.max(fArr[2], fArr[3]);
        } else {
            fMin = Math.max(fArr[2], fArr[3]);
            fMax = Math.min(fArr[2], fArr[3]);
        }
        l6.f44100t = (int) Math.max((((double) iAbs2) * 0.5d) - (((double) fMin) * 0.5d), 0.0d);
        l6.f44101u = (int) Math.max((((double) iAbs) * 0.5d) - (((double) fMax) * 0.5d), 0.0d);
        l6.f44092l = c0646w2.a(l6.f44100t, l6.f44101u, Math.min(iAbs2 - l6.f44100t, (int) fMin), Math.min(iAbs - l6.f44101u, (int) fMax));
    }

    public static void a(C0654y c0654y, com.huawei.hms.scankit.aiscan.common.x xVar, float f7, L l6) {
        int iC;
        int iC2;
        com.huawei.hms.scankit.aiscan.common.z[] zVarArrH = xVar.h();
        float fMin = Math.min(zVarArrH[0].b(), zVarArrH[1].b());
        float fMax = Math.max(zVarArrH[0].b(), zVarArrH[1].b());
        float fC = zVarArrH[0].c();
        if (fMax > c0654y.d() - 1) {
            fMax = c0654y.d() - 1;
        }
        float f8 = fMax;
        float fB = fC > ((float) (c0654y.b() - 1)) ? c0654y.b() - 1 : fC;
        int iB = c0654y.b();
        try {
            int[] iArrA = a(c0654y, zVarArrH, fMin, f8, fB, iB, new int[iB]);
            iC = iArrA[0];
            iC2 = iArrA[1];
        } catch (IndexOutOfBoundsException unused) {
            iC = (int) zVarArrH[0].c();
            iC2 = (int) zVarArrH[0].c();
        }
        float f9 = iC;
        float f10 = iC2;
        com.huawei.hms.scankit.aiscan.common.z[] zVarArr = {new com.huawei.hms.scankit.aiscan.common.z(fMin, f9), new com.huawei.hms.scankit.aiscan.common.z(f8, f9), new com.huawei.hms.scankit.aiscan.common.z(f8, f10), new com.huawei.hms.scankit.aiscan.common.z(fMin, f10)};
        if (l6 != null) {
            a(zVarArr, f7, l6);
        }
        xVar.a();
        xVar.a(zVarArr);
    }

    private static int[] a(C0654y c0654y, com.huawei.hms.scankit.aiscan.common.z[] zVarArr, float f7, float f8, float f9, int i7, int[] iArr) {
        int i8;
        int iC;
        int iC2;
        int i9 = (int) f7;
        int i10 = i9;
        int i11 = 0;
        while (true) {
            i8 = ((int) f8) - 1;
            if (i10 >= i8) {
                break;
            }
            int i12 = (int) f9;
            boolean zB = c0654y.b(i10, i12);
            i10++;
            if (c0654y.b(i10, i12) ^ zB) {
                i11++;
            }
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i7; i14++) {
            int i15 = i9;
            int i16 = 0;
            while (i15 < i8) {
                boolean zB2 = c0654y.b(i15, i14);
                i15++;
                if (zB2 ^ c0654y.b(i15, i14)) {
                    i16++;
                }
            }
            float f10 = i11;
            if (i16 > 1.5f * f10) {
                i16 = 0;
            }
            if (i16 < f10 * 0.5f) {
                i16 = 0;
            }
            iArr[i14] = i16;
            if (i16 > i13) {
                i13 = i16;
            }
        }
        if (i13 > 0) {
            float[] fArr = new float[i7];
            for (int i17 = 0; i17 < i7; i17++) {
                fArr[i17] = iArr[i17] / i13;
            }
            float f11 = 0.0f;
            for (int i18 = 0; i18 < i7; i18++) {
                f11 += fArr[i18];
            }
            float f12 = f11 / i7;
            if (f12 > 1.0d) {
                f12 = 0.99f;
            }
            iC = (int) f9;
            iC2 = iC;
            while (true) {
                if (iC2 < 0) {
                    iC2 = 0;
                    break;
                }
                if (fArr[iC2] < f12) {
                    break;
                }
                iC2--;
            }
            while (true) {
                if (iC >= i7) {
                    iC = 0;
                    break;
                }
                if (fArr[iC] < f12) {
                    break;
                }
                iC++;
            }
        } else {
            iC = 0;
            iC2 = 0;
        }
        if (iC2 == 0 && iC == 0) {
            iC2 = ((int) zVarArr[0].c()) + (-10) < 0 ? 0 : ((int) zVarArr[0].c()) - 10;
            iC = i7 - 1;
            if (((int) zVarArr[0].c()) + 10 <= iC) {
                iC = ((int) zVarArr[0].c()) + 10;
            }
        }
        return new int[]{iC2, iC};
    }

    private static com.huawei.hms.scankit.aiscan.common.z a(float f7, float f8, L l6) {
        float[] fArr = l6.f44093m;
        if (fArr != null && fArr.length == 5) {
            float f9 = -fArr[4];
            double d7 = f7 - fArr[0];
            double d8 = f9;
            double dCos = (d7 * Math.cos(d8)) + (((double) (f8 - l6.f44093m[1])) * Math.sin(d8));
            float f10 = l6.f44093m[0];
            int i7 = (int) (dCos + ((double) f10));
            double dSin = (((double) (-(f7 - f10))) * Math.sin(d8)) + (((double) (f8 - l6.f44093m[1])) * Math.cos(d8));
            float[] fArr2 = l6.f44093m;
            return new com.huawei.hms.scankit.aiscan.common.z((i7 - fArr2[2]) + l6.f44098r, (((int) (dSin + ((double) fArr2[1]))) - fArr2[3]) + l6.f44099s);
        }
        return new com.huawei.hms.scankit.aiscan.common.z(f7, f8);
    }

    public static void a(com.huawei.hms.scankit.aiscan.common.z[] zVarArr, float f7, L l6) {
        if (l6 == null || zVarArr == null) {
            return;
        }
        for (int i7 = 0; i7 < zVarArr.length; i7++) {
            zVarArr[i7] = a((zVarArr[i7].b() * f7) + l6.f44100t, (zVarArr[i7].c() * f7) + l6.f44101u, l6);
        }
    }
}
