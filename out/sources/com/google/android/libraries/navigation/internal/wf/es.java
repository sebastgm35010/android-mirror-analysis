package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.RoutingOptions;
import com.google.android.libraries.navigation.Waypoint;
import com.google.android.libraries.navigation.internal.aef.hs;
import com.google.android.libraries.navigation.internal.aef.hu;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
final class es implements com.google.android.libraries.navigation.internal.wi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Waypoint f38472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ RoutingOptions f38473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ m f38474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fg f38475d;

    public es(fg fgVar, Waypoint waypoint, RoutingOptions routingOptions, m mVar) {
        this.f38472a = waypoint;
        this.f38473b = routingOptions;
        this.f38474c = mVar;
        this.f38475d = fgVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void a(com.google.android.libraries.navigation.internal.wi.b bVar) {
        if (!((com.google.android.libraries.navigation.internal.wi.a) bVar).f38681a) {
            this.f38474c.d(fw.f38539a);
            return;
        }
        fg fgVar = this.f38475d;
        Waypoint waypoint = this.f38472a;
        RoutingOptions routingOptions = this.f38473b;
        et etVar = new et(fgVar, this.f38474c);
        hv hvVarB = ge.b(routingOptions, false, false, fgVar.f38491c);
        com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) hvVarB.H(5);
        bbVar.z(hvVarB);
        hs hsVar = (hs) bbVar;
        int i7 = hu.f17140b;
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv hvVar = (hv) hsVar.f15117b;
        hv hvVar2 = hv.f17144a;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        hvVar.f17157m = i8;
        hvVar.f17146b |= 2048;
        hv hvVar3 = (hv) hsVar.v();
        com.google.android.libraries.navigation.internal.uu.g gVar = fgVar.f38492d;
        com.google.android.libraries.navigation.internal.yc.er erVarD = Waypoint.d(ht.d(waypoint));
        int i9 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
        gVar.c(erVarD, lr.f40142a, hvVar3, routingOptions.getLocationTimeoutMs(), etVar, null, null);
    }

    @Override // com.google.android.libraries.navigation.internal.wi.c
    public final void b() {
        this.f38474c.d(fw.f38539a);
    }
}
