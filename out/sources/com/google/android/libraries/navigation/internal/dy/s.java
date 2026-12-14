package com.google.android.libraries.navigation.internal.dy;

/* JADX INFO: loaded from: classes4.dex */
final class s implements com.google.android.libraries.navigation.internal.rc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ z f23423a;

    public s(z zVar) {
        this.f23423a = zVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.d
    public final void a(com.google.android.libraries.navigation.internal.rc.b bVar) {
        String str;
        com.google.android.libraries.navigation.internal.rc.h hVar = (com.google.android.libraries.navigation.internal.rc.h) bVar;
        com.google.android.libraries.navigation.internal.sn.h hVar2 = hVar.f33976b;
        if (hVar2 != null) {
            str = hVar2.f35854b;
        } else {
            com.google.android.libraries.navigation.internal.sn.f fVar = hVar.f33977c;
            str = fVar != null ? fVar.f35854b : null;
        }
        m mVar = this.f23423a.f23443m;
        mVar.f23393s = str;
        if (mVar.f23385k != null) {
            if (mVar.f23387m != com.google.android.libraries.navigation.internal.ec.c.NAVIGATION || str == null) {
                mVar.f23385k.f23508d = null;
            } else {
                mVar.f23385k.f23508d = str;
            }
        }
    }
}
