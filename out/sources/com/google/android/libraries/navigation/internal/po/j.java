package com.google.android.libraries.navigation.internal.po;

import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.av;
import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.navigation.internal.aaf.bj;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.ee;
import com.google.android.libraries.navigation.internal.ace.ef;
import com.google.android.libraries.navigation.internal.ace.jh;
import com.google.android.libraries.navigation.internal.ace.jj;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.dv.n;
import com.google.android.libraries.navigation.internal.dv.o;
import com.google.android.libraries.navigation.internal.dv.r;
import com.google.android.libraries.navigation.internal.dv.s;
import com.google.android.libraries.navigation.internal.nu.v;
import com.google.android.libraries.navigation.internal.pa.p;
import com.google.android.libraries.navigation.internal.pa.y;
import com.google.android.libraries.navigation.internal.ps.ac;
import com.google.android.libraries.navigation.internal.ps.ae;
import com.google.android.libraries.navigation.internal.ps.aq;
import com.google.android.libraries.navigation.internal.ps.ar;
import com.google.android.libraries.navigation.internal.ps.bl;
import com.google.android.libraries.navigation.internal.ps.bw;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.ps.cg;
import com.google.android.libraries.navigation.internal.ps.ci;
import com.google.android.libraries.navigation.internal.ps.cj;
import com.google.android.libraries.navigation.internal.ps.x;
import com.google.android.libraries.navigation.internal.qe.k;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements com.google.android.libraries.navigation.internal.qe.i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.pq.e f32253l = new av();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f32254m = aw.a().f3670b;
    private final AtomicInteger A;
    private final AtomicInteger B;
    private final AtomicInteger C;
    private final com.google.android.libraries.navigation.internal.oy.b D;
    private final AtomicBoolean E;
    private final AtomicBoolean F;
    private final ba G;
    private final com.google.android.libraries.navigation.internal.aei.a H;
    private v I;
    private volatile bj J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.oo.d f32255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.pz.f f32256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f32257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final aw f32258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f32259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f32261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f32262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f32263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f32264j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ax f32265k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pn.d f32266n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map f32267o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final k f32268p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final x f32269q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.pq.f f32270r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Set f32271s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ca f32272t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f32273u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Executor f32274v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f32275w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f32276x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AtomicInteger f32277y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final AtomicInteger f32278z;

    public j(ax axVar, com.google.android.libraries.navigation.internal.aei.a aVar, x xVar, aw awVar, ca caVar, k kVar, boolean z6, int i7, com.google.android.libraries.navigation.internal.oy.b bVar, com.google.android.libraries.navigation.internal.pn.d dVar, com.google.android.libraries.navigation.internal.mb.b bVar2, Executor executor, ba baVar, com.google.android.libraries.navigation.internal.pz.f fVar) {
        this(axVar, aVar, xVar, awVar, caVar, kVar, z6, i7, false, bVar, dVar, bVar2, executor, baVar, fVar, null);
    }

    public static boolean v(aw awVar) {
        return f32254m.equals(awVar.f3670b);
    }

    private final void y(com.google.android.libraries.navigation.internal.pq.f fVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TileFetcher.clearCache");
        if (fVar != null) {
            try {
                this.f32266n.d(fVar);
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
        synchronized (this.f32267o) {
            try {
                Iterator it = this.f32267o.values().iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.pq.e) it.next()).s();
                }
                this.f32267o.clear();
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (dVarB != null) {
            Trace.endSection();
        }
    }

    private final boolean z() {
        return this.F.get() && !this.G.o(h());
    }

    /* JADX WARN: Code duplicated, block: B:122:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[LOOP:2: B:83:0x0114->B:124:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x011a A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:6:0x0017, B:7:0x0019, B:15:0x002b, B:22:0x0039, B:32:0x005d, B:35:0x0065, B:37:0x0069, B:95:0x0166, B:45:0x007d, B:44:0x007a, B:48:0x0081, B:50:0x008c, B:53:0x0094, B:55:0x009a, B:56:0x009f, B:58:0x00a8, B:60:0x00b1, B:62:0x00bb, B:64:0x00bf, B:88:0x012a, B:90:0x0148, B:68:0x00c9, B:70:0x00d1, B:72:0x00e3, B:73:0x00e8, B:74:0x00eb, B:76:0x00ef, B:77:0x00f5, B:79:0x00fb, B:81:0x0107, B:82:0x010c, B:83:0x0114, B:85:0x011a, B:87:0x0126, B:91:0x014c, B:92:0x0150, B:93:0x015e, B:100:0x0170, B:102:0x0172, B:8:0x001a, B:10:0x0024, B:14:0x002a, B:40:0x0074, B:23:0x003f, B:25:0x0045, B:27:0x004b), top: B:109:0x0017, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0148 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:6:0x0017, B:7:0x0019, B:15:0x002b, B:22:0x0039, B:32:0x005d, B:35:0x0065, B:37:0x0069, B:95:0x0166, B:45:0x007d, B:44:0x007a, B:48:0x0081, B:50:0x008c, B:53:0x0094, B:55:0x009a, B:56:0x009f, B:58:0x00a8, B:60:0x00b1, B:62:0x00bb, B:64:0x00bf, B:88:0x012a, B:90:0x0148, B:68:0x00c9, B:70:0x00d1, B:72:0x00e3, B:73:0x00e8, B:74:0x00eb, B:76:0x00ef, B:77:0x00f5, B:79:0x00fb, B:81:0x0107, B:82:0x010c, B:83:0x0114, B:85:0x011a, B:87:0x0126, B:91:0x014c, B:92:0x0150, B:93:0x015e, B:100:0x0170, B:102:0x0172, B:8:0x001a, B:10:0x0024, B:14:0x002a, B:40:0x0074, B:23:0x003f, B:25:0x0045, B:27:0x004b), top: B:109:0x0017, inners: #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0150 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:6:0x0017, B:7:0x0019, B:15:0x002b, B:22:0x0039, B:32:0x005d, B:35:0x0065, B:37:0x0069, B:95:0x0166, B:45:0x007d, B:44:0x007a, B:48:0x0081, B:50:0x008c, B:53:0x0094, B:55:0x009a, B:56:0x009f, B:58:0x00a8, B:60:0x00b1, B:62:0x00bb, B:64:0x00bf, B:88:0x012a, B:90:0x0148, B:68:0x00c9, B:70:0x00d1, B:72:0x00e3, B:73:0x00e8, B:74:0x00eb, B:76:0x00ef, B:77:0x00f5, B:79:0x00fb, B:81:0x0107, B:82:0x010c, B:83:0x0114, B:85:0x011a, B:87:0x0126, B:91:0x014c, B:92:0x0150, B:93:0x015e, B:100:0x0170, B:102:0x0172, B:8:0x001a, B:10:0x0024, B:14:0x002a, B:40:0x0074, B:23:0x003f, B:25:0x0045, B:27:0x004b), top: B:109:0x0017, inners: #1, #2, #3 }] */
    @Override // com.google.android.libraries.navigation.internal.qe.i
    public final void a(bx bxVar, com.google.android.libraries.navigation.internal.qe.h hVar, bw bwVar) {
        Iterator it;
        if (bwVar != null) {
            this.f32277y.incrementAndGet();
        }
        int i7 = hVar.f33612j;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("handleTile");
        try {
            synchronized (this.f32257c) {
                try {
                    d dVar = (d) this.f32257c.get(bxVar);
                    if (dVar != null) {
                        boolean z6 = false;
                        boolean z7 = hVar.f33613k == 1;
                        if (i7 == 0) {
                            throw null;
                        }
                        if (i7 == 3) {
                            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("TileFetcher.handleNotExistTile");
                            try {
                                com.google.android.libraries.navigation.internal.pq.f fVarE = e();
                                if (fVarE != null && z()) {
                                    this.B.incrementAndGet();
                                    this.f32266n.e(fVarE, bxVar, f32253l);
                                }
                                if (dVarB2 != null) {
                                    Trace.endSection();
                                }
                                if (hVar.f33613k == 1) {
                                    l(dVar, false, com.google.android.libraries.navigation.internal.qk.b.b());
                                }
                            } catch (Throwable th) {
                                if (dVarB2 == null) {
                                    throw th;
                                }
                                try {
                                    Trace.endSection();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        } else if (i7 == 6) {
                            l(dVar, true, com.google.android.libraries.navigation.internal.qk.b.b());
                            h hVar2 = this.f32263i;
                            if (hVar2 != null) {
                                hVar2.B();
                            }
                        } else {
                            if (i7 != 4) {
                                com.google.android.libraries.navigation.internal.pq.f fVarE2 = e();
                                if (fVarE2 == null) {
                                    m(bxVar, z7);
                                } else {
                                    aq aqVar = ((com.google.android.libraries.navigation.internal.pq.a) fVarE2).f32306d;
                                    if (bwVar instanceof cj) {
                                        cj cjVar = (cj) bwVar;
                                        int i8 = cjVar.f32639b.f32597c;
                                        if (i8 == 0 || !this.G.t(cjVar.f32650m)) {
                                            r(bxVar, fVarE2, null, bwVar, z7);
                                        } else if (cjVar.f32657t == null) {
                                            int i9 = 0;
                                            while (true) {
                                                if (i9 >= cjVar.f32643f.size()) {
                                                    jj jjVar = cjVar.f32646i;
                                                    if (jjVar != null) {
                                                        Iterator it2 = jjVar.f12420b.iterator();
                                                        while (true) {
                                                            if (!it2.hasNext()) {
                                                                it = cjVar.f32644g.f11892b.iterator();
                                                                while (true) {
                                                                    if (it.hasNext()) {
                                                                        cjVar.f32657t = Boolean.FALSE;
                                                                        r(bxVar, fVarE2, null, bwVar, z7);
                                                                    } else if ((((ed) it.next()).f11868b & 16384) != 0) {
                                                                        cjVar.f32657t = Boolean.TRUE;
                                                                    }
                                                                }
                                                            } else if ((((jh) it2.next()).f12409b & 32) != 0) {
                                                                cjVar.f32657t = Boolean.TRUE;
                                                            }
                                                        }
                                                    } else {
                                                        it = cjVar.f32644g.f11892b.iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                cjVar.f32657t = Boolean.FALSE;
                                                                r(bxVar, fVarE2, null, bwVar, z7);
                                                            } else if ((((ed) it.next()).f11868b & 16384) != 0) {
                                                                cjVar.f32657t = Boolean.TRUE;
                                                            }
                                                        }
                                                    }
                                                } else if (((bl) cjVar.f32643f.get(i9)).l().e()) {
                                                    cjVar.f32657t = Boolean.TRUE;
                                                } else {
                                                    i9++;
                                                }
                                                this.C.incrementAndGet();
                                                if (!this.f32269q.i(i8, aqVar, this.f32265k.f4570z, new g(this, bxVar, fVarE2, bwVar, z7))) {
                                                    m(bxVar, z7);
                                                }
                                            }
                                        } else if (cjVar.f32657t.booleanValue()) {
                                            this.C.incrementAndGet();
                                            if (!this.f32269q.i(i8, aqVar, this.f32265k.f4570z, new g(this, bxVar, fVarE2, bwVar, z7))) {
                                                m(bxVar, z7);
                                            }
                                        } else {
                                            r(bxVar, fVarE2, null, bwVar, z7);
                                        }
                                    } else {
                                        r(bxVar, fVarE2, null, bwVar, z7);
                                    }
                                }
                            } else {
                                l(dVar, true, com.google.android.libraries.navigation.internal.qk.b.b());
                            }
                            m(bxVar, z6);
                        }
                        z6 = z7;
                        m(bxVar, z6);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th4) {
            if (dVarB == null) {
                throw th4;
            }
            try {
                Trace.endSection();
                throw th4;
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
                throw th4;
            }
        }
    }

    public final synchronized v b() {
        return this.I;
    }

    public final j c(ca caVar, k kVar) {
        return new j(this.f32265k, this.H, this.f32269q, this.f32258d, caVar, kVar, this.f32259e, this.f32260f, this.f32261g, this.D, this.f32266n, this.f32273u, this.f32274v, this.G, this.f32256b, null);
    }

    public final com.google.android.libraries.navigation.internal.pq.e d(bx bxVar, long j7, com.google.android.libraries.navigation.internal.pq.f fVar) {
        com.google.android.libraries.navigation.internal.pq.e eVarC;
        if (fVar == null || (eVarC = this.f32266n.c(fVar, bxVar, false, j7)) == f32253l) {
            return null;
        }
        if (eVarC == null) {
            synchronized (this.f32267o) {
                eVarC = (com.google.android.libraries.navigation.internal.pq.e) this.f32267o.get(bxVar);
            }
            if (eVarC == null) {
                return null;
            }
            if (eVarC.m() != fVar) {
                o(bxVar);
            }
            eVarC.p();
        }
        if (eVarC.y() && !eVarC.x(j7)) {
            return eVarC;
        }
        eVarC.s();
        return null;
    }

    public final com.google.android.libraries.navigation.internal.pq.f e() {
        if (this.f32270r == null) {
            synchronized (this) {
                try {
                    if (this.f32270r == null) {
                        t();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f32270r;
    }

    public final aq f() {
        return this.f32256b.a();
    }

    public final com.google.android.libraries.navigation.internal.qe.h g(d dVar, com.google.android.libraries.navigation.internal.acd.j jVar) {
        com.google.android.libraries.navigation.internal.qe.h hVar;
        com.google.android.libraries.navigation.internal.pq.d dVar2;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("fetchFromCacheOrTileStore");
        try {
            com.google.android.libraries.navigation.internal.pq.f fVarE = e();
            com.google.android.libraries.navigation.internal.pq.d dVar3 = null;
            if (fVarE != null) {
                com.google.android.libraries.navigation.internal.pq.d dVarB2 = this.f32266n.b(fVarE, dVar.f32222a, true);
                if (dVarB2 == null) {
                    synchronized (this.f32267o) {
                        dVar2 = (com.google.android.libraries.navigation.internal.pq.d) this.f32267o.get(dVar.f32222a);
                    }
                    dVarB2 = dVar2;
                }
                if (dVarB2 == null || !dVarB2.x(this.f32273u.c())) {
                    dVar3 = dVarB2;
                }
            }
            if (dVar3 != null) {
                boolean z6 = !this.G.n(dVar3.Z()) && dVar3.B(this.f32273u);
                if (dVar3.m() != fVarE || z6) {
                    if (dVar.f32223b) {
                        dVar = new d(dVar.f32222a, false, dVar.f32224c, dVar.f32225d, dVar.f32226e);
                    }
                    k(dVar, jVar);
                }
                hVar = dVar3 == f32253l ? com.google.android.libraries.navigation.internal.qe.h.NOT_EXIST : com.google.android.libraries.navigation.internal.qe.h.OK;
            } else {
                k(dVar, jVar);
                hVar = com.google.android.libraries.navigation.internal.qe.h.NOT_FOUND_LOCALLY;
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return hVar;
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

    public final an h() {
        return this.f32268p.E();
    }

    public final void i() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("cancelFetching");
        try {
            synchronized (this.f32257c) {
                try {
                    this.f32257c.clear();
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

    public final void j() {
        y(e());
    }

    final void k(d dVar, com.google.android.libraries.navigation.internal.acd.j jVar) {
        d dVar2;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("dispatchRequest");
        try {
            synchronized (this.f32257c) {
                dVar2 = (d) this.f32257c.put(dVar.f32222a, dVar);
            }
            if (dVar2 == null || (!dVar.f32223b && dVar2.f32223b)) {
                if (dVar.f32223b) {
                    this.f32276x++;
                    this.f32268p.i(dVar.f32222a, this, this.f32264j);
                } else {
                    this.f32275w++;
                    this.f32268p.g(dVar.f32222a, this, jVar);
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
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

    public final void l(d dVar, boolean z6, com.google.android.libraries.navigation.internal.acd.j jVar) {
        int i7;
        boolean z7;
        if (this.f32255a != null) {
            bx bxVarC = dVar.f32222a;
            if (bxVarC.f32585a >= dVar.f32224c) {
                do {
                    bxVarC = this.f32255a.c(bxVarC, dVar.f32226e);
                    if (bxVarC == null || bxVarC.f32585a < (i7 = dVar.f32224c)) {
                        return;
                    } else {
                        z7 = dVar.f32225d || z6;
                    }
                } while (g(new d(bxVarC, z7, i7, z7, dVar.f32226e), jVar) == com.google.android.libraries.navigation.internal.qe.h.NOT_EXIST);
            }
        }
    }

    public final void m(bx bxVar, boolean z6) {
        if (z6) {
            synchronized (this.f32257c) {
                this.f32257c.remove(bxVar);
            }
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0019 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n() {
        /*
            r4 = this;
            java.lang.String r0 = "TileFetcher.onCacheInvalidated"
            com.google.android.libraries.navigation.internal.nk.d r0 = com.google.android.libraries.navigation.internal.nk.e.b(r0)
            com.google.android.libraries.navigation.internal.pq.f r1 = r4.e()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L1b
            java.util.Set r2 = r4.f32271s     // Catch: java.lang.Throwable -> L19
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L19
            java.util.Set r3 = r4.f32271s     // Catch: java.lang.Throwable -> L16
            r3.add(r1)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            goto L1b
        L16:
            r1 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L16
            throw r1     // Catch: java.lang.Throwable -> L19
        L19:
            r1 = move-exception
            goto L21
        L1b:
            if (r0 == 0) goto L20
            androidx.tracing.Trace.endSection()
        L20:
            return
        L21:
            if (r0 == 0) goto L2b
            androidx.tracing.Trace.endSection()     // Catch: java.lang.Throwable -> L27
            goto L2b
        L27:
            r0 = move-exception
            r1.addSuppressed(r0)
        L2b:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.po.j.n():void");
    }

    public final void o(bx bxVar) {
        k(new d(bxVar, true), com.google.android.libraries.navigation.internal.qk.b.b());
    }

    public final void p(boolean z6) {
        this.F.set(z6);
    }

    public final void q(List list) {
        synchronized (this.f32267o) {
            try {
                Iterator it = this.f32267o.values().iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.pq.e) it.next()).s();
                }
                this.f32267o.clear();
                int size = list.size();
                for (int i7 = 0; i7 < size; i7++) {
                    com.google.android.libraries.navigation.internal.pq.e eVar = (com.google.android.libraries.navigation.internal.pq.e) list.get(i7);
                    eVar.p();
                    com.google.android.libraries.navigation.internal.pq.e eVar2 = (com.google.android.libraries.navigation.internal.pq.e) this.f32267o.put(eVar.a(), eVar);
                    if (eVar2 != null) {
                        eVar2.s();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x026f A[Catch: all -> 0x013f, TRY_LEAVE, TryCatch #12 {all -> 0x013f, blocks: (B:73:0x020b, B:75:0x0211, B:79:0x0229, B:81:0x0233, B:83:0x023b, B:84:0x023d, B:86:0x0243, B:88:0x024b, B:89:0x024d, B:91:0x0251, B:92:0x0253, B:94:0x0259, B:96:0x0261, B:97:0x0263, B:99:0x0267, B:100:0x0269, B:102:0x026f, B:111:0x0287, B:112:0x02a0, B:114:0x02a6, B:115:0x02c1, B:53:0x0133, B:55:0x013b, B:58:0x0143, B:60:0x0157, B:61:0x015a, B:63:0x017b, B:65:0x0184, B:67:0x018d, B:69:0x0196, B:68:0x0194, B:64:0x0182, B:72:0x01db), top: B:193:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x027a A[Catch: all -> 0x027e, RuntimeException -> 0x0282, PHI: r1
  0x027a: PHI (r1v36 com.google.android.libraries.navigation.internal.po.b) = 
  (r1v35 com.google.android.libraries.navigation.internal.po.b)
  (r1v37 com.google.android.libraries.navigation.internal.po.b)
 binds: [B:116:0x02c7, B:103:0x0278] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #3 {RuntimeException -> 0x0282, blocks: (B:104:0x027a, B:124:0x02d5, B:123:0x02d2), top: B:179:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0287 A[Catch: all -> 0x013f, TRY_ENTER, TryCatch #12 {all -> 0x013f, blocks: (B:73:0x020b, B:75:0x0211, B:79:0x0229, B:81:0x0233, B:83:0x023b, B:84:0x023d, B:86:0x0243, B:88:0x024b, B:89:0x024d, B:91:0x0251, B:92:0x0253, B:94:0x0259, B:96:0x0261, B:97:0x0263, B:99:0x0267, B:100:0x0269, B:102:0x026f, B:111:0x0287, B:112:0x02a0, B:114:0x02a6, B:115:0x02c1, B:53:0x0133, B:55:0x013b, B:58:0x0143, B:60:0x0157, B:61:0x015a, B:63:0x017b, B:65:0x0184, B:67:0x018d, B:69:0x0196, B:68:0x0194, B:64:0x0182, B:72:0x01db), top: B:193:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02a6 A[Catch: all -> 0x013f, LOOP:3: B:112:0x02a0->B:114:0x02a6, LOOP_END, TryCatch #12 {all -> 0x013f, blocks: (B:73:0x020b, B:75:0x0211, B:79:0x0229, B:81:0x0233, B:83:0x023b, B:84:0x023d, B:86:0x0243, B:88:0x024b, B:89:0x024d, B:91:0x0251, B:92:0x0253, B:94:0x0259, B:96:0x0261, B:97:0x0263, B:99:0x0267, B:100:0x0269, B:102:0x026f, B:111:0x0287, B:112:0x02a0, B:114:0x02a6, B:115:0x02c1, B:53:0x0133, B:55:0x013b, B:58:0x0143, B:60:0x0157, B:61:0x015a, B:63:0x017b, B:65:0x0184, B:67:0x018d, B:69:0x0196, B:68:0x0194, B:64:0x0182, B:72:0x01db), top: B:193:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0302 A[Catch: all -> 0x027e, TryCatch #10 {all -> 0x027e, blocks: (B:104:0x027a, B:129:0x02dd, B:130:0x02fc, B:132:0x0302, B:133:0x031a, B:135:0x0320, B:164:0x03d7, B:124:0x02d5, B:123:0x02d2, B:137:0x033a, B:139:0x0340, B:141:0x0347, B:142:0x0353, B:145:0x0371, B:159:0x03a3, B:161:0x03a9, B:157:0x0384, B:156:0x0381, B:158:0x0385, B:162:0x03bc), top: B:190:0x002c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0320 A[Catch: all -> 0x027e, LOOP:2: B:133:0x031a->B:135:0x0320, LOOP_END, TryCatch #10 {all -> 0x027e, blocks: (B:104:0x027a, B:129:0x02dd, B:130:0x02fc, B:132:0x0302, B:133:0x031a, B:135:0x0320, B:164:0x03d7, B:124:0x02d5, B:123:0x02d2, B:137:0x033a, B:139:0x0340, B:141:0x0347, B:142:0x0353, B:145:0x0371, B:159:0x03a3, B:161:0x03a9, B:157:0x0384, B:156:0x0381, B:158:0x0385, B:162:0x03bc), top: B:190:0x002c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x03e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x02cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:? A[Catch: all -> 0x027e, RuntimeException -> 0x0282, SYNTHETIC, TRY_LEAVE, TryCatch #3 {RuntimeException -> 0x0282, blocks: (B:104:0x027a, B:124:0x02d5, B:123:0x02d2), top: B:179:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:209:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0233 A[Catch: all -> 0x013f, TryCatch #12 {all -> 0x013f, blocks: (B:73:0x020b, B:75:0x0211, B:79:0x0229, B:81:0x0233, B:83:0x023b, B:84:0x023d, B:86:0x0243, B:88:0x024b, B:89:0x024d, B:91:0x0251, B:92:0x0253, B:94:0x0259, B:96:0x0261, B:97:0x0263, B:99:0x0267, B:100:0x0269, B:102:0x026f, B:111:0x0287, B:112:0x02a0, B:114:0x02a6, B:115:0x02c1, B:53:0x0133, B:55:0x013b, B:58:0x0143, B:60:0x0157, B:61:0x015a, B:63:0x017b, B:65:0x0184, B:67:0x018d, B:69:0x0196, B:68:0x0194, B:64:0x0182, B:72:0x01db), top: B:193:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x023b A[Catch: all -> 0x013f, TryCatch #12 {all -> 0x013f, blocks: (B:73:0x020b, B:75:0x0211, B:79:0x0229, B:81:0x0233, B:83:0x023b, B:84:0x023d, B:86:0x0243, B:88:0x024b, B:89:0x024d, B:91:0x0251, B:92:0x0253, B:94:0x0259, B:96:0x0261, B:97:0x0263, B:99:0x0267, B:100:0x0269, B:102:0x026f, B:111:0x0287, B:112:0x02a0, B:114:0x02a6, B:115:0x02c1, B:53:0x0133, B:55:0x013b, B:58:0x0143, B:60:0x0157, B:61:0x015a, B:63:0x017b, B:65:0x0184, B:67:0x018d, B:69:0x0196, B:68:0x0194, B:64:0x0182, B:72:0x01db), top: B:193:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0243 A[Catch: all -> 0x013f, TryCatch #12 {all -> 0x013f, blocks: (B:73:0x020b, B:75:0x0211, B:79:0x0229, B:81:0x0233, B:83:0x023b, B:84:0x023d, B:86:0x0243, B:88:0x024b, B:89:0x024d, B:91:0x0251, B:92:0x0253, B:94:0x0259, B:96:0x0261, B:97:0x0263, B:99:0x0267, B:100:0x0269, B:102:0x026f, B:111:0x0287, B:112:0x02a0, B:114:0x02a6, B:115:0x02c1, B:53:0x0133, B:55:0x013b, B:58:0x0143, B:60:0x0157, B:61:0x015a, B:63:0x017b, B:65:0x0184, B:67:0x018d, B:69:0x0196, B:68:0x0194, B:64:0x0182, B:72:0x01db), top: B:193:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x024b A[Catch: all -> 0x013f, TryCatch #12 {all -> 0x013f, blocks: (B:73:0x020b, B:75:0x0211, B:79:0x0229, B:81:0x0233, B:83:0x023b, B:84:0x023d, B:86:0x0243, B:88:0x024b, B:89:0x024d, B:91:0x0251, B:92:0x0253, B:94:0x0259, B:96:0x0261, B:97:0x0263, B:99:0x0267, B:100:0x0269, B:102:0x026f, B:111:0x0287, B:112:0x02a0, B:114:0x02a6, B:115:0x02c1, B:53:0x0133, B:55:0x013b, B:58:0x0143, B:60:0x0157, B:61:0x015a, B:63:0x017b, B:65:0x0184, B:67:0x018d, B:69:0x0196, B:68:0x0194, B:64:0x0182, B:72:0x01db), top: B:193:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0251 A[Catch: all -> 0x013f, TryCatch #12 {all -> 0x013f, blocks: (B:73:0x020b, B:75:0x0211, B:79:0x0229, B:81:0x0233, B:83:0x023b, B:84:0x023d, B:86:0x0243, B:88:0x024b, B:89:0x024d, B:91:0x0251, B:92:0x0253, B:94:0x0259, B:96:0x0261, B:97:0x0263, B:99:0x0267, B:100:0x0269, B:102:0x026f, B:111:0x0287, B:112:0x02a0, B:114:0x02a6, B:115:0x02c1, B:53:0x0133, B:55:0x013b, B:58:0x0143, B:60:0x0157, B:61:0x015a, B:63:0x017b, B:65:0x0184, B:67:0x018d, B:69:0x0196, B:68:0x0194, B:64:0x0182, B:72:0x01db), top: B:193:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0259 A[Catch: all -> 0x013f, TryCatch #12 {all -> 0x013f, blocks: (B:73:0x020b, B:75:0x0211, B:79:0x0229, B:81:0x0233, B:83:0x023b, B:84:0x023d, B:86:0x0243, B:88:0x024b, B:89:0x024d, B:91:0x0251, B:92:0x0253, B:94:0x0259, B:96:0x0261, B:97:0x0263, B:99:0x0267, B:100:0x0269, B:102:0x026f, B:111:0x0287, B:112:0x02a0, B:114:0x02a6, B:115:0x02c1, B:53:0x0133, B:55:0x013b, B:58:0x0143, B:60:0x0157, B:61:0x015a, B:63:0x017b, B:65:0x0184, B:67:0x018d, B:69:0x0196, B:68:0x0194, B:64:0x0182, B:72:0x01db), top: B:193:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0261 A[Catch: all -> 0x013f, TryCatch #12 {all -> 0x013f, blocks: (B:73:0x020b, B:75:0x0211, B:79:0x0229, B:81:0x0233, B:83:0x023b, B:84:0x023d, B:86:0x0243, B:88:0x024b, B:89:0x024d, B:91:0x0251, B:92:0x0253, B:94:0x0259, B:96:0x0261, B:97:0x0263, B:99:0x0267, B:100:0x0269, B:102:0x026f, B:111:0x0287, B:112:0x02a0, B:114:0x02a6, B:115:0x02c1, B:53:0x0133, B:55:0x013b, B:58:0x0143, B:60:0x0157, B:61:0x015a, B:63:0x017b, B:65:0x0184, B:67:0x018d, B:69:0x0196, B:68:0x0194, B:64:0x0182, B:72:0x01db), top: B:193:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0267 A[Catch: all -> 0x013f, TryCatch #12 {all -> 0x013f, blocks: (B:73:0x020b, B:75:0x0211, B:79:0x0229, B:81:0x0233, B:83:0x023b, B:84:0x023d, B:86:0x0243, B:88:0x024b, B:89:0x024d, B:91:0x0251, B:92:0x0253, B:94:0x0259, B:96:0x0261, B:97:0x0263, B:99:0x0267, B:100:0x0269, B:102:0x026f, B:111:0x0287, B:112:0x02a0, B:114:0x02a6, B:115:0x02c1, B:53:0x0133, B:55:0x013b, B:58:0x0143, B:60:0x0157, B:61:0x015a, B:63:0x017b, B:65:0x0184, B:67:0x018d, B:69:0x0196, B:68:0x0194, B:64:0x0182, B:72:0x01db), top: B:193:0x0133 }] */
    public final void r(bx bxVar, com.google.android.libraries.navigation.internal.pq.f fVar, com.google.android.libraries.navigation.internal.ps.v vVar, bw bwVar, boolean z6) throws Throwable {
        com.google.android.libraries.navigation.internal.nk.d dVar;
        Throwable th;
        b bVar;
        boolean z7;
        b bVar2;
        b bVar3;
        Throwable th2;
        er erVar;
        cj cjVar;
        List arrayList;
        ArrayList arrayList2;
        Iterator it;
        o oVar;
        o oVar2;
        com.google.android.libraries.navigation.internal.adc.d dVar2;
        o oVar3;
        com.google.android.libraries.navigation.internal.adc.d dVar3;
        cj cjVarA;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TileFetcher.updateGLTileCache");
        try {
            if (z()) {
                this.f32278z.incrementAndGet();
                try {
                    if (bwVar instanceof cj) {
                        cj cjVar2 = (cj) bwVar;
                        c cVar = (c) this.H.a();
                        try {
                            try {
                                com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("GLTilePrepper.prepVectorTile");
                                try {
                                    int i7 = er.f39868d;
                                    er erVar2 = lr.f40142a;
                                    if (cjVar2.f32650m != an.GMM_VECTOR_BASE || cjVar2.h().f32585a < 17) {
                                        erVar = erVar2;
                                        dVar = dVarB;
                                        cjVar = cjVar2;
                                    } else {
                                        HashMap map = new HashMap();
                                        HashMap map2 = new HashMap();
                                        ci ciVarJ = cjVar2.j();
                                        while (ciVarJ.hasNext()) {
                                            try {
                                                bl next = ciVarJ.next();
                                                ae.a(next, next.a() == 3 ? ((com.google.android.libraries.navigation.internal.ps.g) next).f32688o : next.a() == 8 ? ((ar) next).f32454m : null, map2);
                                            } catch (Throwable th3) {
                                                th2 = th3;
                                                if (dVarB2 != null) {
                                                    throw th2;
                                                }
                                                try {
                                                    Trace.endSection();
                                                    throw th2;
                                                } catch (Throwable th4) {
                                                    th2.addSuppressed(th4);
                                                    throw th2;
                                                }
                                            }
                                        }
                                        HashMap map3 = new HashMap();
                                        for (ed edVar : cjVar2.f32644g.f11892b) {
                                            ae.a(edVar, com.google.android.libraries.navigation.internal.pb.f.a(com.google.android.libraries.navigation.internal.qk.a.b(edVar)), map3);
                                        }
                                        if (map2.isEmpty() && map3.isEmpty()) {
                                            cjVarA = cjVar2;
                                            erVar = erVar2;
                                            dVar = dVarB;
                                        } else {
                                            HashSet hashSet = new HashSet(cjVar2.f32643f);
                                            HashSet hashSet2 = new HashSet(cjVar2.f32644g.f11892b);
                                            fs fsVar = new fs();
                                            fsVar.k(map2.keySet());
                                            fsVar.k(map3.keySet());
                                            nj njVarE = fsVar.i().listIterator();
                                            while (njVarE.hasNext()) {
                                                com.google.android.libraries.navigation.internal.pb.d dVar4 = (com.google.android.libraries.navigation.internal.pb.d) njVarE.next();
                                                nj njVar = njVarE;
                                                s sVarB = cjVar2.b();
                                                er erVar3 = erVar2;
                                                bb bbVar = (bb) sVarB.H(5);
                                                bbVar.z(sVarB);
                                                r rVar = (r) bbVar;
                                                o oVar4 = cjVar2.b().f23226c;
                                                if (oVar4 == null) {
                                                    oVar4 = o.f23203a;
                                                }
                                                bb bbVar2 = (bb) oVar4.H(5);
                                                bbVar2.z(oVar4);
                                                n nVar = (n) bbVar2;
                                                String strF = dVar4.f31051b.f();
                                                com.google.android.libraries.navigation.internal.nk.d dVar5 = dVarB;
                                                try {
                                                    if (!nVar.f15117b.G()) {
                                                        nVar.x();
                                                    }
                                                    o oVar5 = (o) nVar.f15117b;
                                                    oVar5.f23205b |= 32;
                                                    oVar5.f23210g = strF;
                                                    if (!rVar.f15117b.G()) {
                                                        rVar.x();
                                                    }
                                                    s sVar = (s) rVar.f15117b;
                                                    o oVar6 = (o) nVar.v();
                                                    oVar6.getClass();
                                                    sVar.f23226c = oVar6;
                                                    sVar.f23225b |= 1;
                                                    s sVar2 = (s) rVar.v();
                                                    List list = map2.containsKey(dVar4) ? (List) map2.get(dVar4) : lr.f40142a;
                                                    hashSet.removeAll(list);
                                                    Collection<?> collection = map3.containsKey(dVar4) ? (List) map3.get(dVar4) : lr.f40142a;
                                                    hashSet2.removeAll(collection);
                                                    cg cgVar = new cg(cjVar2, sVar2, an.GMM_INDOOR, cjVar2.h().g(dVar4));
                                                    cgVar.f32618b = list;
                                                    ee eeVar = (ee) ef.f11890a.q();
                                                    eeVar.c(collection);
                                                    cgVar.f32619c = (ef) eeVar.v();
                                                    map.put(dVar4.f31051b, cgVar.a());
                                                    njVarE = njVar;
                                                    erVar2 = erVar3;
                                                    dVarB = dVar5;
                                                    map3 = map3;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    th2 = th;
                                                    if (dVarB2 != null) {
                                                        throw th2;
                                                    }
                                                    Trace.endSection();
                                                    throw th2;
                                                }
                                            }
                                            erVar = erVar2;
                                            dVar = dVarB;
                                            cg cgVar2 = new cg(cjVar2, cjVar2.b(), cjVar2.f32650m, cjVar2.h());
                                            cgVar2.f32618b = ht.b(hashSet);
                                            ee eeVar2 = (ee) ef.f11890a.q();
                                            eeVar2.c(hashSet2);
                                            cgVar2.f32619c = (ef) eeVar2.v();
                                            cjVarA = cgVar2.a();
                                        }
                                        if (map.isEmpty()) {
                                            cjVar = cjVarA;
                                        } else {
                                            arrayList = new ArrayList();
                                            arrayList.addAll(map.values());
                                            cjVar = cjVarA;
                                        }
                                        if ((cjVar2.b().f23225b & 1) == 0) {
                                            com.google.android.libraries.navigation.internal.pq.e eVarB = cVar.f32219c.b(cjVar, fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e);
                                            arrayList2 = new ArrayList();
                                            it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(cVar.f32219c.b((cj) it.next(), fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e));
                                            }
                                            bVar2 = new b(true, eVarB, arrayList2, "success");
                                            if (dVarB2 != null) {
                                                Trace.endSection();
                                            }
                                        } else {
                                            oVar = cjVar2.b().f23226c;
                                            if (oVar == null) {
                                                oVar = o.f23203a;
                                            }
                                            if ((oVar.f23205b & 16) == 0) {
                                                com.google.android.libraries.navigation.internal.pq.e eVarB2 = cVar.f32219c.b(cjVar, fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e);
                                                arrayList2 = new ArrayList();
                                                it = arrayList.iterator();
                                                while (it.hasNext()) {
                                                    arrayList2.add(cVar.f32219c.b((cj) it.next(), fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e));
                                                }
                                                bVar2 = new b(true, eVarB2, arrayList2, "success");
                                                if (dVarB2 != null) {
                                                    Trace.endSection();
                                                }
                                            } else {
                                                oVar2 = cjVar2.b().f23226c;
                                                if (oVar2 == null) {
                                                    oVar2 = o.f23203a;
                                                }
                                                dVar2 = oVar2.f23209f;
                                                if (dVar2 == null) {
                                                    dVar2 = com.google.android.libraries.navigation.internal.adc.d.f14936a;
                                                }
                                                if ((dVar2.f14938b & 1) == 0) {
                                                    com.google.android.libraries.navigation.internal.pq.e eVarB3 = cVar.f32219c.b(cjVar, fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e);
                                                    arrayList2 = new ArrayList();
                                                    it = arrayList.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList2.add(cVar.f32219c.b((cj) it.next(), fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e));
                                                    }
                                                    bVar2 = new b(true, eVarB3, arrayList2, "success");
                                                    if (dVarB2 != null) {
                                                        Trace.endSection();
                                                    }
                                                } else {
                                                    oVar3 = cjVar2.b().f23226c;
                                                    if (oVar3 == null) {
                                                        oVar3 = o.f23203a;
                                                    }
                                                    dVar3 = oVar3.f23209f;
                                                    if (dVar3 == null) {
                                                        dVar3 = com.google.android.libraries.navigation.internal.adc.d.f14936a;
                                                    }
                                                    if (dVar3.f14939c > 21) {
                                                        bVar2 = new b(false, null, null, "tile zoom greater than maximum zoom");
                                                        if (dVarB2 != null) {
                                                            Trace.endSection();
                                                        }
                                                    } else {
                                                        com.google.android.libraries.navigation.internal.pq.e eVarB4 = cVar.f32219c.b(cjVar, fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e);
                                                        arrayList2 = new ArrayList();
                                                        it = arrayList.iterator();
                                                        while (it.hasNext()) {
                                                            arrayList2.add(cVar.f32219c.b((cj) it.next(), fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e));
                                                        }
                                                        bVar2 = new b(true, eVarB4, arrayList2, "success");
                                                        if (dVarB2 != null) {
                                                            Trace.endSection();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        bVar3 = bVar2;
                                        if (bVar3.a()) {
                                            bVar3.f32213a.p();
                                            s(bVar3.f32213a, fVar, false, false, z6);
                                            for (com.google.android.libraries.navigation.internal.pq.e eVar : bVar3.f32214b) {
                                                eVar.p();
                                                s(eVar, fVar, true, false, false);
                                            }
                                            z7 = false;
                                        }
                                        m(bxVar, z7);
                                    }
                                    arrayList = erVar;
                                    if ((cjVar2.b().f23225b & 1) == 0) {
                                        com.google.android.libraries.navigation.internal.pq.e eVarB5 = cVar.f32219c.b(cjVar, fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e);
                                        arrayList2 = new ArrayList();
                                        it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            arrayList2.add(cVar.f32219c.b((cj) it.next(), fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e));
                                        }
                                        bVar2 = new b(true, eVarB5, arrayList2, "success");
                                        if (dVarB2 != null) {
                                            Trace.endSection();
                                        }
                                    } else {
                                        oVar = cjVar2.b().f23226c;
                                        if (oVar == null) {
                                            oVar = o.f23203a;
                                        }
                                        if ((oVar.f23205b & 16) == 0) {
                                            com.google.android.libraries.navigation.internal.pq.e eVarB6 = cVar.f32219c.b(cjVar, fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e);
                                            arrayList2 = new ArrayList();
                                            it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add(cVar.f32219c.b((cj) it.next(), fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e));
                                            }
                                            bVar2 = new b(true, eVarB6, arrayList2, "success");
                                            if (dVarB2 != null) {
                                                Trace.endSection();
                                            }
                                        } else {
                                            oVar2 = cjVar2.b().f23226c;
                                            if (oVar2 == null) {
                                                oVar2 = o.f23203a;
                                            }
                                            dVar2 = oVar2.f23209f;
                                            if (dVar2 == null) {
                                                dVar2 = com.google.android.libraries.navigation.internal.adc.d.f14936a;
                                            }
                                            if ((dVar2.f14938b & 1) == 0) {
                                                com.google.android.libraries.navigation.internal.pq.e eVarB7 = cVar.f32219c.b(cjVar, fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e);
                                                arrayList2 = new ArrayList();
                                                it = arrayList.iterator();
                                                while (it.hasNext()) {
                                                    arrayList2.add(cVar.f32219c.b((cj) it.next(), fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e));
                                                }
                                                bVar2 = new b(true, eVarB7, arrayList2, "success");
                                                if (dVarB2 != null) {
                                                    Trace.endSection();
                                                }
                                            } else {
                                                oVar3 = cjVar2.b().f23226c;
                                                if (oVar3 == null) {
                                                    oVar3 = o.f23203a;
                                                }
                                                dVar3 = oVar3.f23209f;
                                                if (dVar3 == null) {
                                                    dVar3 = com.google.android.libraries.navigation.internal.adc.d.f14936a;
                                                }
                                                if (dVar3.f14939c > 21) {
                                                    bVar2 = new b(false, null, null, "tile zoom greater than maximum zoom");
                                                    if (dVarB2 != null) {
                                                        Trace.endSection();
                                                    }
                                                } else {
                                                    com.google.android.libraries.navigation.internal.pq.e eVarB8 = cVar.f32219c.b(cjVar, fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e);
                                                    arrayList2 = new ArrayList();
                                                    it = arrayList.iterator();
                                                    while (it.hasNext()) {
                                                        arrayList2.add(cVar.f32219c.b((cj) it.next(), fVar, vVar, cVar.f32218b, cVar.f32220d, cVar.f32221e));
                                                    }
                                                    bVar2 = new b(true, eVarB8, arrayList2, "success");
                                                    if (dVarB2 != null) {
                                                        Trace.endSection();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            } catch (RuntimeException e7) {
                                e = e7;
                                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) c.f32217a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e)).F((char) 995)).o();
                                bVar2 = new b(false, null, null, "Runtime exception processing tile ".concat(String.valueOf(e.getMessage())));
                            }
                        } catch (RuntimeException e8) {
                            e = e8;
                            dVar = dVarB;
                            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) c.f32217a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e)).F((char) 995)).o();
                            bVar2 = new b(false, null, null, "Runtime exception processing tile ".concat(String.valueOf(e.getMessage())));
                        }
                        bVar3 = bVar2;
                        if (bVar3.a()) {
                            bVar3.f32213a.p();
                            s(bVar3.f32213a, fVar, false, false, z6);
                            while (r0.hasNext()) {
                                eVar.p();
                                s(eVar, fVar, true, false, false);
                            }
                            z7 = false;
                        }
                        m(bxVar, z7);
                    } else {
                        dVar = dVarB;
                        if (bwVar instanceof ac) {
                            ac acVar = (ac) bwVar;
                            if (acVar.f32336b != null) {
                                c cVar2 = (c) this.H.a();
                                v vVarB = b();
                                try {
                                    com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("GLTilePrepper.prepImageTile");
                                    try {
                                        com.google.android.libraries.navigation.internal.pq.e eVarA = cVar2.f32219c.a(acVar, fVar, cVar2.f32218b, vVarB, cVar2.f32221e);
                                        int i8 = er.f39868d;
                                        bVar = new b(true, eVarA, lr.f40142a, "success");
                                        if (dVarB3 != null) {
                                            Trace.endSection();
                                        }
                                        if (bVar.a()) {
                                            bVar.f32213a.p();
                                            s(bVar.f32213a, fVar, false, false, z6);
                                        }
                                    } catch (Throwable th7) {
                                        if (dVarB3 == null) {
                                            throw th7;
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th7;
                                        } catch (Throwable th8) {
                                            th7.addSuppressed(th8);
                                            throw th7;
                                        }
                                    }
                                } catch (RuntimeException e9) {
                                    ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) c.f32217a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e9)).F((char) 994)).o();
                                    bVar = new b(false, null, null, "exception prepping tile ".concat(String.valueOf(e9.getMessage())));
                                }
                            } else {
                                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(com.google.android.libraries.navigation.internal.ye.an.FULL)).F(997)).p("Image tile fetched from server has null data");
                            }
                        }
                    }
                    z7 = z6;
                    m(bxVar, z7);
                } catch (Throwable th9) {
                    th = th9;
                    th = th;
                    if (dVar != null) {
                        throw th;
                    }
                    Trace.endSection();
                    throw th;
                }
            } else {
                try {
                    m(bxVar, z6);
                    dVar = dVarB;
                } catch (Throwable th10) {
                    th = th10;
                    dVar = dVarB;
                    if (dVar != null) {
                        throw th;
                    }
                    try {
                        Trace.endSection();
                        throw th;
                    } catch (Throwable th11) {
                        th.addSuppressed(th11);
                        throw th;
                    }
                }
            }
            if (dVar != null) {
                Trace.endSection();
            }
        } catch (Throwable th12) {
            th = th12;
            dVar = dVarB;
        }
    }

    public final void s(final com.google.android.libraries.navigation.internal.pq.e eVar, final com.google.android.libraries.navigation.internal.pq.f fVar, final boolean z6, boolean z7, final boolean z8) {
        p pVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(eVar);
        if (!z7 || !eVar.y()) {
            this.f32265k.q(new Runnable() { // from class: com.google.android.libraries.navigation.internal.po.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f32227a.s(eVar, fVar, z6, true, z8);
                }
            });
            this.f32265k.o();
            return;
        }
        if (z6) {
            this.f32266n.b(fVar, eVar.a(), true);
            this.f32266n.e(fVar, eVar.a(), eVar);
            com.google.android.libraries.navigation.internal.oy.b bVar = this.D;
            if (bVar != null && (pVar = ((y) bVar).f31022e) != null) {
                pVar.V(eVar);
            }
        } else {
            this.A.incrementAndGet();
            synchronized (this) {
                try {
                    if (fVar == e()) {
                        synchronized (this.f32267o) {
                            try {
                                eVar.p();
                                com.google.android.libraries.navigation.internal.pq.e eVar2 = (com.google.android.libraries.navigation.internal.pq.e) this.f32267o.put(eVar.a(), eVar);
                                if (eVar2 != null) {
                                    eVar2.s();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f32266n.e(fVar, eVar.a(), eVar);
            h hVar = this.f32263i;
            if (hVar != null) {
                hVar.V(eVar);
            }
        }
        m(eVar.a(), z8);
        eVar.s();
    }

    public final void t() {
        aq aqVarA = this.f32256b.a();
        this.f32270r = new com.google.android.libraries.navigation.internal.pq.b(this.f32258d, this.f32272t, this.f32256b.c(), aqVarA, Integer.valueOf(System.identityHashCode(((c) this.H.a()).f32218b.f4562r)), null);
    }

    public final String toString() {
        String string;
        synchronized (this.f32257c) {
            com.google.android.libraries.navigation.internal.pq.f fVar = this.f32270r;
            ak akVarB = al.b(this);
            akVarB.g("drawMode", this.f32256b);
            akVarB.g("legend", this.f32256b.a());
            string = akVarB.e("enableNetworkRequests", this.f32264j).e("allowEarlyFetching", this.E.get()).c("tileCacheKey hash", fVar == null ? 0 : fVar.hashCode()).e("tilePreppingEnabled", z()).c("requestsEmittedCount", this.f32275w).c("requestsLocalEmittedCount", this.f32276x).c("responsesReceivedCount", this.f32277y.get()).c("prepsAttemptedCount", this.f32278z.get()).c("prepsCompleteCount", this.A.get()).c("notExistsCount", this.B.get()).c("styleRequestsCount", this.C.get()).c("pendingTileLoadRequestsCount", this.f32257c.size()).toString();
        }
        return string;
    }

    public final boolean u() {
        synchronized (this.f32271s) {
            try {
                if (this.f32271s.isEmpty()) {
                    return false;
                }
                Iterator it = this.f32271s.iterator();
                while (it.hasNext()) {
                    y((com.google.android.libraries.navigation.internal.pq.f) it.next());
                }
                this.f32271s.clear();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean w(final z zVar, List list, Set set, final com.google.android.libraries.geo.mapcore.api.model.bl blVar, final int i7, final boolean z6, boolean z7, final com.google.android.libraries.navigation.internal.acd.j jVar) {
        boolean z8 = false;
        if (this.f32255a == null) {
            return false;
        }
        com.google.android.libraries.navigation.internal.xv.a aVarC = com.google.android.libraries.navigation.internal.xv.d.c("startFetching ", h());
        try {
            int size = list.size();
            if (set != null) {
                size += set.size();
            }
            if (this.f32261g && !z6) {
                size += (int) Math.ceil(size * 0.35f);
            }
            com.google.android.libraries.navigation.internal.pq.f fVarE = e();
            if (fVarE != null) {
                this.f32266n.g(fVarE, size);
            }
            if (z7) {
                if (!this.E.get()) {
                }
                aVarC.close();
                return z8;
            }
            this.E.set(false);
            final ArrayList arrayList = new ArrayList(list);
            final HashSet hashSet = new HashSet();
            if (set != null) {
                hashSet.addAll(set);
            }
            this.f32274v.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.po.f
                /* JADX WARN: Bottom block not found for handler: all -> 0x02ed */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instruction units count: 761
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.po.f.run():void");
                }
            });
            z8 = true;
            aVarC.close();
            return z8;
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

    public final synchronized boolean x(v vVar) {
        if (am.a(this.I, vVar)) {
            return false;
        }
        this.I = vVar;
        return true;
    }

    public j(ax axVar, com.google.android.libraries.navigation.internal.aei.a aVar, x xVar, aw awVar, ca caVar, k kVar, boolean z6, int i7, boolean z7, com.google.android.libraries.navigation.internal.oy.b bVar, com.google.android.libraries.navigation.internal.pn.d dVar, com.google.android.libraries.navigation.internal.mb.b bVar2, Executor executor, ba baVar, com.google.android.libraries.navigation.internal.pz.f fVar, bj bjVar) {
        this.f32267o = new HashMap();
        this.f32270r = null;
        this.f32271s = new HashSet();
        this.f32257c = new HashMap();
        this.f32275w = 0;
        this.f32276x = 0;
        this.f32277y = new AtomicInteger(0);
        this.f32278z = new AtomicInteger(0);
        this.A = new AtomicInteger(0);
        this.B = new AtomicInteger(0);
        this.C = new AtomicInteger(0);
        this.f32264j = true;
        this.E = new AtomicBoolean(true);
        this.F = new AtomicBoolean(true);
        this.f32265k = axVar;
        this.H = aVar;
        this.f32269q = xVar;
        this.f32258d = awVar;
        this.f32272t = caVar;
        this.f32268p = kVar;
        this.f32259e = z6;
        this.f32260f = i7;
        this.f32261g = z7;
        this.D = bVar;
        this.f32266n = dVar;
        this.f32273u = bVar2;
        this.f32274v = executor;
        this.G = baVar;
        this.f32256b = fVar;
        this.J = null;
        this.f32262h = executor;
    }
}
