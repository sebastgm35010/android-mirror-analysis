package com.google.android.libraries.navigation.internal.fw;

import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.afa.bz;
import com.google.android.libraries.navigation.internal.hc.w;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.py.ad;
import com.google.android.libraries.navigation.internal.py.v;
import com.google.android.libraries.navigation.internal.py.y;
import com.google.android.libraries.navigation.internal.qd.bt;
import com.google.android.libraries.navigation.internal.qd.cd;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements c, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f24541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bl f24542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Runnable f24543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f24545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f24546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f24547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final bz f24548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f24549j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f24550k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set f24551l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private o f24552m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ba f24553n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gb.f f24554o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.a f24555p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f24556q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gf.a f24557r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final bl f24558s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.apps.gmm.offline.tilefetcher.b f24559t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24560u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f24561v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f24562w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final bt f24563x;

    public i(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.aei.a aVar, w wVar, ba baVar, com.google.android.libraries.navigation.internal.gb.f fVar, com.google.android.libraries.navigation.internal.kc.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, Runnable runnable, Runnable runnable2, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gf.a aVar4, com.google.android.libraries.navigation.internal.ir.e eVar, bl blVar, bl blVar2, bt btVar, com.google.android.apps.gmm.offline.tilefetcher.b bVar2) {
        new bz();
        this.f24548i = new bz();
        new HashSet();
        int i7 = d.E;
        this.f24549j = i7;
        this.f24540a = i7;
        this.f24550k = new ArrayList();
        this.f24551l = new HashSet();
        this.f24562w = 0L;
        this.f24544e = false;
        this.f24545f = dVar;
        this.f24546g = aVar;
        this.f24547h = wVar;
        this.f24553n = baVar;
        this.f24543d = runnable2;
        this.f24554o = fVar;
        this.f24555p = aVar2;
        this.f24560u = aVar3;
        this.f24561v = runnable;
        this.f24556q = bVar;
        this.f24557r = aVar4;
        this.f24541b = eVar;
        this.f24558s = blVar;
        this.f24542c = blVar2;
        this.f24563x = btVar;
        this.f24559t = bVar2;
    }

    private final void h(int i7, boolean z6) {
        List listG;
        synchronized (this) {
            try {
                if (z6) {
                    this.f24551l.add(Integer.valueOf(i7));
                } else {
                    this.f24551l.remove(Integer.valueOf(i7));
                }
                listG = g();
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.fw.c, com.google.android.libraries.navigation.internal.fw.p
    public final synchronized int a() {
        return this.f24549j;
    }

    @Override // com.google.android.libraries.navigation.internal.fw.c
    public final void b(int i7) {
        h(i7, false);
    }

    @Override // com.google.android.libraries.navigation.internal.fw.c
    public final void c(int i7) {
        h(i7, true);
    }

    @Override // com.google.android.libraries.navigation.internal.fw.p
    public final long d() {
        return this.f24559t.a();
    }

    public final o e() {
        if (this.f24552m == null) {
            this.f24552m = new o((com.google.android.apps.gmm.offline.routing.a) this.f24546g.a(), this.f24542c, this.f24556q);
        }
        return this.f24552m;
    }

    @Override // com.google.android.libraries.navigation.internal.fw.p
    public final q f(int i7) {
        WeakReference weakReference = (WeakReference) this.f24548i.p(i7);
        e eVar = weakReference != null ? (e) weakReference.get() : null;
        if (eVar != null) {
            return eVar;
        }
        t tVar = new t((com.google.android.apps.gmm.offline.routing.a) this.f24546g.a(), i7, e(), this.f24553n, this.f24557r.a());
        cd cdVar = new cd(an.GMM_ROAD_GRAPH, new r(), tVar, null, this.f24542c);
        ad adVar = new ad(!tVar.i(), i7, false);
        em emVar = new em();
        emVar.h(adVar);
        e eVar2 = new e(i7, cdVar, tVar, this, new v(this.f24545f, this.f24558s, this.f24547h, new com.google.android.libraries.navigation.internal.py.n(new com.google.android.libraries.navigation.internal.pw.a(8), new y(this.f24560u, ca.f32604g), emVar.g(), com.google.android.libraries.navigation.internal.iv.a.c(this.f24557r)), com.google.android.libraries.navigation.internal.go.k.f25088a, this.f24555p, this.f24560u), adVar, this.f24553n, this.f24555p, this.f24560u, this.f24561v, this.f24556q, this.f24558s, this.f24542c, this.f24563x);
        this.f24554o.c(eVar2, com.google.android.libraries.navigation.internal.wo.b.e(eVar2.f33248f));
        this.f24548i.a(i7, new WeakReference(eVar2));
        return eVar2;
    }

    public final List g() {
        int i7 = this.f24540a;
        boolean z6 = i7 != this.f24549j;
        this.f24549j = i7;
        if (!this.f24551l.contains(Integer.valueOf(i7))) {
            this.f24562w = 0L;
        } else if (!this.f24544e) {
            this.f24544e = true;
            this.f24542c.schedule(new h(this), this.f24562w, TimeUnit.MILLISECONDS);
            long j7 = this.f24562w;
            if (j7 == 0) {
                this.f24562w = 100L;
            } else {
                this.f24562w = j7 + j7;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (z6) {
            Iterator it = this.f24550k.iterator();
            while (it.hasNext()) {
                Runnable runnable = (Runnable) ((WeakReference) it.next()).get();
                if (runnable == null) {
                    it.remove();
                } else {
                    arrayList.add(runnable);
                }
            }
        }
        return arrayList;
    }
}
