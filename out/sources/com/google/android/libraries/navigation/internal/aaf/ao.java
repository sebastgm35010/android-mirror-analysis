package com.google.android.libraries.navigation.internal.aaf;

import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes4.dex */
final class ao implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CameraPosition f6252a;

    public ao(CameraPosition cameraPosition) {
        this.f6252a = cameraPosition;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ab
    public final void a(ac acVar, int i7, hw hwVar) {
        hwVar.c(com.google.android.libraries.navigation.internal.aav.b.CAMERA_UPDATE_NEW_CAMERA_POSITION);
        acVar.h(this.f6252a, i7);
    }

    public final String toString() {
        return "CAMERA_UPDATE_NEW_CAMERA_POSITION";
    }
}
