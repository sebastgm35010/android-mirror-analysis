package com.google.android.libraries.navigation.internal.bp;

import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f20684a;

    public l(n nVar) {
        this.f20684a = nVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(com.google.android.libraries.navigation.internal.bw.h hVar, com.google.android.libraries.navigation.internal.bt.a aVar) {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        com.google.android.libraries.navigation.internal.bw.b bVar = (com.google.android.libraries.navigation.internal.bw.b) hVar;
        be beVar = bVar.f21358a;
        boolean z6 = beVar.k() && beVar.f().f20980h == com.google.android.libraries.navigation.internal.acv.al.TRANSIT;
        this.f20684a.f20689b.y(bVar.f21380w);
        this.f20684a.f20689b.x(z6);
        n nVar = this.f20684a;
        nVar.f20701n = true;
        er erVar = bVar.f21366i;
        if (((lr) erVar).f40144c == 1) {
            nVar.f20690c.e((com.google.android.libraries.navigation.internal.np.p) erVar.get(0));
            n nVar2 = this.f20684a;
            nVar2.f20690c.d(nVar2.f20698k);
            this.f20684a.f20698k.clear();
        } else {
            er erVarG = nVar.f20690c.g(erVar, fu.n(nVar.f20698k));
            this.f20684a.f20698k.clear();
            this.f20684a.f20698k.addAll(erVarG);
            this.f20684a.f20690c.b();
        }
        com.google.android.libraries.geo.mapcore.api.model.as asVar = aVar.f21211b;
        n nVar3 = this.f20684a;
        if (nVar3.f20699l && asVar != null) {
            nVar3.e(asVar, bVar.f21361d);
        }
        this.f20684a.f20700m = asVar;
    }
}
