package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
final class ci implements com.google.android.libraries.navigation.internal.ya.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f30501a;

    public ci(long j7) {
        this.f30501a = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.as
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        long j7 = this.f30501a;
        com.google.android.libraries.navigation.internal.pf.ej ejVar = (com.google.android.libraries.navigation.internal.pf.ej) obj;
        return com.google.android.libraries.geo.mapcore.api.model.j.g(j7) && ejVar != null && !ejVar.aj() && ejVar.e() == j7 && ejVar.g().h();
    }
}
