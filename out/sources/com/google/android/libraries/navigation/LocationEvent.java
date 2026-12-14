package com.google.android.libraries.navigation;

import android.location.Location;

/* JADX INFO: loaded from: classes4.dex */
public final class LocationEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Location f5587a;

    public LocationEvent(Location location) {
        try {
            this.f5587a = location;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public Location getLocation() {
        try {
            return this.f5587a;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
