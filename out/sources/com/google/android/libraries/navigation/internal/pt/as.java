package com.google.android.libraries.navigation.internal.pt;

/* JADX INFO: loaded from: classes4.dex */
final class as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ak f32834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f32835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f32836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ace.b f32837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32838e;

    public as(ak akVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
        this.f32835b = zVar;
        this.f32836c = false;
        this.f32834a = akVar;
        d dVar = (d) akVar;
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = dVar.f32874g;
        if (zVar2 != null) {
            zVar.U(zVar2);
            this.f32836c = true;
        }
        this.f32837d = dVar.f32873f;
        this.f32838e = false;
    }
}
