package com.google.android.libraries.navigation.internal.ow;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class d implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dp f30548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.geo.mapcore.renderer.ax f30549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.oq.s f30550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.oj.t f30551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Context f30552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ gn f30553f;

    public d(dp dpVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar, gn gnVar, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.oj.t tVar, Context context) {
        this.f30548a = dpVar;
        this.f30549b = axVar;
        this.f30553f = gnVar;
        this.f30550c = sVar;
        this.f30551d = tVar;
        this.f30552e = context;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.x
    public final com.google.android.libraries.navigation.internal.nu.r a(com.google.android.libraries.navigation.internal.nu.g gVar, com.google.android.libraries.navigation.internal.ox.h hVar, com.google.android.libraries.geo.mapcore.api.model.k kVar, com.google.android.libraries.navigation.internal.ace.fg fgVar) {
        float f7 = this.f30552e.getResources().getDisplayMetrics().density;
        dp dpVar = this.f30548a;
        return new az(dpVar, dpVar.f30618b, this.f30549b, this.f30553f, this.f30550c, this.f30551d, f7, fgVar, gVar, hVar, kVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ow.x
    public final w b(y yVar, com.google.android.libraries.navigation.internal.ps.g gVar) {
        com.google.android.libraries.geo.mapcore.renderer.ag agVar;
        int iOrdinal = (gVar != null ? gVar.f32678e : com.google.android.libraries.navigation.internal.ps.at.DEFAULT).ordinal();
        if (iOrdinal == 1) {
            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.CLIENT_INJECTED_AREAS_ABOVE_LABELS;
        } else if (iOrdinal != 2) {
            agVar = iOrdinal != 3 ? com.google.android.libraries.geo.mapcore.renderer.cc.CLIENT_INJECTED_DRAW_ORDER : com.google.android.libraries.geo.mapcore.renderer.ch.NAV_POLYLINE;
        } else {
            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.CLIENT_INJECTED_AREAS_ABOVE_LABELS_AND_CALLOUTS;
        }
        return new w(yVar, agVar);
    }
}
