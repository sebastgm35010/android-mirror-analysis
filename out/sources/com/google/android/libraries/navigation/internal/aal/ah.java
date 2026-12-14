package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class ah extends ag {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f7686d;

    public ah(@NonNull CameraPosition cameraPosition, @NonNull CameraPosition cameraPosition2, long j7) {
        super(cameraPosition, cameraPosition2, j7);
        com.google.android.libraries.navigation.internal.aad.s.k(cameraPosition2, "b");
        double dPow = 0.0d;
        if (!com.google.android.libraries.navigation.internal.aad.r.a(cameraPosition.target, cameraPosition2.target)) {
            LatLng latLng = cameraPosition.target;
            LatLng latLng2 = cameraPosition2.target;
            com.google.android.libraries.navigation.internal.aad.s.k(latLng, com.umeng.analytics.pro.bc.aB);
            com.google.android.libraries.navigation.internal.aad.s.k(latLng2, "b");
            int iE = e(latLng.longitude);
            int iD = d(latLng.latitude);
            int iE2 = e(latLng2.longitude);
            int iD2 = d(latLng2.latitude);
            int i7 = iE2 - iE;
            if (i7 > 536870912) {
                iE2 -= 1073741824;
            } else if (i7 < -536870912) {
                iE2 += 1073741824;
            }
            double dHypot = Math.hypot(iE - iE2, iD - iD2);
            if (dHypot / ((double) (1073741824 >> Math.min(30, Math.round((cameraPosition.zoom + cameraPosition2.zoom) * 0.5f)))) > 6.0d) {
                dPow = Math.pow(2.0d, ((Math.log(dHypot) * aj.f7689c) * 2.39d) - 58.71d);
            }
        }
        this.f7686d = dPow;
    }

    private static double c(double d7) {
        return Math.exp((4.0d - d7) / aj.f7689c) * 10.0d;
    }

    private static int d(double d7) {
        boolean z6 = false;
        if (d7 >= -90.0d && d7 <= 90.0d) {
            z6 = true;
        }
        com.google.android.libraries.navigation.internal.aad.s.b(z6, "latitude: %s", Double.valueOf(d7));
        return (int) Math.round(Math.log(Math.max(0.0d, Math.tan((d7 * 0.5d * 0.017453292519943295d) + 0.7853981633974483d))) * 1.708913188941079E8d);
    }

    private static int e(double d7) {
        return (int) Math.round(d7 * 0.017453292519943295d * 1.708913188941079E8d);
    }

    @Override // com.google.android.libraries.navigation.internal.aal.ag
    protected final double a(double d7) {
        return 1.0d - ((Math.cos(d7 * 3.141592653589793d) + 1.0d) * 0.5d);
    }

    @Override // com.google.android.libraries.navigation.internal.aal.ag
    protected final double b(double d7, double d8, double d9) {
        double dB = aj.b(c(d7), c(d8), null, d9) + (Math.pow((float) Math.sin(3.1415927410125732d * d9), 1.2d) * 0.5d * Math.pow(this.f7686d, 0.4d));
        if (dB > 0.0d) {
            return ((-Math.log(dB * 0.1d)) * aj.f7689c) + 4.0d;
        }
        return 32.0d;
    }
}
