package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ac implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ca f32968a;

    public ac(ca caVar) {
        this.f32968a = caVar;
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final void a(com.google.android.libraries.navigation.internal.pb.d dVar, com.google.android.libraries.navigation.internal.acg.ag agVar) {
        fu fuVar = ((com.google.android.libraries.navigation.internal.ps.b) this.f32968a).f32491f;
        if (fuVar.isEmpty()) {
            return;
        }
        com.google.android.libraries.navigation.internal.aay.a aVar = (com.google.android.libraries.navigation.internal.aay.a) com.google.android.libraries.navigation.internal.aay.b.f8404a.q();
        nj njVarListIterator = fuVar.listIterator();
        while (njVarListIterator.hasNext()) {
            com.google.android.libraries.geo.mapcore.api.model.j jVar = (com.google.android.libraries.geo.mapcore.api.model.j) njVarListIterator.next();
            com.google.android.libraries.navigation.internal.zw.a aVar2 = (com.google.android.libraries.navigation.internal.zw.a) com.google.android.libraries.navigation.internal.zw.b.f42720a.q();
            long j7 = jVar.f3755b;
            if (!aVar2.f15117b.G()) {
                aVar2.x();
            }
            bi biVar = aVar2.f15117b;
            com.google.android.libraries.navigation.internal.zw.b bVar = (com.google.android.libraries.navigation.internal.zw.b) biVar;
            bVar.f42722b |= 1;
            bVar.f42723c = j7;
            long j8 = jVar.f3756c;
            if (!biVar.G()) {
                aVar2.x();
            }
            com.google.android.libraries.navigation.internal.zw.b bVar2 = (com.google.android.libraries.navigation.internal.zw.b) aVar2.f15117b;
            bVar2.f42722b |= 2;
            bVar2.f42724d = j8;
            com.google.android.libraries.navigation.internal.zw.b bVar3 = (com.google.android.libraries.navigation.internal.zw.b) aVar2.v();
            if (!aVar.f15117b.G()) {
                aVar.x();
            }
            com.google.android.libraries.navigation.internal.aay.b bVar4 = (com.google.android.libraries.navigation.internal.aay.b) aVar.f15117b;
            bVar3.getClass();
            bz bzVar = bVar4.f8407c;
            if (!bzVar.c()) {
                bVar4.f8407c = bi.y(bzVar);
            }
            bVar4.f8407c.add(bVar3);
        }
        com.google.android.libraries.navigation.internal.acd.a aVar3 = (com.google.android.libraries.navigation.internal.acd.a) com.google.android.libraries.navigation.internal.acd.b.f11410a.q();
        aVar3.E(com.google.android.libraries.navigation.internal.aay.b.f8405b, (com.google.android.libraries.navigation.internal.aay.b) aVar.v());
        agVar.f((com.google.android.libraries.navigation.internal.acd.b) aVar3.v());
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final boolean b(List list, z zVar) {
        return true;
    }
}
