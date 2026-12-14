package com.google.android.libraries.navigation.internal.aap;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aau.k;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.libraries.navigation.internal.aao.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Interpolator f8014a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StreetViewPanoramaCamera f8015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f8016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Interpolator f8018e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Double f8019f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private Double f8020g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private StreetViewPanoramaCamera f8021h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f8022i;

    public b(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera, double d7, boolean z6) {
        s.k(streetViewPanoramaCamera, "StreetViewPanoramaCamera");
        this.f8015b = streetViewPanoramaCamera;
        s.a(d7 >= 0.0d, "durationSec must be >= 0");
        this.f8016c = d7;
        this.f8017d = z6;
        this.f8018e = f8014a;
        synchronized (this) {
            this.f8019f = null;
            this.f8020g = null;
            this.f8021h = null;
            float[] fArr = new float[3];
            this.f8022i = fArr;
            Arrays.fill(fArr, 0.0f);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aao.b
    @Nullable
    public final synchronized StreetViewPanoramaCamera a(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera, @NonNull com.google.android.libraries.navigation.internal.aff.a aVar, int i7, double d7) {
        s.k(streetViewPanoramaCamera, "currentCamera");
        if (b()) {
            return this.f8015b;
        }
        Double dValueOf = Double.valueOf(d7);
        this.f8020g = dValueOf;
        Double d8 = this.f8019f;
        if (d8 != null) {
            float fH = k.h(this.f8018e.getInterpolation((float) k.a((dValueOf.doubleValue() - d8.doubleValue()) / this.f8016c)));
            StreetViewPanoramaCamera streetViewPanoramaCamera2 = this.f8021h;
            float f7 = streetViewPanoramaCamera2.bearing;
            float[] fArr = this.f8022i;
            return new StreetViewPanoramaCamera(streetViewPanoramaCamera2.zoom + (fH * fArr[2]), k.j(streetViewPanoramaCamera2.tilt + (fArr[1] * fH)), f7 + (fArr[0] * fH));
        }
        this.f8019f = dValueOf;
        this.f8021h = streetViewPanoramaCamera;
        float[] fArr2 = this.f8022i;
        StreetViewPanoramaCamera streetViewPanoramaCamera3 = this.f8015b;
        float f8 = streetViewPanoramaCamera3.bearing - streetViewPanoramaCamera.bearing;
        fArr2[0] = f8;
        if (f8 < -180.0f) {
            fArr2[0] = f8 + 360.0f;
        } else if (f8 > 180.0f) {
            fArr2[0] = f8 - 360.0f;
        }
        fArr2[1] = streetViewPanoramaCamera3.tilt - streetViewPanoramaCamera.tilt;
        fArr2[2] = streetViewPanoramaCamera3.zoom - streetViewPanoramaCamera.zoom;
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aao.b
    public final synchronized boolean b() {
        double d7 = this.f8016c;
        boolean z6 = true;
        if (d7 != 0.0d) {
            Double d8 = this.f8019f;
            if (d8 == null) {
                z6 = false;
            } else if (this.f8020g.doubleValue() < d8.doubleValue() + d7) {
                return false;
            }
        }
        return z6;
    }

    public final synchronized boolean equals(Object obj) {
        boolean z6 = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        synchronized (bVar) {
            try {
                if (!r.a(this.f8015b, bVar.f8015b) || !r.a(Double.valueOf(this.f8016c), Double.valueOf(bVar.f8016c)) || !r.a(Boolean.valueOf(this.f8017d), Boolean.valueOf(bVar.f8017d)) || !r.a(this.f8018e, bVar.f8018e) || !r.a(this.f8019f, bVar.f8019f) || !r.a(this.f8021h, bVar.f8021h)) {
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    public final synchronized int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8015b, Double.valueOf(this.f8016c), Boolean.valueOf(this.f8017d)});
    }

    public final synchronized String toString() {
        aj ajVarE;
        aj ajVarF = aj.f(this);
        ajVarF.g("destCamera", this.f8015b);
        ajVarE = ajVarF.a("durationSec", this.f8016c).e("isUserGesture", this.f8017d);
        ajVarE.g("interpolator", this.f8018e);
        ajVarE.g("startTimeSec", this.f8019f);
        ajVarE.g("currTimeSec", this.f8020g);
        ajVarE.g("startCamera", this.f8021h);
        ajVarE.g("deltaBearingTiltZoomCache", Arrays.toString(this.f8022i));
        return ajVarE.toString();
    }
}
