package com.google.android.apps.gmm.location.navigation;

/* JADX INFO: loaded from: classes3.dex */
final class bx implements com.google.android.libraries.navigation.internal.rc.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ by f2601a;

    public bx(by byVar) {
        this.f2601a = byVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.s
    public final void b(int i7) {
        aa aaVar;
        if (i7 == 2 && (aaVar = this.f2601a.f2603a) != null && aaVar.f()) {
            aa aaVar2 = this.f2601a.f2603a;
            if (aaVar2.f()) {
                aaVar2.nativeDidReroute(aaVar2.f2432b);
            }
        }
    }
}
