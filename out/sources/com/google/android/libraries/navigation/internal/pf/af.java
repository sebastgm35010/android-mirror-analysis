package com.google.android.libraries.navigation.internal.pf;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends ak {
    public af(com.google.android.libraries.navigation.internal.gb.f fVar) {
        super(fVar, com.google.android.libraries.navigation.internal.gb.n.CALLOUT_LABELS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ah a(ej ejVar, com.google.android.libraries.navigation.internal.ace.ec ecVar, int i7, float f7, com.google.android.libraries.navigation.internal.ph.a aVar, com.google.android.libraries.navigation.internal.pk.g gVar, com.google.android.libraries.navigation.internal.pm.b bVar, com.google.android.libraries.navigation.internal.qi.g gVar2, Resources resources, com.google.android.libraries.navigation.internal.ace.b bVar2, com.google.android.libraries.navigation.internal.ph.d dVar, com.google.android.libraries.navigation.internal.nu.n nVar) {
        ae aeVar = ae.f31318a;
        com.google.android.libraries.geo.mapcore.renderer.cg cgVar = com.google.android.libraries.geo.mapcore.renderer.cg.CALLOUT_LABEL;
        com.google.android.libraries.navigation.internal.ace.ed edVarR = ((com.google.android.libraries.navigation.internal.ow.ah) nVar).r();
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.acj.k.f13000b);
        edVarR.h(bhVarS);
        Object objK = edVarR.A.k(bhVarS.f15126d);
        if (((com.google.android.libraries.navigation.internal.acj.f) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f12991e) {
            cgVar = com.google.android.libraries.geo.mapcore.renderer.cg.CALLOUT_LABEL_OVER_PLACEMARKS;
        }
        ah ahVar = (ah) c();
        ahVar.x(ejVar, i7, f7, gVar, bVar, aVar, gVar2, cgVar, resources, bVar2, ecVar, dVar, nVar, aeVar);
        return ahVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ak
    protected final /* synthetic */ al b() {
        return new ah();
    }
}
