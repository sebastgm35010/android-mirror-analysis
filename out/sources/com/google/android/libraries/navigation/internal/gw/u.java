package com.google.android.libraries.navigation.internal.gw;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f25407b;

    public u(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f25406a = aVar;
        this.f25407b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.navigation.internal.ya.an a() {
        return !((com.google.android.libraries.navigation.internal.nf.f) this.f25406a.a()).f29262a.optBoolean("migrate_sessions_early_v2", false) ? com.google.android.libraries.navigation.internal.ya.a.f39427a : com.google.android.libraries.navigation.internal.ya.an.i(((at) this.f25407b).a());
    }
}
