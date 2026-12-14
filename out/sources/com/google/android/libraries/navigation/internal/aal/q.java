package com.google.android.libraries.navigation.internal.aal;

import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes4.dex */
final class q implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float f7860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ u f7862c;

    public q(u uVar, float f7, int i7) {
        this.f7860a = f7;
        this.f7861b = i7;
        this.f7862c = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7862c.f7877e, "Camera moved during a cancellation");
        CameraPosition.Builder builder = CameraPosition.builder(awVar.d());
        builder.zoom(this.f7860a);
        this.f7862c.C(awVar, "CAMERA_UPDATE_ZOOM_TO", builder.build(), u.y(this.f7861b), 3);
    }
}
