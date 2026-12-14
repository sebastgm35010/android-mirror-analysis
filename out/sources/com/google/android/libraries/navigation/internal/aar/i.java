package com.google.android.libraries.navigation.internal.aar;

import android.opengl.Matrix;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8235a = "i";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f8244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final double f8245j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f8246k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final double f8247l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final double f8248m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final double f8249n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final double f8250o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final double f8251p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final double f8252q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    float[] f8253r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    float[] f8254s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    float[] f8255t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    float[] f8256u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    float[] f8257v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final ThreadLocal f8239w = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f8236b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal f8237c = com.google.android.libraries.navigation.internal.aau.k.q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f8238d = {0.0f, 1.0f, 0.0f};

    public i(float f7, float f8, float f9, int i7, int i8) {
        p.f(f8235a, 3);
        s.i(f7, "eyeCameraTiltDeg cannot be NaN");
        s.i(f8, "eyeCameraBearingDeg cannot be NaN");
        s.i(f9, "eyeCameraZoom cannot be NaN");
        s.f(f7, "illegal tilt: " + f7);
        s.a(f9 >= 0.0f, "illegal eyeCameraZoom: " + f9);
        s.a(i7 > 0, com.google.android.libraries.navigation.internal.b.b.b(i7, "illegal screenWidthPpx: "));
        s.a(i8 > 0, com.google.android.libraries.navigation.internal.b.b.b(i8, "illegal screenHeightPpx: "));
        this.f8240e = f7;
        this.f8241f = com.google.android.libraries.navigation.internal.aau.k.l(f8);
        this.f8242g = f9;
        this.f8243h = i7;
        this.f8244i = i8;
        this.f8245j = 90.0d;
        this.f8246k = i7 / i8;
        double dS = com.google.android.libraries.navigation.internal.aau.k.s(i7, i8);
        this.f8247l = dS;
        double d7 = com.google.android.libraries.navigation.internal.aau.k.d(i7, i8, 90.0d);
        this.f8248m = d7;
        double dPow = Math.pow(2.0d, -f9);
        this.f8249n = dPow;
        this.f8250o = dS * dPow;
        double d8 = dPow * d7;
        this.f8251p = d8;
        this.f8252q = (((double) i8) / 2.0d) / Math.tan(com.google.android.libraries.navigation.internal.aau.k.f(d8 / 2.0d));
        synchronized (this) {
            this.f8253r = null;
            this.f8254s = null;
            this.f8255t = null;
            this.f8256u = null;
            this.f8257v = null;
        }
    }

    public static void c(float f7, float f8, @NonNull float[] fArr) {
        s.i(f7, "tiltDeg cannot be NaN");
        s.f(f7, String.format("illegal tiltDeg: %s", Float.valueOf(f7)));
        s.i(f8, "bearingDeg cannot be NaN");
        s.k(fArr, "worldSpaceVector");
        int length = fArr.length;
        s.b(length == 4, "worldSpaceVector#%s != %s", Integer.valueOf(length), 4);
        float fM = com.google.android.libraries.navigation.internal.aau.k.m(f8);
        float fM2 = com.google.android.libraries.navigation.internal.aau.k.m(f8);
        float fM3 = com.google.android.libraries.navigation.internal.aau.k.m(f7);
        double dM = com.google.android.libraries.navigation.internal.aau.k.m(f7);
        double dSin = Math.sin(fM);
        double dCos = Math.cos(fM2);
        double dSin2 = Math.sin(fM3);
        double dCos2 = Math.cos(dM);
        fArr[0] = (float) (dSin * dCos2);
        fArr[1] = (float) dSin2;
        fArr[2] = (float) ((-dCos) * dCos2);
        fArr[3] = 1.0f;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    @Nullable
    public final StreetViewPanoramaOrientation a(int i7, int i8) {
        String str = f8235a;
        p.f(str, 4);
        h hVar = (h) f8239w.get();
        float[] fArr = hVar.f8233a;
        float[] fArr2 = hVar.f8234b;
        fArr[0] = (float) (((double) i7) - (((double) this.f8243h) * 0.5d));
        fArr[1] = (float) ((((double) this.f8244i) * 0.5d) - ((double) i8));
        fArr[2] = (float) this.f8252q;
        fArr[3] = 1.0f;
        if (p.f(str, 3)) {
            Arrays.toString(fArr);
        }
        Matrix.multiplyMV(fArr2, 0, d(), 0, fArr, 0);
        if (p.f(str, 3)) {
            Arrays.toString(fArr2);
        }
        float f7 = fArr2[0];
        float f8 = fArr2[1];
        float f9 = fArr2[2];
        float f10 = this.f8241f;
        StreetViewPanoramaOrientation streetViewPanoramaOrientation = null;
        if (!Float.isNaN(f7) && !Float.isNaN(f8) && !Float.isNaN(f9) && (f7 != 0.0f || f8 != 0.0f || f9 != 0.0f)) {
            if (f7 == 0.0f && f9 == 0.0f) {
                streetViewPanoramaOrientation = new StreetViewPanoramaOrientation(f8 > 0.0f ? 90.0f : -90.0f, f10);
            } else {
                double dE = com.google.android.libraries.navigation.internal.aau.k.e(Math.asin(((double) f8) / Math.sqrt(((f7 * f7) + (f8 * f8)) + (f9 * f9))));
                double dE2 = com.google.android.libraries.navigation.internal.aau.k.e(Math.atan2(f7, f9));
                if (Double.isNaN(dE) || Double.isNaN(dE2)) {
                    p.f(str, 6);
                } else {
                    float f11 = (float) dE;
                    if (Float.isNaN(f11)) {
                        p.f(str, 6);
                    } else {
                        float f12 = (float) dE2;
                        if (Float.isNaN(f12)) {
                            p.f(str, 6);
                        } else {
                            streetViewPanoramaOrientation = new StreetViewPanoramaOrientation(com.google.android.libraries.navigation.internal.aau.k.j(f11), f12);
                        }
                    }
                }
            }
        }
        p.f(str, 3);
        return streetViewPanoramaOrientation;
    }

    public final i b(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera) {
        s.k(streetViewPanoramaCamera, "camera");
        return new i(streetViewPanoramaCamera.tilt, streetViewPanoramaCamera.bearing, streetViewPanoramaCamera.zoom, this.f8243h, this.f8244i);
    }

    @VisibleForTesting
    final synchronized float[] d() {
        float[] fArr = this.f8254s;
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[16];
        this.f8254s = fArr2;
        Matrix.invertM(fArr2, 0, e(), 0);
        return this.f8254s;
    }

    @VisibleForTesting
    public final synchronized float[] e() {
        float[] fArr = this.f8253r;
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[16];
        this.f8253r = fArr2;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.rotateM(this.f8253r, 0, this.f8240e, 1.0f, 0.0f, 0.0f);
        Matrix.rotateM(this.f8253r, 0, -this.f8241f, 0.0f, 1.0f, 0.0f);
        return this.f8253r;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (r.a(Float.valueOf(this.f8240e), Float.valueOf(iVar.f8240e)) && r.a(Float.valueOf(this.f8241f), Float.valueOf(iVar.f8241f)) && r.a(Float.valueOf(this.f8242g), Float.valueOf(iVar.f8242g)) && r.a(Integer.valueOf(this.f8243h), Integer.valueOf(iVar.f8243h)) && r.a(Integer.valueOf(this.f8244i), Integer.valueOf(iVar.f8244i))) {
            Double dValueOf = Double.valueOf(90.0d);
            if (r.a(dValueOf, dValueOf)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public final synchronized float[] f() {
        float[] fArr = this.f8255t;
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[16];
        this.f8255t = fArr2;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.rotateM(this.f8255t, 0, -this.f8240e, 1.0f, 0.0f, 0.0f);
        Matrix.rotateM(this.f8255t, 0, this.f8241f, 0.0f, 1.0f, 0.0f);
        return this.f8255t;
    }

    @NonNull
    public final synchronized float[] g() {
        float[] fArr = this.f8257v;
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[16];
        this.f8257v = fArr2;
        Matrix.multiplyMM(fArr2, 0, h(), 0, f(), 0);
        return this.f8257v;
    }

    @NonNull
    public final synchronized float[] h() {
        float[] fArr = this.f8256u;
        if (fArr != null) {
            return fArr;
        }
        float[] fArr2 = new float[16];
        this.f8256u = fArr2;
        Matrix.perspectiveM(fArr2, 0, (float) this.f8251p, this.f8246k, 0.1f, 400.0f);
        return this.f8256u;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8240e), Float.valueOf(this.f8241f), Float.valueOf(this.f8242g)});
    }

    public final synchronized String toString() {
        return aj.f(this).b("eyeCameraTiltDeg", this.f8240e).b("eyeCameraBearingDeg", this.f8241f).b("eyeCameraZoom", this.f8242g).c("screenWidthPpx", this.f8243h).c("screenHeightPpx", this.f8244i).a("maxFovDeg", 90.0d).a("unzoomedFovXDeg", this.f8247l).a("unzoomedFovYDeg", this.f8248m).a("fovZoomScale", this.f8249n).a("fovXDeg", this.f8250o).a("fovYDeg", this.f8251p).a("distanceFromEyeToScreen", this.f8252q).e("?world2viewMatrix", this.f8253r != null).e("?view2worldMatrix", this.f8254s != null).toString();
    }

    public i(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera, int i7, int i8) {
        this(streetViewPanoramaCamera.tilt, streetViewPanoramaCamera.bearing, streetViewPanoramaCamera.zoom, i7, i8);
    }
}
