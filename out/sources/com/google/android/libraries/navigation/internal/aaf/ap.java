package com.google.android.libraries.navigation.internal.aaf;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
final class ap implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LatLng f6253a;

    public ap(LatLng latLng) {
        this.f6253a = latLng;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ab
    public final void a(ac acVar, int i7, hw hwVar) {
        hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_UPDATE_NEW_LATLNG);
        acVar.j(this.f6253a, i7);
    }

    public final String toString() {
        return "CAMERA_UPDATE_NEW_LATLNG";
    }
}
