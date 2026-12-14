package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bw {
    public static double a(LatLng latLng, double d7) {
        return Math.toDegrees(d7 / (Math.cos(Math.toRadians(latLng.latitude)) * 6371009.0d));
    }

    public static double b(double d7, double d8) {
        double dAbs = Math.abs(d7 - d8);
        return Math.min(dAbs, 360.0d - dAbs);
    }

    public static float c(LatLng latLng, LatLng latLng2) {
        double d7 = latLng.latitude;
        float degrees = (float) Math.toDegrees(Math.atan2((latLng2.longitude - latLng.longitude) * Math.cos(Math.toRadians(d7)), latLng2.latitude - d7));
        return degrees - (((float) Math.floor(degrees / 360.0f)) * 360.0f);
    }

    @VisibleForTesting
    static LatLng d(LatLng latLng, LatLng latLng2) {
        if (h(latLng, latLng2)) {
            return new LatLng(0.0d, (latLng.longitude + latLng2.longitude) / 2.0d);
        }
        gj gjVarB = gj.b(latLng);
        gj gjVarB2 = gj.b(latLng2);
        double d7 = gjVarB.f6807a;
        double d8 = gjVarB2.f6807a;
        return new gj((d7 + d8) / 2.0d, (gjVarB.f6808b + gjVarB2.f6808b) / 2.0d, (gjVarB.f6809c + gjVarB2.f6809c) / 2.0d).a();
    }

    public static LatLng e(LatLng latLng, LatLng latLng2, double d7) {
        if (h(latLng, latLng2)) {
            LatLng latLngD = d(latLng, latLng2);
            if (d7 <= 0.5d) {
                return e(latLng, latLngD, d7 + d7);
            }
            double d8 = d7 - 0.5d;
            return e(latLngD, latLng2, d8 + d8);
        }
        gj gjVarB = gj.b(latLng);
        gj gjVarB2 = gj.b(latLng2);
        double dAcos = Math.acos(Math.min(1.0d, Math.max(-1.0d, (gjVarB.f6807a * gjVarB2.f6807a) + (gjVarB.f6808b * gjVarB2.f6808b) + (gjVarB.f6809c * gjVarB2.f6809c))));
        double dSin = Math.sin(dAcos);
        if (dSin < 1.0E-6d) {
            return new LatLng(latLng.latitude, latLng.longitude);
        }
        double dSin2 = Math.sin((1.0d - d7) * dAcos) / dSin;
        double dSin3 = Math.sin(dAcos * d7) / dSin;
        gj gjVarC = gjVarB.c(dSin2);
        gj gjVarC2 = gjVarB2.c(dSin3);
        return new gj(gjVarC.f6807a + gjVarC2.f6807a, gjVarC.f6808b + gjVarC2.f6808b, gjVarC.f6809c + gjVarC2.f6809c).a();
    }

    public static LatLngBounds f(LatLng latLng, double d7, double d8, double d9, double d10) {
        com.google.android.libraries.navigation.internal.aad.s.k(latLng, "Null anchor");
        com.google.android.libraries.navigation.internal.aad.s.b(d9 >= 0.0d, "Negative latSpan: %s", Double.valueOf(d9));
        com.google.android.libraries.navigation.internal.aad.s.b(d10 >= 0.0d, "Negative lngSpan: %s", Double.valueOf(d10));
        double dMin = Math.min(359.999999d, d10);
        double d11 = latLng.latitude;
        double d12 = (d9 * d8) + d11;
        double d13 = d11 - (d9 * (1.0d - d8));
        double d14 = latLng.longitude;
        return new LatLngBounds(new LatLng(d13, d14 - (dMin * d7)), new LatLng(d12, d14 + (dMin * (1.0d - d7))));
    }

    public static void g(List list, List list2, List list3) {
        com.google.android.libraries.navigation.internal.aad.s.k(list, "Null inputPoints");
        com.google.android.libraries.navigation.internal.aad.s.k(list2, "Null outputPoints");
        list2.clear();
        list3.clear();
        if (list.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(list);
        LinkedList linkedList = new LinkedList(list);
        LatLng latLng = (LatLng) linkedList.removeFirst();
        while (!linkedList.isEmpty()) {
            LatLng latLng2 = (LatLng) linkedList.getFirst();
            if (Math.max(Math.abs(latLng.latitude - latLng2.latitude), b(latLng.longitude, latLng2.longitude)) < 4.0d) {
                list2.add(latLng);
                if (hashSet.contains(latLng)) {
                    list3.add(Integer.valueOf(list2.size() - 1));
                }
                latLng = (LatLng) linkedList.removeFirst();
            } else {
                linkedList.addFirst(d(latLng, latLng2));
            }
        }
        list2.add(latLng);
        list3.add(Integer.valueOf(list2.size() - 1));
    }

    public static boolean h(LatLng latLng, LatLng latLng2) {
        return latLng.latitude == (-latLng2.latitude) && Math.abs(latLng.longitude - latLng2.longitude) == 180.0d;
    }

    public static double i(double d7) {
        return Math.toDegrees(d7 / 6371009.0d);
    }
}
