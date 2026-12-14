package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes4.dex */
public final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aa f7657a = new aa();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double f7658b = 1.0d / Math.log(2.0d);

    private aa() {
    }

    public static double a(int i7, double d7, double d8) {
        return Math.log(((d7 / (d8 * 256.0d)) / ((double) i7)) * 1.073741824E9d) * f7658b;
    }

    private static int d(com.google.android.libraries.navigation.internal.aah.c cVar, com.google.android.libraries.navigation.internal.aah.c cVar2) {
        return cVar.f7099b - cVar2.f7099b;
    }

    private static int e(com.google.android.libraries.navigation.internal.aah.c cVar, com.google.android.libraries.navigation.internal.aah.c cVar2) {
        int i7 = cVar.f7098a;
        int i8 = cVar2.f7098a;
        return i7 < i8 ? (1073741824 - i8) + i7 : i7 - i8;
    }

    public final double b(@NonNull LatLngBounds latLngBounds, double d7, double d8, double d9) {
        com.google.android.libraries.navigation.internal.aad.s.k(latLngBounds, "LatLngBounds");
        boolean z6 = true;
        if (d7 <= 0.0d && d8 <= 0.0d) {
            z6 = false;
        }
        com.google.android.libraries.navigation.internal.aad.s.d(z6, "screenWidthPx and screenHeight are both <= 0");
        com.google.android.libraries.navigation.internal.aad.s.l(d9, "screenDensity is 0");
        com.google.android.libraries.navigation.internal.aah.c cVar = new com.google.android.libraries.navigation.internal.aah.c(latLngBounds.northeast);
        com.google.android.libraries.navigation.internal.aah.c cVar2 = new com.google.android.libraries.navigation.internal.aah.c(latLngBounds.southwest);
        int iE = e(cVar, cVar2);
        int iD = d(cVar, cVar2);
        double dA = d7 > 0.0d ? a(iE, d7, d9) : -1.0d;
        double dA2 = d8 > 0.0d ? a(iD, d8, d9) : -1.0d;
        if (dA < 0.0d) {
            return dA2;
        }
        return dA2 < 0.0d ? dA : Math.min(dA, dA2);
    }

    @NonNull
    public final com.google.android.libraries.navigation.internal.aah.c c(@NonNull LatLngBounds latLngBounds) {
        com.google.android.libraries.navigation.internal.aad.s.k(latLngBounds, "LatLngBounds");
        com.google.android.libraries.navigation.internal.aah.c cVar = new com.google.android.libraries.navigation.internal.aah.c(latLngBounds.northeast);
        com.google.android.libraries.navigation.internal.aah.c cVar2 = new com.google.android.libraries.navigation.internal.aah.c(latLngBounds.southwest);
        int iE = e(cVar, cVar2);
        int iD = d(cVar, cVar2);
        int i7 = cVar2.f7098a;
        int i8 = iE / 2;
        while (true) {
            i7 += i8;
            if (i7 >= -536870912) {
                break;
            }
            i8 = 1073741824;
        }
        while (i7 >= 536870912) {
            i7 -= 1073741824;
        }
        return new com.google.android.libraries.navigation.internal.aah.c(i7, cVar2.f7099b + (iD / 2));
    }
}
