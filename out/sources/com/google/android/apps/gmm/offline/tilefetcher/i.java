package com.google.android.apps.gmm.offline.tilefetcher;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f2755a;

    public i(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f2755a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final SnaptileTileWorkScheduler a() {
        return new SnaptileTileWorkScheduler(((com.google.android.libraries.navigation.internal.mz.b) this.f2755a).a());
    }
}
