package com.google.android.libraries.navigation.internal.ow;

import android.content.Context;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ace.jn;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ao extends b implements com.google.android.libraries.navigation.internal.ox.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ps.ar[] f30324g = new com.google.android.libraries.navigation.internal.ps.ar[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pl.f f30325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pl.f f30326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30328f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f30329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ps.ar[] f30330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Object f30331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f30332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.ai f30333l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.renderer.ag f30334m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f30335n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.renderer.ax f30336o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ace.fe f30337p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.pl.o f30338q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final gn f30339r;

    public ao(com.google.android.libraries.navigation.internal.nu.ai aiVar, com.google.android.libraries.geo.mapcore.internal.vector.gl.p pVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar, Map map, gn gnVar, com.google.android.libraries.navigation.internal.oq.s sVar, Context context, com.google.android.libraries.geo.mapcore.renderer.ag agVar, boolean z6) {
        super(gnVar);
        this.f30329h = 0.0f;
        this.f30331j = new Object();
        this.f30332k = new ArrayList();
        this.f30335n = map;
        this.f30336o = axVar;
        this.f30339r = gnVar;
        this.f30333l = aiVar;
        this.f30334m = agVar;
        this.f30330i = null;
        this.f30337p = null;
        this.f30338q = null;
        this.f30328f = z6;
        this.f30338q = new com.google.android.libraries.navigation.internal.pl.o(pVar, axVar, this, context.getResources().getDisplayMetrics().density, sVar);
    }

    private final void C(final boolean z6, final boolean z7) {
        boolean z8;
        synchronized (this) {
            try {
                if (this.f30384b) {
                    return;
                }
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("setGLState");
                try {
                    synchronized (this.f30331j) {
                        try {
                            if (this.f30332k.isEmpty()) {
                                z8 = true;
                            } else {
                                final com.google.android.libraries.navigation.internal.io.d dVar = new com.google.android.libraries.navigation.internal.io.d(this.f30332k.size(), new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.al
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f30319a.f(z6, z7);
                                    }
                                });
                                Iterator it = this.f30332k.iterator();
                                while (it.hasNext()) {
                                    ((com.google.android.libraries.navigation.internal.nu.an) it.next()).f(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.am
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            dVar.a();
                                        }
                                    });
                                }
                                z8 = false;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (z8) {
                        f(z6, z7);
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
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    final void A(com.google.android.libraries.navigation.internal.ps.ar[] arVarArr) {
        if (arVarArr.length == 0) {
            return;
        }
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("setParsedRoadsFromProto");
        try {
            com.google.android.libraries.navigation.internal.pl.o oVar = this.f30338q;
            com.google.android.libraries.navigation.internal.ps.ar arVar = arVarArr[0];
            long j7 = arVar.f32446e.f(arVar.f32538r).H;
            com.google.android.libraries.navigation.internal.ps.ar arVar2 = arVarArr[0];
            long j8 = arVar2.f32443b;
            long j9 = arVar2.f32444c;
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("setZOrderTriple-styleLock");
            try {
                synchronized (oVar.f32031y) {
                    try {
                        oVar.f32028v = j7;
                        oVar.f32029w = j8;
                        oVar.f32030x = j9;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (dVarB2 != null) {
                    Trace.endSection();
                }
                synchronized (this) {
                    try {
                        if (!this.f30384b) {
                            this.f30383a = false;
                            com.google.android.libraries.navigation.internal.pl.f fVar = this.f30325c;
                            if (fVar != null) {
                                fVar.g();
                            }
                            this.f30330i = arVarArr;
                            com.google.android.libraries.navigation.internal.pl.o oVar2 = this.f30338q;
                            com.google.android.libraries.geo.mapcore.renderer.ax axVar = this.f30336o;
                            gn gnVar = this.f30339r;
                            com.google.android.libraries.geo.mapcore.renderer.ag agVar = this.f30334m;
                            com.google.android.libraries.navigation.internal.ace.fe feVarR = r();
                            com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ps.aw.f32478e);
                            feVarR.h(bhVarS);
                            Object objK = feVarR.A.k(bhVarS.f15126d);
                            this.f30325c = new com.google.android.libraries.navigation.internal.pl.f(arVarArr, oVar2, axVar, gnVar, agVar, ((Boolean) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).booleanValue());
                            C(true, false);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
            } catch (Throwable th3) {
                if (dVarB2 != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (Throwable th5) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
            }
            throw th5;
        }
    }

    final void B(com.google.android.libraries.navigation.internal.ace.fe feVar, jn jnVar, com.google.android.libraries.navigation.internal.ox.h hVar, com.google.android.libraries.navigation.internal.afa.ey eyVar) {
        com.google.android.libraries.navigation.internal.ps.ar[] arVarArr;
        int i7;
        int i8;
        this.f30337p = feVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("setDependentStyles");
        try {
            synchronized (this.f30331j) {
                try {
                    this.f30332k.clear();
                    com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ace.er.f11944f;
                    com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                    feVar.h(bhVarS);
                    if (feVar.A.n(bhVarS.f15126d)) {
                        List list = this.f30332k;
                        com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                        feVar.h(bhVarS2);
                        Object objK = feVar.A.k(bhVarS2.f15126d);
                        list.add(hVar.c(((com.google.android.libraries.navigation.internal.ace.eq) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK))).f11938c));
                    } else {
                        int i9 = feVar.f12016b;
                        if ((i9 & 512) != 0) {
                            this.f30332k.add(hVar.c(feVar.f12028n));
                        } else if ((i9 & 256) != 0) {
                            this.f30332k.add(hVar.c(feVar.f12027m));
                        }
                    }
                    com.google.android.libraries.navigation.internal.ya.ar.k(this.f30332k.size() <= 1);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            com.google.android.libraries.geo.mapcore.api.model.o oVar = (com.google.android.libraries.geo.mapcore.api.model.o) this.f30335n.get(jnVar);
            com.google.android.libraries.navigation.internal.ya.ar.q(oVar);
            try {
                ArrayList arrayList = new ArrayList();
                com.google.android.libraries.navigation.internal.ps.ar.d(feVar, oVar, hVar, null, true, arrayList, eyVar);
                if (arrayList.isEmpty()) {
                    arVarArr = f30324g;
                } else {
                    arVarArr = new com.google.android.libraries.navigation.internal.ps.ar[arrayList.size()];
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        com.google.android.libraries.navigation.internal.ps.ar arVar = (com.google.android.libraries.navigation.internal.ps.ar) arrayList.get(i10);
                        com.google.android.libraries.navigation.internal.ya.ar.k(arVar != null);
                        arVarArr[i10] = arVar;
                    }
                }
            } catch (IOException unused) {
                arVarArr = f30324g;
            }
            int i11 = feVar.f12024j;
            int i12 = com.google.android.libraries.navigation.internal.ace.fa.f12005c;
            if (i12 == 0) {
                throw null;
            }
            boolean z6 = (i11 & i12) != 0;
            int iA = com.google.android.libraries.navigation.internal.ace.fd.a(feVar.f12021g);
            if (iA == 0) {
                iA = com.google.android.libraries.navigation.internal.ace.fd.f12009b;
            }
            int iA2 = com.google.android.libraries.navigation.internal.ace.fd.a(feVar.f12022h);
            int i13 = iA - 1;
            if (iA == 0) {
                throw null;
            }
            if (iA2 == 0) {
                iA2 = com.google.android.libraries.navigation.internal.ace.fd.f12009b;
            }
            com.google.android.libraries.navigation.internal.adh.bh bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.acj.k.f13005g);
            feVar.h(bhVarS3);
            Object objK2 = feVar.A.k(bhVarS3.f15126d);
            int i14 = iA2 - 1;
            if (iA2 == 0) {
                throw null;
            }
            float fFloatValue = ((Float) (objK2 == null ? bhVarS3.f15124b : bhVarS3.c(objK2))).floatValue();
            ArrayList arrayList2 = new ArrayList();
            for (int i15 = 0; i15 < arVarArr.length; i15++) {
                for (com.google.android.libraries.geo.mapcore.api.model.ak akVar : arVarArr[i15].f32445d) {
                    float f7 = this.f30329h;
                    akVar.f3641f = f7 + fFloatValue;
                    this.f30329h = f7 + akVar.a();
                }
                arrayList2.add(arVarArr[i15].f32446e);
            }
            com.google.android.libraries.navigation.internal.pl.o oVar2 = this.f30338q;
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("setStyleForSegments-styleLock");
            try {
                synchronized (oVar2.f32031y) {
                    try {
                        oVar2.f32022p.clear();
                        oVar2.f32022p.addAll(arrayList2);
                        com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("setOrder-styleLock");
                        try {
                            synchronized (oVar2.f32031y) {
                                if (oVar2.f32022p.isEmpty() || oVar2.f32022p.get(0) == null || oVar2.f32016j == null || oVar2.f32017k == null) {
                                    i7 = i13;
                                    i8 = i14;
                                    if (dVarB3 != null) {
                                        Trace.endSection();
                                    }
                                } else {
                                    oVar2.f32028v = ((com.google.android.libraries.navigation.internal.ps.bn) oVar2.f32022p.get(0)).d().H;
                                    if (dVarB3 != null) {
                                        Trace.endSection();
                                    }
                                    i7 = i13;
                                    i8 = i14;
                                    com.google.android.libraries.geo.mapcore.renderer.af afVar = new com.google.android.libraries.geo.mapcore.renderer.af(oVar2.f32028v, oVar2.f32029w, oVar2.f32030x, oVar2.f32021o);
                                    if (!oVar2.f32016j.D().equals(afVar)) {
                                        oVar2.f32016j.t(afVar);
                                        oVar2.f32017k.t(afVar);
                                        oVar2.f32012g.h(oVar2.f32016j);
                                    }
                                }
                            }
                            oVar2.f();
                        } catch (Throwable th2) {
                            if (dVarB3 == null) {
                                throw th2;
                            }
                            try {
                                Trace.endSection();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (dVarB2 != null) {
                    Trace.endSection();
                }
                com.google.android.libraries.navigation.internal.pl.o oVar3 = this.f30338q;
                com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("setStitchSegmentsEnabled-styleLock");
                try {
                    synchronized (oVar3.f32031y) {
                        try {
                            oVar3.f32023q = z6;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    if (dVarB4 != null) {
                        Trace.endSection();
                    }
                    com.google.android.libraries.navigation.internal.pl.o oVar4 = this.f30338q;
                    synchronized (oVar4.f32031y) {
                        oVar4.f32024r = i7;
                        oVar4.f32025s = i8;
                    }
                    A(arVarArr);
                } catch (Throwable th6) {
                    if (dVarB4 == null) {
                        throw th6;
                    }
                    try {
                        Trace.endSection();
                        throw th6;
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                        throw th6;
                    }
                }
            } catch (Throwable th8) {
                if (dVarB2 == null) {
                    throw th8;
                }
                try {
                    Trace.endSection();
                    throw th8;
                } catch (Throwable th9) {
                    th8.addSuppressed(th9);
                    throw th8;
                }
            }
        } catch (Throwable th10) {
            if (dVarB == null) {
                throw th10;
            }
            try {
                Trace.endSection();
                throw th10;
            } catch (Throwable th11) {
                th10.addSuppressed(th11);
                throw th10;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.p
    public final Set a() {
        HashSet hashSet;
        synchronized (this) {
            try {
                hashSet = new HashSet();
                com.google.android.libraries.navigation.internal.ps.ar[] arVarArr = this.f30330i;
                if (arVarArr != null) {
                    for (com.google.android.libraries.navigation.internal.ps.ar arVar : arVarArr) {
                        com.google.android.libraries.navigation.internal.ps.ai[] aiVarArr = arVar.f32446e.f32559c;
                        int length = aiVarArr.length;
                        if (length != 0) {
                            int i7 = 0;
                            while (true) {
                                if (i7 < length) {
                                    com.google.android.libraries.navigation.internal.ps.bm[] bmVarArr = aiVarArr[i7].f32387o;
                                    if (bmVarArr.length != 0) {
                                        for (com.google.android.libraries.navigation.internal.ps.bm bmVar : bmVarArr) {
                                            if (bmVar.d()) {
                                                break;
                                            }
                                        }
                                        i7++;
                                    }
                                }
                            }
                        }
                        hashSet.add(Long.valueOf(arVar.f32446e.f32558b));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashSet;
    }

    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final void aq() {
        synchronized (this) {
            try {
                if (this.f30384b) {
                    return;
                }
                t(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.ak
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.libraries.geo.mapcore.renderer.dx.b();
                        ao aoVar = this.f30318a;
                        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("onRemoveFromRendererInternal");
                        try {
                            synchronized (aoVar) {
                                try {
                                    if (!aoVar.f30384b) {
                                        if (aoVar.f30327e) {
                                            aoVar.f30327e = false;
                                            com.google.android.libraries.navigation.internal.pl.f fVar = aoVar.f30326d;
                                            if (fVar != null) {
                                                fVar.h();
                                            }
                                        }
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
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.p
    public final void b(com.google.android.libraries.navigation.internal.nu.q qVar) {
        this.f30338q.f32032z = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.p
    public final void c(com.google.android.libraries.navigation.internal.ns.a aVar) {
        com.google.android.libraries.navigation.internal.nu.q qVar = this.f30338q.f32032z;
        if (qVar != null) {
            synchronized (((com.google.android.libraries.navigation.internal.dx.s) qVar).f23292a) {
                try {
                    long jA = ((com.google.android.libraries.navigation.internal.dx.s) qVar).f23295d.a();
                    double dMin = Math.min((jA - ((com.google.android.libraries.navigation.internal.dx.s) qVar).f23296e) / 1000.0d, 1.0d);
                    double dA = com.google.android.libraries.navigation.internal.dx.s.a(aVar, ((com.google.android.libraries.navigation.internal.dx.s) qVar).f23293b, ((com.google.android.libraries.navigation.internal.dx.s) qVar).f23294c.e(dMin));
                    if (!Double.isNaN(dA)) {
                        double dE = aVar.y() ? ((double) ((com.google.android.libraries.navigation.internal.di.o) aVar).f22708f) * com.google.android.libraries.geo.mapcore.api.model.z.A(((com.google.android.libraries.navigation.internal.di.o) aVar).f22704b, ((com.google.android.libraries.navigation.internal.di.o) aVar).f22705c).e() : 0.0d;
                        ((com.google.android.libraries.navigation.internal.dx.s) qVar).f23296e = jA;
                        ((com.google.android.libraries.navigation.internal.dx.s) qVar).f23294c.h(dMin, dA + dE, dE);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ar
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.navigation.internal.ace.fe r() {
        com.google.android.libraries.navigation.internal.ace.fe feVar = this.f30337p;
        return feVar != null ? feVar : com.google.android.libraries.navigation.internal.ace.fe.f12014a;
    }

    public final void e(boolean z6) {
        com.google.android.libraries.geo.mapcore.renderer.dx.b();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("onPolylineOverlayReadyInternal");
        try {
            synchronized (this) {
                try {
                    if (!this.f30384b) {
                        com.google.android.libraries.navigation.internal.pl.f fVar = this.f30325c;
                        if (fVar != null) {
                            if (this.f30327e) {
                                com.google.android.libraries.navigation.internal.pl.f fVar2 = this.f30326d;
                                if (fVar2 != null) {
                                    fVar2.h();
                                }
                                fVar.f();
                            }
                            this.f30326d = fVar;
                            this.f30325c = null;
                            boolean z7 = this.f30383a;
                            this.f30383a = true;
                            if (z6 && !z7) {
                                u();
                            }
                        }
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

    public final void f(final boolean z6, boolean z7) {
        synchronized (this) {
            try {
                com.google.android.libraries.navigation.internal.pl.f fVar = this.f30325c;
                if (fVar != null) {
                    fVar.j();
                    if (z7 || !this.f30328f) {
                        t(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.aj
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f30316a.e(z6);
                            }
                        });
                    }
                } else {
                    com.google.android.libraries.navigation.internal.ps.ar[] arVarArr = this.f30330i;
                    if (arVarArr != null) {
                        A(arVarArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final void g() {
        synchronized (this) {
            try {
                if (this.f30384b) {
                    return;
                }
                C(false, true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final void h() {
        synchronized (this) {
            try {
                if (this.f30384b) {
                    return;
                }
                t(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.an
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.libraries.geo.mapcore.renderer.dx.b();
                        ao aoVar = this.f30323a;
                        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("onDestroyInternal");
                        try {
                            synchronized (aoVar) {
                                try {
                                    if (!aoVar.f30384b) {
                                        aoVar.f30384b = true;
                                        aoVar.s();
                                        com.google.android.libraries.navigation.internal.pl.f fVar = aoVar.f30325c;
                                        if (fVar != null) {
                                            fVar.g();
                                        }
                                        com.google.android.libraries.navigation.internal.pl.f fVar2 = aoVar.f30326d;
                                        if (fVar2 != null) {
                                            fVar2.g();
                                        }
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
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final void j() {
        synchronized (this) {
            try {
                if (this.f30384b) {
                    return;
                }
                t(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.ai
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.libraries.geo.mapcore.renderer.dx.b();
                        ao aoVar = this.f30315a;
                        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("onAddToRenderInternal");
                        try {
                            synchronized (aoVar) {
                                try {
                                    if (!aoVar.f30384b) {
                                        if (!aoVar.f30327e) {
                                            if (aoVar.f30328f && aoVar.f30326d == null) {
                                                aoVar.e(true);
                                            }
                                            aoVar.f30327e = true;
                                            com.google.android.libraries.navigation.internal.pl.f fVar = aoVar.f30326d;
                                            if (fVar != null) {
                                                fVar.f();
                                            }
                                        }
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
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b, com.google.android.libraries.navigation.internal.nu.u
    public final synchronized void k() {
        super.k();
        com.google.android.libraries.navigation.internal.pl.o oVar = this.f30338q;
        synchronized (oVar.f32018l) {
            if (oVar.f32020n) {
                oVar.f32020n = false;
                com.google.android.libraries.navigation.internal.pz.j jVar = oVar.f32017k;
                if (jVar != null) {
                    jVar.f4530n = com.google.android.libraries.navigation.internal.pz.u.f33163a;
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void l() {
        this.f30333l.c(this);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void m() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b, com.google.android.libraries.navigation.internal.nu.u
    public final synchronized void o(com.google.android.libraries.navigation.internal.nu.ap apVar) {
        super.o(apVar);
        com.google.android.libraries.navigation.internal.pl.o oVar = this.f30338q;
        synchronized (oVar.f32018l) {
            if (oVar.f32020n) {
                return;
            }
            oVar.f32020n = true;
            com.google.android.libraries.navigation.internal.pz.j jVar = oVar.f32017k;
            if (jVar != null) {
                jVar.f4530n = oVar.f32019m;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b, com.google.android.libraries.navigation.internal.nu.u
    public final synchronized void p() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void q() {
        this.f30333l.at(this);
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b
    protected final void y(int i7) {
        z(i7, this);
    }
}
