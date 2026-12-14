package com.google.android.gms.maps;

/* JADX INFO: loaded from: classes3.dex */
final class i extends com.google.android.libraries.navigation.internal.lq.aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ GoogleMap.OnMapLoadedCallback f3449a;

    public i(GoogleMap.OnMapLoadedCallback onMapLoadedCallback) {
        this.f3449a = onMapLoadedCallback;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.ax
    public final void a() {
        this.f3449a.onMapLoaded();
    }
}
