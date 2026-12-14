package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class aj implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final double[] f7687a = {-180.0d, 180.0d};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double[] f7688b = {0.0d, 360.0d};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final double f7689c = 1.0d / Math.log(2.0d);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final CameraPosition f7690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f7692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f7693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f7694h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f7695i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f7696j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private ag f7697k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f7698l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f7699m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.aad.q f7700n;

    public aj(@NonNull CameraPosition cameraPosition, boolean z6, boolean z7, long j7, int i7) {
        synchronized (this) {
            this.f7690d = cameraPosition;
            this.f7691e = z6;
            this.f7692f = z7;
            this.f7693g = true;
            this.f7694h = j7;
            this.f7695i = i7;
            this.f7696j = false;
            this.f7697k = null;
            this.f7700n = null;
            this.f7698l = 0L;
            this.f7699m = 0L;
        }
    }

    public static double b(double d7, double d8, double[] dArr, double d9) {
        double d10 = ((1.0d - d9) * d7) + (d9 * d8);
        if (dArr == null) {
            return d10;
        }
        double dAbs = Math.abs(d8 - d7);
        double dMin = Math.min(d7, d8);
        double d11 = dArr[0];
        double d12 = dArr[1];
        double dMax = (dMin - d11) + (d12 - Math.max(d7, d8));
        if (dAbs <= dMax) {
            return d10;
        }
        double d13 = ((d7 < d8 ? -1.0d : 1.0d) * dMax * d9) + d7;
        if (d13 < d11) {
            return d12 - (d11 - d13);
        }
        return d13 <= d12 ? d13 : d11 + (d13 - d12);
    }

    private final synchronized void g(@NonNull be beVar, long j7) {
        try {
            CameraPosition cameraPositionF = beVar.f();
            if (com.google.android.libraries.navigation.internal.aad.r.a(cameraPositionF, this.f7690d)) {
                this.f7696j = true;
            }
            this.f7697k = this.f7692f ? new ai(cameraPositionF, this.f7690d, this.f7694h) : new ah(cameraPositionF, this.f7690d, this.f7694h);
            this.f7698l = j7;
            this.f7700n = new com.google.android.libraries.navigation.internal.aad.q(this.f7690d, Long.valueOf(j7 + this.f7694h));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final int a() {
        return this.f7695i;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final synchronized CameraPosition c(@NonNull be beVar, long j7) {
        CameraPosition cameraPosition;
        try {
            if (this.f7697k == null) {
                g(beVar, j7);
            }
            this.f7699m = j7;
            ag agVar = this.f7697k;
            long j8 = j7 - this.f7698l;
            boolean z6 = true;
            Object[] objArr = {Long.valueOf(j8)};
            if (j8 < 0) {
                z6 = false;
            }
            com.google.android.libraries.navigation.internal.aad.s.b(z6, "invalid relativeTimeMs: %s", objArr);
            long j9 = agVar.f7685c;
            if (j8 >= j9) {
                cameraPosition = agVar.f7684b;
            } else if (j8 <= 0) {
                cameraPosition = agVar.f7683a;
            } else {
                double dA = agVar.a(j8 / j9);
                LatLng latLng = new LatLng(b(agVar.f7683a.target.latitude, agVar.f7684b.target.latitude, null, dA), b(agVar.f7683a.target.longitude, agVar.f7684b.target.longitude, f7687a, dA));
                float fB = (float) agVar.b(agVar.f7683a.zoom, agVar.f7684b.zoom, dA);
                CameraPosition cameraPosition2 = agVar.f7683a;
                float f7 = cameraPosition2.tilt;
                CameraPosition cameraPosition3 = agVar.f7684b;
                cameraPosition = new CameraPosition(latLng, fB, (float) b(f7, cameraPosition3.tilt, null, dA), (float) b(cameraPosition2.bearing, cameraPosition3.bearing, f7688b, dA));
            }
        } catch (Throwable th) {
            throw th;
        }
        return cameraPosition;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final CameraPosition d() {
        if (this.f7694h == 0) {
            return this.f7690d;
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final /* synthetic */ com.google.android.libraries.navigation.internal.ol.e e() {
        return null;
    }

    public final synchronized boolean equals(Object obj) {
        boolean z6 = true;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj)) {
            return false;
        }
        aj ajVar = (aj) obj;
        synchronized (ajVar) {
            try {
                if (!com.google.android.libraries.navigation.internal.aad.r.a(this.f7690d, ajVar.f7690d) || this.f7691e != ajVar.f7691e || this.f7692f != ajVar.f7692f || this.f7693g != ajVar.f7693g || this.f7694h != ajVar.f7694h || this.f7698l != ajVar.f7698l || this.f7695i != ajVar.f7695i) {
                    z6 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    @Nullable
    public final synchronized com.google.android.libraries.navigation.internal.aad.q f() {
        return this.f7700n;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final void h(boolean z6) {
    }

    public final synchronized int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7690d, Boolean.valueOf(this.f7691e), Boolean.valueOf(this.f7692f), Boolean.valueOf(this.f7693g), Long.valueOf(this.f7694h), Long.valueOf(this.f7698l), Integer.valueOf(this.f7695i)});
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final synchronized boolean i() {
        return this.f7696j || this.f7699m - this.f7698l >= this.f7694h;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean j() {
        return this.f7691e;
    }

    @Override // com.google.android.libraries.navigation.internal.aal.v
    public final boolean k(@NonNull CameraPosition cameraPosition, @NonNull be beVar) {
        return this.f7693g;
    }

    public final synchronized String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF;
        ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("endPosition", this.f7690d);
        return ajVarF.e("isNoopAnimation", this.f7696j).e("isUserGesture", this.f7691e).e("isLinear", this.f7692f).e("allowClampedCamera", this.f7693g).d("durationMs", this.f7694h).d("startWorldTimeMs", this.f7698l).d("currWorldTimeMs", this.f7699m).c("animationReason", this.f7695i).toString();
    }
}
