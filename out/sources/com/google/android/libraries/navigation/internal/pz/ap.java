package com.google.android.libraries.navigation.internal.pz;

/* JADX INFO: loaded from: classes4.dex */
public final class ap extends h implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f33071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ao f33072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33073c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f33074e;

    public ap(com.google.android.libraries.geo.mapcore.renderer.ag agVar, boolean z6) {
        super(agVar, 0);
        this.f33074e = new com.google.android.libraries.geo.mapcore.api.model.z();
        this.f33071a = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.pz.q
    public final synchronized boolean a(x xVar, float f7) {
        ao aoVar = this.f33072b;
        if (aoVar == null) {
            return false;
        }
        return aoVar.w(xVar, this.f33071a, this.f33074e) != 1;
    }

    public final synchronized com.google.android.libraries.geo.mapcore.api.model.z f() {
        return new com.google.android.libraries.geo.mapcore.api.model.z(this.f33074e);
    }

    public final synchronized void k() {
        this.f33072b = null;
    }

    public final synchronized void l(ao aoVar) {
        this.f33072b = aoVar;
        this.f33073c = aoVar.q();
    }

    public final synchronized boolean m() {
        return this.f33073c;
    }
}
