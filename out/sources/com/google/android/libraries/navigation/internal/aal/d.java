package com.google.android.libraries.navigation.internal.aal;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
final class d implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LatLng f7821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ u f7823c;

    public d(u uVar, LatLng latLng, int i7) {
        this.f7821a = latLng;
        this.f7822b = i7;
        this.f7823c = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7823c.f7877e, "Camera moved during a cancellation");
        CameraPosition.Builder builder = CameraPosition.builder(awVar.d());
        builder.target(this.f7821a);
        this.f7823c.C(awVar, "CAMERA_UPDATE_NEW_LATLNG", builder.build(), this.f7822b, 3);
    }
}
