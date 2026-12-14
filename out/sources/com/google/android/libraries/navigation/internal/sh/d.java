package com.google.android.libraries.navigation.internal.sh;

import android.location.Location;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yc.ec;
import com.google.android.libraries.navigation.internal.yc.kq;
import com.google.android.libraries.navigation.internal.yc.le;
import com.google.android.libraries.navigation.internal.yu.bz;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kq f35454a = ec.n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ju.p f35455b = new com.google.android.libraries.navigation.internal.ju.p();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ju.p f35456c = new com.google.android.libraries.navigation.internal.ju.p();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ju.p f35457d = new com.google.android.libraries.navigation.internal.ju.p();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double f35458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Location f35459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.di.o f35460g;

    final synchronized void a(Location location) {
        if (location != null) {
            try {
                String provider = location.getProvider();
                if (!aq.c(provider)) {
                    this.f35454a.add(provider);
                    if (!"gps".equals(provider)) {
                        if ("fused".equals(provider)) {
                        }
                    }
                    Location location2 = this.f35459f;
                    if (location2 != null && location2.hasSpeed() && location2.hasBearing()) {
                        float fMax = Math.max(0.0f, (location.getTime() - location2.getTime()) / 1000.0f);
                        double bearing = ((double) location2.getBearing()) * 0.017453292519943295d;
                        double speed = location2.getSpeed() * fMax;
                        double dCos = Math.cos(bearing) * speed;
                        double dCos2 = Math.cos(location2.getLatitude() * 0.017453292519943295d) * 2.001511821194711E7d;
                        double dSin = speed * Math.sin(bearing);
                        Location location3 = new Location("");
                        location3.setLatitude(location2.getLatitude() + ((dCos * 180.0d) / 2.001511821194711E7d));
                        location3.setLongitude(location2.getLongitude() + ((dSin * 180.0d) / dCos2));
                        this.f35457d.b(location.distanceTo(location3));
                    }
                    if (location.hasAccuracy()) {
                        this.f35456c.b(location.getAccuracy());
                    }
                    this.f35459f = location;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized int b() {
        if (!this.f35454a.isEmpty()) {
            String str = (String) new le(new c(this)).f(this.f35454a.l().iterator());
            if ("network".equals(str)) {
                return bz.f41114b;
            }
            if ("gps".equals(str)) {
                return bz.f41113a;
            }
            if ("fused".equals(str)) {
                return bz.f41115c;
            }
        }
        return 0;
    }
}
