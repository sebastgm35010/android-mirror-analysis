package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class cc implements com.google.android.libraries.navigation.internal.nu.ar, com.google.android.libraries.navigation.internal.ox.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ej f31601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile dj f31602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.jp.e f31603c;

    public cc(ej ejVar) {
        this.f31601a = ejVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ox.f
    public final ej D() {
        return this.f31601a;
    }

    @Override // com.google.android.libraries.navigation.internal.ox.f
    public final com.google.android.libraries.navigation.internal.ya.an E() {
        return com.google.android.libraries.navigation.internal.ya.an.h(this.f31602b);
    }

    @Override // com.google.android.libraries.navigation.internal.ox.f
    public final void G(com.google.android.libraries.navigation.internal.jp.e eVar) {
        this.f31603c = eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ox.f
    public final void H(dj djVar) {
        this.f31602b = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.z
    public final com.google.android.libraries.navigation.internal.ya.an b() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ar
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.adh.cy r() {
        return ((b) this.f31601a).f31448a;
    }
}
