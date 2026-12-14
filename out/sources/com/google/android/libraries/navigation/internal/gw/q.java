package com.google.android.libraries.navigation.internal.gw;

import android.accounts.Account;
import com.google.android.libraries.navigation.internal.abd.dd;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.ig.bf;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.google.android.libraries.navigation.internal.ze.by;
import j$.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
final class q implements com.google.android.libraries.navigation.internal.gs.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Duration f25374a = Duration.ofSeconds(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f25375o = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f25376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bl f25377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f25378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.a f25379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final af f25380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f25381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final bh f25382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicLong f25383i = new AtomicLong(-1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AtomicLong f25384j = new AtomicLong(-1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.gt.e f25385k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public cy f25386l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dq.c f25387m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f25388n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gc.d f25389p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final er f25391r;

    public q(com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.kc.a aVar3, com.google.android.libraries.navigation.internal.mb.b bVar, af afVar, com.google.android.libraries.navigation.internal.hl.v vVar, bl blVar, com.google.android.libraries.navigation.internal.gc.d dVar, er erVar, com.google.android.libraries.navigation.internal.dq.c cVar, com.google.android.libraries.navigation.internal.ya.an anVar, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f25376b = aVar;
        this.f25378d = aVar2;
        this.f25379e = aVar3;
        this.f25381g = bVar;
        this.f25380f = afVar;
        this.f25377c = blVar;
        this.f25389p = dVar;
        this.f25382h = com.google.android.libraries.navigation.internal.ze.ax.h(vVar.f25948g.f25930a);
        this.f25391r = erVar;
        this.f25387m = cVar;
        this.f25388n = anVar;
        this.f25390q = aVar4;
    }

    private static void g(bh bhVar, com.google.android.libraries.navigation.internal.ze.as asVar, Executor executor) {
        if (executor != null) {
            com.google.android.libraries.navigation.internal.xw.c.c(bhVar, asVar, executor);
        }
    }

    private static void h(Throwable th) {
        if (!(th instanceof RuntimeException) || (th instanceof CancellationException)) {
            if (th.getCause() != null) {
                h(th.getCause());
            }
        } else {
            if (!(th.getCause() instanceof SecurityException)) {
                throw ((RuntimeException) th);
            }
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 564)).p("SecurityException that may be caused by b/29868674 ");
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gs.d
    public final com.google.android.libraries.navigation.internal.gs.b a(final cy cyVar, com.google.android.libraries.navigation.internal.gt.e eVar, final com.google.android.libraries.navigation.internal.gs.e eVar2, final Executor executor) {
        com.google.android.libraries.navigation.internal.gt.c cVar = new com.google.android.libraries.navigation.internal.gt.c();
        cVar.f25237a = eVar.f25249a;
        cVar.a(eVar.f25250b);
        cVar.b(eVar.f25251c);
        cVar.f25240d = eVar.f25252d;
        cVar.f25241e = eVar.f25253e;
        cVar.f25242f = eVar.f25254f;
        cVar.f25243g = eVar.f25255g;
        cVar.f25244h = eVar.f25256h;
        cVar.f25246j = eVar.f25258j;
        cVar.f25245i = eVar.f25257i;
        if (((bf) this.f25390q).a().f9334e) {
            this.f25387m.c();
        }
        cVar.f25245i = ((bf) this.f25390q).a().f9335f;
        final com.google.android.libraries.navigation.internal.gt.e eVar3 = new com.google.android.libraries.navigation.internal.gt.e(cVar);
        if (!this.f25389p.e() && eVar3.f25250b.f25092d == 1) {
            com.google.android.libraries.navigation.internal.gs.n nVar = new com.google.android.libraries.navigation.internal.gs.n(this.f25381g);
            nVar.b();
            bh bhVarF = com.google.android.libraries.navigation.internal.ze.ax.f(new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25223k));
            g(bhVarF, new p(this, cyVar, eVar3, eVar2, nVar), executor);
            return new b(bhVarF);
        }
        if (this.f25382h.isDone() || f(cyVar)) {
            return new b(b(cyVar, eVar3, eVar2, executor));
        }
        bh bhVarB = com.google.android.libraries.navigation.internal.xw.c.b(com.google.android.libraries.navigation.internal.ze.ax.h(this.f25382h), new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.gw.j
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) {
                return this.f25339a.b(cyVar, eVar3, eVar2, executor);
            }
        }, this.f25377c);
        com.google.android.libraries.navigation.internal.gs.n nVar2 = new com.google.android.libraries.navigation.internal.gs.n(this.f25381g);
        nVar2.b();
        g(bhVarB, new m(this, cyVar, eVar3, eVar2, nVar2), executor);
        return new b(bhVarB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.libraries.navigation.internal.gw.h] */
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
    public final bh b(final cy cyVar, final com.google.android.libraries.navigation.internal.gt.e eVar, final com.google.android.libraries.navigation.internal.gs.e eVar2, final Executor executor) {
        final com.google.android.libraries.navigation.internal.gy.aj ajVarA = ((com.google.android.libraries.navigation.internal.gy.ak) this.f25378d.a()).a(eVar);
        final com.google.android.libraries.navigation.internal.gs.n nVar = new com.google.android.libraries.navigation.internal.gs.n(this.f25381g);
        if (!this.f25380f.a() || eVar.f25251c.f25105b <= 0) {
            return c(cyVar, ajVarA, eVar, eVar2, executor, nVar);
        }
        final by byVar = new by();
        bh bhVarB = com.google.android.libraries.navigation.internal.xw.c.b(byVar, new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.gw.g
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) {
                return this.f25326a.c(cyVar, ajVarA, eVar, eVar2, executor, nVar);
            }
        }, this.f25377c);
        g(byVar, new n(this, this.f25380f.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.gw.h
            @Override // java.lang.Runnable
            public final void run() {
                byVar.d(Boolean.TRUE);
            }
        }), cyVar, ajVarA, eVar2, nVar), executor);
        return bhVarB;
    }

    public final bh c(final cy cyVar, final com.google.android.libraries.navigation.internal.gy.aj ajVar, final com.google.android.libraries.navigation.internal.gt.e eVar, com.google.android.libraries.navigation.internal.gs.e eVar2, Executor executor, final com.google.android.libraries.navigation.internal.gs.n nVar) {
        com.google.android.libraries.navigation.internal.xv.a aVarB = com.google.android.libraries.navigation.internal.xv.d.b("GmmNetworkImpl.send ", com.google.android.libraries.navigation.internal.ho.a.a(cyVar.getClass()));
        try {
            nVar.b();
            final br supplier = new br() { // from class: com.google.android.libraries.navigation.internal.gw.l
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    com.google.android.libraries.navigation.internal.gz.m mVar;
                    final com.google.android.libraries.navigation.internal.gs.k kVar;
                    bh bhVarH;
                    final q qVar = this.f25347a;
                    com.google.android.libraries.navigation.internal.gz.o oVar = (com.google.android.libraries.navigation.internal.gz.o) qVar.f25376b.a();
                    final com.google.android.libraries.navigation.internal.gt.e eVar3 = eVar;
                    com.google.android.libraries.navigation.internal.go.a aVar = eVar3.f25256h;
                    if (aVar.equals(com.google.android.libraries.navigation.internal.go.a.PAINT)) {
                        mVar = oVar.f25644d;
                    } else if (aVar.equals(com.google.android.libraries.navigation.internal.go.a.NAV_SDK_USAGE_SERVER)) {
                        mVar = oVar.f25645e;
                    } else if (aVar.equals(com.google.android.libraries.navigation.internal.go.a.HTTP)) {
                        mVar = oVar.f25646f;
                    } else if (aVar.equals(com.google.android.libraries.navigation.internal.go.a.MAPS_MOBILE_SDKS)) {
                        mVar = oVar.f25647g;
                    } else {
                        oVar.f25648h.get();
                        if (((ez) oVar.f25641a.a()).containsKey(aVar)) {
                            mVar = (com.google.android.libraries.navigation.internal.gz.m) ((ez) oVar.f25641a.a()).get(aVar);
                        } else {
                            com.google.android.libraries.navigation.internal.gz.j jVar = oVar.f25642b;
                            oVar.f25649i.get();
                            mVar = jVar;
                        }
                    }
                    final cy cyVar2 = cyVar;
                    final com.google.android.libraries.navigation.internal.gy.aj ajVar2 = ajVar;
                    com.google.android.libraries.navigation.internal.gs.n nVar2 = nVar;
                    com.google.android.libraries.navigation.internal.gz.l lVarA = mVar.a(cyVar2, ajVar2, eVar3);
                    synchronized (nVar2) {
                        kVar = new com.google.android.libraries.navigation.internal.gs.k(nVar2.f25209a.size());
                        nVar2.f25209a.add(kVar);
                    }
                    kVar.f25160b = qVar.f25381g.c();
                    kVar.f25183y = com.google.android.libraries.navigation.internal.gs.m.REQUIREMENT_START;
                    com.google.android.libraries.navigation.internal.go.i iVar = eVar3.f25249a;
                    long j7 = qVar.f25383i.get();
                    ArrayList arrayList = new ArrayList();
                    final com.google.android.libraries.navigation.internal.gy.x xVar = ajVar2.f25449a;
                    if (xVar.f25567e.getAndSet(true)) {
                        lVarA = lVarA;
                    } else {
                        xVar.f25564b.b();
                        final com.google.android.libraries.navigation.internal.hb.g gVar = xVar.f25566d;
                        if (!gVar.f25674c.getAndSet(true)) {
                            gVar.f25676e.b();
                            com.google.android.libraries.navigation.internal.ir.e eVar4 = gVar.f25672a;
                            fv fvVar = new fv();
                            fvVar.b(com.google.android.libraries.navigation.internal.gk.r.class, new com.google.android.libraries.navigation.internal.hb.h(com.google.android.libraries.navigation.internal.gk.r.class, gVar, com.google.android.libraries.navigation.internal.io.ap.I));
                            eVar4.c(gVar, fvVar.a());
                            gVar.f25677f.b().l(com.google.android.libraries.navigation.internal.xw.f.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hb.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    gVar.b();
                                }
                            }), gVar.f25673b);
                        }
                        com.google.android.libraries.navigation.internal.ze.ax.h(xVar.f25566d.f25675d).l(com.google.android.libraries.navigation.internal.xw.f.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.gy.w
                            @Override // java.lang.Runnable
                            public final void run() {
                                xVar.f25563a.d(new com.google.android.libraries.navigation.internal.gt.a("NetworkStackReady", Boolean.toString(true)));
                            }
                        }), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                    }
                    arrayList.add(com.google.android.libraries.navigation.internal.ze.ax.h(xVar.f25563a));
                    arrayList.add(ajVar2.f25457i.a());
                    if (ajVar2.f25462n == 0) {
                        arrayList.add(ajVar2.f25454f.a());
                    }
                    ajVar2.f25452d.c();
                    if (iVar.f25084h) {
                        arrayList.add(ajVar2.f25450b.a());
                    }
                    arrayList.add(ajVar2.f25451c.a());
                    if (iVar.f25079c) {
                        arrayList.add(ajVar2.f25452d.a());
                    }
                    if (iVar.f25083g) {
                        arrayList.add(ajVar2.f25455g.a());
                    }
                    int iC = com.google.android.libraries.navigation.internal.go.h.c(iVar.f25086j);
                    if (iC == 0) {
                        iC = com.google.android.libraries.navigation.internal.go.h.f25072a;
                    }
                    if (iC == 0) {
                        throw null;
                    }
                    int i7 = iC - 1;
                    if (i7 == 0 || i7 == 1) {
                        ajVar2.f25458j.a();
                    } else if (i7 == 2) {
                        if (kVar.A > 0 || ajVar2.f25459k.c() - j7 <= ((dd) ajVar2.f25461m.a()).f10182p) {
                            ajVar2.f25458j.a();
                        } else {
                            com.google.android.libraries.navigation.internal.gy.u uVar = ajVar2.f25458j;
                            synchronized (uVar.f25557c) {
                                try {
                                    if (uVar.f25560f.isDone()) {
                                        by byVar = new by();
                                        uVar.f25559e = byVar;
                                        bh bhVarK = com.google.android.libraries.navigation.internal.ze.ax.k(byVar, com.google.android.libraries.navigation.internal.gy.u.f25555a, TimeUnit.MILLISECONDS, uVar.f25558d);
                                        com.google.android.libraries.navigation.internal.ya.aa aaVar = new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.gy.t
                                            @Override // com.google.android.libraries.navigation.internal.ya.aa
                                            public final Object a(Object obj) {
                                                return u.f25556b;
                                            }
                                        };
                                        bl blVar = uVar.f25558d;
                                        uVar.f25560f = com.google.android.libraries.navigation.internal.xt.at.d(com.google.android.libraries.navigation.internal.xt.au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS) ? com.google.android.libraries.navigation.internal.ze.c.h(bhVarK, TimeoutException.class, com.google.android.libraries.navigation.internal.xt.ak.b(aaVar), blVar) : com.google.android.libraries.navigation.internal.ze.c.h(bhVarK, TimeoutException.class, aaVar, blVar);
                                    }
                                    bhVarH = com.google.android.libraries.navigation.internal.ze.ax.h(uVar.f25560f);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            arrayList.add(bhVarH);
                        }
                    }
                    bh bhVarA = com.google.android.libraries.navigation.internal.xw.c.a(com.google.android.libraries.navigation.internal.ze.ax.c(arrayList), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.gy.af
                        @Override // com.google.android.libraries.navigation.internal.ya.aa
                        public final Object a(Object obj) {
                            ai aiVar = new ai();
                            for (com.google.android.libraries.navigation.internal.gt.b bVar : (List) obj) {
                                if (bVar != null) {
                                    aiVar.b(bVar);
                                }
                            }
                            return aiVar;
                        }
                    }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                    if (iVar.f25081e) {
                        final com.google.android.libraries.navigation.internal.gy.ac acVar = ajVar2.f25456h;
                        bhVarA = com.google.android.libraries.navigation.internal.xw.c.b(bhVarA, new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.gy.ah
                            @Override // com.google.android.libraries.navigation.internal.ze.t
                            public final bh a(Object obj) {
                                final ai aiVar = (ai) obj;
                                final com.google.android.libraries.navigation.internal.gs.k kVar2 = kVar;
                                final aj ajVar3 = ajVar2;
                                kVar2.f25176r = ajVar3.f25459k.c();
                                kVar2.f25183y = com.google.android.libraries.navigation.internal.gs.m.LOCATION_REQUIREMENT_START;
                                return com.google.android.libraries.navigation.internal.xw.c.a(acVar.a(), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.gy.ag
                                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                                    public final Object a(Object obj2) {
                                        ai aiVar2 = aiVar;
                                        aiVar2.f25447a = (com.google.android.libraries.navigation.internal.gt.b) obj2;
                                        com.google.android.libraries.navigation.internal.gs.k kVar3 = kVar2;
                                        kVar3.f25177s = ajVar3.f25459k.c();
                                        kVar3.f25183y = com.google.android.libraries.navigation.internal.gs.m.LOCATION_REQUIREMENT_SATISFIED;
                                        return aiVar2;
                                    }
                                }, ajVar3.f25460l);
                            }
                        }, ajVar2.f25460l);
                    } else if (iVar.f25080d) {
                        final com.google.android.libraries.navigation.internal.gy.q qVar2 = ajVar2.f25453e;
                        bhVarA = com.google.android.libraries.navigation.internal.xw.c.b(bhVarA, new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.gy.ah
                            @Override // com.google.android.libraries.navigation.internal.ze.t
                            public final bh a(Object obj) {
                                final ai aiVar = (ai) obj;
                                final com.google.android.libraries.navigation.internal.gs.k kVar2 = kVar;
                                final aj ajVar3 = ajVar2;
                                kVar2.f25176r = ajVar3.f25459k.c();
                                kVar2.f25183y = com.google.android.libraries.navigation.internal.gs.m.LOCATION_REQUIREMENT_START;
                                return com.google.android.libraries.navigation.internal.xw.c.a(qVar2.a(), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.gy.ag
                                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                                    public final Object a(Object obj2) {
                                        ai aiVar2 = aiVar;
                                        aiVar2.f25447a = (com.google.android.libraries.navigation.internal.gt.b) obj2;
                                        com.google.android.libraries.navigation.internal.gs.k kVar3 = kVar2;
                                        kVar3.f25177s = ajVar3.f25459k.c();
                                        kVar3.f25183y = com.google.android.libraries.navigation.internal.gs.m.LOCATION_REQUIREMENT_SATISFIED;
                                        return aiVar2;
                                    }
                                }, ajVar3.f25460l);
                            }
                        }, ajVar2.f25460l);
                    }
                    ajVar2.f25462n++;
                    ajVar2.f25466r.set(true);
                    final com.google.android.libraries.navigation.internal.gz.l lVar = lVarA;
                    return com.google.android.libraries.navigation.internal.ze.ax.k(com.google.android.libraries.navigation.internal.xw.c.b(bhVarA, new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.gw.i
                        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                        /* JADX WARN: Code duplicated, block: B:103:0x01ae  */
                        /* JADX WARN: Code duplicated, block: B:105:0x01b6  */
                        /* JADX WARN: Code duplicated, block: B:108:0x01bc A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:109:0x01be A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:110:0x01c0 A[DONT_INVERT] */
                        /* JADX WARN: Code duplicated, block: B:111:0x01c2  */
                        /* JADX WARN: Code duplicated, block: B:112:0x01c4  */
                        /* JADX WARN: Code duplicated, block: B:114:0x01c8  */
                        /* JADX WARN: Code duplicated, block: B:115:0x01cb  */
                        /* JADX WARN: Code duplicated, block: B:128:0x01f2  */
                        /* JADX WARN: Code duplicated, block: B:156:0x01d5 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:157:0x01d1 A[SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:83:0x0179  */
                        /* JADX WARN: Code duplicated, block: B:85:0x017d  */
                        /* JADX WARN: Code duplicated, block: B:86:0x0180  */
                        /* JADX WARN: Code duplicated, block: B:87:0x0183  */
                        /* JADX WARN: Code duplicated, block: B:88:0x0186  */
                        /* JADX WARN: Code duplicated, block: B:89:0x0189  */
                        /* JADX WARN: Code duplicated, block: B:90:0x018c  */
                        /* JADX WARN: Code duplicated, block: B:91:0x018f  */
                        /* JADX WARN: Code duplicated, block: B:92:0x0192  */
                        /* JADX WARN: Code duplicated, block: B:93:0x0195  */
                        /* JADX WARN: Code duplicated, block: B:94:0x0198  */
                        /* JADX WARN: Code duplicated, block: B:95:0x019b  */
                        /* JADX WARN: Code duplicated, block: B:96:0x019e  */
                        /* JADX WARN: Code duplicated, block: B:97:0x01a1  */
                        /* JADX WARN: Code duplicated, block: B:98:0x01a4  */
                        /* JADX WARN: Code duplicated, block: B:99:0x01a7  */
                        /* JADX WARN: Code restructure failed: missing block: B:100:0x01a9, code lost:
                        
                            r11 = com.google.android.libraries.navigation.internal.acg.an.UNKNOWN;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:101:0x01ab, code lost:
                        
                            if (r10 != r11) goto L156;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:103:0x01ae, code lost:
                        
                            r9 = com.google.android.libraries.navigation.internal.acg.w.a(r9.f12886c);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:104:0x01b4, code lost:
                        
                            if (r9 == 0) goto L105;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:105:0x01b6, code lost:
                        
                            r9 = com.google.android.libraries.navigation.internal.acg.w.f12873a;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:106:0x01b8, code lost:
                        
                            r10 = r9 - 1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:107:0x01ba, code lost:
                        
                            if (r9 == 0) goto L157;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:108:0x01bc, code lost:
                        
                            if (r10 == 1) goto L115;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:109:0x01be, code lost:
                        
                            if (r10 == 5) goto L114;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:110:0x01c0, code lost:
                        
                            if (r10 != 7) goto L111;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:111:0x01c2, code lost:
                        
                            r10 = r11;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:112:0x01c4, code lost:
                        
                            r9 = com.google.android.libraries.navigation.internal.acg.an.GMM_ROAD_GRAPH;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:113:0x01c6, code lost:
                        
                            r10 = r9;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:114:0x01c8, code lost:
                        
                            r9 = com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:115:0x01cb, code lost:
                        
                            r9 = com.google.android.libraries.navigation.internal.acg.an.GMM_SATELLITE;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:119:0x01d2, code lost:
                        
                            throw null;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:45:0x00f4, code lost:
                        
                            if (r10.equals("crisis2") == true) goto L46;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:48:0x00ff, code lost:
                        
                            if (r10.equals("evcs") == true) goto L49;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:51:0x010b, code lost:
                        
                            if (r10.equals("bike") == true) goto L52;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:54:0x0117, code lost:
                        
                            if (r10.equals("area-busyness") == true) goto L55;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:57:0x0122, code lost:
                        
                            if (r10.equals("lore-p13n") == true) goto L58;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:60:0x012c, code lost:
                        
                            if (r10.equals("photopins") == true) goto L61;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:63:0x0136, code lost:
                        
                            if (r10.equals("transit") == true) goto L64;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:66:0x0141, code lost:
                        
                            if (r10.equals(com.umeng.analytics.pro.f.F) == true) goto L67;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:69:0x014b, code lost:
                        
                            if (r10.equals("busyness") == true) goto L70;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:72:0x0155, code lost:
                        
                            if (r10.equals(com.mapbox.api.matching.v5.MapboxMapMatching.IGNORE_RESTRICTIONS) == true) goto L73;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:75:0x0160, code lost:
                        
                            if (r10.equals("buildings") == true) goto L76;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:78:0x016a, code lost:
                        
                            if (r10.equals("lore-rec") == true) goto L79;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:81:0x0174, code lost:
                        
                            if (r10.equals("spotlit") == true) goto L82;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:86:0x0180, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_SPOTLIT;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:87:0x0183, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_RESTRICTIONS;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:88:0x0186, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.MAPS_WAYFINDING;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:89:0x0189, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.EVCS;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:90:0x018c, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_TRANSIT;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:91:0x018f, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BICYCLING_OVERLAY;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:92:0x0192, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_CRISIS_OVERLAY;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:93:0x0195, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_BASEMAP_PERSONALIZATION;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:94:0x0198, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_AREA_BUSYNESS;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:95:0x019b, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_BASEMAP_PHOTOS;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:96:0x019e, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_TRAFFIC_V2;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:97:0x01a1, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_BUILDING_3D;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:98:0x01a4, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_BUSYNESS;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:99:0x01a7, code lost:
                        
                            r10 = com.google.android.libraries.navigation.internal.acg.an.GMM_LOCAL_RECOMMENDATIONS;
                         */
                        /* JADX WARN: Failed to clean up code after switch over string restore
                        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v14 com.google.android.libraries.navigation.internal.acg.an, still in use, count: 3, list:
  (r11v14 com.google.android.libraries.navigation.internal.acg.an) from 0x01ab: IF  (r10v48 com.google.android.libraries.navigation.internal.acg.an) != (r11v14 com.google.android.libraries.navigation.internal.acg.an)  -> B:156:0x01d5 A[HIDDEN, REMOVE] (LINE:428)
  (r11v14 com.google.android.libraries.navigation.internal.acg.an) from 0x01ce: IF  (r10v51 com.google.android.libraries.navigation.internal.acg.an) == (r11v14 com.google.android.libraries.navigation.internal.acg.an)  -> B:161:? A[HIDDEN] (LINE:463)
  (r11v14 com.google.android.libraries.navigation.internal.acg.an) from 0x01c2: MOVE (r10v52 com.google.android.libraries.navigation.internal.acg.an) = (r11v14 com.google.android.libraries.navigation.internal.acg.an) A[REMOVE] (LINE:451)
                        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                        	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
                        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
                        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
                        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
                        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
                        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
                        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
                         */
                        @Override // com.google.android.libraries.navigation.internal.ze.t
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final com.google.android.libraries.navigation.internal.ze.bh a(java.lang.Object r17) {
                            /*
                                Method dump skipped, instruction units count: 674
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.gw.i.a(java.lang.Object):com.google.android.libraries.navigation.internal.ze.bh");
                        }
                    }, qVar.f25377c), eVar3.f25250b.f25093e, TimeUnit.MILLISECONDS, qVar.f25377c);
                }
            };
            if (com.google.android.libraries.navigation.internal.xt.at.d(com.google.android.libraries.navigation.internal.xt.au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS)) {
                com.google.android.libraries.navigation.internal.xt.ak akVar = com.google.android.libraries.navigation.internal.xt.ak.f39350a;
                Intrinsics.j(supplier, "supplier");
                final com.google.android.libraries.navigation.internal.xt.af afVarC = com.google.android.libraries.navigation.internal.xt.j.c();
                supplier = new br() { // from class: com.google.android.libraries.navigation.internal.xt.aj
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        ak akVar2 = ak.f39350a;
                        br supplier2 = supplier;
                        Intrinsics.j(supplier2, "$supplier");
                        af afVar = afVarC;
                        Intrinsics.g(afVar);
                        ae aeVarA = j.a();
                        af afVarE = j.e(aeVarA, afVar);
                        try {
                            Object objA = supplier2.a();
                            j.e(aeVarA, afVarE);
                            return objA;
                        } catch (Throwable th) {
                            try {
                                f.a(th);
                                throw th;
                            } catch (Throwable th2) {
                                j.e(aeVarA, afVarE);
                                throw th2;
                            }
                        }
                    }
                };
            }
            com.google.android.libraries.navigation.internal.go.k kVar = eVar.f25250b;
            com.google.android.libraries.navigation.internal.yr.f fVar = new com.google.android.libraries.navigation.internal.yr.f(new com.google.android.libraries.navigation.internal.yr.c(kVar.f25091c, kVar.f25092d));
            final Account account = ajVar.f25463o;
            final String str = ajVar.f25464p;
            com.google.android.libraries.navigation.internal.ya.as asVar = new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.gw.k
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    Exception exc = (Exception) obj;
                    if (exc == null) {
                        return false;
                    }
                    if (!(exc instanceof com.google.android.libraries.navigation.internal.gs.p)) {
                        return true;
                    }
                    com.google.android.libraries.navigation.internal.gs.o oVar = ((com.google.android.libraries.navigation.internal.gs.p) exc).f25234a;
                    com.google.android.libraries.navigation.internal.gh.j jVar = com.google.android.libraries.navigation.internal.gh.j.PROTOCOL_ERROR_INVALID_CONTENT_TYPE;
                    int iOrdinal = oVar.f25229p.ordinal();
                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                        return false;
                    }
                    if (iOrdinal != 9) {
                        return (iOrdinal == 12 || iOrdinal == 15) ? false : true;
                    }
                    this.f25344a.f25387m.g();
                    return true;
                }
            };
            bl blVar = this.f25377c;
            com.google.android.libraries.navigation.internal.yr.o oVar = new com.google.android.libraries.navigation.internal.yr.o();
            oVar.f40632a = com.google.android.libraries.navigation.internal.ya.an.i(blVar);
            com.google.android.libraries.navigation.internal.yr.q qVarA = oVar.a(supplier, fVar, asVar);
            g(qVarA, new o(this, cyVar, nVar, ajVar, qVarA, eVar2), executor);
            bh bhVarA = aVarB.a(qVarA);
            aVarB.close();
            return bhVarA;
        } catch (Throwable th) {
            try {
                aVarB.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final void d(Throwable th, cy cyVar, com.google.android.libraries.navigation.internal.gy.aj ajVar, int i7, com.google.android.libraries.navigation.internal.gs.e eVar, com.google.android.libraries.navigation.internal.gs.n nVar) {
        com.google.android.libraries.navigation.internal.gs.m mVar;
        h(th);
        nVar.a(this.f25377c);
        ajVar.a();
        com.google.android.libraries.navigation.internal.gs.o oVarB = com.google.android.libraries.navigation.internal.gs.o.b(th);
        if (oVarB.f25230q == null) {
            synchronized (nVar) {
                try {
                    mVar = !nVar.f25209a.isEmpty() ? ((com.google.android.libraries.navigation.internal.gs.a) com.google.android.libraries.navigation.internal.gs.l.y((com.google.android.libraries.navigation.internal.gs.k) go.d(nVar.f25209a))).f25124a : null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            oVarB = oVarB.d("last attempt state: ".concat(String.valueOf(mVar)));
        }
        com.google.android.libraries.navigation.internal.gs.o oVar = oVarB;
        if (oVar.f25229p.equals(com.google.android.libraries.navigation.internal.gh.j.INVALID_GAIA_AUTH_TOKEN)) {
            this.f25387m.g();
        }
        cyVar.getClass();
        e(cyVar, nVar.f25211c - nVar.f25210b, oVar.e(), i7);
        if (eVar != null) {
            com.google.android.libraries.navigation.internal.gs.h hVar = new com.google.android.libraries.navigation.internal.gs.h();
            hVar.f25150a = cyVar;
            hVar.a(i7);
            hVar.f25151b = ajVar.f25464p;
            hVar.f25152c = ajVar.f25463o;
            hVar.f25153d = ajVar.f25465q;
            hVar.f25154e = nVar;
            eVar.a(new com.google.android.libraries.navigation.internal.gs.i(hVar), oVar);
        }
    }

    public final void e(cy cyVar, long j7, com.google.android.libraries.navigation.internal.kd.ao aoVar, int i7) {
        com.google.android.libraries.navigation.internal.kd.z zVar;
        com.google.android.libraries.navigation.internal.kd.z zVar2 = com.google.android.libraries.navigation.internal.kd.ap.b(cyVar.getClass()).f27434c;
        if (zVar2 != null) {
            ((com.google.android.libraries.navigation.internal.kb.k) this.f25379e.a(zVar2)).a(j7);
        }
        if (aoVar.equals(com.google.android.libraries.navigation.internal.kd.ao.SUCCESS) && (zVar = com.google.android.libraries.navigation.internal.kd.ap.b(cyVar.getClass()).f27435d) != null) {
            ((com.google.android.libraries.navigation.internal.kb.k) this.f25379e.a(zVar)).a(j7);
        }
        com.google.android.libraries.navigation.internal.kd.y yVar = com.google.android.libraries.navigation.internal.kd.ap.b(cyVar.getClass()).f27439h;
        if (yVar != null) {
            ((com.google.android.libraries.navigation.internal.kb.j) this.f25379e.a(yVar)).b(aoVar.f27465y);
        }
        com.google.android.libraries.navigation.internal.kd.y yVar2 = com.google.android.libraries.navigation.internal.kd.ap.b(cyVar.getClass()).f27432a;
        if (yVar2 != null) {
            ((com.google.android.libraries.navigation.internal.kb.j) this.f25379e.a(yVar2)).b(i7);
        }
    }

    public final boolean f(cy cyVar) {
        return this.f25391r.contains(cyVar.getClass().getSimpleName());
    }
}
