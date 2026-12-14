package com.google.android.libraries.navigation.internal.aaf;

import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes4.dex */
final class ah implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LatLngBounds f6241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f6242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f6243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f6244d;

    public ah(LatLngBounds latLngBounds, int i7, int i8, int i9) {
        this.f6241a = latLngBounds;
        this.f6242b = i7;
        this.f6243c = i8;
        this.f6244d = i9;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ab
    public final void a(ac acVar, int i7, hw hwVar) {
        hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_UPDATE_NEW_LATLNG_BOUNDS_WITH_DIMENSIONS);
        acVar.l(this.f6241a, this.f6242b, this.f6243c, this.f6244d, i7);
    }

    public final String toString() {
        return "CAMERA_UPDATE_NEW_LATLNG_BOUNDS_WITH_DIMENSIONS";
    }
}
