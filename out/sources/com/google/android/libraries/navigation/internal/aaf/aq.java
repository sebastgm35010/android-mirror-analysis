package com.google.android.libraries.navigation.internal.aaf;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
final class aq implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LatLng f6254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ float f6255b;

    public aq(LatLng latLng, float f7) {
        this.f6254a = latLng;
        this.f6255b = f7;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ab
    public final void a(ac acVar, int i7, hw hwVar) {
        hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_UPDATE_NEW_LATLNG_ZOOM);
        acVar.m(this.f6254a, this.f6255b, i7);
    }

    public final String toString() {
        return "CAMERA_UPDATE_NEW_LATLNG_ZOOM";
    }
}
