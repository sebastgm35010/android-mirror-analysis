package com.google.android.libraries.navigation.internal.qd;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.nj;
import j$.time.Duration;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class bn implements com.google.android.libraries.navigation.internal.ps.x, bh, az {
    private final AtomicLong A;
    private final com.google.android.libraries.navigation.internal.mb.b B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f33422b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f33425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f33426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f33427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ze.bl f33428i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set f33432m;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.ps.aq f33441v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicInteger f33442w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f33443x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final long f33444y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final long f33445z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33421d = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qd.bn");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ps.aq[] f33420a = {null, null, null, null, com.google.android.libraries.navigation.internal.ps.aq.f32419d, com.google.android.libraries.navigation.internal.ps.aq.f32425j, com.google.android.libraries.navigation.internal.ps.aq.f32427l, null, com.google.android.libraries.navigation.internal.ps.aq.f32416a, null, null, com.google.android.libraries.navigation.internal.ps.aq.f32431p, null, null, null, com.google.android.libraries.navigation.internal.ps.aq.f32429n, com.google.android.libraries.navigation.internal.ps.aq.f32430o, null, com.google.android.libraries.navigation.internal.ps.aq.f32438w, null, com.google.android.libraries.navigation.internal.ps.aq.f32432q, null, com.google.android.libraries.navigation.internal.ps.aq.f32422g, com.google.android.libraries.navigation.internal.ps.aq.f32424i, null, com.google.android.libraries.navigation.internal.ps.aq.f32418c, null, com.google.android.libraries.navigation.internal.ps.aq.f32417b, com.google.android.libraries.navigation.internal.ps.aq.f32433r, null, com.google.android.libraries.navigation.internal.ps.aq.f32439x, com.google.android.libraries.navigation.internal.ps.aq.f32434s, com.google.android.libraries.navigation.internal.ps.aq.f32435t, null, null, null, null, com.google.android.libraries.navigation.internal.ps.aq.f32423h, com.google.android.libraries.navigation.internal.ps.aq.f32426k, null, null, null, null, com.google.android.libraries.navigation.internal.ps.aq.f32428m, com.google.android.libraries.navigation.internal.ps.aq.f32436u, com.google.android.libraries.navigation.internal.ps.aq.f32437v, com.google.android.libraries.navigation.internal.ps.aq.f32420e, com.google.android.libraries.navigation.internal.ps.aq.f32421f, com.google.android.libraries.navigation.internal.ps.aq.f32440y, com.google.android.libraries.navigation.internal.ps.aq.f32441z};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicInteger f33429j = new AtomicInteger(-1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f33430k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set f33431l = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f33433n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f33434o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f33435p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f33436q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f33437r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f33438s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f33439t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AtomicInteger f33440u = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f33423c = new ConcurrentHashMap();

    public bn(Runnable runnable, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.ze.bl blVar, com.google.android.libraries.navigation.internal.aei.a aVar4, com.google.android.libraries.navigation.internal.mb.b bVar) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.f33442w = atomicInteger;
        new AtomicInteger(0);
        this.f33443x = 0L;
        this.f33444y = Duration.ofSeconds(5L).toMillis();
        this.f33445z = Duration.ofMinutes(3L).toMillis();
        this.A = new AtomicLong(0L);
        this.f33425f = runnable;
        this.f33424e = aVar;
        this.f33426g = aVar2;
        this.f33427h = aVar3;
        this.f33428i = blVar;
        this.f33422b = aVar4;
        this.f33441v = null;
        atomicInteger.set(-1);
        this.f33432m = new HashSet();
        this.B = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00f1 A[Catch: IOException -> 0x0102, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0102, blocks: (B:8:0x001f, B:10:0x0027, B:25:0x0083, B:46:0x00f1, B:34:0x00af, B:54:0x00ff, B:53:0x00fc, B:11:0x002d, B:13:0x0043, B:16:0x004a, B:18:0x005f, B:19:0x0062, B:21:0x0068, B:22:0x0076, B:27:0x0088, B:29:0x008c, B:30:0x008e, B:32:0x0096, B:37:0x00c3, B:39:0x00cb, B:36:0x00b4, B:42:0x00dd, B:48:0x00f4, B:50:0x00f7), top: B:78:0x001f, inners: #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x010c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0139  */
    /* JADX WARN: Code duplicated, block: B:73:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final bl l(int i7) {
        bl blVar = (bl) this.f33423c.get(Integer.valueOf(i7));
        if (blVar == null) {
            bi biVar = (bi) this.f33422b.a();
            com.google.android.libraries.navigation.internal.acg.d dVar = biVar.f33388o;
            if (dVar == null || dVar.f12805b != i7) {
                try {
                    com.google.android.libraries.navigation.internal.qe.c cVarA = biVar.f33386m.a();
                    if (cVarA != null) {
                        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("SqliteDiskStyleTableCache.getEpochResources");
                        try {
                            com.google.android.libraries.navigation.internal.dv.h hVar = (com.google.android.libraries.navigation.internal.dv.h) com.google.android.libraries.navigation.internal.dv.i.f23183a.q();
                            String strB = com.google.android.libraries.navigation.internal.b.b.b(i7, "ER");
                            if (!hVar.f15117b.G()) {
                                hVar.x();
                            }
                            com.google.android.libraries.navigation.internal.adh.bi biVar2 = hVar.f15117b;
                            com.google.android.libraries.navigation.internal.dv.i iVar = (com.google.android.libraries.navigation.internal.dv.i) biVar2;
                            iVar.f23185b |= 2;
                            iVar.f23187d = strB;
                            int i8 = com.google.android.libraries.navigation.internal.dv.m.f23200e;
                            if (!biVar2.G()) {
                                hVar.x();
                            }
                            com.google.android.libraries.navigation.internal.dv.i iVar2 = (com.google.android.libraries.navigation.internal.dv.i) hVar.f15117b;
                            if (i8 == 0) {
                                throw null;
                            }
                            iVar2.f23186c = i8;
                            iVar2.f23185b |= 1;
                            com.google.android.libraries.navigation.internal.dv.i iVar3 = (com.google.android.libraries.navigation.internal.dv.i) hVar.v();
                            try {
                                com.google.android.libraries.navigation.internal.dv.g gVarB = ((com.google.android.libraries.geo.mapcore.internal.store.diskcache.n) cVarA).f4267c.b(iVar3);
                                if (gVarB == null) {
                                    if (dVarB != null) {
                                        Trace.endSection();
                                    }
                                    dVar = null;
                                } else {
                                    try {
                                        com.google.android.libraries.navigation.internal.dv.k kVar = gVarB.f23180b;
                                        if (kVar == null) {
                                            kVar = com.google.android.libraries.navigation.internal.dv.k.f23188a;
                                        }
                                        if (kVar.f23194f != 0) {
                                            byte[] bArrB = gVarB.f23181c.B();
                                            com.google.android.libraries.navigation.internal.adh.bi biVarV = com.google.android.libraries.navigation.internal.adh.bi.v(com.google.android.libraries.navigation.internal.acg.d.f12803a, bArrB, 0, bArrB.length, com.google.android.libraries.navigation.internal.adh.ar.b());
                                            com.google.android.libraries.navigation.internal.adh.bi.I(biVarV);
                                            com.google.android.libraries.navigation.internal.acg.d dVar2 = (com.google.android.libraries.navigation.internal.acg.d) biVarV;
                                            if (dVarB != null) {
                                                Trace.endSection();
                                            }
                                            dVar = dVar2;
                                        } else {
                                            try {
                                                ((com.google.android.libraries.geo.mapcore.internal.store.diskcache.n) cVarA).f4267c.e(iVar3);
                                            } catch (com.google.android.libraries.geo.mapcore.internal.store.diskcache.d unused) {
                                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1198)).q("Failed to delete resource %s :", i7);
                                            }
                                            if (dVarB != null) {
                                                Trace.endSection();
                                            }
                                            dVar = null;
                                        }
                                    } catch (IOException unused2) {
                                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1197)).q("Failed to unpack epoch resources %s", i7);
                                    }
                                }
                            } catch (IOException unused3) {
                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1199)).q("Failed to get epoch resources %s", i7);
                                if (dVarB != null) {
                                }
                                dVar = null;
                                if (dVar != null) {
                                    biVar.f33388o = dVar;
                                }
                                if (dVar != null) {
                                    blVar = new bl(dVar);
                                } else {
                                    try {
                                        ((com.google.android.libraries.navigation.internal.qh.f) this.f33426g.a()).c(com.google.android.libraries.navigation.internal.b.b.b(i7, "paint-parameters-epoch-"));
                                    } catch (IOException e7) {
                                        ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f33421d.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1122)).p("Error reading offline epoch resources %s");
                                        this.f33440u.incrementAndGet();
                                    }
                                    blVar = null;
                                }
                                if (blVar != null) {
                                    this.f33423c.put(Integer.valueOf(i7), blVar);
                                }
                            }
                            if (dVar != null) {
                                biVar.f33388o = dVar;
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
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1112)).p("Disk cache get epoch resources failed.");
                        dVar = null;
                    } else {
                        dVar = null;
                    }
                } catch (IOException unused4) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1112)).p("Disk cache get epoch resources failed.");
                    dVar = null;
                }
            }
            if (dVar != null) {
                blVar = new bl(dVar);
            } else {
                ((com.google.android.libraries.navigation.internal.qh.f) this.f33426g.a()).c(com.google.android.libraries.navigation.internal.b.b.b(i7, "paint-parameters-epoch-"));
                blVar = null;
            }
            if (blVar != null) {
                this.f33423c.put(Integer.valueOf(i7), blVar);
            }
        }
        if (blVar != null || i7 == -1) {
            return blVar;
        }
        ((com.google.android.libraries.navigation.internal.kb.i) ((com.google.android.libraries.navigation.internal.kc.b) this.f33427h.a()).a(com.google.android.libraries.navigation.internal.kd.q.f27555h)).a();
        return null;
    }

    private final Map m() {
        HashMap map = new HashMap();
        for (String str : ((com.google.android.libraries.navigation.internal.nv.p) this.f33424e.a()).d().c().keySet()) {
            EnumMap enumMap = new EnumMap(com.google.android.libraries.navigation.internal.ps.aq.class);
            Map mapC = ((com.google.android.libraries.navigation.internal.nv.p) this.f33424e.a()).d().c();
            if (mapC.containsKey(str)) {
                for (Map.Entry entry : ((com.google.android.libraries.navigation.internal.nv.s) mapC.get(str)).f29656b.entrySet()) {
                    int i7 = ((com.google.android.libraries.navigation.internal.acg.bo) entry.getKey()).Y;
                    com.google.android.libraries.navigation.internal.ps.aq[] aqVarArr = f33420a;
                    int length = aqVarArr.length;
                    com.google.android.libraries.navigation.internal.ps.aq aqVar = aqVarArr[i7];
                    if (aqVar != null) {
                        com.google.android.libraries.navigation.internal.ya.ar.q(aqVar);
                        enumMap.put(aqVar, (String) entry.getValue());
                    }
                }
            }
            map.put(str, enumMap);
        }
        return map;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
    
        if (r1.n((com.google.android.libraries.navigation.internal.dv.i) r4.v()) != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void n(final com.google.android.libraries.navigation.internal.qd.bl r11, final int r12) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.qd.bn.n(com.google.android.libraries.navigation.internal.qd.bl, int):void");
    }

    private final void o(bl blVar, int i7, com.google.android.libraries.navigation.internal.ps.aq aqVar, com.google.android.libraries.navigation.internal.acg.c cVar, String str) {
        p(((com.google.android.libraries.navigation.internal.nv.d) ((com.google.android.libraries.navigation.internal.nv.p) this.f33424e.a()).b()).f29557c ? ((bi) this.f33422b.a()).p(blVar, i7, cVar, aqVar, this, str) : ((bi) this.f33422b.a()).p(blVar, i7, cVar, aqVar, this, ""));
    }

    private final void p(int i7) {
        com.google.android.libraries.navigation.internal.kc.b bVar = (com.google.android.libraries.navigation.internal.kc.b) this.f33427h.a();
        com.google.android.libraries.navigation.internal.kd.w wVar = com.google.android.libraries.navigation.internal.kd.w.f27592a;
        bVar.l();
    }

    @Override // com.google.android.libraries.navigation.internal.ps.x
    public final void a(com.google.android.libraries.navigation.internal.ps.u uVar) {
        synchronized (this.f33430k) {
            this.f33431l.add(uVar);
        }
        int i7 = this.f33429j.get();
        if (i7 != -1) {
            uVar.aa(i7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ps.x
    public final void b() {
        if (this.f33429j.get() != -1) {
            p(com.google.android.libraries.navigation.internal.yw.n.f42104e);
        }
        if (this.f33424e.a() != null) {
            ((bi) this.f33422b.a()).f33380g = (com.google.android.libraries.navigation.internal.nv.p) this.f33424e.a();
            f();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ps.x
    public final void c() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.ps.x
    public final synchronized void d() {
        Collection<com.google.android.libraries.navigation.internal.ze.bh> collectionI;
        try {
            bi biVar = (bi) this.f33422b.a();
            synchronized (biVar.f33384k) {
                collectionI = biVar.f33381h.i();
            }
            for (com.google.android.libraries.navigation.internal.ze.bh bhVar : collectionI) {
                if (bhVar.isDone()) {
                    try {
                        ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.b) this.f33427h.a()).a(com.google.android.libraries.navigation.internal.kd.q.f27562o)).a(((com.google.android.libraries.navigation.internal.ps.bp) bhVar.get()).a());
                    } catch (InterruptedException | ExecutionException unused) {
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ps.x
    public final void e() {
        bl blVarL;
        if (!((com.google.android.libraries.navigation.internal.nv.d) ((com.google.android.libraries.navigation.internal.nv.p) this.f33424e.a()).b()).f29557c || (blVarL = l(this.f33429j.get())) == null) {
            return;
        }
        blVarL.f33411g = m();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    @Override // com.google.android.libraries.navigation.internal.ps.x
    public final void f() {
        bl blVar;
        fu fuVarN;
        int iN;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GlobalStyleTablesImpl.onParametersChanged");
        try {
            this.A.set(0L);
            final com.google.android.libraries.navigation.internal.acg.d dVar = ((com.google.android.libraries.navigation.internal.nv.p) this.f33424e.a()).f().f12562d;
            if (dVar == null) {
                dVar = com.google.android.libraries.navigation.internal.acg.d.f12803a;
            }
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("GlobalStyleTablesImpl.updateFromLatestEpochResources");
            try {
                int i7 = dVar.f12805b;
                if (i7 > 0) {
                    boolean z6 = this.f33429j.getAndSet(i7) != i7;
                    if (z6) {
                        blVar = null;
                    } else {
                        bl blVarL = l(i7);
                        if (blVarL != null) {
                            int i8 = blVarL.f33409e;
                            if (dVar.G()) {
                                iN = dVar.n();
                            } else {
                                iN = dVar.ak;
                                if (iN == 0) {
                                    iN = dVar.n();
                                    dVar.ak = iN;
                                }
                            }
                            if (i8 != iN) {
                                blVar = blVarL;
                                z6 = true;
                            } else {
                                blVar = blVarL;
                                z6 = false;
                            }
                        } else {
                            blVar = blVarL;
                            z6 = true;
                        }
                    }
                    if (z6) {
                        final int i9 = dVar.f12805b;
                        blVar = new bl(dVar);
                        this.f33423c.put(Integer.valueOf(i9), blVar);
                        this.f33428i.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.bj
                            @Override // java.lang.Runnable
                            public final void run() {
                                bi biVar = (bi) this.f33399a.f33422b.a();
                                com.google.android.libraries.navigation.internal.acg.d dVar2 = dVar;
                                biVar.f33388o = dVar2;
                                int i10 = i9;
                                try {
                                    com.google.android.libraries.navigation.internal.qe.c cVarA = biVar.f33386m.a();
                                    if (cVarA != null) {
                                        byte[] bArrM = dVar2.m();
                                        com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("SqliteDiskStyleTableCache.insertEpochResources");
                                        try {
                                            com.google.android.libraries.navigation.internal.dv.j jVar = (com.google.android.libraries.navigation.internal.dv.j) com.google.android.libraries.navigation.internal.dv.k.f23188a.q();
                                            com.google.android.libraries.navigation.internal.dv.h hVar = (com.google.android.libraries.navigation.internal.dv.h) com.google.android.libraries.navigation.internal.dv.i.f23183a.q();
                                            int i11 = com.google.android.libraries.navigation.internal.dv.m.f23200e;
                                            if (!hVar.f15117b.G()) {
                                                hVar.x();
                                            }
                                            com.google.android.libraries.navigation.internal.dv.i iVar = (com.google.android.libraries.navigation.internal.dv.i) hVar.f15117b;
                                            if (i11 == 0) {
                                                throw null;
                                            }
                                            iVar.f23186c = i11;
                                            iVar.f23185b |= 1;
                                            String strB = com.google.android.libraries.navigation.internal.b.b.b(i10, "ER");
                                            if (!hVar.f15117b.G()) {
                                                hVar.x();
                                            }
                                            com.google.android.libraries.navigation.internal.dv.i iVar2 = (com.google.android.libraries.navigation.internal.dv.i) hVar.f15117b;
                                            iVar2.f23185b |= 2;
                                            iVar2.f23187d = strB;
                                            if (!jVar.f15117b.G()) {
                                                jVar.x();
                                            }
                                            com.google.android.libraries.navigation.internal.dv.k kVar = (com.google.android.libraries.navigation.internal.dv.k) jVar.f15117b;
                                            com.google.android.libraries.navigation.internal.dv.i iVar3 = (com.google.android.libraries.navigation.internal.dv.i) hVar.v();
                                            iVar3.getClass();
                                            kVar.f23191c = iVar3;
                                            kVar.f23190b |= 1;
                                            long epochMilli = ((com.google.android.libraries.geo.mapcore.internal.store.diskcache.n) cVarA).f4268d.g().toEpochMilli() + com.google.android.libraries.geo.mapcore.internal.store.diskcache.n.f4266b;
                                            if (!jVar.f15117b.G()) {
                                                jVar.x();
                                            }
                                            com.google.android.libraries.navigation.internal.adh.bi biVar2 = jVar.f15117b;
                                            com.google.android.libraries.navigation.internal.dv.k kVar2 = (com.google.android.libraries.navigation.internal.dv.k) biVar2;
                                            kVar2.f23190b |= 8;
                                            kVar2.f23193e = epochMilli;
                                            long length = bArrM.length;
                                            if (!biVar2.G()) {
                                                jVar.x();
                                            }
                                            com.google.android.libraries.navigation.internal.dv.k kVar3 = (com.google.android.libraries.navigation.internal.dv.k) jVar.f15117b;
                                            kVar3.f23190b |= 16;
                                            kVar3.f23194f = length;
                                            try {
                                                ((com.google.android.libraries.geo.mapcore.internal.store.diskcache.n) cVarA).f4267c.i((com.google.android.libraries.navigation.internal.dv.k) jVar.v(), bArrM);
                                                if (dVarB3 != null) {
                                                    Trace.endSection();
                                                    return;
                                                }
                                                return;
                                            } catch (IOException unused) {
                                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1203)).p("Failed to insert resource:");
                                                if (dVarB3 != null) {
                                                    Trace.endSection();
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            if (dVarB3 != null) {
                                                try {
                                                    Trace.endSection();
                                                } catch (Throwable th2) {
                                                    th.addSuppressed(th2);
                                                }
                                            }
                                            throw th;
                                        }
                                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1119)).p("Disk cache insertion for epoch resources failed.");
                                    }
                                } catch (IOException unused2) {
                                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1119)).p("Disk cache insertion for epoch resources failed.");
                                }
                            }
                        });
                        synchronized (this.f33430k) {
                            fuVarN = fu.n(this.f33431l);
                        }
                        nj njVarListIterator = fuVarN.listIterator();
                        while (njVarListIterator.hasNext()) {
                            ((com.google.android.libraries.navigation.internal.ps.u) njVarListIterator.next()).aa(i7);
                        }
                    }
                    ArrayList<bk> arrayList = new ArrayList();
                    ArrayList<bk> arrayList2 = new ArrayList();
                    synchronized (this.f33432m) {
                        try {
                            Iterator it = this.f33432m.iterator();
                            while (it.hasNext()) {
                                bk bkVar = (bk) it.next();
                                if (bkVar.f33404c) {
                                    if (bkVar.f33402a.f33412a == i7) {
                                        if (blVar == null) {
                                            blVar = new bl(dVar);
                                        }
                                        bm bmVar = bkVar.f33402a;
                                        bmVar.f33418g = blVar.f33407c;
                                        bmVar.f33419h = blVar.f33408d;
                                        arrayList2.add(bkVar);
                                        bkVar.f33404c = false;
                                    } else {
                                        it.remove();
                                        arrayList.add(bkVar);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    for (bk bkVar2 : arrayList) {
                        this.f33439t++;
                        bkVar2.f33403b.ab(null);
                    }
                    if (!arrayList2.isEmpty()) {
                        if (blVar == null) {
                            blVar = new bl(dVar);
                        }
                        bl blVar2 = blVar;
                        for (bk bkVar3 : arrayList2) {
                            this.f33433n++;
                            n(blVar2, i7);
                            bm bmVar2 = bkVar3.f33402a;
                            o(blVar2, i7, bmVar2.f33413b, blVar2.f33410f, bmVar2.f33414c);
                        }
                    }
                }
                if (dVarB2 != null) {
                    Trace.endSection();
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
            } catch (Throwable th2) {
                if (dVarB2 != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Throwable th4) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
            }
            throw th4;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ps.x
    public final void g(com.google.android.libraries.navigation.internal.ps.u uVar) {
        synchronized (this.f33430k) {
            this.f33431l.remove(uVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ps.x
    public final void h() {
        int i7 = this.f33429j.get();
        bl blVarL = l(i7);
        if (blVarL != null) {
            blVarL.f33411g = m();
            bi biVar = (bi) this.f33422b.a();
            bl blVarL2 = l(i7);
            com.google.android.libraries.navigation.internal.ya.ar.q(blVarL2);
            com.google.android.libraries.navigation.internal.acg.c cVar = blVarL2.f33410f;
            biVar.f33389p.set(true);
            biVar.c(i7, cVar, blVarL);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0122 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.ps.x
    public final boolean i(int i7, com.google.android.libraries.navigation.internal.ps.aq aqVar, String str, com.google.android.libraries.navigation.internal.ps.w wVar) {
        String str2;
        String str3;
        this.f33441v = aqVar;
        int i8 = i7;
        if (i8 == -1) {
            i8 = this.f33429j.get();
        }
        this.f33442w.set(i8);
        bl blVarL = l(i8);
        if (blVarL != null) {
            bl blVarL2 = l(i8);
            if (blVarL2 == null) {
                ((com.google.android.libraries.navigation.internal.ye.h) f33421d.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1123)).u("Legend urls not found (getTableUrl) for epoch = %s, legend = %s", i8, aqVar);
            } else {
                if (blVarL2.f33411g.isEmpty() || !blVarL2.f33411g.containsKey(str)) {
                    blVarL2.f33411g = m();
                }
                if (blVarL2.f33411g.containsKey(str) && ((Map) blVarL2.f33411g.get(str)).containsKey(aqVar)) {
                    str2 = (String) ((Map) blVarL2.f33411g.get(str)).get(aqVar);
                } else {
                    com.google.android.libraries.navigation.internal.nv.t tVarD = ((com.google.android.libraries.navigation.internal.nv.p) this.f33424e.a()).d();
                    if (tVarD.e(str) || Objects.equals(str, "") || blVarL2.f33411g.containsKey(str) || !tVarD.f(aqVar.B)) {
                        str2 = (String) blVarL2.f33405a.get(aqVar);
                    }
                    String str4 = blVarL.f33406b;
                    if (str3 != null && str4 != null) {
                        synchronized (this.f33432m) {
                            this.f33433n++;
                            this.f33432m.add(new bk(new bm(i8, aqVar, str, str3, blVarL.f33407c, blVarL.f33408d), wVar, false));
                        }
                        n(blVarL, i8);
                        o(blVarL, i8, aqVar, blVarL.f33410f, str);
                        return true;
                    }
                }
                str3 = str2;
                String str5 = blVarL.f33406b;
                if (str3 != null) {
                    synchronized (this.f33432m) {
                        this.f33433n++;
                        this.f33432m.add(new bk(new bm(i8, aqVar, str, str3, blVarL.f33407c, blVarL.f33408d), wVar, false));
                        n(blVarL, i8);
                        o(blVarL, i8, aqVar, blVarL.f33410f, str);
                        return true;
                    }
                }
            }
            str3 = null;
            String str6 = blVarL.f33406b;
            if (str3 != null) {
                synchronized (this.f33432m) {
                    this.f33433n++;
                    this.f33432m.add(new bk(new bm(i8, aqVar, str, str3, blVarL.f33407c, blVarL.f33408d), wVar, false));
                    n(blVarL, i8);
                    o(blVarL, i8, aqVar, blVarL.f33410f, str);
                    return true;
                }
            }
        } else if (i8 != -1) {
            aqVar.name();
            this.f33429j.get();
            synchronized (this.f33432m) {
                this.f33434o++;
                this.f33432m.add(new bk(new bm(i8, aqVar, str, null, null, null), wVar, true));
            }
            com.google.android.libraries.navigation.internal.mb.b bVar = this.B;
            AtomicLong atomicLong = this.A;
            long jC = bVar.c();
            long j7 = atomicLong.get();
            if (jC >= this.f33443x + j7) {
                this.f33443x = jC;
                if (this.A.compareAndSet(j7, Math.min(this.f33445z, Math.max(j7 + j7, this.f33444y)))) {
                    this.f33425f.run();
                }
            }
            return true;
        }
        this.f33435p++;
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.az
    public final void j(int i7, com.google.android.libraries.navigation.internal.ps.bb bbVar, String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f33432m) {
            try {
                this.f33437r++;
                Iterator it = this.f33432m.iterator();
                while (it.hasNext()) {
                    bk bkVar = (bk) it.next();
                    bm bmVar = bkVar.f33402a;
                    if (bmVar.f33412a == i7) {
                        if (str == null) {
                            bmVar.f33417f = bbVar;
                        } else {
                            bmVar.f33416e = null;
                            bmVar.f33417f = null;
                            this.f33439t++;
                        }
                        if ((bmVar.f33416e != null && bmVar.f33417f != null) || str != null) {
                            it.remove();
                            arrayList.add(bkVar);
                            this.f33438s++;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            bk bkVar2 = (bk) arrayList.get(i8);
            bkVar2.f33403b.ab(bkVar2.f33402a.a());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bh
    public final void k(int i7, com.google.android.libraries.navigation.internal.ps.aq aqVar, com.google.android.libraries.navigation.internal.ps.bp bpVar, String str, String str2, String str3) {
        int i8;
        String str4;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f33432m) {
            try {
                this.f33436q++;
                Iterator it = this.f33432m.iterator();
                while (true) {
                    i8 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    bk bkVar = (bk) it.next();
                    bm bmVar = bkVar.f33402a;
                    if (bmVar.f33413b == aqVar && bmVar.f33412a == i7) {
                        i8 = 1;
                    }
                    if (((com.google.android.libraries.navigation.internal.nv.d) ((com.google.android.libraries.navigation.internal.nv.p) this.f33424e.a()).b()).f29557c && (str4 = bkVar.f33402a.f33415d) != null) {
                        i8 &= str4.equals(str3) ? 1 : 0;
                    }
                    if (i8 != 0) {
                        if (str == null) {
                            bm bmVar2 = bkVar.f33402a;
                            bmVar2.f33414c = str2;
                            bmVar2.f33416e = bpVar;
                        } else {
                            bm bmVar3 = bkVar.f33402a;
                            bmVar3.f33414c = "";
                            bmVar3.f33416e = null;
                            bmVar3.f33417f = null;
                            this.f33439t++;
                        }
                        bm bmVar4 = bkVar.f33402a;
                        if ((bmVar4.f33416e != null && bmVar4.f33417f != null) || str != null) {
                            it.remove();
                            arrayList.add(bkVar);
                            this.f33438s++;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        while (i8 < size) {
            bk bkVar2 = (bk) arrayList.get(i8);
            bkVar2.f33403b.ab(bkVar2.f33402a.a());
            i8++;
        }
    }
}
