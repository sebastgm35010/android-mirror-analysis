package com.google.android.libraries.navigation.internal.br;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.SparseArray;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.navigation.internal.abd.eo;
import com.google.android.libraries.navigation.internal.acd.m;
import com.google.android.libraries.navigation.internal.acd.n;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.cx;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.fp;
import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.acj.ab;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aco.ec;
import com.google.android.libraries.navigation.internal.aco.ed;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.fd;
import com.google.android.libraries.navigation.internal.aco.fe;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.aco.fn;
import com.google.android.libraries.navigation.internal.aco.gl;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.kn;
import com.google.android.libraries.navigation.internal.aef.ko;
import com.google.android.libraries.navigation.internal.bs.av;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bg;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.cr.bw;
import com.google.android.libraries.navigation.internal.cr.bx;
import com.google.android.libraries.navigation.internal.ow.di;
import com.google.android.libraries.navigation.internal.pt.au;
import com.google.android.libraries.navigation.internal.pt.aw;
import com.google.android.libraries.navigation.internal.yc.eg;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.lw;
import com.google.android.libraries.navigation.internal.yc.lx;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.google.android.libraries.navigation.internal.yc.nk;
import com.google.android.libraries.navigation.internal.ys.cf;
import j$.time.Duration;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class at {
    public static final /* synthetic */ int C = 0;
    private static final er D = er.t(com.google.android.libraries.navigation.internal.ace.b.BOTTOM_RIGHT, com.google.android.libraries.navigation.internal.ace.b.BOTTOM_LEFT, com.google.android.libraries.navigation.internal.ace.b.TOP_RIGHT, com.google.android.libraries.navigation.internal.ace.b.TOP_LEFT);
    public final com.google.android.libraries.navigation.internal.bp.ak A;
    public final com.google.android.libraries.navigation.internal.cx.a B;
    private final boolean E;
    private final boolean F;
    private final boolean G;
    private final boolean H;
    private final Resources I;
    private final com.google.android.libraries.navigation.internal.oc.j J;

    @Deprecated
    private volatile ez K;
    private volatile er L;
    private int M;
    private final com.google.android.libraries.navigation.internal.cs.ao N;
    private final com.google.android.libraries.navigation.internal.no.e O;
    private final com.google.android.libraries.navigation.internal.nt.l P;
    private final com.google.android.libraries.navigation.internal.cz.b Q;
    private final com.google.android.libraries.navigation.internal.ny.h R;
    private final com.google.android.libraries.navigation.internal.pt.al S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bw f20781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acv.al f20785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public er f20787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f20788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseArray f20789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.cs.t f20790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ez f20791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public fu f20792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile er f20793m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f20794n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final bd f20795o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final bg f20796p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oq.s f20797q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ax f20798r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f20799s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f20800t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.eg.h f20801u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f20802v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map f20803w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.cy.ag f20804x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f20805y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final bx f20806z;

    /* JADX WARN: Multi-variable type inference failed */
    public at(com.google.android.libraries.navigation.internal.oq.s sVar, av avVar, com.google.android.libraries.navigation.internal.no.e eVar, com.google.android.libraries.navigation.internal.ya.an anVar, com.google.android.libraries.navigation.internal.pt.al alVar, Context context, ax axVar, bx bxVar, boolean z6, boolean z7, boolean z8, List list, Rect rect, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gk.d dVar, boolean z9, com.google.android.libraries.navigation.internal.hi.d dVar2, Map map, com.google.android.libraries.navigation.internal.cy.ag agVar, com.google.android.libraries.navigation.internal.eg.h hVar, com.google.android.libraries.navigation.internal.bp.ak akVar, com.google.android.libraries.navigation.internal.cx.a aVar, int i7) {
        int i8;
        int i9;
        int i10 = er.f39868d;
        er erVar = lr.f40142a;
        this.f20787g = erVar;
        this.f20788h = null;
        this.f20789i = new SparseArray();
        this.f20792l = lx.f40159a;
        this.f20793m = erVar;
        ez ezVar = lw.f40155b;
        this.K = ezVar;
        this.L = erVar;
        this.M = 0;
        this.f20803w = ezVar;
        this.f20804x = null;
        this.f20797q = sVar;
        this.f20798r = axVar;
        this.I = context.getResources();
        this.f20806z = bxVar;
        this.f20786f = z6;
        this.f20782b = z7;
        this.f20783c = avVar.d();
        this.F = dVar.z().f16390d;
        this.G = dVar.z().f16391e;
        this.f20784d = false;
        this.H = z8;
        this.f20790j = new com.google.android.libraries.navigation.internal.cs.t(context, eVar.V(), (com.google.android.libraries.navigation.internal.ny.h) anVar.b(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.br.ad
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((com.google.android.libraries.navigation.internal.nx.b) obj).g();
            }
        }).f(), z8, z6, dVar2, dVar, bVar, hVar);
        this.O = eVar;
        this.P = new com.google.android.libraries.navigation.internal.nt.j(eVar.V());
        this.f20799s = anVar;
        this.Q = null;
        this.R = (com.google.android.libraries.navigation.internal.ny.h) anVar.b(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.br.ad
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                return ((com.google.android.libraries.navigation.internal.nx.b) obj).g();
            }
        }).f();
        this.S = alVar;
        this.f20800t = dVar;
        this.E = z9;
        this.f20785e = avVar.a().f20980h;
        this.f20803w = map;
        this.f20804x = agVar;
        this.A = akVar;
        this.B = aVar;
        this.f20801u = hVar;
        if (avVar.d()) {
            this.f20805y = 1;
        } else {
            avVar.e();
            this.f20805y = 3;
        }
        if (z6) {
            Boolean.FALSE.booleanValue();
        }
        if (list.isEmpty()) {
            this.f20791k = ezVar;
            this.J = null;
        } else {
            ev evVar = new ev();
            fs fsVar = new fs();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ej ejVar = (ej) it.next();
                ff ffVar = ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a;
                fu fuVarC = com.google.android.libraries.navigation.internal.bu.l.c(ejVar);
                fsVar.k(fuVarC);
                com.google.android.libraries.navigation.internal.zp.d dVar3 = ffVar.f13826d;
                if ((dVar3 == null ? com.google.android.libraries.navigation.internal.zp.d.f42550a : dVar3).f42553c > 0) {
                    if ((dVar3 == null ? com.google.android.libraries.navigation.internal.zp.d.f42550a : dVar3).f42553c > 59) {
                    }
                }
                fn fnVarB = fn.b(ejVar.f13735g);
                if ((fnVarB == null ? fn.UNKNOWN : fnVarB) == fn.ON_ROUTE_PROBLEM) {
                    bm bmVar = (ejVar.f13731c == 30 ? (ed) ejVar.f13732d : ed.f13711a).f13714c;
                    i8 = (bmVar == null ? bm.f13465a : bmVar).f13468c;
                    i9 = 0;
                } else {
                    com.google.android.libraries.navigation.internal.aco.ev evVar2 = ffVar.f13831i;
                    evVar2 = evVar2 == null ? com.google.android.libraries.navigation.internal.aco.ev.f13791a : evVar2;
                    i8 = evVar2.f13794c;
                    i9 = evVar2.f13795d;
                }
                com.google.android.libraries.geo.mapcore.api.model.ak akVarC = avVar.b().c(i8, i9);
                if (akVarC != null) {
                    com.google.android.libraries.navigation.internal.zp.d dVar4 = ffVar.f13826d;
                    ar arVar = new ar(ejVar, dVar4 == null ? com.google.android.libraries.navigation.internal.zp.d.f42550a : dVar4, akVarC, fuVarC, avVar.d());
                    evVar.e(new com.google.android.libraries.navigation.internal.cs.u(arVar.f20777c), arVar);
                }
            }
            this.f20791k = evVar.d();
            this.J = com.google.android.libraries.navigation.internal.oc.j.c(com.google.android.libraries.navigation.internal.cs.u.a(fsVar.i()));
        }
        em emVar = new em();
        er erVarC = avVar.c();
        int size = erVarC.size();
        for (int i11 = 0; i11 < size; i11++) {
            ko koVar = (ko) erVarC.get(i11);
            kn knVarB = kn.b(koVar.f17435d);
            if ((knVarB == null ? kn.INCIDENT_OTHER : knVarB) != kn.INCIDENT_JAM) {
                emVar.h(koVar);
            }
        }
        em emVar2 = new em();
        bn[] bnVarArr = avVar.a().f20982j;
        int length = bnVarArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            bn bnVar = bnVarArr[i12];
            er erVar2 = bnVar.K;
            int i13 = ((lr) erVar2).f40144c;
            int i14 = 0;
            while (i14 < i13) {
                emVar2.h(new com.google.android.libraries.navigation.internal.cr.b((com.google.android.libraries.navigation.internal.bs.am) erVar2.get(i14), avVar.d(), bnVar.f21036d));
                i14++;
                bnVarArr = bnVarArr;
                length = length;
            }
        }
        if (z9) {
            com.google.android.libraries.navigation.internal.ya.ar.k(true);
            com.google.android.libraries.navigation.internal.ya.ar.k(false);
            com.google.android.libraries.navigation.internal.ya.ar.k(this.R != null);
            com.google.android.libraries.navigation.internal.ya.ar.k(alVar != null);
        }
        this.f20781a = new bw(emVar.g(), emVar2.g(), anVar.b(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.br.ae
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                int i15 = at.C;
                return ((com.google.android.libraries.navigation.internal.nx.b) obj).h();
            }
        }), eVar.T(), eVar.V(), z9);
        bd bdVarA = avVar.a();
        this.f20795o = bdVarA;
        this.f20796p = avVar.b();
        this.N = new com.google.android.libraries.navigation.internal.cs.ao(rect, bdVarA.F());
        this.f20802v = i7;
        this.f20792l = j(this.f20791k, aVar, bdVarA, z7, i7);
    }

    public static void h(eg egVar) {
        nj njVarListIterator = egVar.listIterator();
        while (njVarListIterator.hasNext()) {
            ((com.google.android.libraries.navigation.internal.pt.ax) njVarListIterator.next()).c();
        }
    }

    public static void i(List list, int i7) {
        ev evVar = new ev();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.pt.ax axVar = (com.google.android.libraries.navigation.internal.pt.ax) it.next();
            evVar.e(axVar.a(), axVar.b());
        }
        au auVar = new au(evVar.d(), i7);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((com.google.android.libraries.navigation.internal.pt.ax) it2.next()).e(auVar);
        }
    }

    public static fu j(Map map, final com.google.android.libraries.navigation.internal.cx.a aVar, final bd bdVar, final boolean z6, final int i7) {
        return (fu) map.entrySet().stream().filter(new Predicate() { // from class: com.google.android.libraries.navigation.internal.br.af
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i8 = at.C;
                ej ejVar = ((ar) ((Map.Entry) obj).getValue()).f20775a;
                com.google.android.libraries.navigation.internal.cx.a.a().booleanValue();
                return true;
            }
        }).map(new Function() { // from class: com.google.android.libraries.navigation.internal.br.ag
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (com.google.android.libraries.navigation.internal.cs.u) ((Map.Entry) obj).getKey();
            }
        }).collect(com.google.android.libraries.navigation.internal.yc.bn.f39751b);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x015f  */
    /* JADX WARN: Code duplicated, block: B:54:0x016f  */
    private final ez k(com.google.android.libraries.navigation.internal.ya.as asVar, boolean z6, com.google.android.libraries.navigation.internal.ya.as asVar2, com.google.android.libraries.navigation.internal.ya.as asVar3, boolean z7, boolean z8, boolean z9) {
        ap apVar;
        boolean z10;
        com.google.android.libraries.navigation.internal.pt.af afVarE;
        com.google.android.libraries.navigation.internal.pt.af afVar;
        at atVar = this;
        if (z6 && !atVar.f20783c) {
            return lw.f40155b;
        }
        HashMap map = new HashMap();
        List listM = atVar.f20795o.M();
        for (Map.Entry entry : atVar.f20803w.entrySet()) {
            if (((Integer) entry.getKey()).intValue() < listM.size()) {
                com.google.android.libraries.geo.mapcore.api.model.ak akVarC = ((com.google.android.libraries.geo.mapcore.api.model.au) listM.get(((Integer) entry.getKey()).intValue())).c();
                for (com.google.android.libraries.navigation.internal.cy.aa aaVar : (List) entry.getValue()) {
                    if (asVar.a(aaVar.c())) {
                        String strO = aaVar.o();
                        if (asVar2.a(aaVar.c())) {
                            apVar = null;
                            z10 = true;
                        } else {
                            com.google.android.libraries.navigation.internal.ya.ar.q(asVar3);
                            if (asVar3.a(aaVar.c())) {
                                String str = atVar.f20794n;
                                z10 = str != null && str.equals(strO);
                                apVar = new ap(atVar, !z10, strO);
                            } else {
                                apVar = null;
                                z10 = false;
                            }
                        }
                        com.google.android.libraries.geo.mapcore.api.model.ak akVar = (com.google.android.libraries.geo.mapcore.api.model.ak) atVar.n(aaVar.b(), aaVar.a(), akVarC, atVar.f20796p).f();
                        com.google.android.libraries.navigation.internal.ace.ev evVarJ = aaVar.j();
                        com.google.android.libraries.navigation.internal.ace.ev evVarI = aaVar.i();
                        com.google.android.libraries.navigation.internal.ace.ev evVarK = aaVar.k();
                        com.google.android.libraries.navigation.internal.cy.w wVarD = aaVar.d();
                        String strP = z10 ? aaVar.p() : null;
                        String strN = aaVar.n();
                        com.google.android.libraries.navigation.internal.ya.ar.q(akVar);
                        int i7 = z7 ? atVar.M : 0;
                        Integer numM = aaVar.m();
                        if (apVar != null) {
                            com.google.android.libraries.navigation.internal.pt.af afVarE2 = aaVar.e();
                            if (z10) {
                                afVarE = com.google.android.libraries.navigation.internal.pt.af.POLYLINE_DECORATION_EXPANDED;
                            } else {
                                if (afVarE2.equals(com.google.android.libraries.navigation.internal.pt.af.POLYLINE_DECORATION_LIMITED_SPACE)) {
                                    afVar = afVarE2;
                                } else {
                                    afVarE = com.google.android.libraries.navigation.internal.pt.af.POLYLINE_DECORATION;
                                }
                                com.google.android.libraries.geo.mapcore.api.model.ak akVar2 = akVarC;
                                ap apVar2 = apVar;
                                List list = listM;
                                HashMap map2 = map;
                                map2.put(strO, b(evVarJ, evVarI, evVarK, wVarD, strP, false, strN, akVar, i7, numM, afVar, apVar2, aaVar.g(), aaVar.q(), aaVar.l()));
                                if (z8) {
                                    this.M++;
                                    atVar = this;
                                } else {
                                    atVar = this;
                                }
                                map = map2;
                                listM = list;
                                akVarC = akVar2;
                            }
                        } else {
                            afVarE = aaVar.e();
                        }
                        afVar = afVarE;
                        com.google.android.libraries.geo.mapcore.api.model.ak akVar3 = akVarC;
                        ap apVar3 = apVar;
                        List list2 = listM;
                        HashMap map3 = map;
                        map3.put(strO, b(evVarJ, evVarI, evVarK, wVarD, strP, false, strN, akVar, i7, numM, afVar, apVar3, aaVar.g(), aaVar.q(), aaVar.l()));
                        if (z8) {
                            this.M++;
                            atVar = this;
                        } else {
                            atVar = this;
                        }
                        map = map3;
                        listM = list2;
                        akVarC = akVar3;
                    }
                }
            }
        }
        return ez.j(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void l(com.google.android.libraries.navigation.internal.nt.c cVar, com.google.android.libraries.navigation.internal.nt.l lVar, com.google.android.libraries.navigation.internal.ace.ev evVar, com.google.android.libraries.navigation.internal.ace.ev evVar2, com.google.android.libraries.navigation.internal.ace.ev evVar3, com.google.android.libraries.navigation.internal.cy.t tVar, String str, boolean z6, String str2, int i7, Integer num, com.google.android.libraries.navigation.internal.cy.z zVar, cf cfVar, String str3, com.google.android.libraries.navigation.internal.acl.j jVar) {
        dq dqVarB;
        em emVar = new em();
        if (tVar == null) {
            dqVarB = cVar.b(lVar.d(evVar));
            emVar.h(cVar.a(lVar.d(evVar2)));
            if (str != null && !str.isEmpty()) {
                String strConcat = com.google.android.libraries.navigation.internal.hp.s.c(this.I) ? str.concat("  ") : "  ".concat(str);
                Cdo cdoA = cVar.a(lVar.d(evVar3));
                if (!cdoA.f15117b.G()) {
                    cdoA.x();
                }
                dp dpVar = (dp) cdoA.f15117b;
                dp dpVar2 = dp.f11800a;
                dpVar.f11802b |= 1;
                dpVar.f11803c = strConcat;
                emVar.h(cdoA);
            }
        } else {
            Object objB = tVar.b();
            Object objA = tVar.a();
            Object objC = tVar.c();
            Object objD = tVar.d();
            Object objE = tVar.e();
            dq dqVarB2 = cVar.b(objB);
            emVar.h(cVar.a(objA));
            if (str != null && !str.isEmpty()) {
                if (objC != null) {
                    Cdo cdoA2 = cVar.a(objC);
                    if (!cdoA2.f15117b.G()) {
                        cdoA2.x();
                    }
                    dp dpVar3 = (dp) cdoA2.f15117b;
                    dp dpVar4 = dp.f11800a;
                    dpVar3.f11802b |= 1;
                    dpVar3.f11803c = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
                    emVar.h(cdoA2);
                }
                if (objD != null) {
                    emVar.h(cVar.a(objD));
                }
                if (objE != null) {
                    Cdo cdoA3 = cVar.a(objE);
                    if (!cdoA3.f15117b.G()) {
                        cdoA3.x();
                    }
                    dp dpVar5 = (dp) cdoA3.f15117b;
                    dp dpVar6 = dp.f11800a;
                    dpVar5.f11802b |= 1;
                    dpVar5.f11803c = str;
                    emVar.h(cdoA3);
                }
            }
            dqVarB = dqVarB2;
        }
        er erVarH = com.google.android.libraries.navigation.internal.hp.s.c(this.I) ? emVar.g().h() : emVar.g();
        int size = erVarH.size();
        for (int i8 = 0; i8 < size; i8++) {
            dqVarB.d((Cdo) erVarH.get(i8));
        }
        dw dwVarC = cVar.c();
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        bi biVar = dwVarC.f15117b;
        com.google.android.libraries.navigation.internal.ace.ed edVar = (com.google.android.libraries.navigation.internal.ace.ed) biVar;
        com.google.android.libraries.navigation.internal.ace.ed edVar2 = com.google.android.libraries.navigation.internal.ace.ed.f11866a;
        edVar.f11868b |= 256;
        edVar.f11875i = i7;
        if (!biVar.G()) {
            dwVarC.x();
        }
        com.google.android.libraries.navigation.internal.ace.ed edVar3 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b;
        dt dtVar = (dt) dqVarB.v();
        dtVar.getClass();
        edVar3.f11869c = dtVar;
        edVar3.f11868b |= 1;
        com.google.android.libraries.navigation.internal.ace.c cVar2 = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
        com.google.android.libraries.navigation.internal.ace.b bVar = (com.google.android.libraries.navigation.internal.ace.b) D.get(0);
        if (!cVar2.f15117b.G()) {
            cVar2.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar2.f15117b;
        dVar.f11760d = bVar.f11546j;
        dVar.f11758b |= 2;
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        com.google.android.libraries.navigation.internal.ace.ed edVar4 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b;
        com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar2.v();
        dVar2.getClass();
        edVar4.f11871e = dVar2;
        edVar4.f11868b |= 8;
        if (num != null) {
            if (!dwVarC.f15117b.G()) {
                dwVarC.x();
            }
            com.google.android.libraries.navigation.internal.ace.ed edVar5 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b;
            edVar5.f11868b |= 512;
            edVar5.f11876j = 0;
        }
        if (cfVar != null) {
            com.google.android.libraries.navigation.internal.qv.c.e(dwVarC, cfVar, new com.google.android.libraries.navigation.internal.hr.a() { // from class: com.google.android.libraries.navigation.internal.qv.b
                @Override // com.google.android.libraries.navigation.internal.hr.a
                public final void a(Object obj, Object obj2) {
                    ab abVar = c.f33897a;
                    int iA = ((cf) obj2).a();
                    bb bbVar = (bb) obj;
                    if (!bbVar.f15117b.G()) {
                        bbVar.x();
                    }
                    n nVar = (n) ((m) obj).f15117b;
                    n nVar2 = n.f11450a;
                    nVar.f11452b |= 8;
                    nVar.f11454d = iA;
                }
            });
            if (jVar != null) {
                com.google.android.libraries.navigation.internal.qv.c.g(dwVarC, jVar);
            }
        }
        if (str3 != null) {
            com.google.android.libraries.navigation.internal.qv.c.d(dwVarC, str3);
        }
        if (zVar != null) {
            fp fpVar = (fp) fq.f12061a.q();
            fpVar.E(com.google.android.libraries.navigation.internal.ace.fs.f12086w, cx.f11733a);
            if (!dwVarC.f15117b.G()) {
                dwVarC.x();
            }
            com.google.android.libraries.navigation.internal.ace.ed edVar6 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b;
            fq fqVar = (fq) fpVar.v();
            fqVar.getClass();
            edVar6.f11887u = fqVar;
            edVar6.f11868b |= 131072;
        }
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        boolean z7 = zVar != null;
        bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.T;
        com.google.android.libraries.navigation.internal.ace.h hVar = (com.google.android.libraries.navigation.internal.ace.h) dwVarC.i(bhVar);
        bb bbVar = (bb) hVar.H(5);
        bbVar.z(hVar);
        com.google.android.libraries.navigation.internal.ace.g gVar = (com.google.android.libraries.navigation.internal.ace.g) bbVar;
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        bi biVar2 = gVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.h hVar2 = (com.google.android.libraries.navigation.internal.ace.h) biVar2;
        com.google.android.libraries.navigation.internal.ace.h hVar3 = com.google.android.libraries.navigation.internal.ace.h.f12191a;
        hVar2.f12193b |= 1;
        hVar2.f12194c = str2;
        if (!biVar2.G()) {
            gVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.h hVar4 = (com.google.android.libraries.navigation.internal.ace.h) gVar.f15117b;
        hVar4.f12193b |= 2;
        hVar4.f12195d = z7;
        dwVarC.E(bhVar, (com.google.android.libraries.navigation.internal.ace.h) gVar.v());
    }

    private final void m() {
        ArrayList arrayList = new ArrayList();
        nj njVarListIterator = this.K.entrySet().listIterator();
        while (njVarListIterator.hasNext()) {
            arrayList.add((com.google.android.libraries.navigation.internal.pt.ax) ((Map.Entry) njVarListIterator.next()).getValue());
        }
        i(arrayList, arrayList.size());
    }

    private final com.google.android.libraries.navigation.internal.ya.an n(int i7, int i8, com.google.android.libraries.geo.mapcore.api.model.ak akVar, bg bgVar) {
        bd bdVar = this.f20795o;
        int iA = (int) bdVar.a(bdVar.f20983k.e() - 1);
        int iMin = Math.min(i7, iA);
        double d7 = iMin;
        double dMin = Math.min(i8, iA - iMin);
        bd bdVar2 = this.f20795o;
        float fE = (float) bdVar2.e(d7);
        double dE = bdVar2.e(d7 + dMin) - ((double) fE);
        float fA = akVar.a();
        if (fE > fA) {
            fE = fA;
        }
        float f7 = (float) dE;
        if (fE + f7 > fA) {
            f7 = fA - fE;
        }
        com.google.android.libraries.navigation.internal.ya.ar.a(fE <= akVar.a());
        float f8 = f7 + fE;
        com.google.android.libraries.navigation.internal.ya.ar.a(f8 <= akVar.a());
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z(0, 0);
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z(0, 0);
        int iG = akVar.g(fE / akVar.a(), zVar);
        int iG2 = akVar.g(f8 / akVar.a(), zVar2);
        if (iG2 < iG) {
            iG2 = iG;
        }
        ArrayList arrayListE = ht.e((iG2 + 2) - iG);
        arrayListE.add(zVar);
        while (iG < iG2) {
            iG++;
            arrayListE.add(akVar.j(iG));
        }
        arrayListE.add(zVar2);
        return com.google.android.libraries.navigation.internal.ya.an.h(com.google.android.libraries.geo.mapcore.api.model.ak.l(arrayListE));
    }

    private static final long o(ar arVar) {
        ej ejVar = arVar.f20775a;
        com.google.android.libraries.navigation.internal.aco.ez ezVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13835m;
        if (ezVar == null) {
            ezVar = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
        }
        long j7 = ezVar.f13804c;
        return j7;
    }

    public final long a() {
        return this.f20795o.W;
    }

    final com.google.android.libraries.navigation.internal.pt.ax b(com.google.android.libraries.navigation.internal.ace.ev evVar, com.google.android.libraries.navigation.internal.ace.ev evVar2, com.google.android.libraries.navigation.internal.ace.ev evVar3, com.google.android.libraries.navigation.internal.cy.w wVar, String str, boolean z6, String str2, com.google.android.libraries.geo.mapcore.api.model.ak akVar, int i7, Integer num, com.google.android.libraries.navigation.internal.pt.af afVar, com.google.android.libraries.navigation.internal.cy.z zVar, cf cfVar, String str3, com.google.android.libraries.navigation.internal.acl.j jVar) {
        com.google.android.libraries.navigation.internal.nu.an anVarD;
        com.google.android.libraries.navigation.internal.cy.w legacyStyles;
        com.google.android.libraries.navigation.internal.cy.u uVar;
        com.google.android.libraries.navigation.internal.nx.d dVarD;
        com.google.android.libraries.navigation.internal.cy.w legacyStyles2;
        com.google.android.libraries.navigation.internal.cy.v vVar;
        com.google.android.libraries.navigation.internal.cs.au auVar = new com.google.android.libraries.navigation.internal.cs.au(akVar);
        auVar.f21956b = true;
        com.google.android.libraries.navigation.internal.cs.ax axVarB = com.google.android.libraries.navigation.internal.cs.ax.b(auVar, this.N);
        if (!this.E) {
            if (wVar == null) {
                anVarD = ((com.google.android.libraries.navigation.internal.nt.j) this.P).d(evVar);
                legacyStyles = null;
            } else {
                anVarD = ((com.google.android.libraries.navigation.internal.cy.f) wVar).f22331a;
                legacyStyles = wVar;
            }
            com.google.android.libraries.navigation.internal.nt.l lVar = this.P;
            com.google.android.libraries.navigation.internal.nt.c cVarG = com.google.android.libraries.navigation.internal.nt.c.g(anVarD);
            if (legacyStyles != null) {
                Intrinsics.j(legacyStyles, "legacyStyles");
                uVar = new com.google.android.libraries.navigation.internal.cy.u(legacyStyles);
            } else {
                uVar = null;
            }
            l(cVarG, lVar, evVar, evVar2, evVar3, uVar, str, false, str2, i7, num, zVar, cfVar, str3, jVar);
            com.google.android.libraries.navigation.internal.ow.ab abVarL = ((di) this.O.T()).l(((com.google.android.libraries.navigation.internal.nt.a) cVarG).e(), jn.WORLD_ENCODING_LAT_LNG_E7);
            abVarL.p();
            if (zVar != null) {
                abVarL.o(zVar);
            }
            com.google.android.libraries.navigation.internal.pt.f fVarG = com.google.android.libraries.navigation.internal.pt.g.g();
            fVarG.b(abVarL);
            ((com.google.android.libraries.navigation.internal.pt.a) fVarG).f32783a = axVarB;
            fVarG.c(0);
            fVarG.e(afVar);
            fVarG.d(D);
            return new com.google.android.libraries.navigation.internal.pt.av(this.O.b(), fVarG.f());
        }
        if (wVar == null) {
            dVarD = com.google.android.libraries.navigation.internal.qm.e.d(evVar);
            legacyStyles2 = null;
        } else {
            dVarD = ((com.google.android.libraries.navigation.internal.cy.f) wVar).f22332b;
            legacyStyles2 = wVar;
        }
        com.google.android.libraries.navigation.internal.ny.h hVar = this.R;
        com.google.android.libraries.navigation.internal.ya.ar.q(hVar);
        com.google.android.libraries.navigation.internal.nt.c cVarF = com.google.android.libraries.navigation.internal.nt.c.f(hVar, dVarD, new com.google.android.libraries.navigation.internal.ny.b());
        com.google.android.libraries.navigation.internal.nt.l lVar2 = com.google.android.libraries.navigation.internal.nt.l.f29464a;
        if (legacyStyles2 != null) {
            Intrinsics.j(legacyStyles2, "legacyStyles");
            vVar = new com.google.android.libraries.navigation.internal.cy.v(legacyStyles2);
        } else {
            vVar = null;
        }
        l(cVarF, lVar2, evVar, evVar2, evVar3, vVar, str, false, str2, i7, num, zVar, cfVar, str3, jVar);
        com.google.android.libraries.navigation.internal.pt.aj ajVarJ = com.google.android.libraries.navigation.internal.pt.ak.j();
        ajVarJ.d(((com.google.android.libraries.navigation.internal.nt.b) cVarF).d());
        ((com.google.android.libraries.navigation.internal.pt.c) ajVarJ).f32860a = axVarB;
        ajVarJ.f(0);
        ajVarJ.h(afVar);
        ajVarJ.g(D);
        com.google.android.libraries.navigation.internal.pt.ak akVarI = ajVarJ.i();
        if (zVar == null) {
            com.google.android.libraries.navigation.internal.pt.al alVar = this.S;
            com.google.android.libraries.navigation.internal.ya.ar.q(alVar);
            return new aw(alVar, akVarI, null, null);
        }
        com.google.android.libraries.navigation.internal.pt.al alVar2 = this.S;
        com.google.android.libraries.navigation.internal.ya.ar.q(alVar2);
        com.google.android.libraries.navigation.internal.ya.ar.q(null);
        return new aw(alVar2, akVarI, null, zVar);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:123:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:124:0x0211  */
    /* JADX WARN: Code duplicated, block: B:126:0x0216  */
    /* JADX WARN: Code duplicated, block: B:127:0x021f  */
    /* JADX WARN: Code duplicated, block: B:131:0x022d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0235  */
    /* JADX WARN: Code duplicated, block: B:135:0x0244  */
    /* JADX WARN: Code duplicated, block: B:138:0x0259  */
    /* JADX WARN: Code duplicated, block: B:140:0x0261  */
    /* JADX WARN: Code duplicated, block: B:143:0x027c  */
    /* JADX WARN: Code duplicated, block: B:147:0x029d  */
    /* JADX WARN: Code duplicated, block: B:150:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:151:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:153:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:155:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:159:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:162:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:163:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:165:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:169:0x0306  */
    /* JADX WARN: Code duplicated, block: B:172:0x0333  */
    /* JADX WARN: Code duplicated, block: B:175:0x036a  */
    /* JADX WARN: Code duplicated, block: B:176:0x036d  */
    /* JADX WARN: Code duplicated, block: B:179:0x0377  */
    /* JADX WARN: Code duplicated, block: B:182:0x0385  */
    /* JADX WARN: Code duplicated, block: B:184:0x0395  */
    /* JADX WARN: Code duplicated, block: B:187:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:192:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:196:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:199:0x0429  */
    /* JADX WARN: Code duplicated, block: B:201:0x046d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x04b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x000b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    /* JADX WARN: Code duplicated, block: B:67:0x010e  */
    /* JADX WARN: Code duplicated, block: B:69:0x011c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0145  */
    /* JADX WARN: Code duplicated, block: B:79:0x014a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0150  */
    /* JADX WARN: Code duplicated, block: B:85:0x0160  */
    /* JADX WARN: Code duplicated, block: B:87:0x0164  */
    /* JADX WARN: Code duplicated, block: B:88:0x0167  */
    /* JADX WARN: Code duplicated, block: B:91:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x016e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0174  */
    /* JADX WARN: Code duplicated, block: B:97:0x0178  */
    /* JADX WARN: Multi-variable type inference failed */
    public final er c(Set set) {
        com.google.android.libraries.navigation.internal.bt.e eVarB;
        ej ejVar;
        ff ffVar;
        fe feVar;
        com.google.android.libraries.navigation.internal.nt.c cVar;
        boolean zL;
        com.google.android.libraries.navigation.internal.aco.ez ezVar;
        com.google.android.libraries.navigation.internal.aco.ez ezVar2;
        com.google.android.libraries.navigation.internal.cs.t tVar;
        long jO;
        ej ejVar2;
        com.google.android.libraries.navigation.internal.gk.d dVar;
        String str;
        int i7;
        boolean zK;
        dw dwVarC;
        fq fqVar;
        bh bhVar;
        bh bhVarS;
        dm dmVarB;
        boolean z6;
        dm dmVarB2;
        cf cfVar;
        com.google.android.libraries.navigation.internal.acl.i iVar;
        com.google.android.libraries.navigation.internal.acd.m mVar;
        com.google.android.libraries.navigation.internal.acl.i iVar2;
        com.google.android.libraries.navigation.internal.acn.ae aeVar;
        com.google.android.libraries.navigation.internal.yt.i iVar3;
        int i8;
        com.google.android.libraries.navigation.internal.yt.l lVar;
        int i9;
        Iterator it;
        aq aqVar;
        com.google.android.libraries.navigation.internal.cs.ax axVarB;
        boolean z7;
        int iA;
        ej ejVar3;
        ff ffVar2;
        fe feVar2;
        fq fqVar2;
        ej ejVar4;
        ed edVar;
        gl glVar;
        com.google.android.libraries.navigation.internal.aco.aj ajVar;
        boolean z8;
        com.google.android.libraries.navigation.internal.nt.c cVar2;
        boolean zH;
        em emVar = new em();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            com.google.android.libraries.navigation.internal.cs.u uVar = (com.google.android.libraries.navigation.internal.cs.u) it2.next();
            ar arVar = (ar) this.f20791k.get(uVar);
            if (arVar != null) {
                fn fnVarB = fn.b(arVar.f20775a.f13735g);
                if (fnVarB == null) {
                    fnVarB = fn.UNKNOWN;
                }
                boolean z9 = fnVarB == fn.ON_ROUTE_PROBLEM;
                if (z9) {
                    ej ejVar5 = arVar.f20775a;
                    ec ecVar = (ejVar5.f13731c == 30 ? (ed) ejVar5.f13732d : ed.f13711a).f13715d;
                    if (ecVar == null) {
                        ecVar = ec.f13706a;
                    }
                    eVarB = com.google.android.libraries.navigation.internal.bt.e.a(ecVar, this.O.V());
                } else {
                    ej ejVar6 = arVar.f20775a;
                    fe feVar3 = (ejVar6.f13731c == 22 ? (ff) ejVar6.f13732d : ff.f13822a).f13833k;
                    if (feVar3 == null) {
                        feVar3 = fe.f13816a;
                    }
                    eVarB = com.google.android.libraries.navigation.internal.bt.e.b(feVar3, this.O.V());
                }
                if (eVarB.f21235b) {
                    ej ejVar7 = arVar.f20775a;
                    if ((ejVar7.f13730b & 131072) != 0) {
                        String strD = com.google.android.libraries.navigation.internal.bu.l.d(ejVar7, this.H);
                        if (com.google.android.libraries.navigation.internal.ya.aq.c(strD)) {
                            continue;
                        } else {
                            com.google.android.libraries.navigation.internal.cs.t tVar2 = this.f20790j;
                            boolean z10 = this.E;
                            com.google.android.libraries.navigation.internal.nt.c cVarC = tVar2.c();
                            com.google.android.libraries.navigation.internal.nt.c cVarB = tVar2.b();
                            if (z10) {
                                if (cVarB != null) {
                                    if (z9) {
                                        ejVar4 = arVar.f20775a;
                                        if (ejVar4.f13731c == 30) {
                                            edVar = (ed) ejVar4.f13732d;
                                        } else {
                                            edVar = ed.f13711a;
                                        }
                                        glVar = edVar.f13716e;
                                        if (glVar == null) {
                                            glVar = gl.f13977a;
                                        }
                                        ajVar = glVar.f13981d;
                                        if (ajVar == null) {
                                            ajVar = com.google.android.libraries.navigation.internal.aco.aj.f13356a;
                                        }
                                        z8 = eVarB.f21236c;
                                        String str2 = ajVar.f13359c;
                                        if (z8 || str2.isEmpty()) {
                                            cVar2 = cVarC;
                                            if (this.E) {
                                                zH = this.f20790j.h(cVarB, strD, arVar.f20775a);
                                            } else {
                                                cVarC = cVar2;
                                                zK = this.f20790j.l(cVarC, strD, arVar.f20775a);
                                                zL = zK;
                                                cVar = cVarC;
                                            }
                                        } else if (this.E) {
                                            cVar2 = cVarC;
                                            zH = this.f20790j.n(cVarB, strD, null, str2, arVar.f20775a, Boolean.FALSE);
                                        } else {
                                            cVar2 = cVarC;
                                            zH = this.f20790j.j(cVarC, strD, null, str2, null, arVar.f20775a, Boolean.FALSE);
                                        }
                                        zL = zH;
                                        cVar = cVar2;
                                    } else if (eVarB.f21236c || (i7 = arVar.f20776b.f42553c) == 0) {
                                        ejVar = arVar.f20775a;
                                        if (ejVar.f13731c == 22) {
                                            ffVar = (ff) ejVar.f13732d;
                                        } else {
                                            ffVar = ff.f13822a;
                                        }
                                        feVar = ffVar.f13833k;
                                        if (feVar == null) {
                                            feVar = fe.f13816a;
                                        }
                                        if (com.google.android.libraries.navigation.internal.bt.e.b(feVar, this.O.V()).f21236c) {
                                            ezVar = ffVar.f13835m;
                                            if (ezVar == null) {
                                                ezVar2 = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                            } else {
                                                ezVar2 = ezVar;
                                            }
                                            if (ezVar2.f13804c <= 0) {
                                                cVar = cVarC;
                                                if (this.E) {
                                                    zL = this.f20790j.h(cVarB, strD, arVar.f20775a);
                                                } else {
                                                    zL = this.f20790j.l(cVar, strD, arVar.f20775a);
                                                }
                                            } else {
                                                if (ezVar == null) {
                                                    ezVar = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                                }
                                                if (ezVar.f13807f) {
                                                    cVar = cVarC;
                                                    if (this.E) {
                                                        zL = this.f20790j.h(cVarB, strD, arVar.f20775a);
                                                    } else {
                                                        zL = this.f20790j.l(cVar, strD, arVar.f20775a);
                                                    }
                                                } else if (this.E) {
                                                    tVar = this.f20790j;
                                                    jO = o(arVar);
                                                    ejVar2 = arVar.f20775a;
                                                    if (jO >= 1 || (dVar = tVar.f22098d) == null || tVar.f22100f.e(dVar.u().f()).isEmpty() || !tVar.f22098d.u().g() || !tVar.f22098d.H().f16710h || tVar.f22101g == null || tVar.f22102h == null || tVar.f22097c == null || tVar.f22099e == null) {
                                                        cVar = cVarC;
                                                        zL = tVar.n(cVarB, strD, null, null, ejVar2, Boolean.FALSE);
                                                    } else {
                                                        String strD2 = tVar.d(jO);
                                                        if (tVar.f22096b) {
                                                            eo eoVar = tVar.f22101g;
                                                            com.google.android.libraries.navigation.internal.ya.ar.q(eoVar);
                                                            str = eoVar.f10272f;
                                                        } else {
                                                            eo eoVar2 = tVar.f22101g;
                                                            com.google.android.libraries.navigation.internal.ya.ar.q(eoVar2);
                                                            str = eoVar2.f10271e;
                                                        }
                                                        String str3 = str;
                                                        cVar = cVarC;
                                                        zL = tVar.n(cVarB, strD, str3, strD2, ejVar2, Boolean.FALSE);
                                                    }
                                                } else {
                                                    cVar = cVarC;
                                                    zL = this.f20790j.m(cVarC, o(arVar), strD, null, arVar.f20775a);
                                                }
                                            }
                                        } else {
                                            cVar = cVarC;
                                            if (this.E) {
                                                zL = this.f20790j.h(cVarB, strD, arVar.f20775a);
                                            } else {
                                                zL = this.f20790j.l(cVar, strD, arVar.f20775a);
                                            }
                                        }
                                    } else {
                                        if (z10) {
                                            zK = this.f20790j.g(cVarB, Duration.ofSeconds(i7), strD, arVar.f20775a);
                                        } else {
                                            zK = this.f20790j.k(cVarC, i7, strD, arVar.f20775a);
                                        }
                                        zL = zK;
                                        cVar = cVarC;
                                    }
                                    if (zL) {
                                        if (this.E) {
                                            com.google.android.libraries.navigation.internal.ya.ar.q(cVarB);
                                            dwVarC = cVarB.c();
                                        } else {
                                            com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
                                            dwVarC = cVar.c();
                                        }
                                        fqVar = ((com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b).f11887u;
                                        if (fqVar == null) {
                                            fqVar = fq.f12061a;
                                        }
                                        bhVar = com.google.android.libraries.navigation.internal.ace.fs.f12086w;
                                        bhVarS = bi.s(bhVar);
                                        fqVar.h(bhVarS);
                                        if (!fqVar.A.n(bhVarS.f15126d)) {
                                            fqVar2 = ((com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b).f11887u;
                                            if (fqVar2 == null) {
                                                fqVar2 = fq.f12061a;
                                            }
                                            bb bbVar = (bb) fqVar2.H(5);
                                            bbVar.z(fqVar2);
                                            fp fpVar = (fp) bbVar;
                                            fpVar.E(bhVar, cx.f11733a);
                                            if (!dwVarC.f15117b.G()) {
                                                dwVarC.x();
                                            }
                                            com.google.android.libraries.navigation.internal.ace.ed edVar2 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b;
                                            fq fqVar3 = (fq) fpVar.v();
                                            fqVar3.getClass();
                                            edVar2.f11887u = fqVar3;
                                            edVar2.f11868b |= 131072;
                                        }
                                        dmVarB = dm.b(arVar.f20775a.f13749u);
                                        if (dmVarB == null) {
                                            dmVarB = dm.INCIDENT_OTHER;
                                        }
                                        if (dmVarB == dm.INCIDENT_ROAD_CLOSED) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z6) {
                                            ejVar3 = arVar.f20775a;
                                            if (ejVar3.f13731c == 22) {
                                                ffVar2 = (ff) ejVar3.f13732d;
                                            } else {
                                                ffVar2 = ff.f13822a;
                                            }
                                            feVar2 = ffVar2.f13833k;
                                            if (feVar2 == null) {
                                                feVar2 = fe.f13816a;
                                            }
                                            if (fd.a(feVar2.f13819c) == 2) {
                                                cfVar = com.google.android.libraries.navigation.internal.adz.f.f15826b;
                                            } else {
                                                ej ejVar8 = arVar.f20775a;
                                                EnumMap enumMap = com.google.android.libraries.navigation.internal.sx.e.f36243b;
                                                dmVarB2 = dm.b(ejVar8.f13749u);
                                                if (dmVarB2 == null) {
                                                    dmVarB2 = dm.INCIDENT_OTHER;
                                                }
                                                cfVar = (cf) enumMap.getOrDefault(dmVarB2, com.google.android.libraries.navigation.internal.adz.o.f15992g);
                                            }
                                        } else {
                                            ej ejVar9 = arVar.f20775a;
                                            EnumMap enumMap2 = com.google.android.libraries.navigation.internal.sx.e.f36243b;
                                            dmVarB2 = dm.b(ejVar9.f13749u);
                                            if (dmVarB2 == null) {
                                                dmVarB2 = dm.INCIDENT_OTHER;
                                            }
                                            cfVar = (cf) enumMap2.getOrDefault(dmVarB2, com.google.android.libraries.navigation.internal.adz.o.f15992g);
                                        }
                                        int iA2 = cfVar.a();
                                        com.google.android.libraries.navigation.internal.acl.j jVar = com.google.android.libraries.navigation.internal.acl.j.f13067a;
                                        iVar = (com.google.android.libraries.navigation.internal.acl.i) jVar.q();
                                        com.google.android.libraries.navigation.internal.acn.ah ahVar = com.google.android.libraries.navigation.internal.acn.ah.f13160a;
                                        com.google.android.libraries.navigation.internal.acn.ae aeVar2 = (com.google.android.libraries.navigation.internal.acn.ae) ahVar.q();
                                        aeVar2.e(com.google.android.libraries.navigation.internal.acn.ad.f13130s);
                                        com.google.android.libraries.navigation.internal.acn.ah ahVar2 = (com.google.android.libraries.navigation.internal.acn.ah) aeVar2.v();
                                        if (!iVar.f15117b.G()) {
                                            iVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.acl.j jVar2 = (com.google.android.libraries.navigation.internal.acl.j) iVar.f15117b;
                                        ahVar2.getClass();
                                        jVar2.f13070c = ahVar2;
                                        jVar2.f13069b |= 1;
                                        com.google.android.libraries.navigation.internal.qv.c.g(dwVarC, (com.google.android.libraries.navigation.internal.acl.j) iVar.v());
                                        mVar = (com.google.android.libraries.navigation.internal.acd.m) com.google.android.libraries.navigation.internal.acd.n.f11450a.q();
                                        if (!mVar.f15117b.G()) {
                                            mVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.acd.n nVar = (com.google.android.libraries.navigation.internal.acd.n) mVar.f15117b;
                                        nVar.f11452b |= 8;
                                        nVar.f11454d = iA2;
                                        com.google.android.libraries.navigation.internal.qv.c.f(dwVarC, (com.google.android.libraries.navigation.internal.acd.n) mVar.v());
                                        com.google.android.libraries.navigation.internal.qv.c.d(dwVarC, arVar.f20775a.f13733e);
                                        iVar2 = (com.google.android.libraries.navigation.internal.acl.i) jVar.q();
                                        aeVar = (com.google.android.libraries.navigation.internal.acn.ae) ahVar.q();
                                        iVar3 = (com.google.android.libraries.navigation.internal.yt.i) com.google.android.libraries.navigation.internal.yt.l.f40919a.q();
                                        if (this.f20782b) {
                                            i8 = com.google.android.libraries.navigation.internal.yt.k.f40917c;
                                        } else {
                                            i8 = com.google.android.libraries.navigation.internal.yt.k.f40916b;
                                        }
                                        if (!iVar3.f15117b.G()) {
                                            iVar3.x();
                                        }
                                        lVar = (com.google.android.libraries.navigation.internal.yt.l) iVar3.f15117b;
                                        i9 = i8 - 1;
                                        it = it2;
                                        if (i8 != 0) {
                                            throw null;
                                        }
                                        lVar.f40922c = i9;
                                        lVar.f40921b |= 1;
                                        if (!aeVar.f15117b.G()) {
                                            aeVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.acn.ah ahVar3 = (com.google.android.libraries.navigation.internal.acn.ah) aeVar.f15117b;
                                        com.google.android.libraries.navigation.internal.yt.l lVar2 = (com.google.android.libraries.navigation.internal.yt.l) iVar3.v();
                                        lVar2.getClass();
                                        ahVar3.f13167g = lVar2;
                                        ahVar3.f13162b |= 524288;
                                        if (!iVar2.f15117b.G()) {
                                            iVar2.x();
                                        }
                                        com.google.android.libraries.navigation.internal.acl.j jVar3 = (com.google.android.libraries.navigation.internal.acl.j) iVar2.f15117b;
                                        com.google.android.libraries.navigation.internal.acn.ah ahVar4 = (com.google.android.libraries.navigation.internal.acn.ah) aeVar.v();
                                        ahVar4.getClass();
                                        jVar3.f13070c = ahVar4;
                                        jVar3.f13069b |= 1;
                                        com.google.android.libraries.navigation.internal.qv.c.g(dwVarC, (com.google.android.libraries.navigation.internal.acl.j) iVar2.v());
                                        if (z6) {
                                            if (!dwVarC.f15117b.G()) {
                                                dwVarC.x();
                                            }
                                            com.google.android.libraries.navigation.internal.ace.ed edVar3 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b;
                                            edVar3.f11868b |= 128;
                                            edVar3.f11874h = 1;
                                        }
                                        int i10 = this.M;
                                        if (!dwVarC.f15117b.G()) {
                                            dwVarC.x();
                                        }
                                        com.google.android.libraries.navigation.internal.ace.ed edVar4 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b;
                                        edVar4.f11868b |= 256;
                                        edVar4.f11875i = i10;
                                        this.M++;
                                        aqVar = new aq(this, arVar);
                                        axVarB = com.google.android.libraries.navigation.internal.cs.ax.b(uVar, this.N);
                                        ej ejVar10 = arVar.f20775a;
                                        boolean z11 = eVarB.f21236c;
                                        boolean z12 = arVar.f20779e;
                                        z7 = this.E;
                                        iA = com.google.android.libraries.navigation.internal.cs.t.a(ejVar10, z11, z12);
                                        if (z7) {
                                            com.google.android.libraries.navigation.internal.pt.aj ajVarJ = com.google.android.libraries.navigation.internal.pt.ak.j();
                                            com.google.android.libraries.navigation.internal.ya.ar.q(cVarB);
                                            ajVarJ.d(((com.google.android.libraries.navigation.internal.nt.b) cVarB).d());
                                            ((com.google.android.libraries.navigation.internal.pt.c) ajVarJ).f32860a = axVarB;
                                            ajVarJ.h(com.google.android.libraries.navigation.internal.pt.af.JAMCIDENTS);
                                            ajVarJ.f(iA);
                                            er erVar = com.google.android.libraries.navigation.internal.cs.ah.f21897b;
                                            ajVarJ.g(erVar);
                                            ajVarJ.e((com.google.android.libraries.navigation.internal.ace.b) erVar.get(0));
                                            com.google.android.libraries.navigation.internal.pt.ak akVarI = ajVarJ.i();
                                            com.google.android.libraries.navigation.internal.pt.al alVar = this.S;
                                            com.google.android.libraries.navigation.internal.ya.ar.q(alVar);
                                            com.google.android.libraries.navigation.internal.ya.ar.q(null);
                                            emVar.h(new aw(alVar, akVarI, null, aqVar));
                                        } else {
                                            com.google.android.libraries.navigation.internal.nu.ag agVarT = this.O.T();
                                            com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
                                            com.google.android.libraries.navigation.internal.ow.ab abVarL = ((di) agVarT).l(((com.google.android.libraries.navigation.internal.nt.a) cVar).e(), jn.WORLD_ENCODING_LAT_LNG_E7);
                                            abVarL.o(aqVar);
                                            com.google.android.libraries.navigation.internal.pt.f fVarG = com.google.android.libraries.navigation.internal.pt.g.g();
                                            fVarG.b(abVarL);
                                            ((com.google.android.libraries.navigation.internal.pt.a) fVarG).f32783a = axVarB;
                                            fVarG.e(com.google.android.libraries.navigation.internal.pt.af.JAMCIDENTS);
                                            fVarG.c(iA);
                                            fVarG.d(com.google.android.libraries.navigation.internal.cs.ah.f21897b);
                                            emVar.h(new com.google.android.libraries.navigation.internal.pt.av(this.O.b(), fVarG.f()));
                                        }
                                        it2 = it;
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            } else if (cVarC == null) {
                                continue;
                            } else {
                                if (z9) {
                                    ejVar4 = arVar.f20775a;
                                    if (ejVar4.f13731c == 30) {
                                        edVar = (ed) ejVar4.f13732d;
                                    } else {
                                        edVar = ed.f13711a;
                                    }
                                    glVar = edVar.f13716e;
                                    if (glVar == null) {
                                        glVar = gl.f13977a;
                                    }
                                    ajVar = glVar.f13981d;
                                    if (ajVar == null) {
                                        ajVar = com.google.android.libraries.navigation.internal.aco.aj.f13356a;
                                    }
                                    z8 = eVarB.f21236c;
                                    String str4 = ajVar.f13359c;
                                    if (z8) {
                                        cVar2 = cVarC;
                                        if (this.E) {
                                            zH = this.f20790j.h(cVarB, strD, arVar.f20775a);
                                        } else {
                                            cVarC = cVar2;
                                            zK = this.f20790j.l(cVarC, strD, arVar.f20775a);
                                            zL = zK;
                                            cVar = cVarC;
                                        }
                                    } else {
                                        cVar2 = cVarC;
                                        if (this.E) {
                                            zH = this.f20790j.h(cVarB, strD, arVar.f20775a);
                                        } else {
                                            cVarC = cVar2;
                                            zK = this.f20790j.l(cVarC, strD, arVar.f20775a);
                                            zL = zK;
                                            cVar = cVarC;
                                        }
                                    }
                                    zL = zH;
                                    cVar = cVar2;
                                } else {
                                    if (eVarB.f21236c) {
                                    }
                                    ejVar = arVar.f20775a;
                                    if (ejVar.f13731c == 22) {
                                        ffVar = (ff) ejVar.f13732d;
                                    } else {
                                        ffVar = ff.f13822a;
                                    }
                                    feVar = ffVar.f13833k;
                                    if (feVar == null) {
                                        feVar = fe.f13816a;
                                    }
                                    if (com.google.android.libraries.navigation.internal.bt.e.b(feVar, this.O.V()).f21236c) {
                                        cVar = cVarC;
                                        if (this.E) {
                                            zL = this.f20790j.h(cVarB, strD, arVar.f20775a);
                                        } else {
                                            zL = this.f20790j.l(cVar, strD, arVar.f20775a);
                                        }
                                    } else {
                                        ezVar = ffVar.f13835m;
                                        if (ezVar == null) {
                                            ezVar2 = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                        } else {
                                            ezVar2 = ezVar;
                                        }
                                        if (ezVar2.f13804c <= 0) {
                                            cVar = cVarC;
                                            if (this.E) {
                                                zL = this.f20790j.h(cVarB, strD, arVar.f20775a);
                                            } else {
                                                zL = this.f20790j.l(cVar, strD, arVar.f20775a);
                                            }
                                        } else {
                                            if (ezVar == null) {
                                                ezVar = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                            }
                                            if (ezVar.f13807f) {
                                                cVar = cVarC;
                                                if (this.E) {
                                                    zL = this.f20790j.h(cVarB, strD, arVar.f20775a);
                                                } else {
                                                    zL = this.f20790j.l(cVar, strD, arVar.f20775a);
                                                }
                                            } else if (this.E) {
                                                tVar = this.f20790j;
                                                jO = o(arVar);
                                                ejVar2 = arVar.f20775a;
                                                if (jO >= 1) {
                                                    cVar = cVarC;
                                                    zL = tVar.n(cVarB, strD, null, null, ejVar2, Boolean.FALSE);
                                                } else {
                                                    cVar = cVarC;
                                                    zL = tVar.n(cVarB, strD, null, null, ejVar2, Boolean.FALSE);
                                                }
                                            } else {
                                                cVar = cVarC;
                                                zL = this.f20790j.m(cVarC, o(arVar), strD, null, arVar.f20775a);
                                            }
                                        }
                                    }
                                }
                                if (zL) {
                                    continue;
                                } else {
                                    if (this.E) {
                                        com.google.android.libraries.navigation.internal.ya.ar.q(cVarB);
                                        dwVarC = cVarB.c();
                                    } else {
                                        com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
                                        dwVarC = cVar.c();
                                    }
                                    fqVar = ((com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b).f11887u;
                                    if (fqVar == null) {
                                        fqVar = fq.f12061a;
                                    }
                                    bhVar = com.google.android.libraries.navigation.internal.ace.fs.f12086w;
                                    bhVarS = bi.s(bhVar);
                                    fqVar.h(bhVarS);
                                    if (!fqVar.A.n(bhVarS.f15126d)) {
                                        fqVar2 = ((com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b).f11887u;
                                        if (fqVar2 == null) {
                                            fqVar2 = fq.f12061a;
                                        }
                                        bb bbVar2 = (bb) fqVar2.H(5);
                                        bbVar2.z(fqVar2);
                                        fp fpVar2 = (fp) bbVar2;
                                        fpVar2.E(bhVar, cx.f11733a);
                                        if (!dwVarC.f15117b.G()) {
                                            dwVarC.x();
                                        }
                                        com.google.android.libraries.navigation.internal.ace.ed edVar5 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b;
                                        fq fqVar4 = (fq) fpVar2.v();
                                        fqVar4.getClass();
                                        edVar5.f11887u = fqVar4;
                                        edVar5.f11868b |= 131072;
                                    }
                                    dmVarB = dm.b(arVar.f20775a.f13749u);
                                    if (dmVarB == null) {
                                        dmVarB = dm.INCIDENT_OTHER;
                                    }
                                    if (dmVarB == dm.INCIDENT_ROAD_CLOSED) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        ejVar3 = arVar.f20775a;
                                        if (ejVar3.f13731c == 22) {
                                            ffVar2 = (ff) ejVar3.f13732d;
                                        } else {
                                            ffVar2 = ff.f13822a;
                                        }
                                        feVar2 = ffVar2.f13833k;
                                        if (feVar2 == null) {
                                            feVar2 = fe.f13816a;
                                        }
                                        if (fd.a(feVar2.f13819c) == 2) {
                                            cfVar = com.google.android.libraries.navigation.internal.adz.f.f15826b;
                                        } else {
                                            ej ejVar11 = arVar.f20775a;
                                            EnumMap enumMap3 = com.google.android.libraries.navigation.internal.sx.e.f36243b;
                                            dmVarB2 = dm.b(ejVar11.f13749u);
                                            if (dmVarB2 == null) {
                                                dmVarB2 = dm.INCIDENT_OTHER;
                                            }
                                            cfVar = (cf) enumMap3.getOrDefault(dmVarB2, com.google.android.libraries.navigation.internal.adz.o.f15992g);
                                        }
                                    } else {
                                        ej ejVar12 = arVar.f20775a;
                                        EnumMap enumMap4 = com.google.android.libraries.navigation.internal.sx.e.f36243b;
                                        dmVarB2 = dm.b(ejVar12.f13749u);
                                        if (dmVarB2 == null) {
                                            dmVarB2 = dm.INCIDENT_OTHER;
                                        }
                                        cfVar = (cf) enumMap4.getOrDefault(dmVarB2, com.google.android.libraries.navigation.internal.adz.o.f15992g);
                                    }
                                    int iA3 = cfVar.a();
                                    com.google.android.libraries.navigation.internal.acl.j jVar4 = com.google.android.libraries.navigation.internal.acl.j.f13067a;
                                    iVar = (com.google.android.libraries.navigation.internal.acl.i) jVar4.q();
                                    com.google.android.libraries.navigation.internal.acn.ah ahVar5 = com.google.android.libraries.navigation.internal.acn.ah.f13160a;
                                    com.google.android.libraries.navigation.internal.acn.ae aeVar3 = (com.google.android.libraries.navigation.internal.acn.ae) ahVar5.q();
                                    aeVar3.e(com.google.android.libraries.navigation.internal.acn.ad.f13130s);
                                    com.google.android.libraries.navigation.internal.acn.ah ahVar6 = (com.google.android.libraries.navigation.internal.acn.ah) aeVar3.v();
                                    if (!iVar.f15117b.G()) {
                                        iVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.acl.j jVar5 = (com.google.android.libraries.navigation.internal.acl.j) iVar.f15117b;
                                    ahVar6.getClass();
                                    jVar5.f13070c = ahVar6;
                                    jVar5.f13069b |= 1;
                                    com.google.android.libraries.navigation.internal.qv.c.g(dwVarC, (com.google.android.libraries.navigation.internal.acl.j) iVar.v());
                                    mVar = (com.google.android.libraries.navigation.internal.acd.m) com.google.android.libraries.navigation.internal.acd.n.f11450a.q();
                                    if (!mVar.f15117b.G()) {
                                        mVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.acd.n nVar2 = (com.google.android.libraries.navigation.internal.acd.n) mVar.f15117b;
                                    nVar2.f11452b |= 8;
                                    nVar2.f11454d = iA3;
                                    com.google.android.libraries.navigation.internal.qv.c.f(dwVarC, (com.google.android.libraries.navigation.internal.acd.n) mVar.v());
                                    com.google.android.libraries.navigation.internal.qv.c.d(dwVarC, arVar.f20775a.f13733e);
                                    iVar2 = (com.google.android.libraries.navigation.internal.acl.i) jVar4.q();
                                    aeVar = (com.google.android.libraries.navigation.internal.acn.ae) ahVar5.q();
                                    iVar3 = (com.google.android.libraries.navigation.internal.yt.i) com.google.android.libraries.navigation.internal.yt.l.f40919a.q();
                                    if (this.f20782b) {
                                        i8 = com.google.android.libraries.navigation.internal.yt.k.f40917c;
                                    } else {
                                        i8 = com.google.android.libraries.navigation.internal.yt.k.f40916b;
                                    }
                                    if (!iVar3.f15117b.G()) {
                                        iVar3.x();
                                    }
                                    lVar = (com.google.android.libraries.navigation.internal.yt.l) iVar3.f15117b;
                                    i9 = i8 - 1;
                                    it = it2;
                                    if (i8 != 0) {
                                        throw null;
                                    }
                                    lVar.f40922c = i9;
                                    lVar.f40921b |= 1;
                                    if (!aeVar.f15117b.G()) {
                                        aeVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.acn.ah ahVar7 = (com.google.android.libraries.navigation.internal.acn.ah) aeVar.f15117b;
                                    com.google.android.libraries.navigation.internal.yt.l lVar3 = (com.google.android.libraries.navigation.internal.yt.l) iVar3.v();
                                    lVar3.getClass();
                                    ahVar7.f13167g = lVar3;
                                    ahVar7.f13162b |= 524288;
                                    if (!iVar2.f15117b.G()) {
                                        iVar2.x();
                                    }
                                    com.google.android.libraries.navigation.internal.acl.j jVar6 = (com.google.android.libraries.navigation.internal.acl.j) iVar2.f15117b;
                                    com.google.android.libraries.navigation.internal.acn.ah ahVar8 = (com.google.android.libraries.navigation.internal.acn.ah) aeVar.v();
                                    ahVar8.getClass();
                                    jVar6.f13070c = ahVar8;
                                    jVar6.f13069b |= 1;
                                    com.google.android.libraries.navigation.internal.qv.c.g(dwVarC, (com.google.android.libraries.navigation.internal.acl.j) iVar2.v());
                                    if (z6) {
                                        if (!dwVarC.f15117b.G()) {
                                            dwVarC.x();
                                        }
                                        com.google.android.libraries.navigation.internal.ace.ed edVar6 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b;
                                        edVar6.f11868b |= 128;
                                        edVar6.f11874h = 1;
                                    }
                                    int i11 = this.M;
                                    if (!dwVarC.f15117b.G()) {
                                        dwVarC.x();
                                    }
                                    com.google.android.libraries.navigation.internal.ace.ed edVar7 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarC.f15117b;
                                    edVar7.f11868b |= 256;
                                    edVar7.f11875i = i11;
                                    this.M++;
                                    aqVar = new aq(this, arVar);
                                    axVarB = com.google.android.libraries.navigation.internal.cs.ax.b(uVar, this.N);
                                    ej ejVar13 = arVar.f20775a;
                                    boolean z13 = eVarB.f21236c;
                                    boolean z14 = arVar.f20779e;
                                    z7 = this.E;
                                    iA = com.google.android.libraries.navigation.internal.cs.t.a(ejVar13, z13, z14);
                                    if (z7) {
                                        com.google.android.libraries.navigation.internal.pt.aj ajVarJ2 = com.google.android.libraries.navigation.internal.pt.ak.j();
                                        com.google.android.libraries.navigation.internal.ya.ar.q(cVarB);
                                        ajVarJ2.d(((com.google.android.libraries.navigation.internal.nt.b) cVarB).d());
                                        ((com.google.android.libraries.navigation.internal.pt.c) ajVarJ2).f32860a = axVarB;
                                        ajVarJ2.h(com.google.android.libraries.navigation.internal.pt.af.JAMCIDENTS);
                                        ajVarJ2.f(iA);
                                        er erVar2 = com.google.android.libraries.navigation.internal.cs.ah.f21897b;
                                        ajVarJ2.g(erVar2);
                                        ajVarJ2.e((com.google.android.libraries.navigation.internal.ace.b) erVar2.get(0));
                                        com.google.android.libraries.navigation.internal.pt.ak akVarI2 = ajVarJ2.i();
                                        com.google.android.libraries.navigation.internal.pt.al alVar2 = this.S;
                                        com.google.android.libraries.navigation.internal.ya.ar.q(alVar2);
                                        com.google.android.libraries.navigation.internal.ya.ar.q(null);
                                        emVar.h(new aw(alVar2, akVarI2, null, aqVar));
                                    } else {
                                        com.google.android.libraries.navigation.internal.nu.ag agVarT2 = this.O.T();
                                        com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
                                        com.google.android.libraries.navigation.internal.ow.ab abVarL2 = ((di) agVarT2).l(((com.google.android.libraries.navigation.internal.nt.a) cVar).e(), jn.WORLD_ENCODING_LAT_LNG_E7);
                                        abVarL2.o(aqVar);
                                        com.google.android.libraries.navigation.internal.pt.f fVarG2 = com.google.android.libraries.navigation.internal.pt.g.g();
                                        fVarG2.b(abVarL2);
                                        ((com.google.android.libraries.navigation.internal.pt.a) fVarG2).f32783a = axVarB;
                                        fVarG2.e(com.google.android.libraries.navigation.internal.pt.af.JAMCIDENTS);
                                        fVarG2.c(iA);
                                        fVarG2.d(com.google.android.libraries.navigation.internal.cs.ah.f21897b);
                                        emVar.h(new com.google.android.libraries.navigation.internal.pt.av(this.O.b(), fVarG2.f()));
                                    }
                                    it2 = it;
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return emVar.g();
    }

    public final er d() {
        em emVar = new em();
        com.google.android.libraries.navigation.internal.oc.j jVar = this.J;
        if (jVar != null) {
            emVar.h(jVar);
        }
        return emVar.g();
    }

    public final void e() {
        this.M = 0;
        g();
        this.f20793m = c(this.f20792l);
        i(this.f20793m, 3);
        com.google.android.libraries.navigation.internal.acv.al alVar = this.f20785e;
        if ((alVar == com.google.android.libraries.navigation.internal.acv.al.BICYCLE && this.F) || (alVar == com.google.android.libraries.navigation.internal.acv.al.WALK && this.G)) {
            if (this.f20782b) {
                return;
            }
            this.K = k(new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.br.ah
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    int i7 = at.C;
                    return true;
                }
            }, true, new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.br.ai
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    int i7 = at.C;
                    return false;
                }
            }, new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.br.aj
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    int i7 = at.C;
                    return true;
                }
            }, true, this.G, false);
            m();
            return;
        }
        com.google.android.libraries.navigation.internal.acv.al alVar2 = com.google.android.libraries.navigation.internal.acv.al.DRIVE;
        if (alVar == alVar2) {
            this.K = k(new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.br.ak
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    com.google.android.libraries.navigation.internal.cy.m mVar = (com.google.android.libraries.navigation.internal.cy.m) obj;
                    int i7 = at.C;
                    return mVar == com.google.android.libraries.navigation.internal.cy.m.HAZMAT_RESTRICTION || mVar == com.google.android.libraries.navigation.internal.cy.m.HEIGHT_RESTRICTION || mVar == com.google.android.libraries.navigation.internal.cy.m.TRUCKS_PROHIBITED_RESTRICTION || mVar == com.google.android.libraries.navigation.internal.cy.m.WEIGHT_RESTRICTION;
                }
            }, true, new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.br.al
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    int i7 = at.C;
                    return true;
                }
            }, null, false, false, false);
            m();
        } else if (alVar == alVar2 || alVar == com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER) {
            this.K = k(new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.br.am
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    com.google.android.libraries.navigation.internal.cy.m mVar = (com.google.android.libraries.navigation.internal.cy.m) obj;
                    if (mVar == com.google.android.libraries.navigation.internal.cy.m.UNPAVED_ROAD) {
                        return true;
                    }
                    at atVar = this.f20767a;
                    if (mVar == com.google.android.libraries.navigation.internal.cy.m.NARROW_ROAD && atVar.f20785e != com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER) {
                        return true;
                    }
                    if (mVar == com.google.android.libraries.navigation.internal.cy.m.FLYOVER && atVar.f20783c) {
                        return true;
                    }
                    return mVar == com.google.android.libraries.navigation.internal.cy.m.ICY_ROAD && atVar.f20783c;
                }
            }, false, new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.br.an
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    at atVar = this.f20768a;
                    com.google.android.libraries.navigation.internal.cy.m mVar = (com.google.android.libraries.navigation.internal.cy.m) obj;
                    if (mVar == com.google.android.libraries.navigation.internal.cy.m.UNPAVED_ROAD && atVar.f20782b) {
                        return true;
                    }
                    return (mVar == com.google.android.libraries.navigation.internal.cy.m.NARROW_ROAD && atVar.f20783c && atVar.f20782b) || mVar == com.google.android.libraries.navigation.internal.cy.m.FLYOVER || mVar == com.google.android.libraries.navigation.internal.cy.m.ICY_ROAD;
                }
            }, new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.br.ao
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    return ((com.google.android.libraries.navigation.internal.cy.m) obj) == com.google.android.libraries.navigation.internal.cy.m.UNPAVED_ROAD && !this.f20769a.f20782b;
                }
            }, true, true, false);
            if (this.f20785e == alVar2) {
                m();
            } else {
                m();
            }
        }
    }

    public final synchronized void f() {
        er erVarO;
        try {
            bw bwVar = this.f20781a;
            bwVar.c();
            synchronized (bwVar) {
                erVarO = er.o(bwVar.f21723c);
                bwVar.f21723c.clear();
            }
            int size = erVarO.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((com.google.android.libraries.navigation.internal.oc.k) erVarO.get(i7)).b();
            }
            Iterator it = bwVar.f21722b.iterator();
            while (it.hasNext()) {
                bwVar.f21721a.k((com.google.android.libraries.navigation.internal.nu.an) it.next());
            }
            bwVar.f21722b.clear();
            g();
            this.f20790j.e();
            if (!this.f20787g.isEmpty()) {
                bx bxVar = this.f20806z;
                nk it2 = this.f20787g.iterator();
                while (it2.hasNext()) {
                    com.google.android.libraries.navigation.internal.nu.j jVar = (com.google.android.libraries.navigation.internal.nu.j) it2.next();
                    ((com.google.android.libraries.navigation.internal.nu.a) bxVar.f21731a.a()).d(jVar);
                    ((com.google.android.libraries.navigation.internal.nu.a) bxVar.f21731a.a()).c(jVar);
                }
                this.f20787g = lr.f40142a;
            }
            k kVar = this.f20788h;
            if (kVar != null) {
                this.f20798r.n(kVar);
                this.f20788h = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g() {
        h(this.f20793m);
        int i7 = er.f39868d;
        this.f20793m = lr.f40142a;
        h(this.K.values());
        this.K = lw.f40155b;
        er erVar = this.L;
        int i8 = ((lr) erVar).f40144c;
        for (int i9 = 0; i9 < i8; i9++) {
            h(((as) erVar.get(i9)).f20780a);
        }
        this.L = lr.f40142a;
    }
}
