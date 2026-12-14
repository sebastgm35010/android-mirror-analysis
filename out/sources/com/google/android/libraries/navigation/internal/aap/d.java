package com.google.android.libraries.navigation.internal.aap;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aau.k;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.android.libraries.navigation.internal.aao.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f8025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f8026b;

    public d(float f7, float f8) {
        this.f8025a = f7;
        this.f8026b = f8;
    }

    @Override // com.google.android.libraries.navigation.internal.aao.b
    @Nullable
    public final StreetViewPanoramaCamera a(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera, @NonNull com.google.android.libraries.navigation.internal.aff.a aVar, int i7, double d7) {
        s.k(streetViewPanoramaCamera, "currentCamera");
        float f7 = streetViewPanoramaCamera.zoom;
        float fPow = (float) Math.pow(2.0d, -f7);
        return new StreetViewPanoramaCamera(f7, k.j(streetViewPanoramaCamera.tilt + (this.f8026b * fPow)), streetViewPanoramaCamera.bearing + (fPow * this.f8025a));
    }

    @Override // com.google.android.libraries.navigation.internal.aao.b
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return r.a(Float.valueOf(this.f8026b), Float.valueOf(dVar.f8026b)) && r.a(Float.valueOf(this.f8025a), Float.valueOf(dVar.f8025a));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8026b), Float.valueOf(this.f8025a)});
    }

    public final String toString() {
        return aj.f(this).b("tiltDeltaDeg", this.f8026b).b("bearingDeltaDeg", this.f8025a).toString();
    }
}
