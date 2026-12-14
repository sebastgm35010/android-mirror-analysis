package com.google.android.libraries.navigation.internal.di;

import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public static Location a(o oVar) {
        Location location = new Location(oVar.f22703a);
        location.setLatitude(oVar.f22704b);
        location.setLongitude(oVar.f22705c);
        if (oVar.s()) {
            location.setAccuracy(oVar.f22706d);
        }
        if (oVar.t()) {
            location.setAltitude(oVar.f22707e);
        }
        if (oVar.u()) {
            location.setBearing(oVar.f());
        }
        if (oVar.y()) {
            location.setSpeed(oVar.f22708f);
        }
        if (oVar.A()) {
            location.setTime(oVar.l());
        }
        location.setElapsedRealtimeNanos(oVar.f22709g);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            if (oVar.z()) {
                location.setSpeedAccuracyMetersPerSecond(oVar.h());
            }
            if (oVar.v()) {
                location.setBearingAccuracyDegrees(oVar.g());
            }
            if (oVar.B()) {
                location.setVerticalAccuracyMeters(oVar.i());
            }
        }
        if (i7 >= 31) {
            location.setMock(oVar.f22717o);
        }
        Bundle bundle = new Bundle();
        int i8 = oVar.f22716n;
        if (i8 != 0) {
            bundle.putInt("locationType", i8);
        }
        if (oVar.n().a()) {
            bundle.putInt("satellites", oVar.n().f22729c);
        }
        location.setExtras(bundle);
        float f7 = oVar.f22714l;
        if (!Float.isNaN(f7)) {
            Bundle extras = location.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putFloat("indoorProbability", f7);
            location.setExtras(extras);
        }
        com.google.android.libraries.navigation.internal.pb.d dVar = oVar.f22715m;
        if (dVar != null) {
            Bundle extras2 = location.getExtras();
            if (extras2 == null) {
                extras2 = new Bundle();
            }
            extras2.putInt("locationType", 3);
            extras2.putString("levelId", dVar.f31051b.f());
            extras2.putInt("levelNumberE3", dVar.f31052c);
            location.setExtras(extras2);
        }
        return location;
    }

    public static n b(Location location) {
        n nVar = new n(TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos()));
        String provider = location.getProvider();
        if (provider != null) {
            nVar.f22678a = provider;
        }
        nVar.u(location.getLatitude(), location.getLongitude());
        if (location.hasAccuracy()) {
            nVar.f22681d = location.getAccuracy();
        }
        if (location.hasAltitude()) {
            nVar.f22682e = location.getAltitude();
        }
        if (location.hasBearing()) {
            nVar.f22684g = location.getBearing();
        }
        if (location.hasSpeed()) {
            nVar.f22686i = location.getSpeed();
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            if (location.hasVerticalAccuracy()) {
                nVar.f22683f = location.getVerticalAccuracyMeters();
            }
            if (location.hasBearingAccuracy()) {
                nVar.f22685h = location.getBearingAccuracyDegrees();
            }
            if (location.hasSpeedAccuracy()) {
                nVar.f22687j = location.getSpeedAccuracyMetersPerSecond();
            }
        }
        Float fB = c.b(location);
        if (fB != null) {
            nVar.f22694q = fB.floatValue();
        }
        com.google.android.libraries.navigation.internal.pb.d dVarA = c.a(location);
        if (dVarA != null) {
            nVar.v(dVarA);
        }
        Bundle extras = location.getExtras();
        boolean zIsMock = false;
        if (extras != null) {
            nVar.f22696s = extras.getInt("locationType", 0);
            if (extras.containsKey("satellites")) {
                int i8 = extras.getInt("satellites");
                nVar.f22699v = true;
                nVar.f22700w = i8;
            }
            if (extras.containsKey("signal_possible_in_tunnels")) {
                nVar.f22701x = true;
            }
            if (extras.containsKey("autodrive_speed_multiplier") || extras.containsKey("replayedEvent")) {
                zIsMock = true;
            }
        }
        if (!zIsMock) {
            zIsMock = i7 >= 31 ? location.isMock() : location.isFromMockProvider();
        }
        nVar.f22697t = zIsMock;
        nVar.f22689l = location.getTime();
        nVar.f22688k = location.getElapsedRealtimeNanos();
        return nVar;
    }

    public static o c(Location location) {
        return b(location).c();
    }
}
