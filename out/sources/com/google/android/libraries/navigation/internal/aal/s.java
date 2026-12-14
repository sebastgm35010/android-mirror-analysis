package com.google.android.libraries.navigation.internal.aal;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
final class s implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float f7868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ float f7869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f7870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ u f7871d;

    public s(u uVar, float f7, float f8, int i7) {
        this.f7868a = f7;
        this.f7869b = f8;
        this.f7870c = i7;
        this.f7871d = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7871d.f7877e, "Camera moved during a cancellation");
        float f7 = this.f7868a;
        CameraPosition cameraPositionD = awVar.d();
        LatLng latLngE = awVar.e(f7, this.f7869b, true);
        com.google.android.libraries.navigation.internal.aad.s.a(latLngE != null, "Unable to scroll to an invalid location.");
        CameraPosition.Builder builder = CameraPosition.builder(cameraPositionD);
        builder.target(latLngE);
        this.f7871d.C(awVar, "CAMERA_UPDATE_SCROLL_BY", builder.build(), u.y(this.f7870c), 3);
    }
}
