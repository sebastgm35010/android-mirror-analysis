package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
abstract class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraPosition f7683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraPosition f7684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7685c;

    public ag(@NonNull CameraPosition cameraPosition, @NonNull CameraPosition cameraPosition2, long j7) {
        this.f7683a = cameraPosition;
        com.google.android.libraries.navigation.internal.aad.s.k(cameraPosition2, "dest");
        this.f7684b = cameraPosition2;
        com.google.android.libraries.navigation.internal.aad.s.b(j7 >= 0, "invalid durationMs: %s", Long.valueOf(j7));
        this.f7685c = j7;
    }

    protected abstract double a(double d7);

    protected abstract double b(double d7, double d8, double d9);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag)) {
            return false;
        }
        ag agVar = (ag) obj;
        return com.google.android.libraries.navigation.internal.aad.r.a(this.f7683a, agVar.f7683a) && com.google.android.libraries.navigation.internal.aad.r.a(this.f7684b, agVar.f7684b) && this.f7685c == agVar.f7685c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7683a, this.f7684b, Long.valueOf(this.f7685c)});
    }
}
