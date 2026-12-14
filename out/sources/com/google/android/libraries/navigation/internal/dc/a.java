package com.google.android.libraries.navigation.internal.dc;

import android.location.GnssMeasurementsEvent;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocationManager f22420a;

    public a(LocationManager locationManager) {
        this.f22420a = locationManager;
    }

    @RequiresApi(34)
    public final int a() {
        return this.f22420a.getGnssCapabilities().hasAccumulatedDeltaRange();
    }

    public final GpsStatus b(GpsStatus gpsStatus) {
        return this.f22420a.getGpsStatus(gpsStatus);
    }

    public final Location c(String str) {
        return this.f22420a.getLastKnownLocation(str);
    }

    public final List d() {
        return this.f22420a.getAllProviders();
    }

    public final void e(GpsStatus.Listener listener) {
        this.f22420a.removeGpsStatusListener(listener);
    }

    public final void f(LocationListener locationListener) {
        this.f22420a.removeUpdates(locationListener);
    }

    @RequiresApi(24)
    public final void g(GnssMeasurementsEvent.Callback callback) {
        this.f22420a.unregisterGnssMeasurementsCallback(callback);
    }

    @RequiresApi(api = 24)
    public final void h(GnssStatus.Callback callback) {
        this.f22420a.unregisterGnssStatusCallback(callback);
    }

    public final boolean i(GpsStatus.Listener listener) {
        return this.f22420a.addGpsStatusListener(listener);
    }

    public final boolean j(String str) {
        return this.f22420a.isProviderEnabled(str);
    }

    @RequiresApi(api = 24)
    public final boolean k(GnssStatus.Callback callback, Handler handler) {
        return this.f22420a.registerGnssStatusCallback(callback, handler);
    }

    public final void l(String str, long j7, LocationListener locationListener, Looper looper) {
        this.f22420a.requestLocationUpdates(str, j7, 0.0f, locationListener, looper);
    }
}
