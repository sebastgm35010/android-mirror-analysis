package com.google.android.libraries.navigation.internal.aal;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
final class e implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LatLng f7824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ float f7825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f7826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ u f7827d;

    public e(u uVar, LatLng latLng, float f7, int i7) {
        this.f7824a = latLng;
        this.f7825b = f7;
        this.f7826c = i7;
        this.f7827d = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7827d.f7877e, "Camera moved during a cancellation");
        CameraPosition.Builder builder = CameraPosition.builder(awVar.d());
        builder.target(this.f7824a);
        builder.zoom(this.f7825b);
        this.f7827d.C(awVar, "CAMERA_UPDATE_NEW_LATLNG_ZOOM", builder.build(), this.f7826c, 3);
    }
}
