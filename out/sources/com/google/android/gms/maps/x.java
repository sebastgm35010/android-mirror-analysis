package com.google.android.gms.maps;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes3.dex */
final class x extends com.google.android.libraries.navigation.internal.lq.au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ GoogleMap.OnMapClickListener f3608a;

    public x(GoogleMap.OnMapClickListener onMapClickListener) {
        this.f3608a = onMapClickListener;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.av
    public final void a(LatLng latLng) {
        this.f3608a.onMapClick(latLng);
    }
}
