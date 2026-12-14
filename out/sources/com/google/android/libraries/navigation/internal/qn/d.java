package com.google.android.libraries.navigation.internal.qn;

import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.fp;
import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.aci.f;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.nu.ag;
import com.google.android.libraries.navigation.internal.nu.n;
import com.google.android.libraries.navigation.internal.ny.h;
import com.google.android.libraries.navigation.internal.pf.bk;
import com.google.android.libraries.navigation.internal.qs.p;
import com.google.android.libraries.navigation.internal.qs.u;
import com.google.android.libraries.navigation.internal.qs.w;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ag f33786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bk f33787d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qo.a f33791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u f33792i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f33784a = new AtomicLong(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f33785b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f33789f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f33790g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33788e = false;

    public d(ag agVar, u uVar, bk bkVar, com.google.android.libraries.navigation.internal.qo.a aVar) {
        this.f33786c = agVar;
        this.f33792i = uVar;
        this.f33787d = bkVar;
        this.f33791h = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.h
    public final com.google.android.libraries.navigation.internal.qr.a a(com.google.android.libraries.navigation.internal.nx.d dVar) {
        com.google.android.libraries.navigation.internal.qr.d dVar2 = new com.google.android.libraries.navigation.internal.qr.d() { // from class: com.google.android.libraries.navigation.internal.qn.a
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.libraries.navigation.internal.qr.d
            public final Object a(ed edVar, com.google.android.libraries.navigation.internal.qs.d dVar3) {
                d dVar4 = this.f33772a;
                long jIncrementAndGet = dVar4.f33784a.incrementAndGet();
                com.google.android.libraries.navigation.internal.ny.a aVar = new com.google.android.libraries.navigation.internal.ny.a(jIncrementAndGet);
                bb bbVar = (bb) edVar.H(5);
                bbVar.z(edVar);
                dw dwVar = (dw) bbVar;
                if (!dwVar.f15117b.G()) {
                    dwVar.x();
                }
                ed edVar2 = (ed) dwVar.f15117b;
                ed edVar3 = ed.f11866a;
                edVar2.f11871e = null;
                edVar2.f11868b &= -9;
                fq fqVar = edVar.f11887u;
                if (fqVar == null) {
                    fqVar = fq.f12061a;
                }
                bb bbVar2 = (bb) fqVar.H(5);
                bbVar2.z(fqVar);
                fp fpVar = (fp) bbVar2;
                bh bhVar = f.f12931a;
                com.google.android.libraries.navigation.internal.aci.d dVar5 = (com.google.android.libraries.navigation.internal.aci.d) com.google.android.libraries.navigation.internal.aci.e.f12927a.q();
                if (!dVar5.f15117b.G()) {
                    dVar5.x();
                }
                com.google.android.libraries.navigation.internal.aci.e eVar = (com.google.android.libraries.navigation.internal.aci.e) dVar5.f15117b;
                eVar.f12929b |= 1;
                eVar.f12930c = jIncrementAndGet;
                fpVar.E(bhVar, (com.google.android.libraries.navigation.internal.aci.e) dVar5.v());
                if (!dwVar.f15117b.G()) {
                    dwVar.x();
                }
                ed edVar4 = (ed) dwVar.f15117b;
                fq fqVar2 = (fq) fpVar.v();
                fqVar2.getClass();
                edVar4.f11887u = fqVar2;
                edVar4.f11868b |= 131072;
                ed edVar5 = (ed) dwVar.v();
                p pVarC = dVar3 != 0 ? dVar3.c() : null;
                n nVarA = dVar4.f33786c.a(edVar5, jn.WORLD_ENCODING_LAT_LNG_E7, pVarC != null ? pVarC.a() : null);
                nVarA.p();
                c cVar = new c(dVar4, aVar, nVarA, pVarC, null);
                dVar4.f33786c.g();
                dVar4.f33785b.put(cVar.f33777b, cVar);
                dVar4.f33790g.set(true);
                return cVar;
            }
        };
        w wVar = new w(this.f33792i);
        return new com.google.android.libraries.navigation.internal.qr.a(wVar.a(dVar).c(), wVar, dVar2);
    }
}
