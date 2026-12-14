package com.google.android.libraries.navigation.internal.dx;

import com.google.android.libraries.geo.mapcore.api.model.aa;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.di.y;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.my.a f23281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nh.p f23282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f23283c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f23285e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f23287g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23284d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m f23286f = new m();

    public p(com.google.android.libraries.navigation.internal.my.a aVar, boolean z6, com.google.android.libraries.navigation.internal.nh.p pVar) {
        ar.q(aVar);
        this.f23281a = aVar;
        this.f23285e = new n();
        this.f23287g = new o(aVar);
        this.f23282b = null;
        this.f23283c = new v(false);
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void a(boolean z6) {
        n nVar = this.f23285e;
        if (nVar.f23275a == z6) {
            return;
        }
        nVar.f23275a = z6;
        if (nVar.f23276b == null) {
            nVar.f23276b = new a();
        }
        if (nVar.f23275a) {
            return;
        }
        nVar.f23276b.b();
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final synchronized void b(com.google.android.libraries.navigation.internal.ec.e eVar) {
        a aVar;
        try {
            t tVar = this.f23283c;
            u uVar = ((v) tVar).f23305a;
            eVar.d(uVar.f23299a, uVar.f23301c, 0, ((v) tVar).f());
            u uVar2 = ((v) tVar).f23305a;
            eVar.f23682e = Math.abs(uVar2.f23302d) + Math.abs(uVar2.f23303e) > 1.0f;
            eVar.f23681d = uVar2.f23304f;
            eVar.f23683f = this.f23284d;
            m mVar = this.f23286f;
            if (mVar.f23273a) {
                eVar.f23679b = mVar.f23274b.f23288a;
                eVar.f23681d = 0.0f;
            }
            o oVar = this.f23287g;
            boolean z6 = eVar.f23680c;
            boolean z7 = !z6;
            float f7 = true != z6 ? 0.8f : 1.0f;
            float f8 = oVar.f23279b;
            eVar.f23690m = f7 * com.google.android.libraries.navigation.internal.hp.l.a(com.google.android.libraries.navigation.internal.hp.l.a(0.4f, 0.65f, 12.0f, 16.0f, f8), com.google.android.libraries.navigation.internal.hp.l.a(0.5f, 1.0f, 12.0f, 16.0f, f8), 0.0f, 55.0f, oVar.f23280c);
            if (z7) {
                eVar.f23691n = (float) ((Math.abs(Math.sin(((oVar.f23278a.a() % 2500) * 6.283185307179586d) / 2500.0d)) * 0.15d) + 0.925d);
            } else {
                eVar.f23691n = 1.0f;
            }
            eVar.f23692o = 1.0f;
            n nVar = this.f23285e;
            if (!nVar.f23275a || (aVar = nVar.f23276b) == null) {
                return;
            }
            aVar.a(eVar, nVar.f23277c);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final synchronized void c() {
        t tVar = this.f23283c;
        ((v) tVar).f23307c = false;
        ((v) tVar).f23318n = null;
        ((v) tVar).f23319o = null;
        ((v) tVar).f23320p = null;
        ((v) tVar).f23313i = null;
        ((v) tVar).f23312h = -4611686018427387904L;
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a aVar = this.f23285e.f23276b;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void d(boolean z6) {
        this.f23286f.f23273a = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final /* synthetic */ void e() {
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final /* synthetic */ void f() {
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final /* synthetic */ void g() {
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final /* synthetic */ void h() {
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void i(com.google.android.libraries.navigation.internal.oj.t tVar) {
        com.google.android.libraries.navigation.internal.ol.d dVarU = tVar.u();
        float f7 = dVarU.f30062k;
        o oVar = this.f23287g;
        oVar.f23279b = f7;
        oVar.f23280c = dVarU.f30063l;
        this.f23285e.f23277c = tVar.u().f30062k;
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void j(float f7) {
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final synchronized boolean k(long j7) {
        boolean z6;
        try {
            m mVar = this.f23286f;
            if (mVar.f23273a) {
                mVar.f23274b.b(j7);
            }
            t tVar = this.f23283c;
            z6 = false;
            if (((v) tVar).f23307c && ((v) tVar).f23321q) {
                long j8 = j7 - ((v) tVar).f23308d;
                double d7 = (j7 - ((v) tVar).f23309e) / 1000.0d;
                if (((v) tVar).f23317m != null && d7 > 2.0d) {
                    ((v) tVar).f23317m = null;
                }
                ((v) tVar).e(j7, j8 / 1000.0d, ((v) tVar).c(j7), d7, ((v) tVar).f23305a);
                z6 = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final boolean l(float f7) {
        m mVar = this.f23286f;
        mVar.f23274b.a(f7);
        return mVar.f23273a;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0160  */
    /* JADX WARN: Code duplicated, block: B:78:0x017b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0184  */
    /* JADX WARN: Code duplicated, block: B:83:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x018b  */
    /* JADX WARN: Code duplicated, block: B:85:0x018f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0194  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d4  */
    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final synchronized boolean m(com.google.android.libraries.navigation.internal.di.o oVar) {
        t tVar;
        long j7;
        boolean z6;
        double dE;
        long j8;
        boolean z7;
        long j9;
        boolean z8;
        v vVar;
        double d7;
        com.google.android.libraries.navigation.internal.di.j jVar;
        try {
            this.f23284d = oVar.C() ? 0 : Math.round(oVar.f22706d);
            com.google.android.libraries.navigation.internal.my.a aVar = this.f23281a;
            tVar = this.f23283c;
            m mVar = this.f23286f;
            long jA = aVar.a();
            boolean z9 = mVar.f23273a && !mVar.f23274b.c();
            if (oVar.o().d()) {
                ((v) tVar).f23326v = true;
            } else if (((v) tVar).f23326v && oVar.o().c()) {
                ((v) tVar).f23326v = false;
            }
            long j10 = jA - ((v) tVar).f23308d;
            ((v) tVar).f23308d = jA;
            z zVarQ = oVar.q();
            double d8 = j10;
            boolean z10 = oVar.u() && (((v) tVar).f23307c || oVar.w());
            double dF = oVar.f();
            boolean zY = oVar.y();
            double d9 = oVar.f22708f;
            y yVar = oVar.o().M;
            boolean z11 = !((v) tVar).f23314j;
            double d10 = d9;
            if (yVar == null || oVar.k() - yVar.f22743c >= 1500) {
                jA = jA;
                z11 = false;
            } else {
                boolean z12 = z10;
                z zVarA = z.A(yVar.f22744d, yVar.f22745e);
                int i7 = yVar.f22742b;
                boolean z13 = ((i7 & 128) == 0 || (i7 & 256) == 0 || yVar.f22749i >= 50.0f) ? false : true;
                double d11 = yVar.f22748h;
                boolean z14 = (i7 & 32) != 0;
                double d12 = yVar.f22747g;
                double dSqrt = 1.0d;
                if (z13 && (i7 & 8) != 0) {
                    dSqrt = Math.sqrt(com.google.android.libraries.navigation.internal.di.m.b(Math.max(0.0f, zVarQ.l(zVarA) - 10.0f), yVar.f22746f) * com.google.android.libraries.navigation.internal.di.m.b(Math.max(0.0d, aa.a(oVar.f(), (float) d11) - 35.0f), yVar.f22749i));
                }
                if (!oVar.o().d()) {
                    if (oVar.C()) {
                        if (dSqrt < 0.005d && yVar.f22746f < 20.0f) {
                            float f7 = oVar.f22708f;
                            if (f7 < 15.0f) {
                                if (f7 != 0.0f) {
                                }
                                if (z11) {
                                    d12 = d10;
                                    z10 = z12;
                                    dF = dF;
                                    z14 = zY;
                                } else if (z13) {
                                    dF = d11;
                                    z10 = true;
                                } else {
                                    z10 = z12;
                                    dF = dF;
                                }
                                boolean z15 = ((v) tVar).f23314j;
                                d10 = d12;
                                zVarQ = zVarA;
                                zY = z14;
                            }
                        }
                        if (!z14 || d12 <= 5.5d) {
                            if (dSqrt > 0.2d) {
                            }
                        } else if (dSqrt <= 0.019d) {
                            if (yVar.f22746f <= 40.0f) {
                                if (dSqrt > 0.2d) {
                                }
                            }
                        }
                        if (z11) {
                            d12 = d10;
                            z10 = z12;
                            dF = dF;
                            z14 = zY;
                        } else if (z13) {
                            dF = d11;
                            z10 = true;
                        } else {
                            z10 = z12;
                            dF = dF;
                        }
                        boolean z16 = ((v) tVar).f23314j;
                        d10 = d12;
                        zVarQ = zVarA;
                        zY = z14;
                    }
                    z11 = true;
                    if (z11) {
                        d12 = d10;
                        z10 = z12;
                        dF = dF;
                        z14 = zY;
                    } else if (z13) {
                        dF = d11;
                        z10 = true;
                    } else {
                        z10 = z12;
                        dF = dF;
                    }
                    boolean z17 = ((v) tVar).f23314j;
                    d10 = d12;
                    zVarQ = zVarA;
                    zY = z14;
                }
                z11 = false;
                if (z11) {
                    d12 = d10;
                    z10 = z12;
                    dF = dF;
                    z14 = zY;
                } else if (z13) {
                    dF = d11;
                    z10 = true;
                } else {
                    z10 = z12;
                    dF = dF;
                }
                boolean z18 = ((v) tVar).f23314j;
                d10 = d12;
                zVarQ = zVarA;
                zY = z14;
            }
            if (jA - ((v) tVar).f23312h <= 3000) {
                j7 = jA;
            } else if (!z10) {
                com.google.android.libraries.geo.mapcore.api.model.b bVar = ((v) tVar).f23320p;
                ((v) tVar).f23320p = null;
                if (bVar != null) {
                    j7 = jA;
                    ((v) tVar).f23312h = j7;
                } else {
                    j7 = jA;
                }
            } else if (((v) tVar).f23320p == null) {
                ((v) tVar).f23320p = new com.google.android.libraries.geo.mapcore.api.model.b(dF);
                j7 = jA;
                ((v) tVar).f23312h = j7;
            } else {
                j7 = jA;
            }
            double d13 = d8 / 1000.0d;
            if (((v) tVar).f23318n == null) {
                ((v) tVar).f23318n = new com.google.android.libraries.geo.mapcore.api.model.b(zVarQ.f3783a);
                ((v) tVar).f23319o = new com.google.android.libraries.geo.mapcore.api.model.b(zVarQ.f3784b);
            } else {
                com.google.android.libraries.geo.mapcore.api.model.b bVar2 = ((v) tVar).f23320p;
                if (bVar2 != null) {
                    dE = bVar2.e(d13);
                    z6 = true;
                } else {
                    z6 = true;
                    dE = 0.0d;
                }
                if (z6 == z10) {
                    dE = dF;
                }
                if (!zY || !z10) {
                    d10 = 0.0d;
                }
                double radians = Math.toRadians(dE);
                double dE2 = d10 * zVarQ.e();
                double dSin = dE2 * Math.sin(radians);
                double dCos = Math.cos(radians) * dE2;
                com.google.android.libraries.geo.mapcore.api.model.b bVar3 = ((v) tVar).f23318n;
                ar.q(bVar3);
                bVar3.h(d13, ((double) zVarQ.f3783a) + dSin, dSin);
                com.google.android.libraries.geo.mapcore.api.model.b bVar4 = ((v) tVar).f23319o;
                ar.q(bVar4);
                bVar4.h(d13, ((double) zVarQ.f3784b) + dCos, dCos);
                com.google.android.libraries.geo.mapcore.api.model.b bVar5 = ((v) tVar).f23320p;
                if (bVar5 != null) {
                    bVar5.g(d13, dE, 0.0d);
                }
            }
            com.google.android.libraries.navigation.internal.di.j jVar2 = oVar.o().f22622z;
            if (jVar2 != null) {
                z zVarQ2 = oVar.o().f22601e;
                if (zVarQ2 == null) {
                    zVarQ2 = oVar.q();
                }
                double dE3 = zVarQ2.e();
                double dA = jVar2.a(zVarQ2);
                if (Double.isNaN(oVar.o().J)) {
                    d7 = oVar.y() ? oVar.f22708f : 0.0f;
                } else {
                    d7 = oVar.o().J;
                }
                double d14 = d7 * dE3;
                double d15 = (((v) tVar).f23316l == null || Double.isNaN(oVar.o().L)) ? 0.0d : oVar.o().L * dE3;
                ((v) tVar).f23322r = j7;
                ((v) tVar).f23323s = dA;
                ((v) tVar).f23324t = d14;
                ((v) tVar).f23325u = dE3;
                if (oVar.o().f22608l || (jVar = ((v) tVar).f23313i) == null) {
                    j8 = j7;
                    z7 = z11;
                    double dMin = ((double) (oVar.z() ? Math.min(1.0f, oVar.h()) : 1.0f)) * dE3;
                    ((v) tVar).f23315k.i(dA, d14, dA + (Math.abs(d14) < dMin ? 0.0d : d14), d14);
                    if (((v) tVar).f23316l != null) {
                        double dA2 = v.a(jVar2, dA, zVarQ2);
                        ((v) tVar).f23316l.i(dA2, d15, dA2 + (Math.abs(d15) < dMin ? 0.0d : d15), d15);
                    }
                } else {
                    com.google.android.libraries.geo.mapcore.api.model.b bVar6 = ((v) tVar).f23315k;
                    com.google.android.libraries.geo.mapcore.api.model.b bVar7 = ((v) tVar).f23316l;
                    z zVar = new z();
                    v.b(jVar, zVar, bVar6, bVar7, d13);
                    double dC = bVar6.c(d13);
                    j8 = j7;
                    double dA3 = jVar2.a(zVar);
                    z7 = z11;
                    double dA4 = jVar2.a(zVarQ2);
                    bVar6.i(dA3, dC, dA4 + d14, d14);
                    if (bVar7 != null) {
                        bVar7.i(v.a(jVar2, dA3, zVar), bVar7.c(d13), v.a(jVar2, dA4, zVarQ2) + d15, d15);
                    }
                }
            } else {
                j8 = j7;
                z7 = z11;
                ((v) tVar).f23322r = -1000L;
            }
            ((v) tVar).f23313i = jVar2;
            if (((v) tVar).f23307c) {
                long j11 = j8 - 1;
                if (((v) tVar).f23314j) {
                    ((v) tVar).f23310f = j11;
                } else {
                    ((v) tVar).f23311g = j11;
                }
            }
            boolean z19 = (z7 || ((v) tVar).f23313i == null) ? false : true;
            ((v) tVar).f23314j = z19;
            if (z19) {
                j9 = j8;
                ((v) tVar).f23310f = j9;
            } else {
                j9 = j8;
                ((v) tVar).f23311g = j9;
            }
            double dC2 = ((v) tVar).c(j9);
            if (((v) tVar).f23307c) {
                z8 = true;
            } else {
                z8 = true;
                ((v) tVar).e(j9, 0.0d, dC2, 0.0d, ((v) tVar).f23305a);
            }
            ((v) tVar).f23307c = z8;
            if (z9) {
                vVar = (v) tVar;
            } else {
                if ((dC2 <= 1.0E-6d || dC2 >= 0.999999d) && ((v) tVar).f()) {
                    u uVar = ((v) tVar).f23306b;
                    ((v) tVar).e(j9, 1.0d, dC2, 1.0d, uVar);
                    z zVar2 = uVar.f23299a;
                    ar.q(zVar2);
                    z zVar3 = ((v) tVar).f23305a.f23299a;
                    ar.q(zVar3);
                    boolean z20 = (aa.a(uVar.f23301c, ((v) tVar).f23305a.f23301c) > 5.0f || zVar2.h(zVar3) > 60.0f) ? z8 : false;
                    ((v) tVar).f23321q = z20;
                    if (!z20) {
                        v.d(((v) tVar).f23318n);
                        v.d(((v) tVar).f23319o);
                        v.d(((v) tVar).f23320p);
                        v.d(((v) tVar).f23315k);
                        v.d(((v) tVar).f23316l);
                    }
                } else {
                    vVar = (v) tVar;
                }
            }
            vVar.f23321q = z8;
        } catch (Throwable th) {
            throw th;
        }
        return ((v) tVar).f23321q;
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void n(com.google.android.libraries.navigation.internal.qo.a aVar) {
        float f7 = ((com.google.android.libraries.navigation.internal.nz.b) aVar.a()).f29705e;
        o oVar = this.f23287g;
        oVar.f23279b = f7;
        oVar.f23280c = ((com.google.android.libraries.navigation.internal.nz.b) aVar.a()).f29703c;
        this.f23285e.f23277c = ((com.google.android.libraries.navigation.internal.nz.b) aVar.a()).f29705e;
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void o() {
    }

    public final synchronized boolean p(com.google.android.libraries.navigation.internal.df.a aVar) {
        boolean z6;
        try {
            t tVar = this.f23283c;
            long jA = this.f23281a.a();
            z6 = false;
            boolean z7 = aVar.k() && !((v) tVar).f23326v;
            com.google.android.libraries.geo.mapcore.api.model.b bVar = ((v) tVar).f23317m;
            if (bVar != null) {
                if (!z7) {
                    ((v) tVar).f23317m = null;
                }
                z6 = true;
            } else if (!z7) {
            }
            if (bVar == null) {
                bVar = new com.google.android.libraries.geo.mapcore.api.model.b(aVar.d());
                ((v) tVar).f23317m = bVar;
            }
            long j7 = jA - ((v) tVar).f23309e;
            double dG = aVar.g() / 2.0f;
            bVar.g(j7 / 1000.0d, ((double) aVar.d()) - dG, dG);
            ((v) tVar).f23309e = jA;
            z6 = true;
        } catch (Throwable th) {
            throw th;
        }
        return z6;
    }

    public final synchronized boolean q(com.google.android.libraries.navigation.internal.p002do.p pVar) {
        t tVar = this.f23283c;
        long jA = this.f23281a.a();
        long j7 = ((v) tVar).f23322r;
        long j8 = jA - j7;
        if (j7 >= 0) {
            double d7 = j8 / 1000.0d;
            if (d7 >= 0.0d && d7 <= 2.0d) {
                float f7 = pVar.f23095b;
                double d8 = ((v) tVar).f23325u;
                double d9 = 0.0d * d8;
                long j9 = ((v) tVar).f23308d;
                double d10 = (jA - j9) / 1000.0d;
                double d11 = ((v) tVar).f23323s + (((((v) tVar).f23324t + d9) / 2.0d) * d7);
                ((v) tVar).f23323s = d11;
                ((v) tVar).f23322r = jA;
                ((v) tVar).f23324t = d9;
                double d12 = ((j9 - jA) + 1000.0d) / 1000.0d;
                com.google.android.libraries.geo.mapcore.api.model.b bVar = ((v) tVar).f23315k;
                if (Math.abs(bVar.e(1.0d) - ((d12 * d9) + d11)) >= d8) {
                    bVar.h(d10, d11 + d9, d9);
                    ((v) tVar).f23308d = jA;
                    return true;
                }
            }
        }
        return false;
    }
}
