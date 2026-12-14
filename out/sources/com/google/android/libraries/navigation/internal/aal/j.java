package com.google.android.libraries.navigation.internal.aal;

import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes4.dex */
final class j implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CameraPosition f7845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f7847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ u f7848d;

    public j(u uVar, CameraPosition cameraPosition, int i7, int i8) {
        this.f7845a = cameraPosition;
        this.f7846b = i7;
        this.f7847c = i8;
        this.f7848d = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7848d.f7877e, "Camera moved during a cancellation");
        this.f7848d.C(awVar, "CAMERA_UPDATE_NEW_CAMERA_POSITION", this.f7845a, this.f7846b, this.f7847c);
    }
}
