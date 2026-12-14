package com.google.android.libraries.navigation.internal.aaf;

/* JADX INFO: loaded from: classes4.dex */
final class al implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float f6246a;

    public al(float f7) {
        this.f6246a = f7;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ab
    public final void a(ac acVar, int i7, hw hwVar) {
        hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_UPDATE_ZOOM_BY);
        acVar.u(this.f6246a, i7);
    }

    public final String toString() {
        return "CAMERA_UPDATE_ZOOM_BY";
    }
}
