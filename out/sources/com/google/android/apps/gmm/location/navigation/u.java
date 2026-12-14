package com.google.android.apps.gmm.location.navigation;

import com.google.android.apps.gmm.jni.util.NativeToJavaExecutor;
import com.google.android.libraries.navigation.environment.cp;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class u implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w f2697a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f2698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.a f2699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f2700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final bt f2701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f2702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f2703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rc.n f2704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f2705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f2706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.b f2707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ze.bl f2708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rh.d f2709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Executor f2710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final k f2711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.an f2712p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final cp f2713q;

    public u(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.a aVar, com.google.android.libraries.navigation.internal.ir.e eVar, bt btVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.ya.br brVar, com.google.android.libraries.navigation.internal.rc.n nVar, String str, String str2, com.google.android.libraries.navigation.internal.ir.b bVar2, com.google.android.libraries.navigation.internal.ze.bl blVar, cp cpVar, com.google.android.libraries.navigation.internal.rh.d dVar2, Executor executor, k kVar, com.google.android.libraries.navigation.internal.ya.an anVar) {
        this.f2698b = bVar;
        this.f2699c = aVar;
        this.f2700d = eVar;
        this.f2701e = btVar;
        this.f2702f = dVar;
        this.f2703g = brVar;
        this.f2704h = nVar;
        this.f2705i = str;
        this.f2706j = str2;
        this.f2707k = bVar2;
        this.f2708l = blVar;
        this.f2713q = cpVar;
        this.f2709m = dVar2;
        this.f2710n = executor;
        this.f2711o = kVar;
        this.f2712p = anVar;
    }

    public static boolean i(com.google.android.libraries.navigation.internal.acv.al alVar) {
        return alVar == com.google.android.libraries.navigation.internal.acv.al.DRIVE || alVar == com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER;
    }

    private final boolean k() {
        w wVar = this.f2697a;
        if (wVar == null) {
            return false;
        }
        wVar.c();
        this.f2697a = null;
        return true;
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final com.google.android.libraries.navigation.internal.di.n a(long j7) {
        w wVar = this.f2697a;
        if (wVar != null) {
            return wVar.a(j7);
        }
        throw new IllegalStateException("locationIntegrationAlgorithm == null");
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final com.google.android.libraries.navigation.internal.abt.ba b(com.google.android.libraries.navigation.internal.abt.ay ayVar) {
        w wVar = this.f2697a;
        return wVar != null ? wVar.b(ayVar) : com.google.android.libraries.navigation.internal.abt.ba.f10957a;
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void c() {
        k();
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void d(long j7) {
        w wVar = this.f2697a;
        if (wVar != null) {
            wVar.d(j7);
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void e() {
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void f() {
        w wVar = this.f2697a;
        if (wVar != null) {
            wVar.f();
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void g(long j7, com.google.android.libraries.navigation.internal.bs.be beVar) {
        w wVar = this.f2697a;
        if (wVar != null) {
            wVar.g(j7, beVar);
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.x
    public final boolean h() {
        return this.f2697a != null;
    }

    @Override // com.google.android.apps.gmm.location.navigation.x
    public final boolean j(com.google.android.libraries.navigation.internal.acv.al alVar, boolean z6, boolean z7) {
        if (!z6) {
            return k();
        }
        if (i(alVar)) {
            if (!(this.f2697a instanceof by)) {
                k();
                com.google.android.libraries.navigation.internal.ya.ar.l(this.f2712p.g(), "Cannot perform road snapping without a SnaptileStore");
                com.google.android.libraries.navigation.internal.mb.b bVar = this.f2698b;
                com.google.android.libraries.navigation.internal.fw.p pVar = (com.google.android.libraries.navigation.internal.fw.p) this.f2712p.c();
                com.google.android.libraries.navigation.internal.rc.n nVar = this.f2704h;
                String str = this.f2705i;
                String str2 = this.f2706j;
                com.google.android.libraries.navigation.internal.gk.d dVar = this.f2702f;
                com.google.android.libraries.navigation.internal.ir.e eVar = this.f2700d;
                com.google.android.libraries.navigation.internal.ir.b bVar2 = this.f2707k;
                com.google.android.libraries.navigation.internal.ze.bl blVar = this.f2708l;
                cp cpVar = this.f2713q;
                com.google.android.libraries.navigation.internal.rh.d dVar2 = this.f2709m;
                Executor executor = this.f2710n;
                com.google.android.libraries.navigation.internal.kc.a aVar = this.f2699c;
                k kVar = this.f2711o;
                com.google.android.libraries.navigation.internal.ya.br brVar = this.f2703g;
                com.google.android.libraries.navigation.internal.gk.q qVarB = dVar.b();
                com.google.android.libraries.navigation.internal.abt.p pVar2 = (com.google.android.libraries.navigation.internal.abt.p) brVar.a();
                bt btVar = this.f2701e;
                NativeToJavaExecutor nativeToJavaExecutor = new NativeToJavaExecutor(executor);
                long jD = pVar.d();
                long jA = btVar != null ? btVar.a() : 0L;
                byte[] bArrM = qVarB.C().m();
                byte[] bArrM2 = pVar2.m();
                com.google.android.libraries.navigation.internal.abl.a aVar2 = (com.google.android.libraries.navigation.internal.abl.a) com.google.android.libraries.navigation.internal.abl.f.f10714a.q();
                if (!aVar2.f15117b.G()) {
                    aVar2.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar = aVar2.f15117b;
                com.google.android.libraries.navigation.internal.abl.f fVar = (com.google.android.libraries.navigation.internal.abl.f) biVar;
                fVar.f10716b |= 1;
                fVar.f10717c = false;
                if (!biVar.G()) {
                    aVar2.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar2 = aVar2.f15117b;
                com.google.android.libraries.navigation.internal.abl.f fVar2 = (com.google.android.libraries.navigation.internal.abl.f) biVar2;
                fVar2.f10716b |= 32;
                fVar2.f10722h = false;
                if (!biVar2.G()) {
                    aVar2.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar3 = aVar2.f15117b;
                com.google.android.libraries.navigation.internal.abl.f fVar3 = (com.google.android.libraries.navigation.internal.abl.f) biVar3;
                fVar3.f10716b |= 2;
                fVar3.f10718d = false;
                if (!biVar3.G()) {
                    aVar2.x();
                }
                com.google.android.libraries.navigation.internal.abl.f fVar4 = (com.google.android.libraries.navigation.internal.abl.f) aVar2.f15117b;
                fVar4.f10716b |= 4;
                fVar4.f10719e = false;
                Set setA = cpVar.a();
                if (!aVar2.f15117b.G()) {
                    aVar2.x();
                }
                com.google.android.libraries.navigation.internal.abl.f fVar5 = (com.google.android.libraries.navigation.internal.abl.f) aVar2.f15117b;
                com.google.android.libraries.navigation.internal.adh.bq bqVar = fVar5.f10721g;
                if (!bqVar.c()) {
                    fVar5.f10721g = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
                }
                for (Iterator it = setA.iterator(); it.hasNext(); it = it) {
                    fVar5.f10721g.h(((com.google.android.libraries.navigation.internal.abl.e) it.next()).f10713g);
                }
                com.google.android.libraries.navigation.internal.abl.b bVar3 = (com.google.android.libraries.navigation.internal.abl.b) com.google.android.libraries.navigation.internal.abl.c.f10701a.q();
                if (!bVar3.f15117b.G()) {
                    bVar3.x();
                }
                com.google.android.libraries.navigation.internal.abl.c cVar = (com.google.android.libraries.navigation.internal.abl.c) bVar3.f15117b;
                cVar.f10703b |= 1;
                cVar.f10704c = 0;
                if (!aVar2.f15117b.G()) {
                    aVar2.x();
                }
                long j7 = kVar.f2664a;
                com.google.android.libraries.navigation.internal.abl.f fVar6 = (com.google.android.libraries.navigation.internal.abl.f) aVar2.f15117b;
                com.google.android.libraries.navigation.internal.abl.c cVar2 = (com.google.android.libraries.navigation.internal.abl.c) bVar3.v();
                cVar2.getClass();
                fVar6.f10720f = cVar2;
                fVar6.f10716b |= 8;
                by byVar = new by(bVar, pVar, nVar, new aa(jD, jA, nativeToJavaExecutor, bArrM, false, str, str2, j7, bArrM2, ((com.google.android.libraries.navigation.internal.abl.f) aVar2.v()).m()), qVarB.f25036a.aK, cpVar, eVar, bVar2, blVar, dVar2, aVar);
                this.f2697a = byVar;
                byVar.e();
                return true;
            }
        } else if (!(this.f2697a instanceof bp)) {
            k();
            com.google.android.libraries.navigation.internal.mb.b bVar4 = this.f2698b;
            com.google.android.libraries.navigation.internal.kc.a aVar3 = this.f2699c;
            com.google.android.libraries.navigation.internal.ir.e eVar2 = this.f2700d;
            com.google.android.libraries.navigation.internal.gk.d dVar3 = this.f2702f;
            com.google.android.libraries.navigation.internal.ya.br brVar2 = this.f2703g;
            com.google.android.libraries.navigation.internal.gk.q qVarB2 = dVar3.b();
            com.google.android.libraries.navigation.internal.abt.p pVar3 = (com.google.android.libraries.navigation.internal.abt.p) brVar2.a();
            bt btVar2 = this.f2701e;
            bp bpVar = new bp(bVar4, aVar3, eVar2, new z(btVar2 != null ? btVar2.a() : 0L, qVarB2.C().m(), alVar != com.google.android.libraries.navigation.internal.acv.al.WALK, pVar3.m()));
            this.f2697a = bpVar;
            bpVar.e();
            return true;
        }
        return false;
    }
}
