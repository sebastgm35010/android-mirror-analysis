package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Point;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.VisibleRegion;
import com.google.android.libraries.navigation.internal.aaf.gd;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class aa implements gd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CameraPosition f7111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f7114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final double f7115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Point f7116j;

    public aa(CameraPosition cameraPosition, int i7, int i8, double d7, int i9, int i10, int i11, int i12) {
        com.google.android.libraries.navigation.internal.aad.s.j(cameraPosition);
        this.f7107a = i9;
        this.f7108b = i10;
        this.f7109c = i11;
        this.f7110d = i12;
        this.f7111e = cameraPosition;
        this.f7112f = i7;
        this.f7113g = i8;
        this.f7114h = d7;
        this.f7115i = cameraPosition.zoom;
        this.f7116j = new Point(i9 + (((i7 - i9) - i11) / 2), i10 + (((i8 - i10) - i12) / 2));
    }

    public static double d(double d7, double d8) {
        return Math.pow(2.0d, d7) * 256.0d * d8;
    }

    public static z f(LatLng latLng, double d7, double d8) {
        if (d7 < 0.0d) {
            throw new IllegalArgumentException();
        }
        com.google.android.libraries.navigation.internal.aad.s.j(latLng);
        double d9 = latLng.longitude;
        double d10 = d(d7, d8);
        double d11 = d10 / 2.0d;
        double dSin = Math.sin(Math.toRadians(latLng.latitude));
        return new z((long) (d11 + ((d9 / 360.0d) * d10)), (long) (d11 - (((Math.log((dSin + 1.0d) / (1.0d - dSin)) / 4.0d) / 3.141592653589793d) * d10)));
    }

    private static double g(double d7) {
        return d7 * 6.283185307179586d;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gd
    public final Point a(LatLng latLng) {
        CameraPosition cameraPosition = this.f7111e;
        double d7 = this.f7115i;
        double d8 = this.f7114h;
        z zVarF = f(latLng, d7, d8);
        z zVarF2 = f(cameraPosition.target, d7, d8);
        long j7 = zVarF.f7234a;
        long j8 = zVarF2.f7234a;
        long jE = e();
        long j9 = j7 - j8;
        if (j9 > jE / 2) {
            j9 -= jE;
        }
        if (j9 < (-jE) / 2) {
            j9 += jE;
        }
        return new Point((int) (((long) this.f7116j.x) + j9), (int) (((long) this.f7116j.y) + (zVarF.f7235b - zVarF2.f7235b)));
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gd
    public final LatLng b(Point point) {
        z zVarF = f(this.f7111e.target, this.f7115i, this.f7114h);
        long j7 = zVarF.f7234a;
        Point point2 = this.f7116j;
        z zVar = new z((j7 - point2.x) + ((long) point.x), (zVarF.f7235b - ((long) point2.y)) + ((long) point.y));
        long j8 = zVar.f7234a;
        double d7 = d(this.f7115i, this.f7114h);
        double d8 = j8 / d7;
        double dAtan = Math.atan(Math.exp(g(((-zVar.f7235b) / d7) + 0.5d)));
        return new LatLng(Math.toDegrees((dAtan + dAtan) - 1.5707963267948966d), Math.toDegrees(g(d8 - 0.5d)));
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gd
    public final VisibleRegion c() {
        LatLng latLngB = b(new Point(this.f7107a, this.f7108b));
        LatLng latLngB2 = b(new Point(this.f7112f - this.f7109c, this.f7108b));
        LatLng latLngB3 = b(new Point(this.f7107a, this.f7113g - this.f7110d));
        return new VisibleRegion(latLngB3, b(new Point(this.f7112f - this.f7109c, this.f7113g - this.f7110d)), latLngB, latLngB2, new LatLngBounds(latLngB3, latLngB2));
    }

    public final long e() {
        return (long) d(this.f7115i, this.f7114h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof aa)) {
            return false;
        }
        aa aaVar = (aa) obj;
        if (com.google.android.libraries.navigation.internal.aad.r.a(this.f7111e, aaVar.f7111e)) {
            if (com.google.android.libraries.navigation.internal.aad.r.a(Integer.valueOf(this.f7112f), Integer.valueOf(aaVar.f7112f))) {
                if (com.google.android.libraries.navigation.internal.aad.r.a(Integer.valueOf(this.f7113g), Integer.valueOf(aaVar.f7113g))) {
                    if (com.google.android.libraries.navigation.internal.aad.r.a(Double.valueOf(this.f7114h), Double.valueOf(aaVar.f7114h))) {
                        if (com.google.android.libraries.navigation.internal.aad.r.a(Integer.valueOf(this.f7107a), Integer.valueOf(aaVar.f7107a))) {
                            if (com.google.android.libraries.navigation.internal.aad.r.a(Integer.valueOf(this.f7108b), Integer.valueOf(aaVar.f7108b))) {
                                if (com.google.android.libraries.navigation.internal.aad.r.a(Integer.valueOf(this.f7109c), Integer.valueOf(aaVar.f7109c))) {
                                    if (com.google.android.libraries.navigation.internal.aad.r.a(Integer.valueOf(this.f7110d), Integer.valueOf(aaVar.f7110d))) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7111e, Integer.valueOf(this.f7112f), Integer.valueOf(this.f7113g), Double.valueOf(this.f7114h), Integer.valueOf(this.f7107a), Integer.valueOf(this.f7108b), Integer.valueOf(this.f7109c), Integer.valueOf(this.f7110d)});
    }
}
