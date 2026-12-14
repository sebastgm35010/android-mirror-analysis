package com.google.android.libraries.navigation.internal.br;

import com.google.android.libraries.navigation.internal.aco.dm;

/* JADX INFO: loaded from: classes4.dex */
final class aq implements com.google.android.libraries.navigation.internal.cy.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ar f20773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ at f20774b;

    public aq(at atVar, ar arVar) {
        this.f20773a = arVar;
        this.f20774b = atVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void C(Object obj) {
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void D(Object obj) {
        com.google.android.libraries.navigation.internal.nu.o oVar = (com.google.android.libraries.navigation.internal.nu.o) obj;
        com.google.android.libraries.navigation.internal.ya.an anVarB = oVar.b();
        com.google.android.libraries.geo.mapcore.api.model.z zVarA = oVar.a();
        ar arVar = this.f20773a;
        com.google.android.libraries.navigation.internal.on.d dVarC = com.google.android.libraries.navigation.internal.on.d.c(arVar.f20775a, arVar.f20777c, anVarB);
        if (dVarC != null) {
            ar arVar2 = this.f20773a;
            if (!arVar2.f20779e) {
                at atVar = this.f20774b;
                atVar.f20797q.f(com.google.android.libraries.navigation.internal.oq.y.a(1, zVarA, atVar.f20795o));
                return;
            }
            dm dmVarB = dm.b(arVar2.f20775a.f13749u);
            if (dmVarB == null) {
                dmVarB = dm.INCIDENT_OTHER;
            }
            int i7 = at.C;
            int iOrdinal = dmVarB.ordinal();
            if (iOrdinal == 25 || iOrdinal == 26) {
                return;
            }
            at atVar2 = this.f20774b;
            atVar2.f20797q.g(new com.google.android.libraries.navigation.internal.oq.x(dVarC));
        }
    }
}
