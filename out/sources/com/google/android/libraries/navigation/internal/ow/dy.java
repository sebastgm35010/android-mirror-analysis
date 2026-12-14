package com.google.android.libraries.navigation.internal.ow;

import android.content.res.Resources;
import android.graphics.Color;
import android.widget.TextView;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.mm;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class dy implements dt {
    private volatile boolean A;
    private volatile boolean B;
    private final com.google.android.libraries.geo.mapcore.renderer.dy C;
    private final com.google.android.libraries.geo.mapcore.renderer.ax D;
    private final com.google.android.libraries.geo.mapcore.api.model.ba E;
    private boolean F;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f30645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f30646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nh.p f30647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nh.p f30648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qd.ce f30650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final dw f30651h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayList f30652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f30653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ps.ca f30654l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.t f30655m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pf.bk f30656n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f30657o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ScheduledExecutorService f30658p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Set f30659q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Set f30660r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int[] f30661s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Map f30662t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f30663u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f30664v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private volatile boolean f30665w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.pz.f f30666x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.pz.f f30667y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Integer f30668z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.yc.fu f30644i = new mm(com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.yc.fu f30643a = new mm(com.google.android.libraries.navigation.internal.acg.an.GMM_INDOOR);

    public dy(final Resources resources, com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.geo.mapcore.renderer.dy dyVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar, com.google.android.libraries.navigation.internal.pf.bk bkVar, final com.google.android.libraries.navigation.internal.ya.br brVar, com.google.android.libraries.navigation.internal.qd.ce ceVar, com.google.android.libraries.geo.mapcore.api.model.ba baVar, boolean z6, com.google.android.libraries.navigation.internal.ya.br brVar2, Integer num, ScheduledExecutorService scheduledExecutorService) {
        Boolean bool = Boolean.FALSE;
        this.f30647d = new com.google.android.libraries.navigation.internal.nh.p(bool);
        this.f30648e = new com.google.android.libraries.navigation.internal.nh.p(bool);
        this.f30654l = com.google.android.libraries.navigation.internal.ps.ca.f32604g;
        this.f30659q = new com.google.android.libraries.navigation.internal.afc.hc();
        this.f30660r = new com.google.android.libraries.navigation.internal.afc.hc();
        this.f30661s = new int[1];
        this.f30662t = new EnumMap(com.google.android.libraries.navigation.internal.acg.an.class);
        this.f30664v = false;
        this.f30665w = false;
        this.f30651h = new dw(this);
        this.A = false;
        this.B = true;
        this.F = true;
        this.f30655m = tVar;
        this.f30645b = new ArrayList();
        this.f30646c = new ArrayList();
        this.f30652j = new ArrayList();
        this.D = axVar;
        this.C = dyVar;
        this.f30668z = num;
        int iIntValue = num != null ? num.intValue() : ((com.google.android.libraries.navigation.internal.pz.b) com.google.android.libraries.navigation.internal.pz.e.f33099b.a(z6)).f33084a.A;
        dyVar.q(Color.red(iIntValue) / 255.0f, Color.green(iIntValue) / 255.0f, Color.blue(iIntValue) / 255.0f, Color.alpha(iIntValue) / 255.0f);
        this.f30656n = bkVar;
        this.f30666x = com.google.android.libraries.navigation.internal.pz.e.f33099b.a(z6);
        bkVar.k();
        bkVar.u(this.f30666x.a());
        this.f30650g = ceVar;
        this.E = baVar;
        this.f30657o = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ow.du
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                Object objI;
                com.google.android.libraries.navigation.internal.yc.fu fuVar = dy.f30643a;
                Resources resources2 = resources;
                com.google.android.libraries.navigation.internal.ya.br brVar3 = brVar;
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("OverlayManagerImpl.createCopyrightHud");
                try {
                    if (((Boolean) brVar3.a()).booleanValue()) {
                        objI = com.google.android.libraries.navigation.internal.ya.an.i(new com.google.android.libraries.geo.mapcore.internal.ui.k(resources2));
                        if (dVarB != null) {
                            Trace.endSection();
                        }
                    } else {
                        objI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                        if (dVarB != null) {
                            Trace.endSection();
                        }
                    }
                    return objI;
                } catch (Throwable th) {
                    if (dVarB != null) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        });
        this.f30653k = brVar2;
        this.f30658p = scheduledExecutorService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void B(boolean z6) {
        com.google.android.libraries.navigation.internal.yc.er erVarO;
        int i7;
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.pz.f fVar = this.f30667y;
                erVarO = null;
                if (fVar == null || fVar.g(this.f30666x)) {
                    this.f30667y = null;
                }
                com.google.android.libraries.navigation.internal.pz.f fVar2 = this.f30667y;
                if (fVar2 != null) {
                    this.f30666x = fVar2;
                    this.f30667y = null;
                }
                if (z()) {
                    this.f30649f = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f30645b) {
            try {
                int size = this.f30645b.size();
                for (int i8 = 0; i8 < size; i8++) {
                    if (((com.google.android.libraries.navigation.internal.pl.d) this.f30645b.get(i8)).n(this.f30666x)) {
                        erVarO = com.google.android.libraries.navigation.internal.yc.er.o(this.f30645b);
                        break;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (erVarO != null) {
            int size2 = erVarO.size();
            for (i7 = 0; i7 < size2; i7++) {
                ((com.google.android.libraries.navigation.internal.pl.d) erVarO.get(i7)).m(this.f30666x, z6);
            }
        }
        this.f30656n.u(this.f30666x.a());
        Integer num = this.f30668z;
        int iIntValue = num != null ? num.intValue() : this.f30666x.a().A;
        this.C.q(Color.red(iIntValue) / 255.0f, Color.green(iIntValue) / 255.0f, Color.blue(iIntValue) / 255.0f, Color.alpha(iIntValue) / 255.0f);
    }

    private final void C() {
        int size = this.f30645b.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((com.google.android.libraries.navigation.internal.pl.d) this.f30645b.get(i7)).l();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    protected final void A(com.google.android.libraries.navigation.internal.pl.d dVar, com.google.android.libraries.navigation.internal.pl.d dVar2, boolean z6) {
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        synchronized (this.f30645b) {
            z7 = true;
            if (dVar2 != null) {
                try {
                    if (this.f30645b.contains(dVar2)) {
                        z8 = false;
                        z9 = false;
                        z10 = false;
                    } else {
                        z8 = this.f30664v;
                        z9 = this.F;
                        z10 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                z8 = false;
                z9 = false;
                z10 = false;
            }
        }
        com.google.android.libraries.navigation.internal.pl.d dVar3 = null;
        com.google.android.libraries.navigation.internal.pl.x xVar = dVar instanceof com.google.android.libraries.navigation.internal.pl.x ? (com.google.android.libraries.navigation.internal.pl.x) dVar : null;
        if (z10 && (dVar2 instanceof com.google.android.libraries.navigation.internal.pl.x)) {
            com.google.android.libraries.navigation.internal.pl.x xVar2 = (com.google.android.libraries.navigation.internal.pl.x) dVar2;
            xVar2.N = this.f30651h;
            if (z8) {
                xVar2.z();
            }
            if (this.E.t(xVar2.f32048c)) {
                xVar2.C(z9);
            }
            xVar2.A();
            xVar2.f32071z = true;
            xVar2.w(this.B);
            xVar2.B.o();
            dVar3 = dVar2;
        }
        synchronized (this.f30645b) {
            if (dVar != null) {
                try {
                    if (!this.f30645b.remove(dVar)) {
                        z7 = false;
                    } else if (xVar != null) {
                        this.f30646c.remove(xVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                z7 = false;
            }
            if (z10) {
                if (dVar3 != null) {
                    if (z9 != this.F && this.E.t(((com.google.android.libraries.navigation.internal.pl.x) dVar3).f32048c)) {
                        ((com.google.android.libraries.navigation.internal.pl.x) dVar3).C(this.F);
                    }
                    if (!z8 && this.f30664v) {
                        ((com.google.android.libraries.navigation.internal.pl.x) dVar3).z();
                    }
                    this.f30646c.add(dVar3);
                }
                com.google.android.libraries.navigation.internal.ya.ar.q(dVar2);
                this.f30645b.add(dVar2);
            }
        }
        if (z7) {
            com.google.android.libraries.navigation.internal.ya.ar.q(dVar);
            dVar.l();
            if (xVar != null) {
                com.google.android.libraries.geo.mapcore.api.model.aw awVar = xVar.f32049d;
                if (!awVar.f3672d) {
                    com.google.android.libraries.navigation.internal.qd.ce ceVar = this.f30650g;
                    synchronized (ceVar.e(awVar)) {
                        try {
                            com.google.android.libraries.navigation.internal.qe.k kVar = (com.google.android.libraries.navigation.internal.qe.k) ceVar.f33490a.get(awVar);
                            if (kVar != null) {
                                ceVar.f33493d.e(kVar);
                                kVar.F();
                                ceVar.f33490a.remove(awVar);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
        }
        if (z10) {
            com.google.android.libraries.navigation.internal.ya.ar.q(dVar2);
            dVar2.m(this.f30666x, z6);
            dVar2.j();
            dVar2.k();
        }
        if (this.f30656n != null) {
            if (z10 && z7) {
                com.google.android.libraries.navigation.internal.ya.ar.q(dVar);
                com.google.android.libraries.navigation.internal.ya.ar.q(dVar2);
                this.f30656n.q(dVar, dVar2);
            } else if (z10) {
                com.google.android.libraries.navigation.internal.ya.ar.q(dVar2);
                this.f30656n.g(dVar2);
            } else if (z7) {
                com.google.android.libraries.navigation.internal.ya.ar.q(dVar);
                this.f30656n.p(dVar);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oj.l
    public final float a(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        float fMin;
        float f7;
        synchronized (this.f30645b) {
            try {
                int size = this.f30646c.size();
                fMin = 21.0f;
                for (int i7 = 0; i7 < size; i7++) {
                    com.google.android.libraries.navigation.internal.oo.d dVar = ((com.google.android.libraries.navigation.internal.pl.x) this.f30646c.get(i7)).f32059n;
                    if (dVar == null) {
                        f7 = 21.0f;
                    } else {
                        dVar.b(zVar);
                        f7 = 22.0f;
                    }
                    fMin = Math.min(fMin, f7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fMin;
    }

    @Override // com.google.android.libraries.navigation.internal.pz.aj
    public final void au() {
        int i7 = com.google.android.libraries.navigation.internal.hp.o.f26050a;
        this.f30656n.k();
        synchronized (this.f30645b) {
            try {
                C();
                int size = this.f30645b.size();
                for (int i8 = 0; i8 < size; i8++) {
                    com.google.android.libraries.navigation.internal.pl.d dVar = (com.google.android.libraries.navigation.internal.pl.d) this.f30645b.get(i8);
                    dVar.j();
                    dVar.k();
                    this.f30656n.g(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oj.l
    public final float b() {
        return ((com.google.android.libraries.geo.mapcore.renderer.x) this.f30655m.f5171g.get()).f5193s;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final com.google.android.libraries.navigation.internal.nh.m c() {
        return this.f30647d.f29299a;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final com.google.android.libraries.navigation.internal.pl.x d(com.google.android.libraries.navigation.internal.pl.x xVar) {
        if (!(xVar.F instanceof com.google.android.libraries.navigation.internal.qd.aa)) {
            return xVar;
        }
        synchronized (this.f30645b) {
            try {
                com.google.android.libraries.navigation.internal.ps.ca caVarZ = xVar.f32050e.y(this.f30654l).z((String) this.f30662t.get(xVar.f32048c), this.f30663u, xVar.u().e());
                if (caVarZ.equals(xVar.f32050e)) {
                    return xVar;
                }
                com.google.android.libraries.navigation.internal.pl.x xVarG = xVar.g(caVarZ, this.f30650g.b(xVar.f32049d, caVarZ));
                o(xVar, xVarG);
                return xVarG;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final com.google.android.libraries.navigation.internal.ps.ca e() {
        com.google.android.libraries.navigation.internal.ps.ca caVar;
        synchronized (this.f30645b) {
            caVar = this.f30654l;
        }
        return caVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void g(com.google.android.libraries.navigation.internal.pl.d dVar) {
        synchronized (this.f30645b) {
            try {
                if (this.C.l()) {
                    this.f30652j.add(com.google.android.libraries.navigation.internal.xw.f.b(new dx(this, null, dVar)));
                    this.D.o();
                } else {
                    A(null, dVar, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void h() {
        synchronized (this.f30645b) {
            try {
                this.f30664v = true;
                Iterator it = this.f30646c.iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.pl.x) it.next()).z();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void i() {
        synchronized (this.f30645b) {
            try {
                Iterator it = this.f30646c.iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.pl.x) it.next()).A();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void j() {
        this.D.f(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.dv
            @Override // java.lang.Runnable
            public final void run() {
                boolean z6;
                boolean z7;
                boolean z8;
                dy dyVar = this.f30638a;
                synchronized (dyVar.f30645b) {
                    try {
                        Iterator it = dyVar.f30646c.iterator();
                        z6 = false;
                        z7 = false;
                        while (true) {
                            if (!it.hasNext()) {
                                z8 = true;
                                break;
                            }
                            com.google.android.libraries.navigation.internal.pl.x xVar = (com.google.android.libraries.navigation.internal.pl.x) it.next();
                            if (!dy.f30643a.contains(xVar.f32048c) && !xVar.f32066u && !xVar.f32064s) {
                                z8 = false;
                                z7 = true;
                                break;
                            }
                            z7 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                com.google.android.libraries.navigation.internal.nh.p pVar = dyVar.f30647d;
                if (z7 && z8) {
                    z6 = true;
                }
                pVar.c(Boolean.valueOf(z6));
                dyVar.f30648e.c(Boolean.FALSE);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void k() {
        synchronized (this.f30645b) {
            C();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void l() {
        synchronized (this.f30645b) {
            try {
                Iterator it = this.f30646c.iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.pl.x) it.next()).f32052g.p(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void m() {
        com.google.android.libraries.navigation.internal.kc.b bVar;
        synchronized (this.f30645b) {
            try {
                for (com.google.android.libraries.navigation.internal.pl.x xVar : this.f30646c) {
                    xVar.f32052g.p(false);
                    if (xVar.f32048c.equals(com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE) && (bVar = xVar.G) != null) {
                        long j7 = xVar.f32057l;
                        if (j7 >= 0 && xVar.f32058m - j7 >= 5000) {
                            ((com.google.android.libraries.navigation.internal.kb.i) bVar.a(com.google.android.libraries.navigation.internal.kd.q.aq)).a();
                        }
                    }
                    xVar.f32062q = 0L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void n(com.google.android.libraries.navigation.internal.pl.d dVar) {
        synchronized (this.f30645b) {
            try {
                if (this.C.l()) {
                    this.f30652j.add(com.google.android.libraries.navigation.internal.xw.f.b(new dx(this, dVar, null)));
                    this.D.o();
                } else {
                    A(dVar, null, false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void o(com.google.android.libraries.navigation.internal.pl.d dVar, com.google.android.libraries.navigation.internal.pl.d dVar2) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("OverlayManagerImpl.replaceOverlay");
        try {
            synchronized (this.f30645b) {
                try {
                    if (this.C.l()) {
                        this.f30652j.add(com.google.android.libraries.navigation.internal.xw.f.b(new dx(this, dVar, dVar2)));
                        this.D.o();
                    } else {
                        A(dVar, dVar2, false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th2) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void p(TextView textView) {
        com.google.android.libraries.navigation.internal.ya.an anVar = (com.google.android.libraries.navigation.internal.ya.an) this.f30657o.a();
        if (anVar.g()) {
            com.google.android.libraries.geo.mapcore.internal.ui.k kVar = (com.google.android.libraries.geo.mapcore.internal.ui.k) anVar.c();
            if (textView != null) {
                textView.setVisibility(0);
                kVar.f4334b = textView;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final synchronized void q(com.google.android.libraries.navigation.internal.pz.f fVar) {
        this.f30667y = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void r(boolean z6) {
        synchronized (this.f30645b) {
            try {
                this.F = z6;
                for (com.google.android.libraries.navigation.internal.pl.x xVar : this.f30646c) {
                    if (this.E.t(xVar.f32048c)) {
                        xVar.C(z6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void s() {
        if (((Boolean) this.f30653k.a()).booleanValue() && !this.C.l()) {
            B(false);
        }
        synchronized (this.f30645b) {
            try {
                for (com.google.android.libraries.navigation.internal.pl.d dVar : this.f30645b) {
                    if (dVar instanceof com.google.android.libraries.navigation.internal.pl.x) {
                        final com.google.android.libraries.navigation.internal.pl.x xVar = (com.google.android.libraries.navigation.internal.pl.x) dVar;
                        final com.google.android.libraries.navigation.internal.oj.t tVar = this.f30655m;
                        final com.google.android.libraries.navigation.internal.oo.d dVar2 = xVar.f32059n;
                        if (dVar2 != null) {
                            xVar.D.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.pl.u
                                @Override // java.lang.Runnable
                                public final void run() {
                                    x xVar2 = xVar;
                                    com.google.android.libraries.navigation.internal.oj.t tVar2 = tVar;
                                    com.google.android.libraries.navigation.internal.oo.d dVar3 = dVar2;
                                    synchronized (xVar2) {
                                        if (!xVar2.f32065t) {
                                            com.google.android.libraries.navigation.internal.xv.a aVarC = com.google.android.libraries.navigation.internal.xv.d.c("TileOverlay.startEarlyTileFetching() ", xVar2.f32048c);
                                            try {
                                                com.google.android.libraries.navigation.internal.oj.t tVar3 = new com.google.android.libraries.navigation.internal.oj.t(tVar2);
                                                ar.q(dVar3);
                                                long jA = dVar3.a(tVar3, xVar2.f32070y);
                                                boolean z6 = false;
                                                if (xVar2.f32062q != jA && !xVar2.f32070y.isEmpty()) {
                                                    z6 = true;
                                                }
                                                if (xVar2.f32048c == an.GMM_VECTOR_BASE) {
                                                    xVar2.A.q(jA);
                                                }
                                                if (z6 && (!xVar2.f32068w || xVar2.f32052g.w(tVar3.r(), xVar2.f32070y, null, tVar3.t().f3724c, 0, false, true, com.google.android.libraries.navigation.internal.qk.b.a()))) {
                                                    xVar2.f32062q = jA;
                                                    xVar2.f32060o = true;
                                                }
                                                aVarC.close();
                                            } catch (Throwable th) {
                                                try {
                                                    aVarC.close();
                                                    throw th;
                                                } catch (Throwable th2) {
                                                    th.addSuppressed(th2);
                                                    throw th;
                                                }
                                            }
                                        }
                                    }
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final void t(com.google.android.libraries.navigation.internal.ps.aq aqVar) {
        synchronized (this.f30645b) {
            try {
                int size = this.f30646c.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((com.google.android.libraries.navigation.internal.pl.x) this.f30646c.get(i7)).G(aqVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final boolean u() {
        synchronized (this.f30645b) {
            try {
                int size = this.f30646c.size();
                for (int i7 = 0; i7 < size; i7++) {
                    com.google.android.libraries.navigation.internal.pl.x xVar = (com.google.android.libraries.navigation.internal.pl.x) this.f30646c.get(i7);
                    if (f30644i.contains(xVar.f32048c) && !xVar.J()) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025 A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:4:0x0003, B:6:0x000a, B:13:0x0025, B:15:0x002d, B:16:0x0035, B:18:0x003b, B:20:0x0057, B:21:0x006a, B:23:0x0072, B:25:0x0076, B:11:0x0015), top: B:29:0x0003 }] */
    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final boolean v(Map map, String str) {
        boolean z6;
        boolean z7;
        synchronized (this.f30645b) {
            try {
                z6 = true;
                if (map.isEmpty() && !this.f30662t.isEmpty()) {
                    this.f30662t.clear();
                    z7 = true;
                } else if (map.keySet().equals(this.f30662t.keySet())) {
                    z7 = false;
                } else {
                    this.f30662t.clear();
                    z7 = true;
                }
                for (Map.Entry entry : map.entrySet()) {
                    if (!com.google.android.libraries.navigation.internal.ya.am.a((String) this.f30662t.get(entry.getKey()), entry.getValue())) {
                        this.f30662t.put((com.google.android.libraries.navigation.internal.acg.an) entry.getKey(), (String) entry.getValue());
                        z7 = true;
                    }
                }
                if (com.google.android.libraries.navigation.internal.ya.am.a(str, this.f30663u)) {
                    z6 = z7;
                } else {
                    this.f30663u = str;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.dt
    public final boolean w(String str) {
        synchronized (this.f30645b) {
            try {
                if (com.google.android.libraries.navigation.internal.ya.am.a(str, ((com.google.android.libraries.navigation.internal.ps.b) this.f30654l).f32488c)) {
                    return false;
                }
                com.google.android.libraries.navigation.internal.ps.a aVar = new com.google.android.libraries.navigation.internal.ps.a(this.f30654l);
                aVar.f32322b = str;
                this.f30654l = aVar.a();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pz.ak
    public final void x() {
        B(true);
    }

    @Override // com.google.android.libraries.navigation.internal.pz.ak
    public final void y() {
        boolean z6;
        String string;
        x();
        synchronized (this.f30645b) {
            try {
                if (!this.f30652j.isEmpty()) {
                    com.google.android.libraries.navigation.internal.yc.er erVarO = com.google.android.libraries.navigation.internal.yc.er.o(this.f30652j);
                    this.f30652j.clear();
                    int size = erVarO.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ((Runnable) erVarO.get(i7)).run();
                    }
                    this.D.o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z()) {
            synchronized (this) {
                z6 = this.f30649f;
                this.f30649f = false;
            }
            if (z6) {
                synchronized (this.f30645b) {
                    try {
                        this.f30659q.clear();
                        this.f30660r.clear();
                        this.f30661s[0] = -1;
                        int i8 = -1;
                        for (com.google.android.libraries.navigation.internal.pl.x xVar : this.f30646c) {
                            com.google.android.libraries.navigation.internal.oj.t tVar = this.f30655m;
                            Set set = this.f30659q;
                            Set set2 = this.f30660r;
                            int[] iArr = this.f30661s;
                            int size2 = xVar.f32053h.size();
                            int i9 = -1;
                            for (int i10 = 0; i10 < size2; i10++) {
                                com.google.android.libraries.navigation.internal.pq.d dVar = (com.google.android.libraries.navigation.internal.pq.d) xVar.f32053h.get(i10);
                                dVar.o(tVar, set);
                                dVar.F(set2);
                                int iG = dVar.g();
                                if (iG > i9) {
                                    i9 = iG;
                                }
                            }
                            iArr[0] = i9;
                            int i11 = this.f30661s[0];
                            if (i11 > i8) {
                                i8 = i11;
                            }
                        }
                        com.google.android.libraries.navigation.internal.ya.an anVar = (com.google.android.libraries.navigation.internal.ya.an) this.f30657o.a();
                        if (anVar.g()) {
                            com.google.android.libraries.geo.mapcore.internal.ui.k kVar = (com.google.android.libraries.geo.mapcore.internal.ui.k) anVar.c();
                            Set set3 = this.f30659q;
                            Set set4 = this.f30660r;
                            com.google.android.libraries.navigation.internal.pz.f fVar = this.f30666x;
                            com.google.android.libraries.navigation.internal.ps.aq aqVarA = fVar.a();
                            String str = ((com.google.android.libraries.navigation.internal.ps.b) this.f30654l).f32488c;
                            TextView textView = kVar.f4334b;
                            if (textView != null) {
                                if (i8 == -1) {
                                    i8 = Calendar.getInstance().get(1);
                                }
                                String strA = kVar.a(set3);
                                String strA2 = kVar.a(set4);
                                if (!set3.isEmpty() && !set4.isEmpty()) {
                                    Resources resources = kVar.f4333a;
                                    int i12 = com.google.android.libraries.navigation.internal.qa.e.f33222j;
                                    Integer numValueOf = Integer.valueOf(i8);
                                    string = resources.getString(i12, numValueOf, numValueOf, strA2, numValueOf, strA);
                                } else if (set3.isEmpty() && set4.isEmpty()) {
                                    string = kVar.f4333a.getString(com.google.android.libraries.navigation.internal.qa.e.f33223k, Integer.valueOf(i8));
                                } else if (set4.isEmpty()) {
                                    Resources resources2 = kVar.f4333a;
                                    int i13 = com.google.android.libraries.navigation.internal.qa.e.f33225m;
                                    Integer numValueOf2 = Integer.valueOf(i8);
                                    string = resources2.getString(i13, numValueOf2, numValueOf2, strA);
                                } else {
                                    Resources resources3 = kVar.f4333a;
                                    int i14 = com.google.android.libraries.navigation.internal.qa.e.f33224l;
                                    Integer numValueOf3 = Integer.valueOf(i8);
                                    string = resources3.getString(i14, numValueOf3, numValueOf3, strA2);
                                }
                                if (fVar.b() == com.google.android.libraries.navigation.internal.pz.e.f33111n || fVar.b() == com.google.android.libraries.navigation.internal.pz.e.f33112o || ((str != null && fVar.b() == com.google.android.libraries.navigation.internal.pz.e.f33099b) || aqVarA.D)) {
                                    kVar.b(textView, string, com.google.android.libraries.navigation.internal.f.b.f24206h, com.google.android.libraries.navigation.internal.f.b.f24215q);
                                } else {
                                    kVar.b(textView, string, com.google.android.libraries.navigation.internal.f.b.f24215q, com.google.android.libraries.navigation.internal.f.b.f24206h);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    public final boolean z() {
        return ((com.google.android.libraries.navigation.internal.ya.an) this.f30657o.a()).g();
    }
}
