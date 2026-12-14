package com.google.android.libraries.navigation.internal.dm;

import com.google.android.libraries.navigation.internal.dl.x;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final float[] f22882a = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22887f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f22892k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f22883b = new float[3];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final x f22884c = new x();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x f22885d = new x();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f22886e = new float[9];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f22888g = new x();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f22889h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f22890i = new x();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[] f22891j = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f22893l = Long.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f22894m = Long.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected long f22895n = Long.MIN_VALUE;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f22896o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected boolean f22897p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected float f22898q = 0.02f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected c f22899r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public f f22900s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f22901t = Float.NaN;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f22902u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f22903v = Float.NaN;

    public abstract float a(int i7, float[] fArr);

    public final void b(long j7) {
        if (!this.f22896o || this.f22891j == null) {
            return;
        }
        long j8 = this.f22895n;
        if (j8 == Long.MIN_VALUE || j7 - j8 >= 30) {
            this.f22898q = 0.02f;
            f fVar = this.f22900s;
            if (fVar != null && fVar.e()) {
                float fA = this.f22900s.a();
                float f7 = this.f22903v;
                if (Float.isNaN(f7)) {
                    this.f22903v = fA;
                } else {
                    this.f22903v = d.a(0.988f, f7, fA);
                }
                if (fA >= 40.0f) {
                    this.f22898q = 0.0f;
                }
            }
            x xVar = this.f22888g;
            x xVar2 = this.f22890i;
            if (xVar.a(xVar2) < 0.0f) {
                xVar2.f22878a = -xVar2.f22878a;
                xVar2.f22879b = -xVar2.f22879b;
                xVar2.f22880c = -xVar2.f22880c;
                xVar2.f22881d = -xVar2.f22881d;
            }
            float f8 = this.f22898q;
            float f9 = xVar.f22881d;
            float f10 = -xVar2.f22878a;
            float f11 = xVar.f22878a;
            float f12 = xVar2.f22881d;
            float f13 = xVar.f22879b;
            float f14 = -xVar2.f22880c;
            float f15 = f13 * f14;
            float f16 = xVar.f22880c;
            float f17 = -xVar2.f22879b;
            float f18 = f13 * f12;
            float f19 = f11 * f17;
            float f20 = f13 * f10;
            float f21 = f13 * f17;
            float f22 = (((f9 * f10) + (f11 * f12)) + f15) - (f16 * f17);
            xVar.f22878a = f22;
            float f23 = ((f9 * f17) - (f11 * f14)) + f18 + (f16 * f10);
            xVar.f22879b = f23;
            float f24 = (((f9 * f14) + f19) - f20) + (f16 * f12);
            xVar.f22880c = f24;
            float f25 = (((f9 * f12) - (f11 * f10)) - f21) - (f16 * f14);
            xVar.f22881d = f25;
            float f26 = 1.0f - f8;
            double dAcos = (f25 > 1.0f || f25 < -1.0f) ? 0.0d : Math.acos(f25);
            double d7 = f26;
            double dSin = Math.sin(dAcos);
            double dSin2 = dSin != 0.0d ? Math.sin(d7 * dAcos) / dSin : 1.0d;
            xVar.f22878a = (float) (((double) f22) * dSin2);
            xVar.f22879b = (float) (((double) f23) * dSin2);
            xVar.f22880c = (float) (((double) f24) * dSin2);
            xVar.f22881d = (float) Math.cos(d7 * dAcos);
            xVar.e(xVar, xVar2);
            xVar.f(xVar);
            this.f22897p = true;
            this.f22895n = j7;
        }
    }

    public final void c(long j7, int i7) {
        long millis = TimeUnit.NANOSECONDS.toMillis(j7);
        float[] fArr = this.f22891j;
        if (fArr == null) {
            return;
        }
        if (!this.f22896o) {
            float[] fArr2 = f22882a;
            this.f22886e = fArr2;
            this.f22884c.d(fArr2);
            this.f22887f = 0.0f;
            this.f22899r = new c(j7);
            System.arraycopy(fArr, 0, this.f22889h, 0, 9);
            this.f22888g.d(this.f22889h);
            this.f22896o = true;
            return;
        }
        this.f22885d.g();
        x xVar = this.f22885d;
        float[] fArr3 = this.f22883b;
        c cVar = this.f22899r;
        ar.q(cVar);
        float f7 = (j7 - cVar.f22910d) * 1.0E-9f;
        if (f7 > 0.04f) {
            f7 = cVar.f22909c ? cVar.f22907a : 0.01f;
        } else {
            int i8 = cVar.f22908b;
            if (i8 == 0) {
                cVar.f22907a = f7;
                cVar.f22908b = 1;
            } else {
                cVar.f22907a = d.a(0.95f, cVar.f22907a, f7);
                int i9 = i8 + 1;
                cVar.f22908b = i9;
                if (i9 >= 10.0f) {
                    cVar.f22909c = true;
                }
            }
        }
        cVar.f22910d = j7;
        xVar.c(fArr3, f7);
        x xVar2 = this.f22884c;
        xVar2.e(xVar2, this.f22885d);
        xVar2.f(xVar2);
        x xVar3 = this.f22888g;
        xVar3.e(xVar3, this.f22885d);
        xVar3.f(xVar3);
        this.f22884c.b(this.f22886e);
        float fA = a(i7, this.f22886e);
        this.f22887f = fA;
        f fVar = this.f22900s;
        if (fVar != null) {
            fVar.c(fA, millis);
        }
        if (millis - this.f22902u > 1000) {
            this.f22888g.b(this.f22889h);
            a(i7, this.f22889h);
            f fVar2 = this.f22900s;
            if (fVar2 != null) {
                fVar2.a();
                fVar2.b();
                fVar2.f22933o.a();
                fVar2.f22932n.a();
            }
            this.f22902u = millis;
        }
        b(millis);
    }

    public final void d() {
        this.f22884c.g();
        this.f22888g.g();
        this.f22896o = false;
        this.f22897p = false;
        this.f22895n = Long.MIN_VALUE;
        this.f22898q = 0.02f;
        this.f22899r = null;
    }

    public abstract void e(float f7, float f8, float f9, long j7);

    public final void f(float[] fArr, int i7, long j7) {
        f fVar = this.f22900s;
        if (fVar != null) {
            float f7 = fArr[0];
            float f8 = fArr[1];
            float f9 = fArr[2];
            float fSqrt = (float) Math.sqrt((f7 * f7) + (f8 * f8) + (f9 * f9));
            float f10 = i7;
            if (!Float.isNaN(fSqrt) && !Float.isNaN(f10)) {
                float f11 = fVar.f22922d;
                if (Float.isNaN(f11)) {
                    fVar.f22922d = f10;
                } else {
                    fVar.f22922d = d.a(0.8f, f11, f10);
                }
                float f12 = fVar.f22923e;
                if (Float.isNaN(f12)) {
                    fVar.f22923e = fSqrt;
                } else {
                    fVar.f22923e = d.a(0.8f, f12, fSqrt);
                }
                fVar.f22924f = j7;
                fVar.d(Long.valueOf(j7));
            }
        }
        b(j7);
    }

    public final boolean g(long j7) {
        return this.f22897p && TimeUnit.MILLISECONDS.toSeconds(j7 - this.f22893l) <= 1;
    }
}
