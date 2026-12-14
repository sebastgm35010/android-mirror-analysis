package com.google.android.gms.maps;

import com.google.android.gms.maps.model.MapCapabilities;

/* JADX INFO: loaded from: classes3.dex */
final class r extends com.google.android.libraries.navigation.internal.lq.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ GoogleMap.OnMapCapabilitiesChangedListener f3602a;

    public r(GoogleMap.OnMapCapabilitiesChangedListener onMapCapabilitiesChangedListener) {
        this.f3602a = onMapCapabilitiesChangedListener;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.at
    public final void aG(com.google.android.libraries.navigation.internal.lr.n nVar) {
        this.f3602a.onMapCapabilitiesChanged(new MapCapabilities(nVar));
    }
}
