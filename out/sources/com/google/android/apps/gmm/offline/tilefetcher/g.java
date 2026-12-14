package com.google.android.apps.gmm.offline.tilefetcher;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f2752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f2753b;

    public g(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f2752a = aVar;
        this.f2753b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.apps.gmm.offline.routing.a aVar = (com.google.android.apps.gmm.offline.routing.a) this.f2752a.a();
        SnaptileTileWorkScheduler snaptileTileWorkSchedulerA = ((i) this.f2753b).a();
        int i7 = f.f2751b;
        return new SnaptileTileSourceFactory(new e(aVar), snaptileTileWorkSchedulerA, f.f2750a);
    }
}
