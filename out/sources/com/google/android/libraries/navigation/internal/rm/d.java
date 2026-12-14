package com.google.android.libraries.navigation.internal.rm;

import com.google.android.libraries.navigation.internal.aco.by;
import com.google.android.libraries.navigation.internal.aco.jy;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.bs.af;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.ya.as;
import com.google.android.libraries.navigation.internal.yu.bp;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class d implements com.google.android.libraries.navigation.internal.uu.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ as f34139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f34140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.rl.d f34141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.uv.b f34142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ List f34143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ hv f34144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ long f34145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ j f34146h;

    public d(j jVar, as asVar, String str, com.google.android.libraries.navigation.internal.rl.d dVar, com.google.android.libraries.navigation.internal.uv.b bVar, List list, hv hvVar, long j7) {
        this.f34139a = asVar;
        this.f34140b = str;
        this.f34141c = dVar;
        this.f34142d = bVar;
        this.f34143e = list;
        this.f34144f = hvVar;
        this.f34145g = j7;
        this.f34146h = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.uu.f
    public final void a(com.google.android.libraries.navigation.internal.uu.c cVar) {
        int i7;
        synchronized (this.f34146h) {
            try {
                List list = this.f34143e;
                hv hvVar = this.f34144f;
                long j7 = this.f34145g;
                com.google.android.libraries.navigation.internal.vb.g gVar = (com.google.android.libraries.navigation.internal.vb.g) com.google.android.libraries.navigation.internal.vb.h.f37906a.q();
                int size = list.size();
                if (!gVar.f15117b.G()) {
                    gVar.x();
                }
                com.google.android.libraries.navigation.internal.vb.h hVar = (com.google.android.libraries.navigation.internal.vb.h) gVar.f15117b;
                hVar.f37908b |= 1;
                hVar.f37909c = size;
                com.google.android.libraries.navigation.internal.vb.c cVar2 = (com.google.android.libraries.navigation.internal.vb.c) com.google.android.libraries.navigation.internal.vb.f.f37899a.q();
                jy jyVar = hvVar.f17150f;
                if (jyVar == null) {
                    jyVar = jy.f14297a;
                }
                al alVarB = al.b(jyVar.f14300c);
                if (alVarB == null) {
                    alVarB = al.MIXED;
                }
                int iOrdinal = alVarB.ordinal();
                if (iOrdinal == 0) {
                    i7 = com.google.android.libraries.navigation.internal.vb.e.f37893b;
                } else if (iOrdinal == 1) {
                    i7 = com.google.android.libraries.navigation.internal.vb.e.f37894c;
                } else if (iOrdinal == 2) {
                    i7 = com.google.android.libraries.navigation.internal.vb.e.f37895d;
                } else if (iOrdinal != 5) {
                    i7 = iOrdinal != 9 ? com.google.android.libraries.navigation.internal.vb.e.f37892a : com.google.android.libraries.navigation.internal.vb.e.f37897f;
                } else {
                    i7 = com.google.android.libraries.navigation.internal.vb.e.f37896e;
                }
                if (!cVar2.f15117b.G()) {
                    cVar2.x();
                }
                bi biVar = cVar2.f15117b;
                com.google.android.libraries.navigation.internal.vb.f fVar = (com.google.android.libraries.navigation.internal.vb.f) biVar;
                int i8 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                fVar.f37902c = i8;
                fVar.f37901b |= 1;
                by byVar = hvVar.f17152h;
                if (byVar == null) {
                    byVar = by.f13522a;
                }
                boolean z6 = byVar.f13526d;
                if (!biVar.G()) {
                    cVar2.x();
                }
                bi biVar2 = cVar2.f15117b;
                com.google.android.libraries.navigation.internal.vb.f fVar2 = (com.google.android.libraries.navigation.internal.vb.f) biVar2;
                fVar2.f37901b |= 2;
                fVar2.f37903d = z6;
                by byVar2 = hvVar.f17152h;
                if (byVar2 == null) {
                    byVar2 = by.f13522a;
                }
                boolean z7 = byVar2.f13525c;
                if (!biVar2.G()) {
                    cVar2.x();
                }
                bi biVar3 = cVar2.f15117b;
                com.google.android.libraries.navigation.internal.vb.f fVar3 = (com.google.android.libraries.navigation.internal.vb.f) biVar3;
                fVar3.f37901b |= 4;
                fVar3.f37904e = z7;
                if (!biVar3.G()) {
                    cVar2.x();
                }
                com.google.android.libraries.navigation.internal.vb.f fVar4 = (com.google.android.libraries.navigation.internal.vb.f) cVar2.f15117b;
                fVar4.f37901b |= 8;
                fVar4.f37905f = j7;
                com.google.android.libraries.navigation.internal.vb.f fVar5 = (com.google.android.libraries.navigation.internal.vb.f) cVar2.v();
                if (!gVar.f15117b.G()) {
                    gVar.x();
                }
                com.google.android.libraries.navigation.internal.vb.h hVar2 = (com.google.android.libraries.navigation.internal.vb.h) gVar.f15117b;
                fVar5.getClass();
                hVar2.f37910d = fVar5;
                hVar2.f37908b |= 2;
                com.google.android.libraries.navigation.internal.vb.h hVar3 = (com.google.android.libraries.navigation.internal.vb.h) gVar.v();
                com.google.android.libraries.navigation.internal.vb.a aVar = (com.google.android.libraries.navigation.internal.vb.a) com.google.android.libraries.navigation.internal.vb.b.f37887a.q();
                if (!aVar.f15117b.G()) {
                    aVar.x();
                }
                com.google.android.libraries.navigation.internal.vb.b bVar = (com.google.android.libraries.navigation.internal.vb.b) aVar.f15117b;
                hVar3.getClass();
                bVar.f37890c = hVar3;
                bVar.f37889b |= 1;
                com.google.android.libraries.navigation.internal.vb.b bVar2 = (com.google.android.libraries.navigation.internal.vb.b) aVar.v();
                j jVar = this.f34146h;
                jVar.B(this.f34140b, bp.f41089f, jVar.f34158c.c() - this.f34146h.f34171p, bVar2);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f34142d.d(cVar);
    }

    @Override // com.google.android.libraries.navigation.internal.uu.f
    public final void b(af afVar) {
        boolean zA = this.f34139a.a(afVar);
        synchronized (this.f34146h) {
            try {
                j jVar = this.f34146h;
                jVar.B(this.f34140b, bp.f41090g, jVar.f34158c.c() - this.f34146h.f34171p, null);
                if (zA) {
                    this.f34146h.f34165j.d();
                    this.f34146h.f34165j.c();
                    j jVar2 = this.f34146h;
                    bd bdVar = jVar2.f34166k.f34124e;
                    jVar2.f34166k = com.google.android.libraries.navigation.internal.rl.e.b(afVar, jVar2.f34159d);
                    j jVar3 = this.f34146h;
                    jVar3.q(jVar3.f34166k, bdVar, this.f34141c);
                    j jVar4 = this.f34146h;
                    if (jVar4.f34162g) {
                        jVar4.n();
                    }
                }
                j jVar5 = this.f34146h;
                jVar5.B(this.f34140b, bp.f41088e, jVar5.f34158c.c() - this.f34146h.f34171p, null);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f34142d.d(zA ? com.google.android.libraries.navigation.internal.uu.c.OK : com.google.android.libraries.navigation.internal.uu.c.NAVIGATION_DISALLOWED);
    }
}
