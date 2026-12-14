package com.google.android.libraries.navigation.internal.nu;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f29520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ace.b f29521b;

    public m() {
        this.f29520a = new com.google.android.libraries.geo.mapcore.api.model.z();
        this.f29521b = com.google.android.libraries.navigation.internal.ace.b.BOTTOM_LEFT;
    }

    public final void a(m mVar) {
        this.f29520a.U(mVar.f29520a);
        this.f29521b = mVar.f29521b;
    }

    public final void b(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f29520a.U(zVar);
    }

    public m(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
        this.f29520a = zVar2;
        this.f29521b = com.google.android.libraries.navigation.internal.ace.b.BOTTOM_LEFT;
        zVar2.U(zVar);
        this.f29521b = bVar;
    }
}
