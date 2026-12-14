package com.google.android.libraries.navigation.internal.aal;

/* JADX INFO: loaded from: classes4.dex */
final class n implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ u f7853a;

    public n(u uVar) {
        this.f7853a = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.bf
    public final void a(aw awVar) {
        com.google.android.libraries.navigation.internal.aad.t.b(!this.f7853a.f7877e, "Camera stopped during a cancellation");
        com.google.android.libraries.navigation.internal.aad.t.b(this.f7853a.f7878f == null, "stopAnimation() is not a CameraUpdate.");
        this.f7853a.C(awVar, "MAP_STOP_ANIMATION", awVar.d(), 0, -4);
    }
}
