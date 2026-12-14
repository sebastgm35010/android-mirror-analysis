package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aco.ej;

/* JADX INFO: loaded from: classes4.dex */
final class bs implements com.google.android.libraries.navigation.internal.cy.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ej f21716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.geo.mapcore.api.model.ak f21717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f21718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.oq.s f21719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.bs.bd f21720e;

    public bs(ej ejVar, com.google.android.libraries.geo.mapcore.api.model.ak akVar, boolean z6, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.bs.bd bdVar) {
        this.f21716a = ejVar;
        this.f21717b = akVar;
        this.f21718c = z6;
        this.f21719d = sVar;
        this.f21720e = bdVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void C(Object obj) {
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void D(Object obj) {
        com.google.android.libraries.navigation.internal.nu.o oVar = (com.google.android.libraries.navigation.internal.nu.o) obj;
        com.google.android.libraries.navigation.internal.ya.an anVarB = oVar.b();
        com.google.android.libraries.geo.mapcore.api.model.z zVarA = oVar.a();
        com.google.android.libraries.navigation.internal.on.d dVarC = com.google.android.libraries.navigation.internal.on.d.c(this.f21716a, this.f21717b, anVarB);
        if (dVarC == null) {
            return;
        }
        if (this.f21718c) {
            dm dmVarB = dm.b(this.f21716a.f13749u);
            if (dmVarB == null) {
                dmVarB = dm.INCIDENT_OTHER;
            }
            int iOrdinal = dmVarB.ordinal();
            if (iOrdinal != 25 && iOrdinal != 26) {
                this.f21719d.g(new com.google.android.libraries.navigation.internal.oq.x(dVarC));
                return;
            }
        }
        this.f21719d.f(com.google.android.libraries.navigation.internal.oq.y.a(1, zVarA, this.f21720e));
    }
}
