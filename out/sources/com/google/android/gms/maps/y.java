package com.google.android.gms.maps;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes3.dex */
final class y extends com.google.android.libraries.navigation.internal.lq.ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ GoogleMap.OnMapLongClickListener f3609a;

    public y(GoogleMap.OnMapLongClickListener onMapLongClickListener) {
        this.f3609a = onMapLongClickListener;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.az
    public final void a(LatLng latLng) {
        this.f3609a.onMapLongClick(latLng);
    }
}
