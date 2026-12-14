package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class aa extends y implements com.google.android.libraries.navigation.internal.nu.k {
    public aa(com.google.android.libraries.navigation.internal.ace.ao aoVar, com.google.android.libraries.geo.mapcore.api.model.k kVar, com.google.android.libraries.navigation.internal.ox.h hVar, com.google.android.libraries.navigation.internal.ps.by byVar, com.google.android.libraries.navigation.internal.nu.an anVar, he heVar, x xVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar, com.google.android.libraries.navigation.internal.oj.t tVar, gn gnVar, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.nu.a aVar, boolean z6) {
        super(aoVar, kVar, hVar, byVar, anVar, heVar, xVar, axVar, tVar, gnVar, sVar, aVar);
        this.f30921g.k(this.f30923i);
        this.f30921g.l(1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.ow.y
    protected final az e(y yVar, x xVar, com.google.android.libraries.navigation.internal.ox.h hVar, com.google.android.libraries.geo.mapcore.api.model.k kVar, com.google.android.libraries.navigation.internal.ps.g gVar, com.google.android.libraries.navigation.internal.ace.ao aoVar, com.google.android.libraries.navigation.internal.nu.an anVar) {
        com.google.android.libraries.navigation.internal.ace.gi giVar = aoVar.f11487c;
        if (giVar == null) {
            giVar = com.google.android.libraries.navigation.internal.ace.gi.f12135a;
        }
        List listC = y.C(giVar, kVar);
        int i7 = aoVar.f11495k;
        int i8 = aoVar.f11496l;
        int iA = com.google.android.libraries.navigation.internal.ace.cz.a(aoVar.f11490f);
        if (iA == 0) {
            iA = com.google.android.libraries.navigation.internal.ace.cz.f11752a;
        }
        com.google.android.libraries.navigation.internal.ace.ff ffVar = (com.google.android.libraries.navigation.internal.ace.ff) com.google.android.libraries.navigation.internal.ace.fg.f12033a.q();
        nk it = ((com.google.android.libraries.navigation.internal.yc.er) listC).iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.adh.x xVar2 = (com.google.android.libraries.navigation.internal.adh.x) it.next();
            y.D(ffVar, kVar.b(xVar2), xVar2, anVar, i7, i8, iA);
        }
        com.google.android.libraries.navigation.internal.nu.r rVarA = xVar.a(yVar, hVar, kVar, (com.google.android.libraries.navigation.internal.ace.fg) ffVar.v());
        if (rVarA == dp.f30616a) {
            return null;
        }
        return (az) rVarA;
    }
}
