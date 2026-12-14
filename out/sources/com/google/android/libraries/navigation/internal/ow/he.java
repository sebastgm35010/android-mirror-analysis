package com.google.android.libraries.navigation.internal.ow;

import android.graphics.Bitmap;
import android.util.SparseArray;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.yc.lx;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class he implements com.google.android.libraries.navigation.internal.nu.au, com.google.android.libraries.navigation.internal.ps.af, com.google.android.libraries.geo.mapcore.internal.vector.gl.p, com.google.android.libraries.navigation.internal.pz.aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.nu.s f30857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.nu.an f30858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final gz f30859c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f30860j = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ow.he");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hj f30861d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final gt f30863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hd f30864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicReference f30865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f30866i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f30868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f30869m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f30870n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yc.az f30871o;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f30867k = new AtomicInteger(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f30862e = new Object();

    static {
        gu guVar = new gu();
        f30857a = guVar;
        f30858b = guVar;
        f30859c = new gz();
    }

    public he(gn gnVar, com.google.android.libraries.navigation.internal.qh.h hVar, boolean z6, boolean z7, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.ze.bl blVar) {
        HashMap map = new HashMap();
        this.f30870n = map;
        new SparseArray();
        this.f30866i = Collections.synchronizedList(new ArrayList());
        this.f30871o = com.google.android.libraries.navigation.internal.yc.dz.g();
        this.f30865h = new AtomicReference();
        this.f30861d = new hj(gnVar, hVar, bVar, blVar);
        this.f30869m = z6;
        this.f30868l = z7;
        gt gtVar = new gt(this, "GMM-CLIENT-INJECTED-STYLE-NAMESPACE", 1, z6);
        this.f30863f = gtVar;
        map.put(1, gtVar);
        hd hdVar = new hd(this);
        this.f30864g = hdVar;
        map.put(2, hdVar);
    }

    private final com.google.android.libraries.geo.mapcore.internal.vector.gl.n A(Bitmap bitmap, com.google.android.libraries.geo.mapcore.internal.vector.gl.o oVar) {
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar;
        synchronized (this.f30862e) {
            nVar = bitmap == null ? null : (com.google.android.libraries.geo.mapcore.internal.vector.gl.n) this.f30871o.get(new i(bitmap, oVar));
        }
        return nVar;
    }

    private final List B(List list) {
        com.google.android.libraries.navigation.internal.ya.ar.b(!list.isEmpty(), "There should be at least one bitmap line definition");
        com.google.android.libraries.navigation.internal.ya.ar.b(list.size() < 4, String.format(Locale.US, "There should be less than %d bitmap line definitions", 4));
        synchronized (this.f30862e) {
            try {
                com.google.android.libraries.navigation.internal.yc.fs fsVar = new com.google.android.libraries.navigation.internal.yc.fs();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    com.google.android.libraries.navigation.internal.nu.f fVar = (com.google.android.libraries.navigation.internal.nu.f) it.next();
                    Bitmap bitmapB = fVar.b();
                    if (bitmapB != null) {
                        fsVar.c(new i(bitmapB, com.google.android.libraries.geo.mapcore.internal.vector.gl.o.WRAP_T));
                    }
                    Bitmap bitmapC = fVar.c();
                    if (bitmapC != null) {
                        fsVar.c(new i(bitmapC, com.google.android.libraries.geo.mapcore.internal.vector.gl.o.NO_WRAP));
                    }
                    Bitmap bitmapA = fVar.a();
                    if (bitmapA != null) {
                        fsVar.c(new i(bitmapA, com.google.android.libraries.geo.mapcore.internal.vector.gl.o.NO_WRAP));
                    }
                }
                nj njVarListIterator = fsVar.i().listIterator();
                while (njVarListIterator.hasNext()) {
                    C((gv) njVarListIterator.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList = new ArrayList(list.size());
        synchronized (this.f30862e) {
            try {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    com.google.android.libraries.navigation.internal.nu.f fVar2 = (com.google.android.libraries.navigation.internal.nu.f) it2.next();
                    com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVarA = A(fVar2.b(), com.google.android.libraries.geo.mapcore.internal.vector.gl.o.WRAP_T);
                    Bitmap bitmapC2 = fVar2.c();
                    com.google.android.libraries.geo.mapcore.internal.vector.gl.o oVar = com.google.android.libraries.geo.mapcore.internal.vector.gl.o.NO_WRAP;
                    arrayList.add(new f(fVar2.d(), nVarA, A(bitmapC2, oVar), A(fVar2.a(), oVar)));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    private final void C(gv gvVar) {
        com.google.android.libraries.geo.mapcore.renderer.i iVar;
        synchronized (this.f30862e) {
            try {
                if (gvVar.b() == com.google.android.libraries.geo.mapcore.internal.vector.gl.o.WRAP_T) {
                    Bitmap bitmapA = gvVar.a();
                    if (!this.f30868l) {
                        bitmapA = com.google.android.libraries.geo.mapcore.renderer.cp.e(bitmapA, Bitmap.Config.ARGB_8888, true);
                    }
                    iVar = new com.google.android.libraries.geo.mapcore.renderer.i(bitmapA);
                } else {
                    iVar = new com.google.android.libraries.geo.mapcore.renderer.i(gvVar.a());
                }
                this.f30871o.put(gvVar, this.f30871o.containsKey(gvVar) ? this.f30861d.b((com.google.android.libraries.geo.mapcore.internal.vector.gl.n) this.f30871o.get(gvVar), iVar) : this.f30861d.a(gvVar.b(), iVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void D(com.google.android.libraries.navigation.internal.nu.as asVar) {
        synchronized (this.f30870n) {
            this.f30870n.remove(Integer.valueOf(asVar.a()));
        }
    }

    static long p(long j7, com.google.android.libraries.navigation.internal.afa.ey eyVar, com.google.android.libraries.navigation.internal.ps.bb bbVar) {
        return eyVar.isEmpty() ? j7 : bbVar.f32497a.a(j7, eyVar);
    }

    static final com.google.android.libraries.navigation.internal.ps.bn z(int i7, com.google.android.libraries.navigation.internal.ps.v vVar, com.google.android.libraries.navigation.internal.afa.ey eyVar) {
        return vVar.f32778c.d(i7, eyVar, vVar.f32779d.f32497a);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final com.google.android.libraries.navigation.internal.nu.s a(com.google.android.libraries.navigation.internal.ace.fy fyVar) {
        return this.f30863f.b(fyVar);
    }

    @Override // com.google.android.libraries.navigation.internal.pz.aj
    public final void au() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("reload textures");
        try {
            synchronized (this.f30870n) {
                for (com.google.android.libraries.navigation.internal.nu.as asVar : this.f30870n.values()) {
                    if (asVar instanceof gt) {
                        gt gtVar = (gt) asVar;
                        com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("StyleNamespace.onContextChanged");
                        try {
                            synchronized (gtVar.f30836a) {
                                for (dr drVar : gtVar.f30836a.values()) {
                                    if (drVar instanceof ba) {
                                        ba baVar = (ba) drVar;
                                        com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("reloadTextures");
                                        try {
                                            synchronized (baVar) {
                                                try {
                                                    baVar.f30633f = false;
                                                    baVar.f30389a.w(baVar, true);
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                            if (dVarB3 != null) {
                                                Trace.endSection();
                                            }
                                        } catch (Throwable th2) {
                                            if (dVarB3 != null) {
                                                try {
                                                    Trace.endSection();
                                                } catch (Throwable th3) {
                                                    th2.addSuppressed(th3);
                                                }
                                            }
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            if (dVarB2 != null) {
                                Trace.endSection();
                            }
                        } catch (Throwable th4) {
                            if (dVarB2 != null) {
                                try {
                                    Trace.endSection();
                                } catch (Throwable th5) {
                                    th4.addSuppressed(th5);
                                }
                            }
                            throw th4;
                        }
                    }
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th6) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final com.google.android.libraries.navigation.internal.nu.an b(int i7, int i8, com.google.android.libraries.navigation.internal.nu.an anVar) {
        return this.f30863f.h(null, i7, i8, anVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final com.google.android.libraries.navigation.internal.nu.an c(Bitmap bitmap) {
        gt gtVar = this.f30863f;
        int andIncrement = gtVar.f30837b.getAndIncrement();
        com.google.android.libraries.navigation.internal.ps.ah ahVar = new com.google.android.libraries.navigation.internal.ps.ah();
        ahVar.f32362p = new com.google.android.libraries.navigation.internal.ps.ab(bitmap);
        return gtVar.e(new com.google.android.libraries.navigation.internal.ps.ai(ahVar), andIncrement, lx.f40159a);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final com.google.android.libraries.navigation.internal.nu.an d(int i7, List list) {
        List listB = B(list);
        com.google.android.libraries.navigation.internal.yc.fs fsVar = new com.google.android.libraries.navigation.internal.yc.fs();
        gt gtVar = this.f30863f;
        int andIncrement = gtVar.f30837b.getAndIncrement();
        com.google.android.libraries.navigation.internal.ps.bm[] bmVarArr = new com.google.android.libraries.navigation.internal.ps.bm[listB.size()];
        for (int i8 = 0; i8 < listB.size(); i8++) {
            j jVar = (j) listB.get(i8);
            com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVarB = jVar.b();
            if (nVarB != null) {
                fsVar.c(nVarB);
            }
            com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVarC = jVar.c();
            if (nVarC != null) {
                fsVar.c(nVarC);
            }
            com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVarA = jVar.a();
            if (nVarA != null) {
                fsVar.c(nVarA);
            }
            bmVarArr[i8] = com.google.android.libraries.navigation.internal.ps.bm.b(jVar.d(), null, nVarB, nVarC, nVarA);
        }
        com.google.android.libraries.navigation.internal.ps.ah ahVar = new com.google.android.libraries.navigation.internal.ps.ah();
        ahVar.f32357k = bmVarArr;
        ahVar.f32368v = i7;
        dr drVarE = gtVar.e(new com.google.android.libraries.navigation.internal.ps.ai(ahVar), andIncrement, fsVar.i());
        drVarE.k(true);
        return drVarE;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final com.google.android.libraries.navigation.internal.nu.an e(int i7, List list) {
        List listB = B(list);
        com.google.android.libraries.navigation.internal.yc.fs fsVar = new com.google.android.libraries.navigation.internal.yc.fs();
        gt gtVar = this.f30863f;
        int andIncrement = gtVar.f30837b.getAndIncrement();
        com.google.android.libraries.navigation.internal.ps.bm[] bmVarArr = new com.google.android.libraries.navigation.internal.ps.bm[listB.size()];
        for (int i8 = 0; i8 < listB.size(); i8++) {
            j jVar = (j) listB.get(i8);
            com.google.android.libraries.navigation.internal.ps.bm bmVarA = com.google.android.libraries.navigation.internal.ps.bm.a(jVar.d(), null);
            com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVarB = jVar.b();
            if (nVarB != null) {
                bmVarA.f32548i = nVarB;
                fsVar.c(nVarB);
            }
            com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVarC = jVar.c();
            if (nVarC != null) {
                bmVarA.f32549j = nVarC;
                fsVar.c(nVarC);
            }
            com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVarA = jVar.a();
            if (nVarA != null) {
                bmVarA.f32550k = nVarA;
                fsVar.c(nVarA);
            }
            bmVarArr[i8] = bmVarA;
        }
        com.google.android.libraries.navigation.internal.ps.ah ahVar = new com.google.android.libraries.navigation.internal.ps.ah();
        ahVar.f32357k = bmVarArr;
        ahVar.f32368v = i7;
        ahVar.f32371y = 1;
        dr drVarE = gtVar.e(new com.google.android.libraries.navigation.internal.ps.ai(ahVar), andIncrement, fsVar.i());
        drVarE.k(true);
        return drVarE;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final com.google.android.libraries.navigation.internal.nu.an f(com.google.android.libraries.navigation.internal.ace.ev evVar) {
        return g(evVar.BP);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final com.google.android.libraries.navigation.internal.nu.an g(long j7) {
        return this.f30864g.c(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final com.google.android.libraries.navigation.internal.nu.as h(String str) {
        int andIncrement = this.f30867k.getAndIncrement();
        gt gtVar = new gt(this, str, andIncrement, this.f30869m);
        synchronized (this.f30870n) {
            this.f30870n.put(Integer.valueOf(andIncrement), gtVar);
        }
        return gtVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final com.google.android.libraries.navigation.internal.nu.as i() {
        return this.f30863f;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final void j(com.google.android.libraries.navigation.internal.nu.at atVar) {
        com.google.android.libraries.navigation.internal.acg.bo boVar;
        com.google.android.libraries.navigation.internal.ps.v vVar = (com.google.android.libraries.navigation.internal.ps.v) this.f30865h.get();
        if (vVar != null && (boVar = vVar.f32777b.B) != null) {
            atVar.j(boVar);
        }
        this.f30866i.add(atVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final void k(com.google.android.libraries.navigation.internal.nu.an anVar) {
        if (anVar instanceof dr) {
            dr drVar = (dr) anVar;
            synchronized (this.f30862e) {
                try {
                    nj njVarListIterator = drVar.j(lx.f40159a).listIterator();
                    while (njVarListIterator.hasNext()) {
                        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar = (com.google.android.libraries.geo.mapcore.internal.vector.gl.n) njVarListIterator.next();
                        if (this.f30861d.i(nVar)) {
                            com.google.android.libraries.navigation.internal.yc.az azVar = this.f30871o;
                            azVar.remove(azVar.d().get(nVar));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            gt gtVar = drVar.f30631d;
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("destroyStyle");
            try {
                if (anVar instanceof dr) {
                    dr drVar2 = (dr) anVar;
                    gt gtVar2 = drVar2.f30631d;
                    com.google.android.libraries.navigation.internal.ya.ar.i(gtVar2 == gtVar, "[%s] was told to destroy a style from namespace [%s]", gtVar.f30838c, gtVar2.f30838c);
                    synchronized (gtVar.f30836a) {
                        try {
                            long jA = drVar2.a();
                            if (gtVar.f30836a.c(jA)) {
                                gtVar.f30836a.b(jA);
                                drVar2.h();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
            } catch (Throwable th3) {
                if (dVarB != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final void l(com.google.android.libraries.navigation.internal.nu.as asVar) {
        D(asVar);
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("destroyAllStyles");
        try {
            synchronized (((gt) asVar).f30836a) {
                try {
                    com.google.android.libraries.navigation.internal.afc.gi giVarListIterator = ((gt) asVar).f30836a.values().listIterator();
                    while (giVarListIterator.hasNext()) {
                        ((dr) giVarListIterator.next()).h();
                    }
                    ((gt) asVar).f30836a.clear();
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

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final void m(com.google.android.libraries.navigation.internal.nu.at atVar) {
        this.f30866i.remove(atVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final com.google.android.libraries.navigation.internal.nu.an n(Bitmap bitmap, int i7) {
        com.google.android.libraries.geo.mapcore.internal.vector.gl.o oVar = com.google.android.libraries.geo.mapcore.internal.vector.gl.o.NO_WRAP;
        C(new i(bitmap, oVar));
        return this.f30863f.g(A(bitmap, oVar), i7);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.au
    public final com.google.android.libraries.navigation.internal.nu.an o(com.google.android.libraries.geo.mapcore.renderer.h hVar, int i7) {
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVarA;
        synchronized (this.f30862e) {
            nVarA = this.f30861d.a(com.google.android.libraries.geo.mapcore.internal.vector.gl.o.NO_WRAP, hVar);
        }
        return this.f30863f.g(nVarA, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.ps.af
    public final com.google.android.libraries.navigation.internal.nu.as q(com.google.android.libraries.navigation.internal.ps.bp bpVar) {
        int andIncrement = this.f30867k.getAndIncrement();
        gy gyVar = new gy(andIncrement, bpVar);
        synchronized (this.f30870n) {
            this.f30870n.put(Integer.valueOf(andIncrement), gyVar);
        }
        return gyVar;
    }

    public final com.google.android.libraries.navigation.internal.ps.v r() {
        return (com.google.android.libraries.navigation.internal.ps.v) this.f30865h.get();
    }

    final com.google.android.libraries.navigation.internal.ps.bc s(int i7) {
        synchronized (this.f30870n) {
            try {
                Map map = this.f30870n;
                Integer numValueOf = Integer.valueOf(i7);
                if (!map.containsKey(numValueOf)) {
                    return f30859c;
                }
                com.google.android.libraries.navigation.internal.nu.as asVar = (com.google.android.libraries.navigation.internal.nu.as) this.f30870n.get(numValueOf);
                if (asVar instanceof com.google.android.libraries.navigation.internal.ps.bc) {
                    return (com.google.android.libraries.navigation.internal.ps.bc) asVar;
                }
                return f30859c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final com.google.android.libraries.navigation.internal.ps.bn t(long j7) {
        com.google.android.libraries.navigation.internal.ps.bp bpVarU = u();
        return bpVarU == null ? com.google.android.libraries.navigation.internal.ps.bn.f32553a : bpVarU.c(j7);
    }

    final com.google.android.libraries.navigation.internal.ps.bp u() {
        com.google.android.libraries.navigation.internal.ps.v vVar = (com.google.android.libraries.navigation.internal.ps.v) this.f30865h.get();
        if (vVar != null) {
            return vVar.f32778c;
        }
        return null;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.vector.gl.p
    public final com.google.android.libraries.geo.mapcore.renderer.eh v(com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar) {
        com.google.android.libraries.geo.mapcore.renderer.eh ehVarC;
        synchronized (this.f30862e) {
            ehVarC = this.f30861d.c(nVar);
        }
        if (!nVar.c() && ehVarC == null) {
            synchronized (this.f30862e) {
                this.f30861d.d(nVar);
                ehVarC = this.f30861d.c(nVar);
            }
        }
        return ehVarC;
    }

    final void w(dr drVar, boolean z6) {
        com.google.android.libraries.navigation.internal.yc.fu fuVarI = drVar.i();
        if (z6) {
            drVar.k(false);
        }
        if (fuVarI.isEmpty()) {
            drVar.k(true);
            return;
        }
        gx gxVar = new gx(this, drVar, fuVarI.size());
        synchronized (this.f30862e) {
            try {
                nj njVarListIterator = fuVarI.listIterator();
                while (njVarListIterator.hasNext()) {
                    com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar = (com.google.android.libraries.geo.mapcore.internal.vector.gl.n) njVarListIterator.next();
                    if (z6) {
                        this.f30861d.h(nVar);
                    }
                    this.f30861d.e(nVar, gxVar);
                }
                nj njVarListIterator2 = drVar.j(fuVarI).listIterator();
                while (njVarListIterator2.hasNext()) {
                    this.f30861d.i((com.google.android.libraries.geo.mapcore.internal.vector.gl.n) njVarListIterator2.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void x() {
        synchronized (this.f30862e) {
            try {
                hj hjVar = this.f30861d;
                com.google.android.libraries.navigation.internal.ze.bj bjVar = hjVar.f30878b;
                if (bjVar != null && !bjVar.isCancelled()) {
                    hjVar.f30878b.cancel(false);
                    if (hjVar.f30877a.compareAndSet(false, true)) {
                        hjVar.g();
                        hjVar.f30877a.set(false);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ps.af
    public final void y(com.google.android.libraries.navigation.internal.nu.as asVar) {
        D(asVar);
    }
}
