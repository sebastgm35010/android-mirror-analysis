package com.google.android.libraries.navigation.internal.dm;

import com.google.android.libraries.geo.mapcore.api.model.aa;
import com.google.android.libraries.navigation.internal.afc.bi;
import com.google.android.libraries.navigation.internal.afc.gi;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final bi f22919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final bi f22920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f22922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f22923e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f22924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f22925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f22926h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f22927i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f22928j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f22929k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    float f22930l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    float f22931m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final g f22932n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final g f22933o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final g f22934p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f22935q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final bi f22936r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final bi f22937s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final bi f22938t;

    static {
        bi biVar = new bi();
        f22919a = biVar;
        e eVar = e.DEVICE_MAGNETOMETER_ACCURACY;
        biVar.a(eVar, 6.26f);
        e eVar2 = e.MAGNETIC_FIELD_STRENGTH_DIFF_FROM_IDEAL_MICROT;
        biVar.a(eVar2, 0.87f);
        e eVar3 = e.MAGNETIC_FIELD_STRENGTH_DEVIATION;
        biVar.a(eVar3, 1.32f);
        biVar.a(e.CORRELATION_BETWEEN_DEVICE_AND_GYRO_ORIENTATION_CHANGES, -15.25f);
        biVar.a(e.RMS_DIFF_BETWEEN_DEVICE_AND_GYRO_ORIENTATION_CHANGES, 0.02f);
        biVar.a(e.CROSS_BETWEEN_ORIENTATION_CORRELATION_AND_ORIENTATION_RMS_DIFF, 15.77f);
        e eVar4 = e.CROSS_BETWEEN_MAG_STRENGTH_DIFF_AND_MAG_STRENGTH_DEVIATION;
        biVar.a(eVar4, 0.02f);
        bi biVar2 = new bi();
        f22920b = biVar2;
        biVar2.a(eVar, 6.26f);
        biVar2.a(eVar2, 1.6f);
        biVar2.a(eVar3, 3.2f);
        biVar2.a(eVar4, 0.1f);
    }

    public f() {
        this.f22922d = Float.NaN;
        this.f22923e = Float.NaN;
        this.f22924f = Long.MIN_VALUE;
        this.f22925g = Float.NaN;
        this.f22926h = Long.MIN_VALUE;
        this.f22927i = Float.NaN;
        this.f22928j = Long.MIN_VALUE;
        this.f22929k = Long.MIN_VALUE;
        this.f22930l = Float.NaN;
        this.f22931m = Float.NaN;
        this.f22932n = new g();
        this.f22933o = new g();
        this.f22934p = new g();
        this.f22935q = true;
        this.f22938t = new bi();
        this.f22921c = 45.0f;
        this.f22936r = f22919a;
        this.f22937s = f22920b;
    }

    public final float a() {
        if (!e()) {
            return -1.0f;
        }
        bi biVarB = b();
        gi giVarListIterator = biVarB.keySet().listIterator();
        float fO = 0.0f;
        float fO2 = 0.0f;
        while (giVarListIterator.hasNext()) {
            e eVar = (e) giVarListIterator.next();
            if (this.f22936r.containsKey(eVar)) {
                fO2 += this.f22936r.o(eVar) * biVarB.o(eVar);
            }
            if (this.f22937s.containsKey(eVar)) {
                fO += this.f22937s.o(eVar) * biVarB.o(eVar);
            }
        }
        if (this.f22935q && fO >= 30.0f && fO <= 60.0f) {
            fO = fO2;
        }
        return Math.min(Math.max(fO, 0.0f), 180.0f);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c7 A[LOOP:1: B:41:0x00c5->B:42:0x00c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x010f  */
    public final bi b() {
        int i7;
        float fB;
        float fB2;
        float fB3;
        float fB4;
        float fB5;
        int i8;
        this.f22938t.clear();
        if (Float.isNaN(this.f22922d) || Float.isNaN(this.f22923e) || this.f22932n.f22940b != 10 || this.f22933o.f22940b != 10 || this.f22934p.f22940b != 10) {
            return this.f22938t;
        }
        this.f22935q = true;
        this.f22938t.a(e.DEVICE_MAGNETOMETER_ACCURACY, this.f22922d < 2.5f ? 3.0f : 1.0f);
        float f7 = this.f22921c - this.f22923e;
        float fSqrt = 0.0f;
        if (f7 > 0.0f) {
            f7 += f7;
        }
        bi biVar = this.f22938t;
        float fAbs = Math.abs(f7);
        biVar.a(e.MAGNETIC_FIELD_STRENGTH_DIFF_FROM_IDEAL_MICROT, fAbs);
        float fA = (float) this.f22934p.a();
        this.f22938t.a(e.MAGNETIC_FIELD_STRENGTH_DEVIATION, fA);
        this.f22938t.a(e.CROSS_BETWEEN_MAG_STRENGTH_DIFF_AND_MAG_STRENGTH_DEVIATION, fA * fAbs);
        g gVar = this.f22933o;
        g gVar2 = this.f22932n;
        double dA = gVar.a();
        double dA2 = gVar2.a();
        if (dA < 3.0d && (dA2 < 5.0d || dA2 > 300.0d)) {
            this.f22935q = false;
        }
        g gVar3 = this.f22932n;
        g gVar4 = this.f22933o;
        int i9 = gVar3.f22940b;
        int i10 = gVar4.f22940b;
        float fSqrt2 = Float.NaN;
        if (i9 == i10 && i9 >= 2) {
            if (i9 != i10) {
                i7 = gVar3.f22940b;
                fB = 0.0f;
                fB2 = 0.0f;
                fB3 = 0.0f;
                fB4 = 0.0f;
                fB5 = 0.0f;
                for (i8 = 0; i8 < i7; i8++) {
                    fB2 += gVar3.b(i8);
                    fB4 += gVar3.b(i8) * gVar3.b(i8);
                    fB3 += gVar4.b(i8);
                    fB5 += gVar4.b(i8) * gVar4.b(i8);
                    fB += gVar3.b(i8) * gVar4.b(i8);
                }
                float f8 = i7;
                fSqrt2 = (float) (((double) ((fB * f8) - (fB2 * fB3))) / Math.sqrt(((fB4 * f8) - (fB2 * fB2)) * ((f8 * fB5) - (fB3 * fB3))));
                if (Float.isNaN(fSqrt2)) {
                    fSqrt2 = 0.0f;
                }
            } else {
                int i11 = 0;
                while (true) {
                    if (i11 >= gVar3.f22940b) {
                        fSqrt2 = 1.0f;
                    } else if (gVar3.f22939a[i11] == gVar4.b(i11)) {
                        i11++;
                    } else {
                        i7 = gVar3.f22940b;
                        fB = 0.0f;
                        fB2 = 0.0f;
                        fB3 = 0.0f;
                        fB4 = 0.0f;
                        fB5 = 0.0f;
                        while (i8 < i7) {
                            fB2 += gVar3.b(i8);
                            fB4 += gVar3.b(i8) * gVar3.b(i8);
                            fB3 += gVar4.b(i8);
                            fB5 += gVar4.b(i8) * gVar4.b(i8);
                            fB += gVar3.b(i8) * gVar4.b(i8);
                        }
                        float f9 = i7;
                        fSqrt2 = (float) (((double) ((fB * f9) - (fB2 * fB3))) / Math.sqrt(((fB4 * f9) - (fB2 * fB2)) * ((f9 * fB5) - (fB3 * fB3))));
                        if (Float.isNaN(fSqrt2)) {
                            fSqrt2 = 0.0f;
                        }
                    }
                }
            }
        }
        g gVar5 = this.f22932n;
        g gVar6 = this.f22933o;
        if (gVar5.f22940b == gVar6.f22940b) {
            double dPow = 0.0d;
            int i12 = 0;
            while (i12 < gVar5.f22940b) {
                dPow += Math.pow(d.b(gVar5.b(i12) - gVar6.b(i12), -180.0f, 180.0f), 2.0d);
                i12++;
                gVar5 = gVar5;
            }
            fSqrt = (float) Math.sqrt(dPow);
        }
        if (Math.log(Math.max((1.0f - fSqrt2) * fSqrt, 2.718281828459045d)) > 5.199999809265137d) {
            this.f22935q = false;
        }
        float f10 = ((fSqrt2 >= -0.4f || fAbs >= 30.0f) && (fSqrt2 >= -0.4f || fAbs >= 30.0f) && (fSqrt2 >= -0.4f || this.f22922d != 2.5f)) ? fSqrt2 : 0.0f;
        this.f22938t.a(e.CORRELATION_BETWEEN_DEVICE_AND_GYRO_ORIENTATION_CHANGES, f10);
        this.f22938t.a(e.RMS_DIFF_BETWEEN_DEVICE_AND_GYRO_ORIENTATION_CHANGES, fSqrt);
        this.f22938t.a(e.CROSS_BETWEEN_ORIENTATION_CORRELATION_AND_ORIENTATION_RMS_DIFF, (float) Math.log(Math.max((1.0f - f10) * fSqrt, 2.718281828459045d)));
        return this.f22938t;
    }

    public final void c(float f7, long j7) {
        if (Float.isNaN(f7)) {
            return;
        }
        float f8 = this.f22925g;
        if (!Float.isNaN(f8)) {
            f7 = d.b((aa.d(f7, f8) * 0.7f) + f7, -180.0f, 180.0f);
        }
        this.f22925g = f7;
        this.f22926h = j7;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    public final void d(Long l6) {
        long j7 = this.f22929k;
        if (j7 == Long.MIN_VALUE || l6.longValue() - j7 >= 500) {
            if (this.f22924f != Long.MIN_VALUE) {
                float f7 = this.f22923e;
                if (!Float.isNaN(f7)) {
                    this.f22934p.c(f7);
                }
            }
            if (this.f22926h != Long.MIN_VALUE) {
                float f8 = this.f22925g;
                if (!Float.isNaN(f8)) {
                    float f9 = this.f22930l;
                    if (!Float.isNaN(f9)) {
                        this.f22932n.c(d.b(f8 - f9, -180.0f, 180.0f));
                    }
                }
            }
            long j8 = this.f22928j;
            if (j8 != Long.MIN_VALUE && l6.longValue() - j8 <= 500) {
                float f10 = this.f22927i;
                if (!Float.isNaN(f10)) {
                    float f11 = this.f22931m;
                    if (!Float.isNaN(f11)) {
                        this.f22933o.c(d.b(f10 - f11, -180.0f, 180.0f));
                    } else if (j8 != Long.MIN_VALUE) {
                        this.f22933o.c(1.0f);
                    }
                } else if (j8 != Long.MIN_VALUE) {
                    this.f22933o.c(1.0f);
                }
            } else if (j8 != Long.MIN_VALUE && l6.longValue() - j8 > 500) {
                this.f22933o.c(1.0f);
            }
            this.f22930l = this.f22925g;
            this.f22931m = this.f22927i;
            this.f22929k = l6.longValue();
        }
    }

    public final boolean e() {
        return this.f22932n.f22940b == 10 && this.f22933o.f22940b == 10 && this.f22934p.f22940b == 10 && !Float.isNaN(this.f22922d) && !Float.isNaN(this.f22923e);
    }

    public f(float f7) {
        this.f22922d = Float.NaN;
        this.f22923e = Float.NaN;
        this.f22924f = Long.MIN_VALUE;
        this.f22925g = Float.NaN;
        this.f22926h = Long.MIN_VALUE;
        this.f22927i = Float.NaN;
        this.f22928j = Long.MIN_VALUE;
        this.f22929k = Long.MIN_VALUE;
        this.f22930l = Float.NaN;
        this.f22931m = Float.NaN;
        this.f22932n = new g();
        this.f22933o = new g();
        this.f22934p = new g();
        this.f22935q = true;
        this.f22938t = new bi();
        this.f22921c = f7;
        this.f22936r = f22919a;
        this.f22937s = f22920b;
    }
}
