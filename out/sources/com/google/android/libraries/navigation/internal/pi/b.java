package com.google.android.libraries.navigation.internal.pi;

import com.google.android.libraries.geo.mapcore.api.model.bg;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected double f31905b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final bg f31913j = new bg();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bg f31904a = new bg();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final bg f31906c = new bg();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final bg f31907d = new bg();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bg f31908e = new bg();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bg f31909f = new bg();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bg f31910g = new bg();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bg f31911h = new bg();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f31912i = new a();

    private final boolean h(bg bgVar, bg bgVar2) {
        float fC = bgVar2.c(bgVar2);
        float fAbs = Math.abs(bgVar.c(bgVar2));
        return fAbs >= fC && fAbs >= fC + (Math.abs(this.f31906c.c(bgVar2)) + Math.abs(this.f31907d.c(bgVar2)));
    }

    private static boolean i(bg bgVar, bg bgVar2, a aVar) {
        float fC = bgVar2.c(bgVar2);
        float fAbs = Math.abs(bgVar.c(bgVar2));
        return fAbs >= fC && fAbs >= fC + (Math.abs((aVar.b() / 2.0f) * bgVar2.f3713b) + Math.abs((aVar.a() / 2.0f) * bgVar2.f3714c));
    }

    public final float a() {
        return this.f31907d.d();
    }

    public final float b() {
        return this.f31906c.d();
    }

    public final void c(bg bgVar) {
        bg bgVar2 = this.f31904a;
        bg.j(bgVar2, bgVar, bgVar2);
        bg bgVar3 = this.f31908e;
        bg.j(bgVar3, bgVar, bgVar3);
        bg bgVar4 = this.f31909f;
        bg.j(bgVar4, bgVar, bgVar4);
        bg bgVar5 = this.f31910g;
        bg.j(bgVar5, bgVar, bgVar5);
        bg bgVar6 = this.f31911h;
        bg.j(bgVar6, bgVar, bgVar6);
        a aVar = this.f31912i;
        float f7 = bgVar.f3713b;
        float f8 = bgVar.f3714c;
        aVar.f31899a += f7;
        aVar.f31900b += f8;
        aVar.f31901c += f7;
        aVar.f31902d += f8;
        bg bgVar7 = aVar.f31903e;
        bg.j(bgVar7, bgVar, bgVar7);
    }

    public final boolean d(bg bgVar) {
        double d7 = this.f31905b;
        if (d7 <= -0.0010000000474974513d || d7 >= 0.0010000000474974513d) {
            return this.f31912i.f(bgVar) && bg.a(this.f31911h, this.f31908e, bgVar) >= 0.0f && bg.a(this.f31908e, this.f31909f, bgVar) >= 0.0f && bg.a(this.f31909f, this.f31910g, bgVar) >= 0.0f && bg.a(this.f31910g, this.f31911h, bgVar) >= 0.0f;
        }
        return this.f31912i.f(bgVar);
    }

    public final boolean e(a aVar) {
        if (!aVar.g(this.f31912i)) {
            return false;
        }
        double d7 = this.f31905b;
        if (d7 > -0.0010000000474974513d && d7 < 0.0010000000474974513d) {
            return true;
        }
        bg bgVar = aVar.f31903e;
        if (d(bgVar) || aVar.f(this.f31904a)) {
            return true;
        }
        bg bgVar2 = this.f31913j;
        bg.r(bgVar, this.f31904a, bgVar2);
        return (i(bgVar2, this.f31907d, aVar) || i(bgVar2, this.f31906c, aVar)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f31904a.equals(bVar.f31904a) && this.f31906c.equals(bVar.f31906c) && this.f31907d.equals(bVar.f31907d)) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(b bVar) {
        double d7 = this.f31905b;
        if (d7 > -0.0010000000474974513d && d7 < 0.0010000000474974513d) {
            double d8 = bVar.f31905b;
            if (d8 > -0.0010000000474974513d && d8 < 0.0010000000474974513d) {
                return this.f31912i.g(bVar.f31912i);
            }
        }
        if (!this.f31912i.g(bVar.f31912i)) {
            return false;
        }
        if (d(bVar.f31904a) || bVar.d(this.f31904a)) {
            return true;
        }
        bg bgVar = this.f31913j;
        bg.r(bVar.f31904a, this.f31904a, bgVar);
        return (h(bgVar, bVar.f31907d) || bVar.h(bgVar, this.f31907d) || h(bgVar, bVar.f31906c) || bVar.h(bgVar, this.f31906c)) ? false : true;
    }

    public final void g(float f7, float f8, double d7, float f9, float f10) {
        this.f31904a.p(f7, f8);
        this.f31905b = d7;
        float fCos = (float) Math.cos(d7);
        float fSin = (float) Math.sin(d7);
        float f11 = f9 * fCos;
        float f12 = f9 * fSin;
        this.f31906c.p(f11, f12);
        float f13 = (-fSin) * f10;
        float f14 = f10 * fCos;
        this.f31907d.p(f13, f14);
        float f15 = f8 + f12;
        float f16 = f7 + f11;
        this.f31908e.p(f16 + f13, f15 + f14);
        float f17 = f8 - f12;
        float f18 = f7 - f11;
        this.f31909f.p(f18 + f13, f17 + f14);
        this.f31910g.p(f18 - f13, f17 - f14);
        this.f31911h.p(f16 - f13, f15 - f14);
        bg bgVar = this.f31908e;
        float f19 = bgVar.f3713b;
        float f20 = bgVar.f3714c;
        bg bgVar2 = this.f31909f;
        float f21 = bgVar2.f3713b;
        if (f21 < f19) {
            f21 = f19;
            f19 = f21;
        } else if (f21 <= f19) {
            f21 = f19;
        }
        float f22 = bgVar2.f3714c;
        if (f22 < f20) {
            f22 = f20;
            f20 = f22;
        } else if (f22 <= f20) {
            f22 = f20;
        }
        bg bgVar3 = this.f31910g;
        float f23 = bgVar3.f3713b;
        if (f23 < f19) {
            f19 = f23;
        } else if (f23 > f21) {
            f21 = f23;
        }
        float f24 = bgVar3.f3714c;
        if (f24 < f20) {
            f20 = f24;
        } else if (f24 > f22) {
            f22 = f24;
        }
        bg bgVar4 = this.f31911h;
        float f25 = bgVar4.f3713b;
        if (f25 < f19) {
            f19 = f25;
        } else if (f25 > f21) {
            f21 = f25;
        }
        float f26 = bgVar4.f3714c;
        if (f26 < f20) {
            f20 = f26;
        } else if (f26 > f22) {
            f22 = f26;
        }
        this.f31912i.e(f19, f20, f21, f22);
    }

    public final int hashCode() {
        return ((((this.f31904a.hashCode() ^ 31) * 31) ^ this.f31906c.hashCode()) * 31) ^ this.f31907d.hashCode();
    }

    public final String toString() {
        return "OBB{center: " + String.valueOf(this.f31904a) + " angle " + this.f31905b + " abscissa: " + String.valueOf(this.f31906c) + " ordinate: " + String.valueOf(this.f31907d) + "}";
    }
}
