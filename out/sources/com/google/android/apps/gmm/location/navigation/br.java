package com.google.android.apps.gmm.location.navigation;

/* JADX INFO: loaded from: classes3.dex */
final class br implements com.google.android.libraries.navigation.internal.rc.s, com.google.android.libraries.navigation.internal.rc.c, com.google.android.libraries.navigation.internal.rc.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bt f2587a;

    public br(bt btVar) {
        this.f2587a = btVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.w
    public final void av(com.google.android.libraries.navigation.internal.sn.m mVar, int i7, boolean z6) {
        SnappingTracerJni snappingTracerJni;
        if (z6 && (snappingTracerJni = this.f2587a.f2597i) != null) {
            snappingTracerJni.b(mVar.f35882a.f().f20980h, this.f2587a.f2592d.c());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rc.s
    public final void b(int i7) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        bt btVar = this.f2587a;
        SnappingTracerJni snappingTracerJni = btVar.f2597i;
        if (snappingTracerJni != null) {
            boolean z6 = i7 == 2;
            long jC = btVar.f2592d.c();
            if (snappingTracerJni.c()) {
                snappingTracerJni.nativeOnRerouteRequested(snappingTracerJni.f2435c, z6, jC);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 292)).p("SnappingTracerJni called onRerouteRequested() when stopped");
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rc.c
    public final void i(com.google.android.libraries.navigation.internal.rc.m mVar, com.google.android.libraries.navigation.internal.rc.m mVar2) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        SnappingTracerJni snappingTracerJni = this.f2587a.f2597i;
        if (snappingTracerJni != null) {
            boolean z6 = !mVar2.equals(com.google.android.libraries.navigation.internal.rc.m.OFF);
            long jC = this.f2587a.f2592d.c();
            if (snappingTracerJni.c()) {
                snappingTracerJni.nativeOnIsNavigatingChanged(snappingTracerJni.f2435c, z6, jC);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 289)).p("SnappingTracerJni called onIsNavigatingChanged() when stopped");
            }
        }
    }
}
