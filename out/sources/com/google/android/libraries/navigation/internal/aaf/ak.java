package com.google.android.libraries.navigation.internal.aaf;

/* JADX INFO: loaded from: classes4.dex */
final class ak implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float f6245a;

    public ak(float f7) {
        this.f6245a = f7;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ab
    public final void a(ac acVar, int i7, hw hwVar) {
        hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_UPDATE_ZOOM_TO);
        acVar.w(this.f6245a, i7);
    }

    public final String toString() {
        return "CAMERA_UPDATE_ZOOM_TO";
    }
}
