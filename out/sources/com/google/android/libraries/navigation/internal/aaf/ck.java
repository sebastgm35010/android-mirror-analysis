package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class ck extends com.google.android.libraries.navigation.internal.lq.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ih f6409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ac f6410b;

    @VisibleForTesting
    public ck(ac acVar, ih ihVar) {
        this.f6409a = ihVar;
        this.f6410b = acVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.u
    public final void a(CameraPosition cameraPosition) {
        this.f6409a.f6986a.setEnabled(cameraPosition.zoom < this.f6410b.a(cameraPosition.target));
        this.f6409a.f6987b.setEnabled(cameraPosition.zoom > this.f6410b.b());
    }
}
