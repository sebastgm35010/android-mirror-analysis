package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class ai extends ag {
    public ai(@NonNull CameraPosition cameraPosition, @NonNull CameraPosition cameraPosition2, long j7) {
        super(cameraPosition, cameraPosition2, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.aal.ag
    protected final double a(double d7) {
        return d7;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.ag
    protected final double b(double d7, double d8, double d9) {
        return aj.b(d7, d8, null, d9);
    }
}
