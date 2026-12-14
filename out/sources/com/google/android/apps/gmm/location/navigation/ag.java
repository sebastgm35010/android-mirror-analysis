package com.google.android.apps.gmm.location.navigation;

/* JADX INFO: loaded from: classes3.dex */
final class ag implements com.google.android.libraries.navigation.internal.rc.c, com.google.android.libraries.navigation.internal.rc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ak f2458a;

    public ag(ak akVar) {
        this.f2458a = akVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.d
    public final void a(com.google.android.libraries.navigation.internal.rc.b bVar) {
        com.google.android.libraries.navigation.internal.rc.h hVar = (com.google.android.libraries.navigation.internal.rc.h) bVar;
        boolean z6 = hVar.f33975a != com.google.android.libraries.navigation.internal.rc.m.OFF;
        ak akVar = this.f2458a;
        akVar.f2478s = z6;
        com.google.android.libraries.navigation.internal.sn.f fVar = hVar.f33977c;
        if (fVar != null) {
            akVar.f2477r = fVar.f35860e;
        } else {
            com.google.android.libraries.navigation.internal.sn.h hVar2 = hVar.f33976b;
            if (hVar2 != null) {
                akVar.f2477r = hVar2.c().f34054b.f20980h;
            }
        }
        this.f2458a.j();
    }

    @Override // com.google.android.libraries.navigation.internal.rc.c
    public final void i(com.google.android.libraries.navigation.internal.rc.m mVar, com.google.android.libraries.navigation.internal.rc.m mVar2) {
        boolean z6 = mVar2 != com.google.android.libraries.navigation.internal.rc.m.OFF;
        ak akVar = this.f2458a;
        akVar.f2478s = z6;
        if (mVar2 != com.google.android.libraries.navigation.internal.rc.m.GUIDING) {
            akVar.f2479t = com.google.android.libraries.navigation.internal.bs.be.f21000c;
        }
        if (z6) {
            akVar.f2466g.f();
        }
        this.f2458a.j();
    }
}
