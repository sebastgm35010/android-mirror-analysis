package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
final class cj implements com.google.android.libraries.navigation.internal.ya.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.geo.mapcore.api.model.z f30502a;

    public cj(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f30502a = zVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.as
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        com.google.android.libraries.navigation.internal.pf.ej ejVar = (com.google.android.libraries.navigation.internal.pf.ej) obj;
        if (ejVar == null || com.google.android.libraries.geo.mapcore.api.model.j.g(ejVar.e()) || ejVar.aj()) {
            return false;
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVar = cn.f30514a;
        zVar.f3783a = 0;
        zVar.f3784b = 0;
        zVar.f3785c = 0;
        com.google.android.libraries.navigation.internal.pf.ch chVarG = ejVar.g();
        if (chVarG.h()) {
            zVar.U(((com.google.android.libraries.navigation.internal.pf.m) chVarG).f31816a.f32601a);
        }
        return zVar.equals(this.f30502a);
    }
}
