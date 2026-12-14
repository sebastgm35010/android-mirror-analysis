package com.google.android.libraries.navigation.internal.wf;

import android.location.Location;
import android.os.Bundle;
import com.google.android.libraries.navigation.RoadSnappedLocationProvider;

/* JADX INFO: loaded from: classes4.dex */
public final class fu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final RoadSnappedLocationProvider.LocationListener f38536a;

    public fu(RoadSnappedLocationProvider.LocationListener locationListener) {
        this.f38536a = locationListener;
    }

    public final void a(boolean z6) {
        RoadSnappedLocationProvider.LocationListener locationListener = this.f38536a;
        if (locationListener instanceof RoadSnappedLocationProvider.GpsAvailabilityEnhancedLocationListener) {
            ((RoadSnappedLocationProvider.GpsAvailabilityEnhancedLocationListener) locationListener).onGpsAvailabilityUpdate(z6);
        }
    }

    public final void b(com.google.android.libraries.navigation.internal.di.o oVar) {
        Location locationA = com.google.android.libraries.navigation.internal.di.q.a(oVar);
        Bundle bundle = locationA.getExtras() != null ? (Bundle) locationA.getExtras().clone() : new Bundle();
        bundle.putBoolean(RoadSnappedLocationProvider.LocationListener.IS_ROAD_SNAPPED_KEY, oVar.C());
        locationA.setExtras(bundle);
        this.f38536a.onLocationChanged(locationA);
    }

    public final void c(Location location) {
        this.f38536a.onRawLocationUpdate(location);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fu)) {
            return false;
        }
        RoadSnappedLocationProvider.LocationListener locationListener = this.f38536a;
        if (locationListener == null) {
            return ((fu) obj).f38536a == null;
        }
        return locationListener.equals(((fu) obj).f38536a);
    }

    public final int hashCode() {
        return this.f38536a.hashCode();
    }
}
