package com.google.android.libraries.navigation.internal.aal;

import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes4.dex */
final class p implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float f7857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ u f7859c;

    public p(u uVar, float f7, int i7) {
        this.f7857a = f7;
        this.f7858b = i7;
        this.f7859c = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7859c.f7877e, "Camera moved during a cancellation");
        CameraPosition cameraPositionD = awVar.d();
        CameraPosition.Builder builder = CameraPosition.builder(cameraPositionD);
        builder.zoom(cameraPositionD.zoom + this.f7857a);
        this.f7859c.C(awVar, "CAMERA_UPDATE_ZOOM_BY", builder.build(), u.y(this.f7858b), 3);
    }
}
