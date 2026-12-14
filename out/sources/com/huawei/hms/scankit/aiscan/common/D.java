package com.huawei.hms.scankit.aiscan.common;

import com.huawei.hms.scankit.p.C0646w;
import com.huawei.hms.scankit.p._a;
import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.Collection;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public class D {
    public static byte[] a(C0646w c0646w, Map<EnumC0549d, Object> map, x xVar, int[] iArr, double[] dArr) throws C0546a {
        if (c0646w == null) {
            return null;
        }
        Collection collection = map != null ? (Collection) map.get(EnumC0549d.f43716b) : null;
        if ((collection != null && !collection.contains(BarcodeFormat.QR_CODE) && !collection.contains(BarcodeFormat.PDF_417)) || xVar == null || xVar.i() != null) {
            iArr[0] = c0646w.e();
            iArr[1] = c0646w.c();
            return c0646w.d();
        }
        if (collection != null) {
            collection.clear();
            EnumC0549d enumC0549d = EnumC0549d.f43716b;
            map.remove(enumC0549d);
            collection.add(xVar.b());
            map.put(enumC0549d, collection);
        } else if (map != null) {
            EnumC0549d enumC0549d2 = EnumC0549d.f43716b;
            map.remove(enumC0549d2);
            Vector vector = new Vector();
            vector.add(xVar.b());
            map.put(enumC0549d2, vector);
        }
        float f7 = 3.0f / _a.f44294e;
        if (f7 < 1.0f) {
            f7 = 1.0f;
        }
        dArr[5] = f7;
        return a(c0646w, xVar.h(), dArr, iArr);
    }

    private static byte[] a(C0646w c0646w, z[] zVarArr, double[] dArr, int[] iArr) throws C0546a {
        if (zVarArr == null) {
            iArr[0] = c0646w.e();
            iArr[1] = c0646w.c();
            return c0646w.d();
        }
        int iE = c0646w.e();
        int iB = iE;
        int iC = c0646w.c();
        int iB2 = 0;
        int iC2 = 0;
        for (z zVar : zVarArr) {
            if (zVar != null) {
                if (((int) zVar.b()) < iB) {
                    iB = (int) zVar.b();
                }
                if (((int) zVar.c()) < iC) {
                    iC = (int) zVar.c();
                }
                if (((int) zVar.b()) > iB2) {
                    iB2 = (int) zVar.b();
                }
                if (((int) zVar.c()) > iC2) {
                    iC2 = (int) zVar.c();
                }
            }
        }
        return a(zVarArr, c0646w, iArr, Math.max(iB2 - iB, iC2 - iC), dArr);
    }

    private static byte[] a(z[] zVarArr, C0646w c0646w, int[] iArr, float f7, double[] dArr) throws C0546a {
        float fB = zVarArr[0].b();
        float fB2 = zVarArr[1].b();
        float fB3 = zVarArr[2].b();
        float fC = zVarArr[0].c();
        float fC2 = zVarArr[1].c();
        float fC3 = zVarArr[2].c();
        if (fB >= 0.0f && fB2 >= 0.0f && fB3 >= 0.0f && fC >= 0.0f && fC2 >= 0.0f && fC3 >= 0.0f && fB <= c0646w.e() && fB2 <= c0646w.e() && fB3 <= c0646w.e() && fC <= c0646w.c() && fC2 <= c0646w.c() && fC3 <= c0646w.c()) {
            int i7 = ((int) (fC + fC3)) / 2;
            int i8 = (int) ((((int) (fB + fB3)) / 2) - f7);
            if (i8 < 0) {
                i8 = 0;
            }
            int i9 = (int) (i7 - f7);
            if (i9 < 0) {
                i9 = 0;
            }
            int iC = ((int) f7) * 2;
            int iE = i8 + iC <= c0646w.e() ? iC : c0646w.e() - i8;
            if (i9 + iC > c0646w.c()) {
                iC = c0646w.c() - i9;
            }
            C0646w c0646wA = c0646w.a(i8, i9, iE, iC);
            double degrees = dArr[0] + Math.toDegrees(a(zVarArr[0], zVarArr[1])) + 90.0d;
            dArr[0] = degrees;
            dArr[1] = i8;
            dArr[2] = i9;
            double d7 = iE;
            dArr[3] = d7;
            double d8 = iC;
            dArr[4] = d8;
            double radians = Math.toRadians(degrees);
            int iAbs = (int) (((Math.abs(Math.sin(radians)) * d7) + (Math.abs(Math.cos(radians)) * d8)) * dArr[5]);
            int iAbs2 = (int) (((d8 * Math.abs(Math.sin(radians))) + (d7 * Math.abs(Math.cos(radians)))) * dArr[5]);
            iArr[0] = iAbs2;
            iArr[1] = iAbs;
            byte[] bArrImageRotate = LoadOpencvJNIUtil.imageRotate(c0646wA.d(), c0646wA.c(), c0646wA.e(), iAbs, iAbs2, (float) dArr[0], dArr[5]);
            if (bArrImageRotate != null) {
                return bArrImageRotate;
            }
            iArr[0] = c0646w.e();
            iArr[1] = c0646w.c();
            return c0646w.d();
        }
        iArr[0] = c0646w.e();
        iArr[1] = c0646w.c();
        throw C0546a.a();
    }

    public static double a(z zVar, z zVar2) {
        return Math.atan2(zVar2.c() - zVar.c(), zVar2.b() - zVar.b());
    }

    public static z[] a(z[] zVarArr, int i7, int i8, double[] dArr) {
        z[] zVarArr2;
        int i9;
        z zVar = null;
        if (zVarArr == null) {
            return null;
        }
        double d7 = dArr[3];
        int i10 = d7 != 0.0d ? (int) d7 : i7;
        double d8 = dArr[4];
        int i11 = d8 != 0.0d ? (int) d8 : i8;
        double d9 = dArr[5];
        z[] zVarArr3 = new z[zVarArr.length];
        int i12 = 0;
        double radians = Math.toRadians(dArr[0]);
        double dCos = Math.cos(radians) * d9;
        double dSin = Math.sin(radians) * d9;
        double d10 = i11;
        double d11 = i10;
        double dAbs = (((Math.abs(dSin) - dSin) * d10) + ((Math.abs(dCos) - dCos) * d11)) / 2.0d;
        double d12 = -dSin;
        double dAbs2 = ((d10 * (Math.abs(dCos) - dCos)) + (d11 * (Math.abs(dSin) + dSin))) / 2.0d;
        while (i12 < zVarArr.length) {
            z zVar2 = zVarArr[i12];
            if (zVar2 != null) {
                zVarArr2 = zVarArr3;
                i9 = i12;
                double dB = (((((double) zVar2.b()) - dAbs) * dCos) + ((dAbs2 - ((double) zVar2.c())) * dSin)) / ((dCos * dCos) - (dSin * d12));
                zVarArr2[i9] = new z(Math.round(dB) + ((long) ((int) dArr[1])), Math.round(dSin == 0.0d ? (((double) zVar2.c()) - dAbs2) / dCos : ((((double) zVar2.b()) - dAbs) - (dCos * dB)) / dSin) + ((long) ((int) dArr[2])));
                zVar = null;
            } else {
                zVarArr2 = zVarArr3;
                i9 = i12;
                zVarArr2[i9] = zVar;
            }
            i12 = i9 + 1;
            d12 = d12;
            zVarArr3 = zVarArr2;
        }
        return zVarArr3;
    }
}
