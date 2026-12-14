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
public final class a implements com.google.android.libraries.navigation.internal.aao.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f8009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f8010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f8011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f8012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private Double f8013e;

    public a(float f7, float f8) {
        this.f8009a = f7;
        this.f8010b = f8;
        synchronized (this) {
            this.f8011c = Math.abs(f7);
            this.f8012d = Math.abs(f8);
            this.f8013e = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aao.b
    @Nullable
    public final synchronized StreetViewPanoramaCamera a(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera, @NonNull com.google.android.libraries.navigation.internal.aff.a aVar, int i7, double d7) {
        s.k(streetViewPanoramaCamera, "currentCamera");
        if (!b()) {
            Double d8 = this.f8013e;
            if (d8 == null) {
                this.f8013e = Double.valueOf(d7);
                return null;
            }
            if (d7 - d8.doubleValue() >= 0.03d) {
                this.f8013e = Double.valueOf(d7);
                float f7 = this.f8010b >= 0.0f ? this.f8012d : -this.f8012d;
                float f8 = this.f8009a >= 0.0f ? this.f8011c : -this.f8011c;
                this.f8011c = (this.f8011c * 0.87f) - 0.005f;
                this.f8012d = (this.f8012d * 0.87f) - 0.005f;
                float f9 = streetViewPanoramaCamera.zoom;
                float fPow = (float) Math.pow(2.0d, -f9);
                return new StreetViewPanoramaCamera(f9, k.j(streetViewPanoramaCamera.tilt + (f7 * 10.0f * fPow)), streetViewPanoramaCamera.bearing + (fPow * f8 * 10.0f));
            }
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aao.b
    public final synchronized boolean b() {
        return this.f8011c <= 0.0f && this.f8012d <= 0.0f;
    }

    public final synchronized boolean equals(Object obj) {
        boolean z6 = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        synchronized (aVar) {
            try {
                if (!r.a(Float.valueOf(this.f8009a), Float.valueOf(aVar.f8009a)) || !r.a(Float.valueOf(this.f8010b), Float.valueOf(aVar.f8010b)) || !r.a(Float.valueOf(this.f8011c), Float.valueOf(aVar.f8011c)) || !r.a(Float.valueOf(this.f8012d), Float.valueOf(aVar.f8012d))) {
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8009a), Float.valueOf(this.f8010b)});
    }

    public final synchronized String toString() {
        aj ajVarB;
        ajVarB = aj.f(this).b("dx", this.f8009a).b("dy", this.f8010b).b("angularVelocityX", this.f8011c).b("angularVelocityY", this.f8012d);
        ajVarB.g("currTimeSec", this.f8013e);
        return ajVarB.toString();
    }
}
