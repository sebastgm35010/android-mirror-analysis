package com.google.android.libraries.geo.mapcore.api.model;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements Comparable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3785c;

    public z() {
    }

    public z(int i7, int i8) {
        this.f3783a = i7;
        this.f3784b = i8;
    }

    public static z A(double d7, double d8) {
        z zVar = new z();
        zVar.L(d7, d8);
        return zVar;
    }

    public static void F(z zVar, z zVar2, z zVar3) {
        zVar3.f3783a = zVar.f3783a + zVar2.f3783a;
        zVar3.f3784b = zVar.f3784b + zVar2.f3784b;
        zVar3.f3785c = zVar.f3785c + zVar2.f3785c;
    }

    public static void H(z zVar, z zVar2, float f7, z zVar3) {
        int i7 = zVar2.f3783a;
        int i8 = zVar.f3783a;
        zVar3.f3783a = ((int) ((i7 - i8) * f7)) + i8;
        int i9 = zVar2.f3784b;
        int i10 = zVar.f3784b;
        zVar3.f3784b = ((int) ((i9 - i10) * f7)) + i10;
        int i11 = zVar2.f3785c;
        int i12 = zVar.f3785c;
        zVar3.f3785c = ((int) (f7 * (i11 - i12))) + i12;
    }

    public static void I(z zVar, float f7, z zVar2) {
        float f8 = zVar.f3783a;
        float f9 = zVar.f3784b;
        float f10 = zVar.f3785c;
        float fSqrt = (float) Math.sqrt((f8 * f8) + (f9 * f9) + (f10 * f10));
        zVar2.f3783a = (int) ((f8 * f7) / fSqrt);
        zVar2.f3784b = (int) ((f9 * f7) / fSqrt);
        zVar2.f3785c = (int) ((f10 * f7) / fSqrt);
    }

    public static void N(z zVar, z zVar2, z zVar3) {
        zVar3.f3783a = zVar.f3783a - zVar2.f3783a;
        zVar3.f3784b = zVar.f3784b - zVar2.f3784b;
        zVar3.f3785c = zVar.f3785c - zVar2.f3785c;
    }

    public static int[] P(double d7, double d8) {
        int iRound = (int) Math.round(d8 * 0.017453292519943295d * 1.708913188941079E8d);
        if (iRound == 536870912) {
            iRound = d8 < 180.0d ? 536870911 : 536870912;
        }
        return new int[]{iRound, (int) Math.min(Math.max(Math.round(Math.log(Math.tan((d7 * 0.017453292519943295d * 0.5d) + 0.7853981633974483d)) * 1.708913188941079E8d), -2147483648L), 2147483647L)};
    }

    public static void R(z zVar, z zVar2, z zVar3, z zVar4) {
        float fM = m(zVar, zVar2, zVar3);
        if (fM <= 0.0f) {
            zVar4.U(zVar);
        } else if (fM >= 1.0f) {
            zVar4.U(zVar2);
        } else {
            H(zVar, zVar2, fM, zVar4);
        }
    }

    public static double a(z zVar, z zVar2) {
        z zVarC = zVar2.C(zVar);
        double dAtan2 = Math.atan2(zVarC.f3783a, zVarC.f3784b) * 57.29577951308232d;
        return dAtan2 < 0.0d ? dAtan2 + 360.0d : dAtan2;
    }

    public static double c(int i7) {
        double dAtan = Math.atan(Math.exp(((double) i7) * 5.8516723170686385E-9d)) - 0.7853981633974483d;
        return (dAtan + dAtan) * 57.29577951308232d;
    }

    public static double f(double d7) {
        return 5.36870912E8d / (Math.cos(d7 * 0.017453292519943295d) * 2.001511821194711E7d);
    }

    public static double g(z zVar, z zVar2) {
        return f(c((zVar.f3784b + zVar2.f3784b) / 2));
    }

    public static float j(z zVar, z zVar2, z zVar3, z zVar4) {
        R(zVar, zVar2, zVar3, zVar4);
        return zVar3.h(zVar4);
    }

    public static float k(z zVar, z zVar2, z zVar3, z zVar4) {
        R(zVar, zVar2, zVar3, zVar4);
        return zVar3.i(zVar4);
    }

    public static float m(z zVar, z zVar2, z zVar3) {
        int i7 = zVar2.f3783a;
        int i8 = zVar.f3783a;
        int i9 = i7 - i8;
        int i10 = zVar2.f3784b;
        int i11 = zVar.f3784b;
        int i12 = zVar2.f3785c;
        int i13 = zVar.f3785c;
        int i14 = zVar3.f3783a - i8;
        int i15 = zVar3.f3784b - i11;
        int i16 = zVar3.f3785c - i13;
        float f7 = i12 - i13;
        float f8 = i10 - i11;
        float f9 = i9;
        return (((f9 * i14) + (f8 * i15)) + (f7 * i16)) / (((f9 * f9) + (f8 * f8)) + (f7 * f7));
    }

    public static int n(int i7) {
        if (i7 < -536870912) {
            return -536870912;
        }
        if (i7 >= 536870912) {
            return 536870911;
        }
        return i7;
    }

    public static int s(int i7) {
        while (i7 < -536870912) {
            i7 += 1073741824;
        }
        while (i7 >= 536870912) {
            i7 -= 1073741824;
        }
        return i7;
    }

    public static z v(z zVar) {
        return new z(zVar.f3783a, zVar.f3784b, zVar.f3785c);
    }

    public static z w(int i7, int i8) {
        return A(((double) i7) * 1.0E-6d, ((double) i8) * 1.0E-6d);
    }

    public static z x(int i7, int i8) {
        return A(((double) i7) * 1.0E-7d, ((double) i8) * 1.0E-7d);
    }

    public static z y(com.google.android.libraries.navigation.internal.zs.b bVar) {
        if (bVar == null) {
            return null;
        }
        return A(bVar.f42701c, bVar.f42702d);
    }

    public static z z(r rVar) {
        if (rVar == null) {
            return null;
        }
        return A(rVar.f3765a, rVar.f3766b);
    }

    public final z B(z zVar, float f7) {
        z zVar2 = new z();
        H(this, zVar, f7, zVar2);
        return zVar2;
    }

    public final z C(z zVar) {
        return new z(this.f3783a - zVar.f3783a, this.f3784b - zVar.f3784b, this.f3785c - zVar.f3785c);
    }

    public final z D(z zVar) {
        int i7;
        int i8 = this.f3783a;
        int i9 = i8 - zVar.f3783a;
        if (i9 > 536870912) {
            i7 = -1073741824;
        } else {
            if (i9 >= -536870912) {
                return this;
            }
            i7 = 1073741824;
        }
        return new z(i8 + i7, this.f3784b);
    }

    public final String E() {
        DecimalFormat decimalFormat = new DecimalFormat("#.#######");
        return String.format(Locale.US, "%s,%s", decimalFormat.format(b()), decimalFormat.format(d()));
    }

    public final void G(z zVar) {
        zVar.f3783a = n(this.f3783a);
        zVar.f3784b = n(this.f3784b);
        zVar.f3785c = this.f3785c;
    }

    public final void J(int i7, int i8) {
        this.f3783a = i7;
        this.f3784b = i8;
        this.f3785c = 0;
    }

    public final void K(int i7, int i8, int i9) {
        this.f3783a = i7;
        this.f3784b = i8;
        this.f3785c = i9;
    }

    public final void L(double d7, double d8) {
        int[] iArrP = P(d7, d8);
        J(iArrP[0], iArrP[1]);
    }

    public final void M(int i7, int i8) {
        L(((double) i7) * 1.0E-7d, ((double) i8) * 1.0E-7d);
    }

    public final void O(z zVar) {
        zVar.f3783a = s(this.f3783a);
        zVar.f3784b = this.f3784b;
        zVar.f3785c = this.f3785c;
    }

    public final void Q(z zVar) {
        this.f3783a += zVar.f3783a;
        this.f3784b += zVar.f3784b;
        this.f3785c += zVar.f3785c;
    }

    public final void S(double d7) {
        double dCos = Math.cos(d7);
        double dSin = Math.sin(d7);
        double d8 = this.f3783a;
        double d9 = this.f3784b;
        this.f3783a = (int) Math.round((d8 * dCos) - (d9 * dSin));
        this.f3784b = (int) Math.round((d8 * dSin) + (d9 * dCos));
    }

    public final void T(float f7) {
        this.f3783a = (int) (this.f3783a * f7);
        this.f3784b = (int) (this.f3784b * f7);
        this.f3785c = (int) (this.f3785c * f7);
    }

    public final void U(z zVar) {
        this.f3783a = zVar.f3783a;
        this.f3784b = zVar.f3784b;
        this.f3785c = zVar.f3785c;
    }

    public final double b() {
        return c(this.f3784b);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        z zVar = (z) obj;
        int i7 = this.f3783a;
        int i8 = zVar.f3783a;
        return (i7 == i8 && (i7 = this.f3784b) == (i8 = zVar.f3784b)) ? this.f3785c - zVar.f3785c : i7 - i8;
    }

    public final double d() {
        double d7 = ((double) this.f3783a) * 5.8516723170686385E-9d * 57.29577951308232d;
        while (d7 > 180.0d) {
            d7 -= 360.0d;
        }
        while (d7 < -180.0d) {
            d7 += 360.0d;
        }
        return d7;
    }

    public final double e() {
        return f(b());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z) {
            z zVar = (z) obj;
            if (this.f3783a == zVar.f3783a && this.f3784b == zVar.f3784b && this.f3785c == zVar.f3785c) {
                return true;
            }
        }
        return false;
    }

    public final float h(z zVar) {
        return (float) Math.sqrt(i(zVar));
    }

    public final int hashCode() {
        int i7 = this.f3783a;
        int i8 = this.f3784b;
        int i9 = this.f3785c;
        int i10 = i8 - i9;
        int i11 = ((i7 - i8) - i9) ^ (i9 >> 13);
        int i12 = (i10 - i11) ^ (i11 << 8);
        int i13 = ((i9 - i11) - i12) ^ (i12 >> 13);
        int i14 = ((i11 - i12) - i13) ^ (i13 >> 12);
        int i15 = ((i12 - i13) - i14) ^ (i14 << 16);
        int i16 = ((i13 - i14) - i15) ^ (i15 >> 5);
        int i17 = ((i14 - i15) - i16) ^ (i16 >> 3);
        int i18 = i16 - i17;
        int i19 = ((i15 - i16) - i17) ^ (i17 << 10);
        return (i19 >> 15) ^ (i18 - i19);
    }

    public final float i(z zVar) {
        int i7 = this.f3783a - zVar.f3783a;
        int i8 = this.f3784b - zVar.f3784b;
        int i9 = this.f3785c - zVar.f3785c;
        float f7 = i8;
        float f8 = i7;
        float f9 = (f8 * f8) + (f7 * f7);
        float f10 = i9;
        return f9 + (f10 * f10);
    }

    public final float l(z zVar) {
        return (float) (((double) h(zVar)) / g(this, zVar));
    }

    public final int o() {
        return (int) Math.round(b() * 1000000.0d);
    }

    public final int p() {
        return (int) Math.round(b() * 1.0E7d);
    }

    public final int q() {
        return (int) Math.round(d() * 1000000.0d);
    }

    public final int r() {
        return (int) Math.round(d() * 1.0E7d);
    }

    public final r t() {
        return new r(b(), d());
    }

    public final String toString() {
        return "(" + this.f3783a + "," + this.f3784b + "," + this.f3785c + ")";
    }

    public final z u(z zVar) {
        return new z(this.f3783a + zVar.f3783a, this.f3784b + zVar.f3784b, this.f3785c + zVar.f3785c);
    }

    public z(int i7, int i8, int i9) {
        this.f3783a = i7;
        this.f3784b = i8;
        this.f3785c = i9;
    }

    public z(z zVar) {
        this.f3783a = zVar.f3783a;
        this.f3784b = zVar.f3784b;
        this.f3785c = zVar.f3785c;
    }
}
