package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bg f3712a = new bg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3714c;

    public bg() {
        this.f3713b = 0.0f;
        this.f3714c = 0.0f;
    }

    public static float a(bg bgVar, bg bgVar2, bg bgVar3) {
        float f7 = bgVar2.f3713b;
        float f8 = bgVar.f3713b;
        float f9 = bgVar2.f3714c;
        float f10 = bgVar.f3714c;
        return ((f7 - f8) * (bgVar3.f3714c - f10)) - ((f9 - f10) * (bgVar3.f3713b - f8));
    }

    public static float b(bg bgVar, bg bgVar2) {
        return (float) Math.hypot(bgVar.f3713b - bgVar2.f3713b, bgVar.f3714c - bgVar2.f3714c);
    }

    public static float e(bg bgVar, bg bgVar2) {
        float f7 = bgVar.f3713b - bgVar2.f3713b;
        float f8 = bgVar.f3714c - bgVar2.f3714c;
        return (f7 * f7) + (f8 * f8);
    }

    public static void f(bg bgVar, bg bgVar2, float f7, bg bgVar3) {
        float f8 = bgVar2.f3713b;
        float f9 = bgVar.f3713b;
        bgVar3.f3713b = ((f8 - f9) * f7) + f9;
        float f10 = bgVar2.f3714c;
        float f11 = bgVar.f3714c;
        bgVar3.f3714c = (f7 * (f10 - f11)) + f11;
    }

    public static void g(bg bgVar, bg bgVar2, bg bgVar3) {
        float f7 = bgVar2.f3713b;
        float f8 = bgVar2.f3714c;
        float f9 = bgVar.f3713b;
        float f10 = bgVar.f3714c;
        bgVar3.f3713b = (f9 * f7) - (f10 * f8);
        bgVar3.f3714c = (f9 * f8) + (f10 * f7);
    }

    public static boolean h(bg bgVar, bg bgVar2, bg bgVar3, bg bgVar4, bg bgVar5) {
        float f7 = bgVar2.f3713b;
        float f8 = bgVar.f3713b;
        float f9 = f7 - f8;
        float f10 = bgVar2.f3714c;
        float f11 = bgVar.f3714c;
        float f12 = f10 - f11;
        float f13 = bgVar4.f3713b;
        float f14 = bgVar3.f3713b;
        float f15 = f13 - f14;
        float f16 = bgVar4.f3714c;
        float f17 = bgVar3.f3714c;
        float f18 = f16 - f17;
        float f19 = (f9 * f18) - (f12 * f15);
        if (f19 == 0.0f) {
            return false;
        }
        float f20 = (((f14 - f8) * f18) - (f15 * (f17 - f11))) / f19;
        if (f20 < 0.0f || f20 > 1.0f) {
            return false;
        }
        float f21 = (-(((f8 - f14) * f12) - ((f11 - f17) * f9))) / f19;
        if (f21 < 0.0f || f21 > 1.0f) {
            return false;
        }
        bgVar5.f3713b = f8 + (f9 * f20);
        bgVar5.f3714c = f11 + (f20 * f12);
        return true;
    }

    public static void j(bg bgVar, bg bgVar2, bg bgVar3) {
        bgVar3.f3713b = bgVar.f3713b + bgVar2.f3713b;
        bgVar3.f3714c = bgVar.f3714c + bgVar2.f3714c;
    }

    public static void k(bg bgVar, float f7, bg bgVar2) {
        bgVar2.f3713b = bgVar.f3713b * f7;
        bgVar2.f3714c = bgVar.f3714c * f7;
    }

    public static void l(bg bgVar, bg bgVar2) {
        bgVar2.f3713b = -bgVar.f3713b;
        bgVar2.f3714c = -bgVar.f3714c;
    }

    public static void m(bg bgVar, bg bgVar2) {
        float fD = bgVar.d();
        if (fD == 0.0f) {
            bgVar2.f3713b = 0.0f;
            bgVar2.f3714c = 0.0f;
        } else {
            bgVar2.f3713b = bgVar.f3713b / fD;
            bgVar2.f3714c = bgVar.f3714c / fD;
        }
    }

    public static void n(bg bgVar, bg bgVar2) {
        float f7 = bgVar.f3713b;
        bgVar2.f3713b = -bgVar.f3714c;
        bgVar2.f3714c = f7;
    }

    public static void r(bg bgVar, bg bgVar2, bg bgVar3) {
        bgVar3.f3713b = bgVar.f3713b - bgVar2.f3713b;
        bgVar3.f3714c = bgVar.f3714c - bgVar2.f3714c;
    }

    public final float c(bg bgVar) {
        return (this.f3713b * bgVar.f3713b) + (this.f3714c * bgVar.f3714c);
    }

    public final float d() {
        return (float) Math.hypot(this.f3713b, this.f3714c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == bg.class) {
            bg bgVar = (bg) obj;
            if (this.f3713b == bgVar.f3713b && this.f3714c == bgVar.f3714c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f3713b) ^ Float.floatToIntBits(this.f3714c);
    }

    public final void i(float f7, float f8) {
        this.f3713b += f7;
        this.f3714c += f8;
    }

    public final void o(float f7) {
        this.f3713b *= f7;
        this.f3714c *= f7;
    }

    public final void p(float f7, float f8) {
        this.f3713b = f7;
        this.f3714c = f8;
    }

    public final void q(bg bgVar) {
        this.f3713b = bgVar.f3713b;
        this.f3714c = bgVar.f3714c;
    }

    public final String toString() {
        return "(" + this.f3713b + "," + this.f3714c + ")";
    }

    public bg(float f7, float f8) {
        this.f3713b = f7;
        this.f3714c = f8;
    }

    public bg(bg bgVar) {
        this.f3713b = bgVar.f3713b;
        this.f3714c = bgVar.f3714c;
    }
}
