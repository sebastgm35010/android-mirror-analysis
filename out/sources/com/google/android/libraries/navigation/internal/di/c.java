package com.google.android.libraries.navigation.internal.di;

import android.location.Location;
import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static com.google.android.libraries.navigation.internal.pb.d a(Location location) {
        Float fB;
        Bundle extras;
        String string;
        int i7;
        com.google.android.libraries.geo.mapcore.api.model.i iVarA;
        if (location == null) {
            return null;
        }
        if (((!Objects.equals(location.getProvider(), "fused") && !Objects.equals(location.getProvider(), "network")) || ((fB = b(location)) != null && fB.floatValue() >= 0.7f)) && (extras = location.getExtras()) != null) {
            synchronized (extras) {
                try {
                    string = extras.getString("levelId");
                    i7 = extras.getInt("levelNumberE3", Integer.MIN_VALUE);
                } catch (IllegalArgumentException unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(167)).p("Android Bundle failure.");
                }
            }
            if (string != null && (iVarA = com.google.android.libraries.geo.mapcore.api.model.i.a(string)) != null) {
                return new com.google.android.libraries.navigation.internal.pb.d(iVarA, i7);
            }
        }
        return null;
    }

    public static Float b(Location location) {
        Bundle extras;
        if (location == null || location.getExtras() == null || (extras = location.getExtras()) == null || !extras.containsKey("indoorProbability")) {
            return null;
        }
        return Float.valueOf(extras.getFloat("indoorProbability"));
    }
}
