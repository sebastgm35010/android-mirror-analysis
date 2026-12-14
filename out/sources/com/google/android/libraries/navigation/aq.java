package com.google.android.libraries.navigation;

import com.google.android.libraries.navigation.internal.aef.db;

/* JADX INFO: loaded from: classes4.dex */
final class aq implements com.google.android.libraries.navigation.internal.tl.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ NavigationView f5734a;

    public aq(NavigationView navigationView) {
        this.f5734a = navigationView;
    }

    @Override // com.google.android.libraries.navigation.internal.tl.d
    public final boolean a() {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        com.google.android.libraries.navigation.internal.wf.ah ahVar = this.f5734a.f5620i.f38258a;
        com.google.android.libraries.navigation.internal.dz.c cVar = ahVar.f36549h;
        com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
        return cVar.a() == com.google.android.libraries.navigation.internal.pu.a.TRACKING && ahVar.f36542a == db.CAMERA_2D_NORTH_UP;
    }

    @Override // com.google.android.libraries.navigation.internal.tl.d
    public final /* synthetic */ boolean b() {
        return false;
    }
}
