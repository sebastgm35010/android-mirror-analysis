package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes4.dex */
public interface v {
    int a();

    @Nullable
    CameraPosition c(@NonNull be beVar, long j7);

    @Nullable
    CameraPosition d();

    @Nullable
    com.google.android.libraries.navigation.internal.ol.e e();

    @Nullable
    com.google.android.libraries.navigation.internal.aad.q f();

    void h(boolean z6);

    boolean i();

    boolean j();

    boolean k(@NonNull CameraPosition cameraPosition, @NonNull be beVar);
}
