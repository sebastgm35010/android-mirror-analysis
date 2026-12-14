package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.acg.ap;
import com.google.android.libraries.navigation.internal.acg.bc;
import com.google.android.libraries.navigation.internal.acg.bd;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.ya.ao;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.yc.cm;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33007d = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.py.v");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bl f33009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.a f33010c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f33012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gs.f f33013g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f33015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final br f33016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final br f33017k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n f33018l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cm f33008a = new cm(new ConcurrentHashMap());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicInteger f33011e = new AtomicInteger(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f33014h = new HashMap();

    public v(com.google.android.libraries.navigation.internal.hi.d dVar, bl blVar, com.google.android.libraries.navigation.internal.gs.f fVar, n nVar, com.google.android.libraries.navigation.internal.go.k kVar, com.google.android.libraries.navigation.internal.kc.a aVar, final com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f33012f = dVar;
        this.f33009b = blVar;
        this.f33013g = fVar;
        fVar.b().a(kVar);
        this.f33018l = nVar;
        this.f33010c = aVar;
        this.f33015i = new ArrayList();
        this.f33016j = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.py.s
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) aVar2.a()).e()).f29643e);
            }
        });
        this.f33017k = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.py.t
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) aVar2.a()).e()).f29644f);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static an a(w wVar) {
        er erVar = ((aa) wVar).f32957a;
        ar.b(!erVar.isEmpty(), "No tile requests found in the batch.");
        return ((z) erVar.get(0)).d();
    }

    private final void f() {
        this.f33015i.clear();
        this.f33015i = new ArrayList();
    }

    public final synchronized List b(ao aoVar) {
        List list;
        list = (List) this.f33014h.get(aoVar);
        ar.q(list);
        this.f33014h.remove(aoVar);
        return list;
    }

    public final synchronized void c(z zVar) {
        boolean z6;
        List list = (List) this.f33014h.get(zVar.h());
        boolean z7 = false;
        if (!this.f33012f.x(com.google.android.libraries.navigation.internal.hi.y.C, false)) {
            if (list != null && !list.isEmpty()) {
                list.add(zVar);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(zVar);
            this.f33014h.put(zVar.h(), arrayList);
            n nVar = this.f33018l;
            List list2 = this.f33015i;
            if (!list2.isEmpty() && ((z) list2.get(0)).b().f32585a != ((c) zVar).f32977a.f32585a) {
                z6 = false;
                break;
            }
            er erVar = nVar.f32997c;
            int i7 = 0;
            while (true) {
                if (i7 >= ((lr) erVar).f40144c) {
                    z6 = true;
                    break;
                }
                boolean zB = ((x) erVar.get(i7)).b(list2, zVar);
                i7++;
                if (!zB) {
                    z6 = false;
                    break;
                }
            }
            boolean z8 = !z6;
            boolean z9 = (!((Boolean) this.f33016j.a()).booleanValue() || this.f33015i.isEmpty() || ((c) zVar).f32978b.equals(((z) this.f33015i.get(0)).a())) ? false : true;
            if (((Boolean) this.f33017k.a()).booleanValue() && !this.f33015i.isEmpty() && ((c) zVar).f32979c != ((z) this.f33015i.get(0)).g()) {
                z7 = true;
            }
            if (z8) {
                ((com.google.android.libraries.navigation.internal.kb.j) this.f33010c.a(com.google.android.libraries.navigation.internal.kd.q.ar)).b(com.google.android.libraries.navigation.internal.kd.m.a(1));
            }
            if (z9) {
                ((com.google.android.libraries.navigation.internal.kb.j) this.f33010c.a(com.google.android.libraries.navigation.internal.kd.q.ar)).b(com.google.android.libraries.navigation.internal.kd.m.a(2));
            }
            if (z7) {
                ((com.google.android.libraries.navigation.internal.kb.j) this.f33010c.a(com.google.android.libraries.navigation.internal.kd.q.ar)).b(com.google.android.libraries.navigation.internal.kd.m.a(3));
            }
            if (z8 || z9 || z7) {
                e(this.f33015i);
                f();
            }
            this.f33015i.add(zVar);
            if (this.f33015i.size() == 1 && this.f33018l.f32996b.f32950a > 1) {
                final List list3 = this.f33015i;
                com.google.android.libraries.navigation.internal.io.n.a(this.f33009b.schedule(com.google.android.libraries.navigation.internal.xw.f.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.py.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        v vVar = this.f33001a;
                        List list4 = list3;
                        synchronized (vVar) {
                            try {
                                if (!list4.isEmpty()) {
                                    vVar.e(list4);
                                    list4.clear();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }), 50L, TimeUnit.MILLISECONDS), this.f33009b);
            }
            if (this.f33018l.f32996b.f32950a == this.f33015i.size()) {
                e(this.f33015i);
                f();
            }
        }
    }

    public final void d(w wVar, final com.google.android.libraries.navigation.internal.gs.o oVar) {
        Iterator<E> it = ((aa) wVar).f32957a.iterator();
        while (it.hasNext()) {
            Iterator it2 = b(((z) it.next()).h()).iterator();
            while (it2.hasNext()) {
                final com.google.android.libraries.navigation.internal.qd.t tVar = (com.google.android.libraries.navigation.internal.qd.t) ((z) it2.next()).c();
                com.google.android.libraries.navigation.internal.qd.aa aaVar = tVar.f33586b;
                aaVar.f33254l.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        tVar.a(oVar);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(List list) {
        int iG;
        if (list.isEmpty()) {
            return;
        }
        n nVar = this.f33018l;
        aa aaVar = new aa(er.o(list), nVar.f32997c, nVar.f32998d, (com.google.android.libraries.navigation.internal.gf.a) nVar.f32995a.a());
        this.f33011e.incrementAndGet();
        try {
            boolean z6 = true;
            ar.b(!aaVar.f32957a.isEmpty(), "No tile requests present in the batch. Can't create a PaintRequest.");
            com.google.android.libraries.navigation.internal.acg.aj ajVar = aaVar.f32958b;
            if (ajVar == null) {
                throw new IllegalArgumentException("No paint request template found for given tile type: ".concat(String.valueOf(aaVar.f32962f.name())));
            }
            bb bbVar = (bb) ajVar.H(5);
            bbVar.z(ajVar);
            com.google.android.libraries.navigation.internal.acg.ag agVar = (com.google.android.libraries.navigation.internal.acg.ag) bbVar;
            if (!agVar.f15117b.G()) {
                agVar.x();
            }
            ((com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b).f12583c = dj.f15216a;
            er erVar = aaVar.f32957a;
            int size = erVar.size();
            for (int i7 = 0; i7 < size; i7++) {
                z zVar = (z) erVar.get(i7);
                bc bcVar = (bc) bd.f12687a.q();
                com.google.android.libraries.navigation.internal.adc.c cVar = (com.google.android.libraries.navigation.internal.adc.c) com.google.android.libraries.navigation.internal.adc.d.f14936a.q();
                int i8 = zVar.b().f32585a;
                if (!cVar.f15117b.G()) {
                    cVar.x();
                }
                com.google.android.libraries.navigation.internal.adc.d dVar = (com.google.android.libraries.navigation.internal.adc.d) cVar.f15117b;
                dVar.f14938b |= 1;
                dVar.f14939c = i8;
                int i9 = zVar.b().f32586b;
                if (!cVar.f15117b.G()) {
                    cVar.x();
                }
                com.google.android.libraries.navigation.internal.adc.d dVar2 = (com.google.android.libraries.navigation.internal.adc.d) cVar.f15117b;
                dVar2.f14938b |= 2;
                dVar2.f14940d = i9;
                int i10 = zVar.b().f32587c;
                if (!cVar.f15117b.G()) {
                    cVar.x();
                }
                com.google.android.libraries.navigation.internal.adc.d dVar3 = (com.google.android.libraries.navigation.internal.adc.d) cVar.f15117b;
                dVar3.f14938b |= 4;
                dVar3.f14941e = i10;
                com.google.android.libraries.navigation.internal.adc.d dVar4 = (com.google.android.libraries.navigation.internal.adc.d) cVar.v();
                if (!bcVar.f15117b.G()) {
                    bcVar.x();
                }
                bd bdVar = (bd) bcVar.f15117b;
                dVar4.getClass();
                bdVar.f12690c = dVar4;
                bdVar.f12689b |= 1;
                String strE = zVar.e();
                if (!bcVar.f15117b.G()) {
                    bcVar.x();
                }
                bd bdVar2 = (bd) bcVar.f15117b;
                bdVar2.f12689b |= 64;
                bdVar2.f12692e = strE;
                if (!zVar.f()) {
                    if (!bcVar.f15117b.G()) {
                        bcVar.x();
                    }
                    bd bdVar3 = (bd) bcVar.f15117b;
                    bdVar3.f12689b |= 128;
                    bdVar3.f12693f = false;
                }
                agVar.e((bd) bcVar.v());
            }
            ap apVar = ((com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b).f12585e;
            if (apVar == null) {
                apVar = ap.f12633a;
            }
            bb bbVar2 = (bb) apVar.H(5);
            bbVar2.z(apVar);
            com.google.android.libraries.navigation.internal.acg.ao aoVar = (com.google.android.libraries.navigation.internal.acg.ao) bbVar2;
            String str = aaVar.f32960d;
            if (!aoVar.f15117b.G()) {
                aoVar.x();
            }
            ap apVar2 = (ap) aoVar.f15117b;
            str.getClass();
            apVar2.f12635b |= 1;
            apVar2.f12636c = str;
            String str2 = aaVar.f32961e;
            if (!aoVar.f15117b.G()) {
                aoVar.x();
            }
            ap apVar3 = (ap) aoVar.f15117b;
            str2.getClass();
            apVar3.f12635b |= 2;
            apVar3.f12637d = str2;
            ap apVar4 = (ap) aoVar.v();
            if (!agVar.f15117b.G()) {
                agVar.x();
            }
            com.google.android.libraries.navigation.internal.acg.aj ajVar2 = (com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b;
            apVar4.getClass();
            ajVar2.f12585e = apVar4;
            ajVar2.f12582b |= 2;
            com.google.android.libraries.navigation.internal.hb.b bVarA = null;
            com.google.android.libraries.navigation.internal.pb.d dVar5 = aaVar.f32962f == an.GMM_INDOOR ? ((z) aaVar.f32957a.get(0)).b().f32588d : null;
            er erVar2 = aaVar.f32959c;
            int i11 = ((lr) erVar2).f40144c;
            for (int i12 = 0; i12 < i11; i12++) {
                ((x) erVar2.get(i12)).a(dVar5, agVar);
            }
            com.google.android.libraries.navigation.internal.acg.aj ajVar3 = (com.google.android.libraries.navigation.internal.acg.aj) agVar.v();
            com.google.android.libraries.navigation.internal.wo.b bVarD = com.google.android.libraries.navigation.internal.wo.b.d("PaintNetworkTileFetcher.sendRpc ");
            com.google.android.libraries.navigation.internal.wo.b[] bVarArr = new com.google.android.libraries.navigation.internal.wo.b[1];
            bVarArr[0] = aaVar.f32957a.isEmpty() ? com.google.android.libraries.navigation.internal.wo.b.d("EMPTY") : com.google.android.libraries.navigation.internal.wo.b.e(a(aaVar));
            com.google.android.libraries.navigation.internal.wo.b.a(bVarD, bVarArr);
            this.f33011e.get();
            try {
                if (((Boolean) this.f33017k.a()).booleanValue()) {
                    com.google.android.libraries.navigation.internal.go.i iVar = new com.google.android.libraries.navigation.internal.gt.e(this.f33013g.b()).f25249a;
                    bb bbVar3 = (bb) iVar.H(5);
                    bbVar3.z(iVar);
                    com.google.android.libraries.navigation.internal.go.f fVar = (com.google.android.libraries.navigation.internal.go.f) bbVar3;
                    er erVar3 = aaVar.f32957a;
                    if (erVar3.isEmpty()) {
                        iG = com.google.android.libraries.navigation.internal.go.h.f25072a;
                    } else {
                        ((z) erVar3.get(0)).g();
                        iG = ((z) erVar3.get(0)).g();
                    }
                    if (!fVar.f15117b.G()) {
                        fVar.x();
                    }
                    com.google.android.libraries.navigation.internal.go.i iVar2 = (com.google.android.libraries.navigation.internal.go.i) fVar.f15117b;
                    int i13 = iG - 1;
                    if (iG == 0) {
                        throw null;
                    }
                    iVar2.f25086j = i13;
                    iVar2.f25078b |= 128;
                    this.f33013g.b().f25237a = (com.google.android.libraries.navigation.internal.go.i) fVar.v();
                }
                com.google.android.libraries.navigation.internal.gt.c cVarB = this.f33013g.b();
                er erVar4 = aaVar.f32957a;
                if (erVar4.isEmpty() || !erVar4.stream().anyMatch(new Predicate() { // from class: com.google.android.libraries.navigation.internal.py.p
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        z zVar2 = (z) obj;
                        zVar2.a();
                        return zVar2.a().a();
                    }
                })) {
                    z6 = false;
                }
                if (((Boolean) this.f33016j.a()).booleanValue() && z6) {
                    bVarA = ((z) erVar4.get(0)).a();
                }
                cVarB.f25246j = bVarA;
                this.f33013g.a().a(ajVar3, new u(this, aaVar), this.f33009b);
            } catch (IllegalArgumentException e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1068)).p("Received error in creating the Paint request proto. Error:");
                com.google.android.libraries.navigation.internal.gs.o oVarB = com.google.android.libraries.navigation.internal.gs.o.b(e7);
                d(aaVar, oVarB);
                com.google.android.libraries.navigation.internal.pv.a.b(this.f33010c, a(aaVar), oVarB.e());
                this.f33008a.add(oVarB.e());
            }
        } catch (IllegalArgumentException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1069)).p("Received error in creating the Paint request proto. Refreshing client parameters. Error:");
            com.google.android.libraries.navigation.internal.gs.o oVar = com.google.android.libraries.navigation.internal.gs.o.f25227o;
            d(aaVar, oVar);
            com.google.android.libraries.navigation.internal.pv.a.b(this.f33010c, a(aaVar), oVar.e());
            this.f33008a.add(oVar.e());
        }
    }
}
