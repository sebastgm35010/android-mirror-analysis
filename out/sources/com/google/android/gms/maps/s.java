package com.google.android.gms.maps;

import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes3.dex */
final class s extends com.google.android.libraries.navigation.internal.lq.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ GoogleMap.OnCameraChangeListener f3603a;

    public s(GoogleMap.OnCameraChangeListener onCameraChangeListener) {
        this.f3603a = onCameraChangeListener;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.u
    public final void a(CameraPosition cameraPosition) {
        this.f3603a.onCameraChange(cameraPosition);
    }
}
