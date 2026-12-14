package com.google.android.libraries.navigation.internal.aal;

import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes4.dex */
final class o implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float f7854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ u f7856c;

    public o(u uVar, float f7, int i7) {
        this.f7854a = f7;
        this.f7855b = i7;
        this.f7856c = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7856c.f7877e, "Camera moved during a cancellation");
        com.google.android.libraries.navigation.internal.aad.s.d(this.f7856c.f7878f == null, "zoomByCumulative() is not a CameraUpdate.");
        CameraPosition cameraPositionD = awVar.d();
        float fC = awVar.c();
        CameraPosition.Builder builder = CameraPosition.builder(cameraPositionD);
        builder.zoom(fC + this.f7854a);
        this.f7856c.D(awVar, builder.build(), u.y(-1), true, this.f7855b);
    }
}
