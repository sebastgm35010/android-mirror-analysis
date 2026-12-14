package com.google.android.libraries.navigation.internal.hc;

import com.google.android.libraries.navigation.internal.abb.nn;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;

/* JADX INFO: loaded from: classes4.dex */
final class ac implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f25743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gt.c f25744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.io.ai f25745c;

    public ac(com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.io.ai aiVar) {
        this.f25743a = aVar;
        this.f25745c = aiVar;
        com.google.android.libraries.navigation.internal.gt.c cVar = new com.google.android.libraries.navigation.internal.gt.c();
        this.f25744b = cVar;
        com.google.android.libraries.navigation.internal.aef.aj ajVar = com.google.android.libraries.navigation.internal.aef.aj.REPORT_NAVIGATION_SESSION_EVENTS_REQUEST;
        cVar.f25244h = com.google.android.libraries.navigation.internal.go.a.GMM_API;
        com.google.android.libraries.navigation.internal.go.f fVar = (com.google.android.libraries.navigation.internal.go.f) com.google.android.libraries.navigation.internal.go.i.f25076a.q();
        if (!fVar.f15117b.G()) {
            fVar.x();
        }
        bi biVar = fVar.f15117b;
        com.google.android.libraries.navigation.internal.go.i iVar = (com.google.android.libraries.navigation.internal.go.i) biVar;
        iVar.f25078b |= 64;
        iVar.f25085i = false;
        if (!biVar.G()) {
            fVar.x();
        }
        com.google.android.libraries.navigation.internal.go.i.b((com.google.android.libraries.navigation.internal.go.i) fVar.f15117b);
        if (!fVar.f15117b.G()) {
            fVar.x();
        }
        bi biVar2 = fVar.f15117b;
        com.google.android.libraries.navigation.internal.go.i iVar2 = (com.google.android.libraries.navigation.internal.go.i) biVar2;
        iVar2.f25078b |= 1;
        iVar2.f25079c = false;
        if (!biVar2.G()) {
            fVar.x();
        }
        bi biVar3 = fVar.f15117b;
        com.google.android.libraries.navigation.internal.go.i iVar3 = (com.google.android.libraries.navigation.internal.go.i) biVar3;
        iVar3.f25078b |= 8;
        iVar3.f25082f = false;
        if (!biVar3.G()) {
            fVar.x();
        }
        bi biVar4 = fVar.f15117b;
        com.google.android.libraries.navigation.internal.go.i iVar4 = (com.google.android.libraries.navigation.internal.go.i) biVar4;
        iVar4.f25078b |= 2;
        iVar4.f25080d = false;
        if (!biVar4.G()) {
            fVar.x();
        }
        bi biVar5 = fVar.f15117b;
        com.google.android.libraries.navigation.internal.go.i iVar5 = (com.google.android.libraries.navigation.internal.go.i) biVar5;
        iVar5.f25078b |= 32;
        iVar5.f25084h = true;
        if (!biVar5.G()) {
            fVar.x();
        }
        com.google.android.libraries.navigation.internal.go.i.c((com.google.android.libraries.navigation.internal.go.i) fVar.f15117b);
        int i7 = com.google.android.libraries.navigation.internal.go.h.f25072a;
        if (!fVar.f15117b.G()) {
            fVar.x();
        }
        bi biVar6 = fVar.f15117b;
        com.google.android.libraries.navigation.internal.go.i iVar6 = (com.google.android.libraries.navigation.internal.go.i) biVar6;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        iVar6.f25086j = i8;
        iVar6.f25078b |= 128;
        if (!biVar6.G()) {
            fVar.x();
        }
        com.google.android.libraries.navigation.internal.go.i iVar7 = (com.google.android.libraries.navigation.internal.go.i) fVar.f15117b;
        iVar7.f25078b |= 16;
        iVar7.f25083g = false;
        cVar.f25237a = (com.google.android.libraries.navigation.internal.go.i) fVar.v();
        com.google.android.libraries.navigation.internal.go.j jVar = (com.google.android.libraries.navigation.internal.go.j) com.google.android.libraries.navigation.internal.go.k.f25088a.q();
        if (!jVar.f15117b.G()) {
            jVar.x();
        }
        bi biVar7 = jVar.f15117b;
        com.google.android.libraries.navigation.internal.go.k kVar = (com.google.android.libraries.navigation.internal.go.k) biVar7;
        kVar.f25090b |= 8;
        kVar.f25094f = 0;
        if (!biVar7.G()) {
            jVar.x();
        }
        bi biVar8 = jVar.f15117b;
        com.google.android.libraries.navigation.internal.go.k kVar2 = (com.google.android.libraries.navigation.internal.go.k) biVar8;
        kVar2.f25090b |= 2;
        kVar2.f25092d = 3;
        if (!biVar8.G()) {
            jVar.x();
        }
        com.google.android.libraries.navigation.internal.go.k.b((com.google.android.libraries.navigation.internal.go.k) jVar.f15117b);
        if (!jVar.f15117b.G()) {
            jVar.x();
        }
        com.google.android.libraries.navigation.internal.go.k kVar3 = (com.google.android.libraries.navigation.internal.go.k) jVar.f15117b;
        kVar3.f25090b |= 4;
        kVar3.f25093e = 30000L;
        cVar.a((com.google.android.libraries.navigation.internal.go.k) jVar.v());
        com.google.android.libraries.navigation.internal.go.n nVar = (com.google.android.libraries.navigation.internal.go.n) com.google.android.libraries.navigation.internal.go.o.f25103a.q();
        if (!nVar.f15117b.G()) {
            nVar.x();
        }
        com.google.android.libraries.navigation.internal.go.o.b((com.google.android.libraries.navigation.internal.go.o) nVar.f15117b);
        cVar.b((com.google.android.libraries.navigation.internal.go.o) nVar.v());
        cVar.f25242f = ajVar;
        cVar.f25243g = (dg) nn.f9489a.H(7);
        com.google.android.libraries.navigation.internal.go.b bVar = (com.google.android.libraries.navigation.internal.go.b) com.google.android.libraries.navigation.internal.go.e.f25065a.q();
        int i9 = com.google.android.libraries.navigation.internal.go.d.f25062a;
        if (!bVar.f15117b.G()) {
            bVar.x();
        }
        bi biVar9 = bVar.f15117b;
        com.google.android.libraries.navigation.internal.go.e eVar = (com.google.android.libraries.navigation.internal.go.e) biVar9;
        int i10 = i9 - 1;
        if (i9 == 0) {
            throw null;
        }
        eVar.f25069d = i10;
        eVar.f25067b |= 2;
        if (!biVar9.G()) {
            bVar.x();
        }
        com.google.android.libraries.navigation.internal.go.e eVar2 = (com.google.android.libraries.navigation.internal.go.e) bVar.f15117b;
        eVar2.f25067b |= 4;
        eVar2.f25070e = 0;
        cVar.f25240d = (com.google.android.libraries.navigation.internal.go.e) bVar.v();
    }

    @Override // com.google.android.libraries.navigation.internal.gs.f
    public final /* synthetic */ com.google.android.libraries.navigation.internal.gs.g a() {
        return new ad(this);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.f
    public final com.google.android.libraries.navigation.internal.gt.c b() {
        return this.f25744b;
    }

    @Override // com.google.android.libraries.navigation.internal.hc.ab
    public final /* synthetic */ ad c() {
        return new ad(this);
    }
}
