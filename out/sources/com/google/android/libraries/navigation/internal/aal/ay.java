package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ay implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f7774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7775b = 1;

    public ay(float f7) {
        this.f7774a = f7;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final int a() {
        return 1;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition c(@NonNull be beVar, long j7) {
        CameraPosition cameraPositionF = beVar.f();
        float fMax = Math.max(Math.min(cameraPositionF.tilt + this.f7774a, 90.0f), 0.0f);
        CameraPosition.Builder builder = CameraPosition.builder(cameraPositionF);
        builder.tilt(fMax);
        return builder.build();
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition d() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final /* synthetic */ com.google.android.libraries.navigation.internal.ol.e e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ay) && this.f7774a == ((ay) obj).f7774a;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final com.google.android.libraries.navigation.internal.aad.q f() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final void h(boolean z6) {
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f7774a), 1});
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean i() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean j() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean k(@NonNull CameraPosition cameraPosition, @NonNull be beVar) {
        return true;
    }

    public final String toString() {
        return com.google.android.libraries.navigation.internal.aad.aj.f(this).b("tiltByDeg", this.f7774a).c("animationReason", 1).toString();
    }
}
