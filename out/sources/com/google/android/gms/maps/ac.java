package com.google.android.gms.maps;

/* JADX INFO: loaded from: classes3.dex */
final class ac extends com.google.android.libraries.navigation.internal.lq.ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ OnMapReadyCallback f3309a;

    public ac(OnMapReadyCallback onMapReadyCallback) {
        this.f3309a = onMapReadyCallback;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.bb
    public final void a(com.google.android.libraries.navigation.internal.lq.k kVar) {
        this.f3309a.onMapReady(new GoogleMap(kVar));
    }
}
