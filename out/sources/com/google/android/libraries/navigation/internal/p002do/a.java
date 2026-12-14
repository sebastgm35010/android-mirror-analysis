package com.google.android.libraries.navigation.internal.p002do;

import android.location.Location;
import com.google.android.libraries.navigation.internal.kh.f;
import com.google.android.libraries.navigation.internal.pb.d;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.common.location.LiveTrackingClientSettings;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
@com.google.android.libraries.navigation.internal.is.a
public final class a extends x implements com.google.android.libraries.navigation.internal.it.a {
    public a(Location location) {
        super(location);
    }

    @Override // com.google.android.libraries.navigation.internal.kh.b
    public final f c() {
        f fVar = new f(EasyDriveProp.LOC);
        fVar.n(com.umeng.analytics.pro.f.M, this.f23122a.getProvider());
        f fVarG = fVar.a(com.umeng.analytics.pro.f.C, this.f23122a.getLatitude()).a(com.umeng.analytics.pro.f.D, this.f23122a.getLongitude()).g("time", this.f23122a.getTime()).i("altitude", this.f23122a.hasAltitude() ? this.f23122a.getAltitude() : Double.NaN).j("bearing", this.f23122a.hasBearing() ? this.f23122a.getBearing() : Float.NaN).j(DirectionsCriteria.ANNOTATION_SPEED, this.f23122a.hasSpeed() ? this.f23122a.getSpeed() : Float.NaN).j(LiveTrackingClientSettings.ACCURACY, this.f23122a.hasAccuracy() ? this.f23122a.getAccuracy() : Float.NaN).j("speedAcc", n() ? e() : Float.NaN).j("bearingAcc", k() ? d() : Float.NaN).j("vertAcc", o() ? f() : Float.NaN).g("etms", TimeUnit.NANOSECONDS.toMillis(this.f23122a.getElapsedRealtimeNanos()));
        if (m()) {
            fVarG.d("numSatellites", h());
        }
        if (l()) {
            fVarG.d("fusedLocationType", g());
        }
        d dVarI = i();
        if (dVarI != null) {
            fVarG.n("levelId", dVarI.f31051b.f());
            fVarG.d("levelNum", dVarI.f31052c);
        }
        return fVarG;
    }
}
