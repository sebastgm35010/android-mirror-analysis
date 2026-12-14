package com.google.android.libraries.navigation.internal.p002do;

import android.location.Location;
import android.os.Build;
import com.google.android.libraries.navigation.internal.di.c;
import com.google.android.libraries.navigation.internal.kh.b;
import com.google.android.libraries.navigation.internal.pb.d;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.common.location.LiveTrackingClientSettings;
import com.umeng.analytics.pro.f;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.httpapi.HttpConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Location f23122a;

    protected x(Location location) {
        this.f23122a = location;
    }

    public final float d() {
        if (k()) {
            return this.f23122a.getBearingAccuracyDegrees();
        }
        return Float.NaN;
    }

    public final float e() {
        if (n()) {
            return this.f23122a.getSpeedAccuracyMetersPerSecond();
        }
        return Float.NaN;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            return am.a(this.f23122a, ((x) obj).f23122a);
        }
        return false;
    }

    public final float f() {
        if (o()) {
            return this.f23122a.getVerticalAccuracyMeters();
        }
        return Float.NaN;
    }

    public final int g() {
        if (l()) {
            return this.f23122a.getExtras().getInt("locationType");
        }
        return -1;
    }

    public final int h() {
        ar.k(m());
        return this.f23122a.getExtras().getInt("satellites");
    }

    public final int hashCode() {
        return this.f23122a.hashCode();
    }

    public final d i() {
        return c.a(this.f23122a);
    }

    public final boolean k() {
        return Build.VERSION.SDK_INT >= 26 && this.f23122a.hasBearingAccuracy();
    }

    public final boolean l() {
        return this.f23122a.getExtras() != null && this.f23122a.getExtras().containsKey("locationType");
    }

    public final boolean m() {
        return this.f23122a.getExtras() != null && this.f23122a.getExtras().containsKey("satellites");
    }

    public final boolean n() {
        return Build.VERSION.SDK_INT >= 26 && this.f23122a.hasSpeedAccuracy();
    }

    public final boolean o() {
        return Build.VERSION.SDK_INT >= 26 && this.f23122a.hasVerticalAccuracy();
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g(f.M, this.f23122a.getProvider());
        ak akVarD = akVarB.a(f.C, this.f23122a.getLatitude()).a(f.D, this.f23122a.getLongitude()).d("time", this.f23122a.getTime());
        if (this.f23122a.hasAltitude()) {
            akVarD.a("altitude", this.f23122a.getAltitude());
        }
        if (this.f23122a.hasBearing()) {
            akVarD.b("bearing", this.f23122a.getBearing());
        }
        if (this.f23122a.hasSpeed()) {
            akVarD.b(DirectionsCriteria.ANNOTATION_SPEED, this.f23122a.getSpeed());
        }
        if (this.f23122a.hasAccuracy()) {
            akVarD.b(LiveTrackingClientSettings.ACCURACY, this.f23122a.getAccuracy());
        }
        if (n()) {
            akVarD.b("speedAcc", e());
        }
        if (k()) {
            akVarD.b("bearingAcc", d());
        }
        if (o()) {
            akVarD.b("vertAcc", f());
        }
        akVarD.d("elapsedRealtimeMillis", TimeUnit.NANOSECONDS.toMillis(this.f23122a.getElapsedRealtimeNanos()));
        if (m()) {
            akVarD.c("numSatellites", h());
        }
        if (l()) {
            akVarD.c("fusedLocationType", g());
        }
        d dVarI = i();
        if (dVarI != null) {
            akVarD.g(HttpConstants.LEVEL, dVarI);
        }
        return akVarD.toString();
    }
}
