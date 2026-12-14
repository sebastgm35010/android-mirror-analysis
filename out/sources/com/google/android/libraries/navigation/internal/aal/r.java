package com.google.android.libraries.navigation.internal.aal;

import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes4.dex */
final class r implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float f7863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f7865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f7866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ u f7867e;

    public r(u uVar, float f7, int i7, int i8, int i9) {
        this.f7863a = f7;
        this.f7864b = i7;
        this.f7865c = i8;
        this.f7866d = i9;
        this.f7867e = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7867e.f7877e, "Camera moved during a cancellation");
        awVar.j();
        ac acVarN = awVar.f7766a.n();
        CameraPosition cameraPositionD = awVar.d();
        ac acVar = new ac(((double) this.f7864b) - acVarN.f7661a, ((double) this.f7865c) - acVarN.f7662b);
        awVar.j();
        CameraPosition cameraPositionE = awVar.f7766a.e(cameraPositionD, this.f7863a, acVar, this.f7867e.f7875c);
        com.google.android.libraries.navigation.internal.aad.s.a(true, "Unable to zoom around an invalid location on the screen.");
        this.f7867e.C(awVar, "CAMERA_UPDATE_ZOOM_BY_FIXING", cameraPositionE, u.y(this.f7866d), 3);
    }
}
