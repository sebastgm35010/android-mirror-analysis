package com.google.android.gms.maps;

/* JADX INFO: loaded from: classes3.dex */
final class az extends com.google.android.libraries.navigation.internal.lq.ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ OnMapReadyCallback f3428a;

    public az(OnMapReadyCallback onMapReadyCallback) {
        this.f3428a = onMapReadyCallback;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.bb
    public final void a(com.google.android.libraries.navigation.internal.lq.k kVar) {
        this.f3428a.onMapReady(new GoogleMap(kVar));
    }
}
