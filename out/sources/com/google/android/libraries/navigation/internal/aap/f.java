package com.google.android.libraries.navigation.internal.aap;

import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import com.google.android.libraries.navigation.internal.aad.aj;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aar.i;
import com.google.android.libraries.navigation.internal.aau.k;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.aao.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f8028a = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f8029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f8030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f8031d;

    public f(float f7, float f8, float f9) {
        this.f8029b = f7;
        this.f8030c = f8;
        this.f8031d = f9;
    }

    @Override // com.google.android.libraries.navigation.internal.aao.b
    public final StreetViewPanoramaCamera a(StreetViewPanoramaCamera streetViewPanoramaCamera, com.google.android.libraries.navigation.internal.aff.a aVar, int i7, double d7) {
        s.k(streetViewPanoramaCamera, "currentCamera");
        s.k(aVar, "currentRaycasterProvider");
        i iVar = (i) aVar.a();
        StreetViewPanoramaOrientation streetViewPanoramaOrientationA = iVar.a((int) this.f8030c, (int) this.f8031d);
        if (streetViewPanoramaOrientationA == null) {
            p.f(f8028a, 6);
            return null;
        }
        float f7 = streetViewPanoramaCamera.bearing;
        float f8 = streetViewPanoramaOrientationA.bearing;
        double dTan = Math.tan(k.m(k.g(f7, f8)));
        float f9 = streetViewPanoramaCamera.tilt;
        float f10 = streetViewPanoramaOrientationA.tilt;
        double dTan2 = Math.tan(k.m(k.g(f9, f10)));
        float f11 = streetViewPanoramaCamera.zoom;
        double dPow = Math.pow(2.0d, -f11) * 0.5d;
        double d8 = iVar.f8247l;
        double d9 = iVar.f8248m;
        double dTan3 = dTan / Math.tan(k.f(dPow * d8));
        double dTan4 = dTan2 / Math.tan(k.f(dPow * d9));
        double dI = k.i(f11 + this.f8029b, 0.0f, i7);
        double dPow2 = Math.pow(2.0d, -dI) * 0.5d;
        double dTan5 = dTan3 * Math.tan(k.f(d8 * dPow2));
        return new StreetViewPanoramaCamera((float) dI, k.j((float) (((double) f10) + k.e(Math.atan(dTan4 * Math.tan(k.f(dPow2 * d9)))))), (float) (((double) f8) + k.e(Math.atan(dTan5))));
    }

    @Override // com.google.android.libraries.navigation.internal.aao.b
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return r.a(Float.valueOf(this.f8029b), Float.valueOf(fVar.f8029b)) && r.a(Float.valueOf(this.f8030c), Float.valueOf(fVar.f8030c)) && r.a(Float.valueOf(this.f8031d), Float.valueOf(fVar.f8031d));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8029b), Float.valueOf(this.f8030c), Float.valueOf(this.f8031d)});
    }

    public final String toString() {
        return aj.f(this).b("deltaZoom", this.f8029b).b("focusXPpx", this.f8030c).b("focusYPpx", this.f8031d).toString();
    }
}
