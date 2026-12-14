package com.google.android.libraries.navigation.internal.aaf;

import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes4.dex */
final class ag implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LatLngBounds f6239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f6240b;

    public ag(LatLngBounds latLngBounds, int i7) {
        this.f6239a = latLngBounds;
        this.f6240b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ab
    public final void a(ac acVar, int i7, hw hwVar) {
        hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_UPDATE_NEW_LATLNG_BOUNDS);
        acVar.k(this.f6239a, this.f6240b, i7);
    }

    public final String toString() {
        return "CAMERA_UPDATE_NEW_LATLNG_BOUNDS";
    }
}
