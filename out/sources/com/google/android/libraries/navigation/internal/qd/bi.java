package com.google.android.libraries.navigation.internal.qd;

import androidx.exifinterface.media.ExifInterface;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aef.ls;
import com.google.android.libraries.navigation.internal.yc.hk;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class bi {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33373q = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qd.bi");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f33374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f33375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f33376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f33377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hk f33378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hk f33379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nv.p f33380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gb.k f33381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gb.k f33382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ls f33383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f33384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f33385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final bd f33386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final bg f33387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.acg.d f33388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f33389p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f33390r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f33391s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f33392t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f33393u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gb.k f33394v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Object f33395w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f33396x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f33397y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ze.bl f33398z;

    public bi(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.ze.bl blVar, com.google.android.libraries.navigation.internal.ze.bl blVar2, com.google.android.libraries.navigation.internal.aei.a aVar4, ls lsVar, com.google.android.libraries.navigation.internal.ya.br brVar) {
        com.google.android.libraries.navigation.internal.gb.k kVar = new com.google.android.libraries.navigation.internal.gb.k(lsVar.f17548d);
        this.f33378e = new com.google.android.libraries.navigation.internal.yc.aw();
        this.f33379f = new com.google.android.libraries.navigation.internal.yc.aw();
        this.f33391s = false;
        this.f33392t = true;
        this.f33384k = new Object();
        this.f33395w = new Object();
        this.f33385l = new HashMap();
        this.f33397y = 0;
        this.f33387n = new bg();
        this.f33389p = new AtomicBoolean(false);
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GlobalStyleTablesFetcher");
        try {
            this.f33386m = new bd(this, aVar4);
            this.f33377d = bVar;
            this.f33390r = aVar;
            this.f33374a = aVar2;
            this.f33375b = aVar3;
            this.f33376c = blVar;
            this.f33398z = blVar2;
            int i7 = lsVar.f17548d;
            this.f33393u = i7;
            this.f33381h = new com.google.android.libraries.navigation.internal.gb.k(i7);
            this.f33394v = new com.google.android.libraries.navigation.internal.gb.k(i7 + i7);
            this.f33382i = kVar;
            this.f33383j = lsVar;
            this.f33396x = brVar;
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

    public static com.google.android.libraries.navigation.internal.wo.b m() {
        return com.google.android.libraries.navigation.internal.wo.b.d("");
    }

    static final boolean o(com.google.android.libraries.navigation.internal.ps.aq aqVar, String str, Map map) {
        return !Objects.equals(str, "") && map != null && map.containsKey(str) && ((Map) map.get(str)).containsKey(aqVar);
    }

    private final com.google.android.libraries.navigation.internal.ps.bb q(String str) {
        try {
            com.google.android.libraries.navigation.internal.qe.c cVarA = this.f33386m.a();
            if (cVarA != null) {
                return cVarA.a(str);
            }
        } catch (IOException | OutOfMemoryError unused) {
        }
        return null;
    }

    private final com.google.android.libraries.navigation.internal.ps.bp r(String str) {
        try {
            com.google.android.libraries.navigation.internal.qe.c cVarA = this.f33386m.a();
            if (cVarA != null) {
                return cVarA.b(str);
            }
        } catch (IOException | OutOfMemoryError unused) {
        }
        return null;
    }

    private final void s(int i7, com.google.android.libraries.navigation.internal.acg.c cVar, final bl blVar, com.google.android.libraries.navigation.internal.ps.aq aqVar, String str, String str2) {
        boolean z6 = aqVar.C;
        com.google.android.libraries.navigation.internal.nv.p pVar = this.f33380g;
        if (pVar == null || !((com.google.android.libraries.navigation.internal.nv.d) pVar.b()).f29557c) {
            if (!z6) {
                return;
            }
        } else if (!z6) {
            com.google.android.libraries.navigation.internal.nv.p pVar2 = this.f33380g;
            com.google.android.libraries.navigation.internal.ya.ar.q(pVar2);
            if (!pVar2.d().f29660c.contains(aqVar.B)) {
                return;
            }
        }
        if (j(str, i7, aqVar)) {
            return;
        }
        com.google.android.libraries.navigation.internal.wo.b bVarA = com.google.android.libraries.navigation.internal.wo.b.a(com.google.android.libraries.navigation.internal.wo.b.d("GlobalStyleTables.prefetchNextMissingStyleTable"), m());
        final bz bzVar = new bz(i7, aqVar, str, cVar, str2);
        com.google.android.libraries.navigation.internal.qi.l lVar = (com.google.android.libraries.navigation.internal.qi.l) com.google.android.libraries.navigation.internal.qi.m.f33744a.q();
        if (o(aqVar, str2, blVar.f33411g)) {
            if (!lVar.f15117b.G()) {
                lVar.x();
            }
            com.google.android.libraries.navigation.internal.qi.m.b((com.google.android.libraries.navigation.internal.qi.m) lVar.f15117b);
        }
        b(bzVar.f33473d, bVarA, new bc(this, str, new bf() { // from class: com.google.android.libraries.navigation.internal.qd.ah
            @Override // com.google.android.libraries.navigation.internal.qd.bf
            public final void a(byte[] bArr) {
                this.f33283a.i(bzVar, bArr, blVar);
            }
        }, new be() { // from class: com.google.android.libraries.navigation.internal.qd.ai
            @Override // com.google.android.libraries.navigation.internal.qd.be
            public final void a(String str3) {
                this.f33286a.f(bzVar, blVar, null, str3);
            }
        }, (com.google.android.libraries.navigation.internal.qi.m) lVar.v()), false, (com.google.android.libraries.navigation.internal.qi.m) lVar.v());
    }

    public final void a() {
        this.f33392t = false;
        synchronized (this.f33384k) {
            this.f33381h.j(this.f33393u + 2);
        }
        synchronized (this.f33395w) {
            this.f33382i.j(this.f33393u + 1);
        }
    }

    public final void b(final String str, final com.google.android.libraries.navigation.internal.wo.b bVar, final bc bcVar, boolean z6, com.google.android.libraries.navigation.internal.qi.m mVar) {
        synchronized (this.f33385l) {
            try {
                final int i7 = this.f33397y;
                this.f33397y = i7 + 1;
                Integer num = (Integer) this.f33385l.get(str);
                if (num == null || z6) {
                    this.f33385l.put(str, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
                    String[] strArr = com.google.android.libraries.navigation.internal.nk.e.f29327a;
                    Trace.beginAsyncSection(bVar.f38794a, i7);
                    final com.google.android.libraries.navigation.internal.qi.k kVarE = ((com.google.android.libraries.navigation.internal.qh.h) this.f33390r.a()).e(str, null, new com.google.android.libraries.navigation.internal.qi.g() { // from class: com.google.android.libraries.navigation.internal.qd.af
                        @Override // com.google.android.libraries.navigation.internal.qi.g
                        public final void a(com.google.android.libraries.navigation.internal.qi.k kVar) {
                            com.google.android.libraries.navigation.internal.nk.e.e(bVar, i7);
                            bcVar.a(kVar);
                        }
                    }, true, mVar);
                    ((com.google.android.libraries.navigation.internal.kb.i) ((com.google.android.libraries.navigation.internal.kc.b) this.f33375b.a()).a(com.google.android.libraries.navigation.internal.kd.q.f27556i)).a();
                    if (kVarE.o()) {
                        com.google.android.libraries.navigation.internal.nk.e.e(bVar, i7);
                        bcVar.a(kVarE);
                        this.f33387n.f33365d.incrementAndGet();
                    } else {
                        kVarE.g(new ax(this, str));
                        com.google.android.libraries.navigation.internal.io.n.a(this.f33376c.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.ag
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (kVarE.o()) {
                                    return;
                                }
                                String str2 = str;
                                bi biVar = this.f33280a;
                                if (biVar.f33378e.s(str2) || biVar.f33379f.s(str2)) {
                                    ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.b) biVar.f33375b.a()).a(com.google.android.libraries.navigation.internal.kd.q.f27560m)).a(60000L);
                                }
                            }
                        }, 60L, TimeUnit.SECONDS), this.f33376c);
                        this.f33387n.f33364c.incrementAndGet();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void c(int i7, com.google.android.libraries.navigation.internal.acg.c cVar, bl blVar) {
        if (this.f33392t && this.f33389p.get()) {
            synchronized (this.f33385l) {
                try {
                    if (this.f33385l.isEmpty()) {
                        Iterator it = blVar.f33405a.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            s(i7, cVar, blVar, (com.google.android.libraries.navigation.internal.ps.aq) entry.getKey(), (String) entry.getValue(), "");
                        }
                        for (Map.Entry entry2 : blVar.f33411g.entrySet()) {
                            String str = (String) entry2.getKey();
                            for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                                s(i7, cVar, blVar, (com.google.android.libraries.navigation.internal.ps.aq) entry3.getKey(), (String) entry3.getValue(), str);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.libraries.navigation.internal.qd.az, java.lang.Object] */
    protected final void d(by byVar, bl blVar, com.google.android.libraries.navigation.internal.ps.bb bbVar, String str) {
        List<ay> listD;
        synchronized (this.f33379f) {
            listD = this.f33379f.d(byVar.f33473d);
        }
        for (ay ayVar : listD) {
            ayVar.f33346a.j(ayVar.f33347b, bbVar, str);
            this.f33387n.f33370i.incrementAndGet();
        }
        c(byVar.f33474e, blVar.f33410f, blVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void e(by byVar, com.google.android.libraries.navigation.internal.ze.bh bhVar, bl blVar) {
        try {
            d(byVar, blVar, (com.google.android.libraries.navigation.internal.ps.bb) bhVar.get(), null);
        } catch (InterruptedException | ExecutionException e7) {
            d(byVar, blVar, null, e7.toString());
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.libraries.navigation.internal.qd.bh, java.lang.Object] */
    protected final void f(bz bzVar, bl blVar, com.google.android.libraries.navigation.internal.ps.bp bpVar, String str) {
        List<ay> listD;
        synchronized (this.f33378e) {
            listD = this.f33378e.d(bzVar.f33473d);
        }
        for (ay ayVar : listD) {
            ayVar.f33346a.k(ayVar.f33347b, bzVar.f33467b, bpVar, str, bzVar.f33466a, bzVar.f33473d);
            this.f33387n.f33370i.incrementAndGet();
        }
        this.f33391s = true;
        com.google.android.libraries.navigation.internal.acg.c cVar = bzVar.f33468c;
        if (cVar == null) {
            return;
        }
        c(bzVar.f33474e, cVar, blVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(bz bzVar, bl blVar, com.google.android.libraries.navigation.internal.ze.bh bhVar) {
        try {
            f(bzVar, blVar, (com.google.android.libraries.navigation.internal.ps.bp) bhVar.get(), null);
        } catch (InterruptedException | ExecutionException e7) {
            f(bzVar, blVar, null, e7.toString());
        }
    }

    public final void h(final by byVar, final byte[] bArr, bl blVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GlobalStyleTables.processCommonResource");
        try {
            com.google.android.libraries.navigation.internal.ze.by byVar2 = new com.google.android.libraries.navigation.internal.ze.by();
            try {
                synchronized (this.f33395w) {
                    this.f33382i.m(byVar.f33473d, byVar2);
                }
                com.google.android.libraries.navigation.internal.ps.bb bbVarA = com.google.android.libraries.navigation.internal.ps.bb.a(bArr);
                byVar2.d(bbVarA);
                this.f33387n.f33371j.incrementAndGet();
                final com.google.android.libraries.navigation.internal.qe.c cVarA = this.f33386m.a();
                if (cVarA != null) {
                    this.f33398z.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.aq
                        @Override // java.lang.Runnable
                        public final void run() {
                            bi biVar = this.f33318a;
                            com.google.android.libraries.navigation.internal.qe.c cVar = cVarA;
                            by byVar3 = byVar;
                            byte[] bArr2 = bArr;
                            try {
                                String str = byVar3.f33473d;
                                com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("SqliteDiskStyleTableCache.insertCommonStyleData");
                                try {
                                    int length = bArr2.length;
                                    byte[] bArrA = com.google.android.libraries.navigation.internal.qw.k.a(bArr2, length);
                                    com.google.android.libraries.navigation.internal.dv.j jVar = (com.google.android.libraries.navigation.internal.dv.j) com.google.android.libraries.navigation.internal.dv.k.f23188a.q();
                                    com.google.android.libraries.navigation.internal.dv.h hVar = (com.google.android.libraries.navigation.internal.dv.h) com.google.android.libraries.navigation.internal.dv.i.f23183a.q();
                                    int i7 = com.google.android.libraries.navigation.internal.dv.m.f23199d;
                                    if (!hVar.f15117b.G()) {
                                        hVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.adh.bi biVar2 = hVar.f15117b;
                                    com.google.android.libraries.navigation.internal.dv.i iVar = (com.google.android.libraries.navigation.internal.dv.i) biVar2;
                                    if (i7 == 0) {
                                        throw null;
                                    }
                                    iVar.f23186c = i7;
                                    iVar.f23185b |= 1;
                                    if (!biVar2.G()) {
                                        hVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.dv.i iVar2 = (com.google.android.libraries.navigation.internal.dv.i) hVar.f15117b;
                                    str.getClass();
                                    iVar2.f23185b |= 2;
                                    iVar2.f23187d = str;
                                    if (!jVar.f15117b.G()) {
                                        jVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.dv.k kVar = (com.google.android.libraries.navigation.internal.dv.k) jVar.f15117b;
                                    com.google.android.libraries.navigation.internal.dv.i iVar3 = (com.google.android.libraries.navigation.internal.dv.i) hVar.v();
                                    iVar3.getClass();
                                    kVar.f23191c = iVar3;
                                    kVar.f23190b |= 1;
                                    long epochMilli = ((com.google.android.libraries.geo.mapcore.internal.store.diskcache.n) cVar).f4268d.g().toEpochMilli() + com.google.android.libraries.geo.mapcore.internal.store.diskcache.n.f4266b;
                                    if (!jVar.f15117b.G()) {
                                        jVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.adh.bi biVar3 = jVar.f15117b;
                                    com.google.android.libraries.navigation.internal.dv.k kVar2 = (com.google.android.libraries.navigation.internal.dv.k) biVar3;
                                    kVar2.f23190b |= 8;
                                    kVar2.f23193e = epochMilli;
                                    long j7 = length;
                                    if (!biVar3.G()) {
                                        jVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.dv.k kVar3 = (com.google.android.libraries.navigation.internal.dv.k) jVar.f15117b;
                                    kVar3.f23190b |= 16;
                                    kVar3.f23194f = j7;
                                    try {
                                        ((com.google.android.libraries.geo.mapcore.internal.store.diskcache.n) cVar).f4267c.i((com.google.android.libraries.navigation.internal.dv.k) jVar.v(), bArrA);
                                        if (dVarB2 != null) {
                                            Trace.endSection();
                                            return;
                                        }
                                        return;
                                    } catch (IOException unused) {
                                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1202)).p("Failed to insert resource:");
                                        if (dVarB2 != null) {
                                            Trace.endSection();
                                        }
                                        biVar.a();
                                        return;
                                    }
                                } catch (Throwable th) {
                                    if (dVarB2 != null) {
                                        try {
                                            Trace.endSection();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException unused2) {
                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1114)).p("Disk cache insertion for style data failed.");
                            }
                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1114)).p("Disk cache insertion for style data failed.");
                        }
                    });
                } else {
                    a();
                }
                synchronized (this.f33385l) {
                    this.f33385l.remove(byVar.f33473d);
                }
                d(byVar, blVar, bbVarA, null);
            } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1117)).p("InvalidProtocolBufferException processing common resource");
                synchronized (this.f33385l) {
                    this.f33385l.remove(byVar.f33473d);
                    synchronized (this.f33395w) {
                        try {
                            if (((com.google.android.libraries.navigation.internal.ze.bh) this.f33382i.f(byVar.f33473d)) == byVar2) {
                            }
                            byVar2.an(e7);
                            this.f33387n.f33372k.incrementAndGet();
                            d(byVar, blVar, null, "Parse Error " + e7.getMessage());
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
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

    protected final void i(final bz bzVar, final byte[] bArr, final bl blVar) {
        final boolean zS;
        com.google.android.libraries.navigation.internal.ps.an anVar;
        com.google.android.libraries.navigation.internal.nk.d dVarA = com.google.android.libraries.navigation.internal.nk.e.a(new com.google.android.libraries.navigation.internal.nk.c() { // from class: com.google.android.libraries.navigation.internal.qd.am
            @Override // com.google.android.libraries.navigation.internal.nk.c
            public final com.google.android.libraries.navigation.internal.wo.b a() {
                return com.google.android.libraries.navigation.internal.wo.b.a(com.google.android.libraries.navigation.internal.wo.b.d("GlobalStyleTables.processLegendResource "), bi.m());
            }
        });
        try {
            final com.google.android.libraries.navigation.internal.acg.c cVar = bzVar.f33468c;
            synchronized (this.f33378e) {
                zS = this.f33378e.s(bzVar.f33473d);
            }
            if (zS) {
                com.google.android.libraries.navigation.internal.ze.by byVar = new com.google.android.libraries.navigation.internal.ze.by();
                try {
                    synchronized (this.f33384k) {
                        this.f33381h.m(bzVar.f33473d, byVar);
                    }
                    com.google.android.libraries.navigation.internal.ps.an anVarI = com.google.android.libraries.navigation.internal.ps.bp.i(bArr, bzVar.f33468c, this.f33383j);
                    byVar.d(anVarI);
                    this.f33387n.f33371j.incrementAndGet();
                    this.f33394v.m(bzVar.f33473d, "network");
                    anVar = anVarI;
                } catch (IOException e7) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1118)).p("IOException processing legend resource");
                    com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f33375b.a()).a(com.google.android.libraries.navigation.internal.kd.q.f27561n);
                    int i7 = com.google.android.libraries.navigation.internal.kd.n.f27526d;
                    int i8 = i7 - 1;
                    if (i7 == 0) {
                        throw null;
                    }
                    jVar.b(i8);
                    synchronized (this.f33385l) {
                        this.f33385l.remove(bzVar.f33473d);
                        synchronized (this.f33384k) {
                            try {
                                if (((com.google.android.libraries.navigation.internal.ze.bh) this.f33381h.f(bzVar.f33473d)) == byVar) {
                                }
                                byVar.an(e7);
                                this.f33387n.f33372k.incrementAndGet();
                                f(bzVar, blVar, null, "Parse Error " + e7.getMessage());
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            } else {
                anVar = null;
            }
            final com.google.android.libraries.navigation.internal.qe.c cVarA = this.f33386m.a();
            if (cVarA == null) {
                a();
                synchronized (this.f33385l) {
                    this.f33385l.remove(bzVar.f33473d);
                }
                f(bzVar, blVar, anVar, null);
            } else {
                this.f33398z.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.ao
                    /* JADX WARN: Code duplicated, block: B:10:0x0037 A[Catch: IOException -> 0x0139, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0139, blocks: (B:3:0x000c, B:10:0x0037, B:45:0x0127, B:40:0x0110, B:55:0x0138, B:54:0x0135, B:50:0x012f, B:4:0x0014, B:8:0x0020, B:17:0x0048, B:19:0x0067, B:20:0x006a, B:22:0x0071, B:24:0x007e, B:25:0x0081, B:27:0x0097, B:28:0x009a, B:30:0x00c6, B:31:0x00c9, B:33:0x00dc, B:34:0x00df, B:36:0x00f2, B:37:0x00f5, B:38:0x0107, B:42:0x0114, B:48:0x012c), top: B:73:0x000c, inners: #1, #4 }] */
                    /* JADX WARN: Code duplicated, block: B:58:0x014f  */
                    /* JADX WARN: Code duplicated, block: B:61:0x0156  */
                    /* JADX WARN: Code duplicated, block: B:70:0x016b A[RETURN] */
                    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
                    /* JADX WARN: Code duplicated, block: B:78:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.libraries.navigation.internal.kb.j jVar2;
                        int i9;
                        int i10;
                        String str;
                        bi biVar = this.f33308a;
                        com.google.android.libraries.navigation.internal.qe.c cVar2 = cVarA;
                        bz bzVar2 = bzVar;
                        byte[] bArr2 = bArr;
                        com.google.android.libraries.navigation.internal.acg.c cVar3 = cVar;
                        try {
                            String str2 = bzVar2.f33473d;
                            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("SqliteDiskStyleTableCache.insertStyleEntryTable");
                            try {
                                int iOrdinal = cVar3.ordinal();
                                if (iOrdinal == 0) {
                                    str = "1";
                                } else {
                                    if (iOrdinal != 1) {
                                        if (iOrdinal != 2) {
                                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.geo.mapcore.internal.store.diskcache.n.f4265a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1204)).s("Unsupported style table format %s", cVar3);
                                            if (dVarB != null) {
                                                Trace.endSection();
                                            }
                                        } else {
                                            str = ExifInterface.GPS_MEASUREMENT_3D;
                                        }
                                        biVar.a();
                                        if (zS) {
                                        }
                                        synchronized (biVar.f33385l) {
                                            biVar.f33385l.remove(bzVar2.f33473d);
                                        }
                                        biVar.f(bzVar2, blVar, null, null);
                                    }
                                    str = "2";
                                }
                                int length = bArr2.length;
                                byte[] bArrA = com.google.android.libraries.navigation.internal.qw.k.a(bArr2, length);
                                com.google.android.libraries.navigation.internal.dv.j jVar3 = (com.google.android.libraries.navigation.internal.dv.j) com.google.android.libraries.navigation.internal.dv.k.f23188a.q();
                                com.google.android.libraries.navigation.internal.dv.h hVar = (com.google.android.libraries.navigation.internal.dv.h) com.google.android.libraries.navigation.internal.dv.i.f23183a.q();
                                int i11 = com.google.android.libraries.navigation.internal.dv.m.f23197b;
                                if (!hVar.f15117b.G()) {
                                    hVar.x();
                                }
                                com.google.android.libraries.navigation.internal.adh.bi biVar2 = hVar.f15117b;
                                com.google.android.libraries.navigation.internal.dv.i iVar = (com.google.android.libraries.navigation.internal.dv.i) biVar2;
                                if (i11 == 0) {
                                    throw null;
                                }
                                iVar.f23186c = i11;
                                iVar.f23185b |= 1;
                                if (!biVar2.G()) {
                                    hVar.x();
                                }
                                com.google.android.libraries.navigation.internal.dv.i iVar2 = (com.google.android.libraries.navigation.internal.dv.i) hVar.f15117b;
                                str2.getClass();
                                iVar2.f23185b |= 2;
                                iVar2.f23187d = str2;
                                if (!jVar3.f15117b.G()) {
                                    jVar3.x();
                                }
                                com.google.android.libraries.navigation.internal.dv.k kVar = (com.google.android.libraries.navigation.internal.dv.k) jVar3.f15117b;
                                com.google.android.libraries.navigation.internal.dv.i iVar3 = (com.google.android.libraries.navigation.internal.dv.i) hVar.v();
                                iVar3.getClass();
                                kVar.f23191c = iVar3;
                                kVar.f23190b |= 1;
                                long epochMilli = ((com.google.android.libraries.geo.mapcore.internal.store.diskcache.n) cVar2).f4268d.g().toEpochMilli() + com.google.android.libraries.geo.mapcore.internal.store.diskcache.n.f4266b;
                                if (!jVar3.f15117b.G()) {
                                    jVar3.x();
                                }
                                com.google.android.libraries.navigation.internal.adh.bi biVar3 = jVar3.f15117b;
                                com.google.android.libraries.navigation.internal.dv.k kVar2 = (com.google.android.libraries.navigation.internal.dv.k) biVar3;
                                kVar2.f23190b |= 8;
                                kVar2.f23193e = epochMilli;
                                if (!biVar3.G()) {
                                    jVar3.x();
                                }
                                com.google.android.libraries.navigation.internal.adh.bi biVar4 = jVar3.f15117b;
                                com.google.android.libraries.navigation.internal.dv.k kVar3 = (com.google.android.libraries.navigation.internal.dv.k) biVar4;
                                kVar3.f23190b = 2 | kVar3.f23190b;
                                kVar3.f23192d = str;
                                long j7 = length;
                                if (!biVar4.G()) {
                                    jVar3.x();
                                }
                                com.google.android.libraries.navigation.internal.dv.k kVar4 = (com.google.android.libraries.navigation.internal.dv.k) jVar3.f15117b;
                                kVar4.f23190b |= 16;
                                kVar4.f23194f = j7;
                                try {
                                    ((com.google.android.libraries.geo.mapcore.internal.store.diskcache.n) cVar2).f4267c.i((com.google.android.libraries.navigation.internal.dv.k) jVar3.v(), bArrA);
                                    if (dVarB != null) {
                                        Trace.endSection();
                                    }
                                } catch (IOException unused) {
                                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1205)).p("Failed to insert resource:");
                                    if (dVarB != null) {
                                        Trace.endSection();
                                    }
                                    biVar.a();
                                }
                                if (zS) {
                                    synchronized (biVar.f33385l) {
                                        biVar.f33385l.remove(bzVar2.f33473d);
                                        biVar.f(bzVar2, blVar, null, null);
                                    }
                                }
                            } catch (Throwable th2) {
                                if (dVarB == null) {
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
                        } catch (IOException unused2) {
                            jVar2 = (com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) biVar.f33375b.a()).a(com.google.android.libraries.navigation.internal.kd.q.f27561n);
                            i9 = com.google.android.libraries.navigation.internal.kd.n.f27523a;
                            i10 = i9 - 1;
                            if (i9 != 0) {
                                throw null;
                            }
                            jVar2.b(i10);
                        }
                        jVar2 = (com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) biVar.f33375b.a()).a(com.google.android.libraries.navigation.internal.kd.q.f27561n);
                        i9 = com.google.android.libraries.navigation.internal.kd.n.f27523a;
                        i10 = i9 - 1;
                        if (i9 != 0) {
                            throw null;
                        }
                        jVar2.b(i10);
                        if (zS) {
                            synchronized (biVar.f33385l) {
                                biVar.f33385l.remove(bzVar2.f33473d);
                                biVar.f(bzVar2, blVar, null, null);
                            }
                        }
                    }
                });
                if (zS) {
                    synchronized (this.f33385l) {
                        this.f33385l.remove(bzVar.f33473d);
                    }
                    f(bzVar, blVar, anVar, null);
                }
            }
            if (dVarA != null) {
                Trace.endSection();
            }
        } catch (Throwable th2) {
            if (dVarA == null) {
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
    }

    public final boolean j(String str, int i7, com.google.android.libraries.navigation.internal.ps.aq aqVar) {
        if (((com.google.android.libraries.navigation.internal.ze.bh) this.f33381h.e(str)) != null) {
            return true;
        }
        com.google.android.libraries.navigation.internal.qe.c cVarA = this.f33386m.a();
        if (cVarA != null) {
            try {
                com.google.android.libraries.geo.mapcore.internal.store.diskcache.g gVar = ((com.google.android.libraries.geo.mapcore.internal.store.diskcache.n) cVarA).f4267c;
                com.google.android.libraries.navigation.internal.dv.h hVar = (com.google.android.libraries.navigation.internal.dv.h) com.google.android.libraries.navigation.internal.dv.i.f23183a.q();
                int i8 = com.google.android.libraries.navigation.internal.dv.m.f23197b;
                if (!hVar.f15117b.G()) {
                    hVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar = hVar.f15117b;
                com.google.android.libraries.navigation.internal.dv.i iVar = (com.google.android.libraries.navigation.internal.dv.i) biVar;
                if (i8 == 0) {
                    throw null;
                }
                iVar.f23186c = i8;
                iVar.f23185b |= 1;
                if (!biVar.G()) {
                    hVar.x();
                }
                com.google.android.libraries.navigation.internal.dv.i iVar2 = (com.google.android.libraries.navigation.internal.dv.i) hVar.f15117b;
                str.getClass();
                iVar2.f23185b |= 2;
                iVar2.f23187d = str;
                if (gVar.n((com.google.android.libraries.navigation.internal.dv.i) hVar.v())) {
                    return true;
                }
            } catch (IOException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1201)).s("Failed to check for style table %s", str);
            }
        }
        ((com.google.android.libraries.navigation.internal.qh.f) this.f33374a.a()).b(str, Integer.valueOf(i7), aqVar);
        return false;
    }

    public final boolean k(final String str, final com.google.android.libraries.navigation.internal.qi.m mVar, final bc bcVar) {
        boolean zS;
        boolean zS2;
        synchronized (this.f33378e) {
            zS = this.f33378e.s(str);
        }
        if (!zS) {
            synchronized (this.f33379f) {
                zS2 = this.f33379f.s(str);
            }
            if (!zS2) {
                return false;
            }
        }
        synchronized (this.f33385l) {
            try {
                Integer num = (Integer) this.f33385l.get(str);
                if (num == null) {
                    return false;
                }
                if (num.intValue() > ((Integer) this.f33396x.a()).intValue()) {
                    return false;
                }
                com.google.android.libraries.navigation.internal.io.n.a(this.f33376c.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.au
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f33332a.b(str, com.google.android.libraries.navigation.internal.wo.b.d("GlobalStyleTablesFetcher.scheduleRetryIfNecessary"), bcVar, true, mVar);
                    }
                }, Math.min(1 << (num.intValue() - 1), 20), TimeUnit.SECONDS), this.f33376c);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final com.google.android.libraries.navigation.internal.ze.bh l(String str) {
        com.google.android.libraries.navigation.internal.ps.bb bbVarQ;
        com.google.android.libraries.navigation.internal.ze.bh bhVar = (com.google.android.libraries.navigation.internal.ze.bh) this.f33382i.f(str);
        if (bhVar != null) {
            return bhVar;
        }
        synchronized (this.f33395w) {
            try {
                com.google.android.libraries.navigation.internal.ze.bh bhVar2 = (com.google.android.libraries.navigation.internal.ze.bh) this.f33382i.f(str);
                if (bhVar2 != null) {
                    return bhVar2;
                }
                com.google.android.libraries.navigation.internal.ze.by byVar = new com.google.android.libraries.navigation.internal.ze.by();
                this.f33382i.m(str, byVar);
                try {
                    try {
                        com.google.android.libraries.navigation.internal.qe.c cVarA = this.f33386m.a();
                        bbVarQ = cVarA != null ? cVarA.a(str) : null;
                        if (bbVarQ != null) {
                            try {
                                this.f33387n.f33362a.incrementAndGet();
                                this.f33394v.m(str, "disk");
                            } catch (IOException unused) {
                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1106)).p("IOException reading style table from disk cache");
                            }
                        }
                    } catch (IOException unused2) {
                        bbVarQ = null;
                    }
                } catch (OutOfMemoryError unused3) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1107)).p("OOM caught while getting style table. Recovering.");
                    synchronized (this.f33395w) {
                        this.f33382i.k();
                        this.f33382i.m(str, byVar);
                        bbVarQ = q(str);
                    }
                }
                if (bbVarQ == null) {
                    try {
                        ((com.google.android.libraries.navigation.internal.qh.f) this.f33374a.a()).c(str);
                    } catch (IOException unused4) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1105)).p("IOException parsing offline paint resource");
                    }
                }
                if (bbVarQ != null) {
                    byVar.d(bbVarQ);
                    this.f33387n.f33371j.incrementAndGet();
                    return byVar;
                }
                synchronized (this.f33395w) {
                }
                byVar.an(new IOException("isCommonStyleDataAvailable returned true but data is unavailable"));
                this.f33387n.f33372k.incrementAndGet();
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final com.google.android.libraries.navigation.internal.ze.bh n(String str, final com.google.android.libraries.navigation.internal.ps.aq aqVar) {
        com.google.android.libraries.navigation.internal.ps.bp bpVarR;
        com.google.android.libraries.navigation.internal.ze.bh bhVar;
        com.google.android.libraries.navigation.internal.ze.bh bhVar2 = (com.google.android.libraries.navigation.internal.ze.bh) this.f33381h.f(str);
        if (bhVar2 != null) {
            return bhVar2;
        }
        com.google.android.libraries.navigation.internal.nk.d dVarA = com.google.android.libraries.navigation.internal.nk.e.a(new com.google.android.libraries.navigation.internal.nk.c() { // from class: com.google.android.libraries.navigation.internal.qd.av
            @Override // com.google.android.libraries.navigation.internal.nk.c
            public final com.google.android.libraries.navigation.internal.wo.b a() {
                return com.google.android.libraries.navigation.internal.wo.b.a(com.google.android.libraries.navigation.internal.wo.b.d("GlobalStyleTables.getTable"), bi.m());
            }
        });
        try {
            synchronized (this.f33384k) {
                try {
                    com.google.android.libraries.navigation.internal.ze.bh bhVar3 = (com.google.android.libraries.navigation.internal.ze.bh) this.f33381h.f(str);
                    if (bhVar3 != null) {
                        bhVar = bhVar3;
                    } else {
                        com.google.android.libraries.navigation.internal.ze.by byVar = new com.google.android.libraries.navigation.internal.ze.by();
                        this.f33381h.m(str, byVar);
                        try {
                            try {
                                com.google.android.libraries.navigation.internal.qe.c cVarA = this.f33386m.a();
                                bpVarR = cVarA != null ? cVarA.b(str) : null;
                                if (bpVarR != null) {
                                    try {
                                        this.f33387n.f33362a.incrementAndGet();
                                        this.f33394v.m(str, "disk");
                                    } catch (IOException unused) {
                                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1110)).p("IOException reading style table from disk cache");
                                        com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f33375b.a()).a(com.google.android.libraries.navigation.internal.kd.q.f27561n);
                                        int i7 = com.google.android.libraries.navigation.internal.kd.n.f27524b;
                                        int i8 = i7 - 1;
                                        if (i7 == 0) {
                                            throw null;
                                        }
                                        jVar.b(i8);
                                    }
                                }
                            } catch (IOException unused2) {
                                bpVarR = null;
                            }
                        } catch (OutOfMemoryError unused3) {
                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1111)).p("OOM caught while getting style table. Recovering.");
                            synchronized (this.f33384k) {
                                this.f33381h.k();
                                this.f33381h.m(str, byVar);
                                bpVarR = r(str);
                            }
                        }
                        if (bpVarR == null) {
                            try {
                                ((com.google.android.libraries.navigation.internal.qh.f) this.f33374a.a()).c(str);
                            } catch (IOException unused4) {
                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1109)).p("IOException parsing style table from offline paint resources");
                                com.google.android.libraries.navigation.internal.kb.j jVar2 = (com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f33375b.a()).a(com.google.android.libraries.navigation.internal.kd.q.f27561n);
                                int i9 = com.google.android.libraries.navigation.internal.kd.n.f27526d;
                                int i10 = i9 - 1;
                                if (i9 == 0) {
                                    throw null;
                                }
                                jVar2.b(i10);
                            }
                        }
                        if (bpVarR == null) {
                            synchronized (this.f33384k) {
                            }
                            byVar.an(new IOException("isTableAvailable returned true but table is unavailable"));
                            this.f33387n.f33372k.incrementAndGet();
                            if (dVarA != null) {
                                Trace.endSection();
                            }
                            return null;
                        }
                        byVar.d(bpVarR);
                        this.f33387n.f33371j.incrementAndGet();
                        bhVar = byVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (dVarA != null) {
                Trace.endSection();
            }
            return bhVar;
        } catch (Throwable th2) {
            if (dVarA != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    final int p(final bl blVar, final int i7, final com.google.android.libraries.navigation.internal.acg.c cVar, final com.google.android.libraries.navigation.internal.ps.aq aqVar, bh bhVar, String str) {
        String str2;
        int i8 = com.google.android.libraries.navigation.internal.yw.n.f42100a;
        final com.google.android.libraries.navigation.internal.wo.b bVarA = com.google.android.libraries.navigation.internal.wo.b.a(com.google.android.libraries.navigation.internal.wo.b.d("GlobalStyleTables.fetchStyleTables"), m());
        com.google.android.libraries.navigation.internal.qi.l lVar = (com.google.android.libraries.navigation.internal.qi.l) com.google.android.libraries.navigation.internal.qi.m.f33744a.q();
        if (o(aqVar, str, blVar.f33411g)) {
            if (!lVar.f15117b.G()) {
                lVar.x();
            }
            com.google.android.libraries.navigation.internal.qi.m.b((com.google.android.libraries.navigation.internal.qi.m) lVar.f15117b);
        }
        final com.google.android.libraries.navigation.internal.qi.m mVar = (com.google.android.libraries.navigation.internal.qi.m) lVar.v();
        if (blVar.f33411g.containsKey(str) && ((Map) blVar.f33411g.get(str)).containsKey(aqVar)) {
            str2 = (String) ((Map) blVar.f33411g.get(str)).get(aqVar);
        } else {
            com.google.android.libraries.navigation.internal.nv.p pVar = this.f33380g;
            com.google.android.libraries.navigation.internal.ya.ar.q(pVar);
            com.google.android.libraries.navigation.internal.nv.t tVarD = pVar.d();
            str2 = (tVarD.e(str) || Objects.equals(str, "") || blVar.f33411g.containsKey(str) || !tVarD.f(aqVar.B)) ? (String) blVar.f33405a.get(aqVar) : null;
        }
        final String str3 = str2;
        if (str3 == null) {
            this.f33387n.f33369h.incrementAndGet();
            return i8;
        }
        this.f33387n.f33368g.incrementAndGet();
        synchronized (this.f33378e) {
            this.f33378e.t(str3, new ay(bhVar, i7));
        }
        final bz bzVar = new bz(i7, aqVar, str3, cVar, str);
        if (j(str3, i7, aqVar)) {
            this.f33376c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.aj
                @Override // java.lang.Runnable
                public final void run() {
                    final bi biVar = this.f33289a;
                    final bz bzVar2 = bzVar;
                    String str4 = str3;
                    final bl blVar2 = blVar;
                    final com.google.android.libraries.navigation.internal.ze.bh bhVarN = biVar.n(str4, aqVar);
                    if (bhVarN == null) {
                        com.google.android.libraries.navigation.internal.qi.m mVar2 = mVar;
                        biVar.b(bzVar2.f33473d, bVarA, new bc(biVar, str4, new bf() { // from class: com.google.android.libraries.navigation.internal.qd.as
                            @Override // com.google.android.libraries.navigation.internal.qd.bf
                            public final void a(byte[] bArr) {
                                biVar.i(bzVar2, bArr, blVar2);
                            }
                        }, new be() { // from class: com.google.android.libraries.navigation.internal.qd.at
                            @Override // com.google.android.libraries.navigation.internal.qd.be
                            public final void a(String str5) {
                                biVar.f(bzVar2, blVar2, null, str5);
                            }
                        }, mVar2), false, mVar2);
                    } else if (bhVarN.isDone()) {
                        biVar.g(bzVar2, blVar2, bhVarN);
                    } else {
                        bhVarN.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.ar
                            @Override // java.lang.Runnable
                            public final void run() {
                                biVar.g(bzVar2, blVar2, bhVarN);
                            }
                        }, biVar.f33376c);
                    }
                }
            });
            return com.google.android.libraries.navigation.internal.yw.n.f42101b;
        }
        b(bzVar.f33473d, bVarA, new bc(this, str3, new bf() { // from class: com.google.android.libraries.navigation.internal.qd.ak
            @Override // com.google.android.libraries.navigation.internal.qd.bf
            public final void a(byte[] bArr) {
                this.f33298a.i(bzVar, bArr, blVar);
            }
        }, new be() { // from class: com.google.android.libraries.navigation.internal.qd.al
            @Override // com.google.android.libraries.navigation.internal.qd.be
            public final void a(String str4) {
                this.f33301a.f(bzVar, blVar, null, str4);
            }
        }, mVar), false, mVar);
        return this.f33391s ? com.google.android.libraries.navigation.internal.yw.n.f42102c : com.google.android.libraries.navigation.internal.yw.n.f42103d;
    }
}
