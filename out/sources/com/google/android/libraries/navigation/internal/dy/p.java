package com.google.android.libraries.navigation.internal.dy;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public class p implements com.google.android.libraries.navigation.internal.ok.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.my.a f23402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.t f23403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f23404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f23405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Optional f23406g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.google.android.libraries.geo.mapcore.api.model.z f23410k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f23411l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f23412m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ol.i f23413n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f23415p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.oj.q f23416q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.oj.y f23417r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f23418s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f23419t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f23401b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.dy.p");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f23400a = (long) ((-Math.log(0.01d)) * 500.0d);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ol.a f23407h = new com.google.android.libraries.navigation.internal.ol.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ol.a f23408i = new com.google.android.libraries.navigation.internal.ol.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object f23409j = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final double f23414o = (-f23400a) / Math.log(0.01d);

    public p(com.google.android.libraries.navigation.internal.my.a aVar, com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.navigation.internal.ir.e eVar, o oVar, Optional optional) {
        ar.q(aVar);
        this.f23402c = aVar;
        ar.q(tVar);
        this.f23403d = tVar;
        ar.q(eVar);
        this.f23404e = eVar;
        ar.q(oVar);
        this.f23405f = oVar;
        this.f23406g = optional;
    }

    private final com.google.android.libraries.navigation.internal.ol.d m() {
        return (com.google.android.libraries.navigation.internal.ol.d) this.f23406g.map(new Function() { // from class: com.google.android.libraries.navigation.internal.dy.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return com.google.android.libraries.navigation.internal.ol.d.c(((com.google.android.libraries.navigation.internal.qo.a) obj).a());
            }
        }).orElse(this.f23403d.u());
    }

    private final void n(boolean z6, float f7) {
        if (this.f23411l) {
            com.google.android.libraries.navigation.internal.ol.i iVar = this.f23413n;
            if (iVar != null) {
                this.f23407h.b(iVar.a(this.f23410k.t(), f7));
                return;
            }
            this.f23407h.e(this.f23410k);
            if (z6) {
                this.f23407h.f30043e = f7;
            }
        }
    }

    private final void o() {
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
        boolean zF = this.f23405f.f(zVar);
        synchronized (this.f23409j) {
            this.f23411l = zF;
            this.f23410k = new com.google.android.libraries.geo.mapcore.api.model.z(zVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final int a(long j7) {
        boolean z6;
        int i7 = 0;
        if (this.f23405f.j() == com.google.android.libraries.navigation.internal.pu.a.OFF) {
            return 0;
        }
        o();
        synchronized (this.f23409j) {
            z6 = this.f23411l;
        }
        if (!z6) {
            this.f23405f.d();
            return 0;
        }
        o oVar = this.f23405f;
        int iG = oVar.g();
        boolean z7 = oVar.j() == com.google.android.libraries.navigation.internal.pu.a.COMPASS;
        o oVar2 = this.f23405f;
        Object obj = this.f23409j;
        float fA = oVar2.a();
        synchronized (obj) {
            try {
                int i8 = this.f23419t;
                int i9 = i8 - 1;
                if (i8 == 0) {
                    throw null;
                }
                if (i9 == 0) {
                    ar.q(this.f23416q);
                    ar.q(this.f23417r);
                    int iA = this.f23416q.a(j7) | this.f23417r.a(j7);
                    this.f23416q.o(this.f23408i);
                    this.f23417r.o(this.f23408i);
                    if (iA == 0) {
                        this.f23419t = 3;
                        this.f23416q = null;
                        this.f23417r = null;
                        this.f23404e.a(com.google.android.libraries.navigation.internal.eb.a.FINISH);
                    }
                } else if (i9 == 1) {
                    n(z7, fA);
                    com.google.android.libraries.navigation.internal.ol.a aVar = this.f23408i;
                    com.google.android.libraries.navigation.internal.ol.a aVar2 = this.f23407h;
                    aVar.f30039a = aVar2.f30039a;
                    aVar.f30040b = aVar2.f30040b;
                    aVar.f30041c = aVar2.f30041c;
                    aVar.f30042d = aVar2.f30042d;
                    aVar.f30043e = aVar2.f30043e;
                    aVar.f30044f = aVar2.f30044f;
                    this.f23419t = 3;
                } else if (i9 != 2) {
                    ((com.google.android.libraries.navigation.internal.ye.h) f23401b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(393)).p("unhandled animation mode");
                } else {
                    n(z7, fA);
                    double dExp = 1.0d - Math.exp((-(j7 - this.f23412m)) / this.f23414o);
                    com.google.android.libraries.navigation.internal.ol.d dVarM = m();
                    this.f23408i.e(this.f23410k);
                    float f7 = (float) dExp;
                    if (!z7 || iG == 1) {
                        float f8 = dVarM.f30064m;
                        float f9 = this.f23407h.f30043e;
                        float fAbs = Math.abs(f9 - f8);
                        if (fAbs >= 360.0f - fAbs) {
                            f9 = f9 < f8 ? f9 + 360.0f : f9 - 360.0f;
                        }
                        this.f23408i.f30043e = f8 + ((f9 - f8) * f7);
                    } else {
                        this.f23408i.f30043e = this.f23407h.f30043e;
                    }
                    com.google.android.libraries.navigation.internal.ol.a aVar3 = this.f23407h;
                    float f10 = aVar3.f30041c;
                    float f11 = dVarM.f30062k;
                    float f12 = f10 - f11;
                    if (Math.abs(f12) < 0.001d) {
                        this.f23408i.f30041c = f10;
                    } else {
                        this.f23408i.f30041c = f11 + (f12 * f7);
                    }
                    com.google.android.libraries.navigation.internal.ol.a aVar4 = this.f23408i;
                    float f13 = dVarM.f30063l;
                    aVar4.f30042d = f13 + ((aVar3.f30042d - f13) * f7);
                    aVar4.f30044f = dVarM.f30065n.d(aVar3.f30044f, f7);
                    com.google.android.libraries.navigation.internal.ol.a aVar5 = this.f23408i;
                    int i10 = this.f23418s;
                    if (((com.google.android.libraries.navigation.internal.ol.d.f30054c & i10) == 0 || dVarM.f30060i.equals(aVar5.f30039a)) && (((com.google.android.libraries.navigation.internal.ol.d.f30055d & i10) == 0 || Float.floatToIntBits(dVarM.f30062k) == Float.floatToIntBits(aVar5.f30041c)) && (((com.google.android.libraries.navigation.internal.ol.d.f30056e & i10) == 0 || Float.floatToIntBits(dVarM.f30063l) == Float.floatToIntBits(aVar5.f30042d)) && (((com.google.android.libraries.navigation.internal.ol.d.f30057f & i10) == 0 || Float.floatToIntBits(dVarM.f30064m) == Float.floatToIntBits(aVar5.f30043e)) && ((i10 & com.google.android.libraries.navigation.internal.ol.d.f30058g) == 0 || dVarM.f30065n.equals(aVar5.f30044f)))))) {
                        i7 = 2;
                    }
                }
                i7 = 6;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f23412m = j7;
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final int b() {
        int i7;
        com.google.android.libraries.navigation.internal.pu.a aVarJ = this.f23405f.j();
        if (aVarJ == com.google.android.libraries.navigation.internal.pu.a.TRACKING) {
            i7 = com.google.android.libraries.navigation.internal.ol.d.f30054c;
        } else {
            i7 = aVarJ == com.google.android.libraries.navigation.internal.pu.a.COMPASS ? com.google.android.libraries.navigation.internal.ol.d.f30054c | com.google.android.libraries.navigation.internal.ol.d.f30057f : 0;
        }
        synchronized (this.f23409j) {
            try {
                if (this.f23413n != null) {
                    i7 = com.google.android.libraries.navigation.internal.ol.d.f30059h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final long c() {
        return -1L;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final boolean d() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final boolean e() {
        return false;
    }

    public final boolean f(com.google.android.libraries.navigation.internal.ol.i iVar, boolean z6) {
        boolean z7;
        com.google.android.libraries.navigation.internal.ol.g gVar;
        synchronized (this.f23409j) {
            try {
                com.google.android.libraries.navigation.internal.ol.i iVar2 = this.f23413n;
                z7 = true;
                boolean z8 = (iVar2 == null || iVar == null || (gVar = iVar2.f30081a) == null || gVar != iVar.f30081a) ? false : true;
                this.f23413n = iVar;
                boolean z9 = this.f23415p;
                this.f23415p = z6;
                int iB = b();
                if (z9 == z6 && z8 && (this.f23418s & iB) == iB) {
                    z7 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z7;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final Object g(int i7) {
        float f7;
        int i8 = i7 - 1;
        if ((this.f23418s & (1 << i8)) == 0) {
            return null;
        }
        com.google.android.libraries.navigation.internal.ol.a aVar = this.f23408i;
        if (i8 == 0) {
            return aVar.f30040b;
        }
        if (i8 == 1) {
            f7 = aVar.f30041c;
        } else if (i8 == 2) {
            f7 = aVar.f30042d;
        } else {
            if (i8 != 3) {
                return aVar.f30044f;
            }
            f7 = aVar.f30043e;
        }
        return Float.valueOf(f7);
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final Object h(int i7) {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final void i(com.google.android.libraries.navigation.internal.ok.b bVar, int i7) {
        this.f23418s &= ~(1 << (i7 - 1));
        com.google.android.libraries.navigation.internal.pu.a aVarJ = this.f23405f.j();
        if (bVar == null || bVar == this || aVarJ == com.google.android.libraries.navigation.internal.pu.a.OFF) {
            return;
        }
        if (i7 != 1) {
            if (i7 == 4 && aVarJ != com.google.android.libraries.navigation.internal.pu.a.TRACKING && bVar.e()) {
                this.f23405f.e();
                return;
            }
            return;
        }
        synchronized (this.f23409j) {
            try {
                if (this.f23419t == 1) {
                    this.f23404e.a(com.google.android.libraries.navigation.internal.eb.a.CANCEL);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f23405f.c(bVar.e());
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final void j() {
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final boolean k(com.google.android.libraries.navigation.internal.ok.b bVar) {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.b
    public final void l(int i7) {
        this.f23418s = i7;
        this.f23412m = this.f23402c.a();
        com.google.android.libraries.navigation.internal.ol.a aVar = this.f23407h;
        com.google.android.libraries.navigation.internal.ol.d dVarM = m();
        aVar.b(dVarM);
        this.f23408i.b(dVarM);
        o();
        com.google.android.libraries.navigation.internal.pu.a aVarJ = this.f23405f.j();
        com.google.android.libraries.navigation.internal.pu.a aVar2 = com.google.android.libraries.navigation.internal.pu.a.COMPASS;
        float fA = this.f23405f.a();
        synchronized (this.f23409j) {
            try {
                if (this.f23415p) {
                    this.f23419t = 2;
                    this.f23416q = null;
                    this.f23417r = null;
                } else {
                    boolean z6 = true;
                    this.f23419t = 1;
                    if (aVarJ != aVar2) {
                        z6 = false;
                    }
                    n(z6, fA);
                    com.google.android.libraries.navigation.internal.ol.d dVarA = this.f23407h.a();
                    com.google.android.libraries.navigation.internal.oj.q qVar = new com.google.android.libraries.navigation.internal.oj.q(this.f23402c, this.f23403d);
                    this.f23416q = qVar;
                    qVar.m(dVarM, dVarA);
                    com.google.android.libraries.navigation.internal.oj.q qVar2 = this.f23416q;
                    com.google.android.libraries.navigation.internal.j.b bVar = com.google.android.libraries.navigation.internal.j.b.f26776a;
                    qVar2.f(bVar);
                    com.google.android.libraries.navigation.internal.oj.q qVar3 = this.f23416q;
                    qVar3.l(qVar3.f30027f);
                    com.google.android.libraries.navigation.internal.oj.y yVar = new com.google.android.libraries.navigation.internal.oj.y(this.f23402c);
                    this.f23417r = yVar;
                    yVar.m(dVarM, dVarA);
                    this.f23417r.f(bVar);
                    this.f23417r.p(this.f23416q.f30026e);
                    com.google.android.libraries.navigation.internal.oj.y yVar2 = this.f23417r;
                    yVar2.l(yVar2.f30027f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
