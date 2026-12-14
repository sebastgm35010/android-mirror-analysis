package com.google.android.libraries.navigation.internal.dh;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
final class a implements LocationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f22561a;

    public a(d dVar) {
        this.f22561a = dVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        synchronized (this.f22561a.f22567c) {
            try {
                if (this.f22561a.f22570f) {
                    Bundle extras = location.getExtras();
                    if (extras == null) {
                        return;
                    }
                    if (extras.containsKey("networkLocationType") && "wifi".equals(extras.getString("networkLocationType"))) {
                        d dVar = this.f22561a;
                        dVar.f22566b.a(new h(dVar.f22565a.c(), location.getLatitude(), location.getLongitude(), location.getAccuracy()));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i7, Bundle bundle) {
    }
}
