package com.google.android.libraries.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.google.android.libraries.navigation.internal.mk.bg;
import com.google.android.libraries.navigation.internal.mk.cr;
import com.google.android.libraries.navigation.internal.wf.eh;
import com.google.android.libraries.navigation.internal.wf.fg;

/* JADX INFO: loaded from: classes4.dex */
final class e implements eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f5747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ DirectionsListView f5748b;

    public e(DirectionsListView directionsListView, Bundle bundle) {
        this.f5747a = bundle;
        this.f5748b = directionsListView;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.eh
    public final void a(Navigator navigator, com.google.android.libraries.navigation.environment.ak akVar) {
        DirectionsListView directionsListView = this.f5748b;
        directionsListView.f5576a = (fg) navigator;
        if (directionsListView.f5578c) {
            Bundle bundle = this.f5747a;
            cr crVarL = new com.google.android.libraries.navigation.internal.ra.a(directionsListView.getContext().getApplicationContext(), new bg(), akVar.C(), akVar.y(), akVar.ad(), null).l();
            com.google.android.libraries.navigation.internal.to.aa aaVarA = akVar.aB().a(directionsListView.f5581f, directionsListView.f5577b);
            aaVarA.o(bundle);
            com.google.android.libraries.navigation.internal.tq.d dVar = new com.google.android.libraries.navigation.internal.tq.d(directionsListView.f5581f, aaVarA, directionsListView.getContext(), new com.google.android.libraries.navigation.internal.tq.b(new com.google.android.libraries.navigation.internal.yp.a(akVar.aC()), new com.google.android.libraries.navigation.internal.yp.a(akVar.f()), new com.google.android.libraries.navigation.internal.yp.a(akVar.bO()), new com.google.android.libraries.navigation.internal.yp.a(com.google.android.libraries.navigation.internal.ui.n.a(akVar.r())), new com.google.android.libraries.navigation.internal.ui.d(), new com.google.android.libraries.navigation.internal.ui.g(), new com.google.android.libraries.navigation.internal.ui.k(), new com.google.android.libraries.navigation.internal.yp.a(com.google.android.libraries.navigation.internal.ts.a.c(directionsListView.getContext().getApplicationContext(), akVar.bR(), akVar.bQ())), new com.google.android.libraries.navigation.internal.ui.l(directionsListView.getContext().getApplicationContext()), new com.google.android.libraries.navigation.internal.yp.a(akVar.aD()), new com.google.android.libraries.navigation.internal.yp.a(akVar.am()), new com.google.android.libraries.navigation.internal.yp.a(akVar.af())), akVar.am(), akVar.aM(), akVar.aO(), akVar.aQ(), new com.google.android.libraries.navigation.internal.mk.at(), akVar.y(), akVar.f(), null);
            Context context = directionsListView.getContext();
            com.google.android.libraries.navigation.internal.mb.b bVarF = akVar.F();
            Resources resources = directionsListView.getContext().getResources();
            com.google.android.libraries.navigation.internal.hw.m mVar = new com.google.android.libraries.navigation.internal.hw.m(directionsListView.getContext().getResources());
            com.google.android.libraries.navigation.internal.hw.m.a aVar = new com.google.android.libraries.navigation.internal.hw.m.a();
            aVar.c();
            com.google.android.libraries.navigation.internal.ug.d dVar2 = new com.google.android.libraries.navigation.internal.ug.d(directionsListView.getContext(), new com.google.android.libraries.navigation.internal.ug.g(context, bVarF, resources, mVar, aVar, akVar.at()));
            directionsListView.f5577b.b(akVar.T(), dVar, aaVarA, dVar2, akVar.as());
            crVarL.c(new com.google.android.libraries.navigation.internal.uf.ac(), directionsListView).c(dVar2);
            directionsListView.f5577b.d(bundle);
        }
        DirectionsListView directionsListView2 = this.f5748b;
        if (directionsListView2.f5579d) {
            directionsListView2.b();
        }
        DirectionsListView directionsListView3 = this.f5748b;
        if (directionsListView3.f5580e) {
            directionsListView3.a();
        }
    }
}
