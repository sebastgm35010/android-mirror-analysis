package com.google.android.libraries.navigation.internal.aar;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Interpolator f8222a = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final c f8223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final a f8225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final StreetViewPanoramaCamera f8226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final String f8227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final Interpolator f8228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private c f8229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f8230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private Double f8231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private Double f8232k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@NonNull c cVar) {
        this(cVar, null, null, null, false, null);
        s.k(cVar, "srcPanoTarget");
        synchronized (this) {
            this.f8229h = c.f8195a;
        }
    }

    private final synchronized double h() {
        if (this.f8225d != null && !f()) {
            Double d7 = this.f8231j;
            if (d7 == null) {
                return 0.0d;
            }
            Double d8 = this.f8232k;
            if (d8.doubleValue() >= d7.doubleValue() + 1.0d) {
                return 1.0d;
            }
            return com.google.android.libraries.navigation.internal.aau.k.h(this.f8228g.getInterpolation((float) com.google.android.libraries.navigation.internal.aau.k.a(d8.doubleValue() - d7.doubleValue())));
        }
        return 1.0d;
    }

    public final synchronized double a(double d7) {
        try {
            if (this.f8231j == null) {
                this.f8231j = Double.valueOf(d7);
            }
            this.f8232k = Double.valueOf(d7);
        } catch (Throwable th) {
            throw th;
        }
        return h();
    }

    @Nullable
    public final synchronized c b() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return f() ? this.f8223b : this.f8229h;
    }

    public final synchronized void c() {
        this.f8230i = true;
    }

    public final synchronized boolean d() {
        return this.f8227f == null || this.f8230i;
    }

    public final boolean e() {
        return h() >= 1.0d;
    }

    public final boolean equals(Object obj) {
        boolean z6 = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        synchronized (this) {
            synchronized (fVar) {
                try {
                    if (!r.a(this.f8223b, fVar.f8223b) || !r.a(this.f8227f, fVar.f8227f) || !r.a(this.f8225d, fVar.f8225d) || !r.a(this.f8226e, fVar.f8226e) || !r.a(Boolean.valueOf(this.f8224c), Boolean.valueOf(fVar.f8224c)) || !r.a(Boolean.valueOf(this.f8230i), Boolean.valueOf(fVar.f8230i)) || !r.a(this.f8231j, fVar.f8231j) || !r.a(this.f8229h, fVar.f8229h)) {
                        z6 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return z6;
    }

    public final boolean f() {
        if (this.f8223b.i()) {
            return this.f8227f == null;
        }
        return r.a(this.f8223b.f8196b, this.f8227f);
    }

    public final boolean g(@NonNull c cVar) {
        s.k(cVar, "destPanoTarget");
        if (this.f8227f == null || cVar.i()) {
            return this.f8227f == null && cVar.i();
        }
        if (!r.a(this.f8227f, cVar.f8196b)) {
            return false;
        }
        synchronized (this) {
            this.f8229h = cVar;
        }
        a aVar = this.f8225d;
        if (aVar != null) {
            n nVarF = cVar.f();
            s.k(nVarF, "destWorldOrientation");
            float[] fArrB = a.b(aVar, nVarF, true);
            synchronized (aVar) {
                aVar.f8192c = fArrB;
            }
        }
        return true;
    }

    public final synchronized int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8223b, this.f8227f, this.f8225d, this.f8226e, Boolean.valueOf(this.f8224c), Boolean.valueOf(this.f8230i), this.f8231j});
    }

    public final synchronized String toString() {
        aj ajVarE;
        aj ajVarF = aj.f(this);
        ajVarF.g("srcPanoTarget", this.f8223b.f8196b);
        ajVarF.g("destPanoId", this.f8227f);
        aj ajVarE2 = ajVarF.e("isUserGesture", this.f8224c);
        ajVarE2.g("connectedPanoramaGeometry", this.f8225d);
        ajVarE2.g("turnToLookAtCamera", this.f8226e);
        c cVar = this.f8229h;
        ajVarE2.g("destPanoTarget", cVar == null ? null : cVar.f8196b);
        ajVarE = ajVarE2.e("isDestinationPanoReadyToRender", this.f8230i);
        ajVarE.g("startTimeSec", this.f8231j);
        ajVarE.g("currTimeSec", this.f8232k);
        return ajVarE.a("getClampedTransitionRatio()", h()).toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(@NonNull c cVar, @NonNull String str, @Nullable StreetViewPanoramaCamera streetViewPanoramaCamera, boolean z6) {
        this(cVar, str, null, streetViewPanoramaCamera, z6, null);
        s.k(cVar, "srcPanoTarget");
        s.k(str, "destPanoId");
    }

    public f(@NonNull c cVar, @Nullable String str, @Nullable com.google.android.libraries.navigation.internal.aas.b bVar, @Nullable StreetViewPanoramaCamera streetViewPanoramaCamera, boolean z6, @Nullable Interpolator interpolator) {
        StreetViewPanoramaOrientation streetViewPanoramaOrientation;
        this.f8223b = cVar;
        this.f8227f = str;
        if (bVar == null) {
            this.f8225d = null;
        } else {
            s.a(!cVar.i(), "Cannot blend from the null target");
            a aVar = new a(bVar);
            this.f8225d = aVar;
            com.google.android.libraries.navigation.internal.aas.a aVarG = cVar.g();
            n nVarF = cVar.f();
            s.k(aVarG, "srcDepthMap");
            s.k(nVarF, "srcWorldOrientation");
            float[] fArrB = a.b(aVar, nVarF, false);
            float f7 = fArrB[0];
            float f8 = fArrB[1];
            float f9 = fArrB[2];
            if (Float.isNaN(f7) || Float.isNaN(f8) || Float.isNaN(f9) || (f7 == 0.0f && f8 == 0.0f && f9 == 0.0f)) {
                streetViewPanoramaOrientation = null;
            } else if (f7 == 0.0f && f9 == 0.0f) {
                streetViewPanoramaOrientation = new StreetViewPanoramaOrientation(f8 > 0.0f ? 90.0f : -90.0f, 0.0f);
            } else {
                double dE = com.google.android.libraries.navigation.internal.aau.k.e(Math.asin(((double) f8) / Math.sqrt(((f7 * f7) + (f8 * f8)) + (f9 * f9))));
                double dE2 = com.google.android.libraries.navigation.internal.aau.k.e(Math.atan2(f7, -f9));
                if (!Double.isNaN(dE) && !Double.isNaN(dE2)) {
                    streetViewPanoramaOrientation = new StreetViewPanoramaOrientation(com.google.android.libraries.navigation.internal.aau.k.j((float) dE), (float) dE2);
                } else {
                    p.f(i.f8235a, 6);
                    streetViewPanoramaOrientation = null;
                }
            }
            double dA = 0.0d;
            double dAbs = Math.abs(streetViewPanoramaOrientation == null ? 0.0d : aVarG.a(nVarF, streetViewPanoramaOrientation.tilt, streetViewPanoramaOrientation.bearing, 200.0f)) * 0.9d;
            double dHypot = Math.hypot(aVar.f8274f, aVar.f8275g);
            if (p.f(a.f8188a, 4)) {
                Arrays.toString(fArrB);
            }
            synchronized (aVar) {
                aVar.f8191b = fArrB;
                if (dHypot != 0.0d) {
                    dA = com.google.android.libraries.navigation.internal.aau.k.a(dAbs / dHypot);
                }
                aVar.f8193d = dA;
            }
        }
        this.f8226e = streetViewPanoramaCamera;
        this.f8224c = z6;
        this.f8228g = interpolator;
        synchronized (this) {
            this.f8229h = null;
            this.f8230i = false;
            this.f8231j = null;
            this.f8232k = null;
        }
    }
}
