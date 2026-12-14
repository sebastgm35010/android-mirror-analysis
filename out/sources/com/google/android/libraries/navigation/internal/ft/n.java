package com.google.android.libraries.navigation.internal.ft;

import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.bs.al;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Location f24490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f24491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bd f24492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f24493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f24494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f24495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f24496g;

    public n(bd bdVar, float f7, com.google.android.libraries.navigation.internal.mb.b bVar) {
        ar.q(bdVar);
        this.f24492c = bdVar;
        ar.a(f7 > 0.0f);
        this.f24493d = f7;
        this.f24494e = bVar.b();
        this.f24495f = bVar.c();
        this.f24491b = 0.0d;
        ar.k(a(0L));
        ar.q(this.f24490a);
    }

    public final boolean a(long j7) {
        ar.q(this.f24492c);
        ar.a(j7 >= 0);
        if (this.f24496g) {
            return false;
        }
        this.f24494e += j7;
        this.f24495f += j7;
        bd bdVar = this.f24492c;
        al alVar = bdVar.f20990r != null ? bdVar.f20990r : bdVar.f20989q;
        ar.q(alVar);
        double dA = alVar.a(this.f24491b);
        double dMax = Math.max(0.0d, dA - (((double) (j7 * this.f24493d)) / 1000.0d));
        if (dMax == 0.0d) {
            this.f24496g = true;
        }
        if (dMax != dA) {
            this.f24491b = o.a(alVar, dMax);
        }
        double d7 = this.f24492c.H;
        z zVarA = this.f24492c.A(Math.max(0.0d, Math.min(d7, o.a(alVar, dMax + 1.0d))));
        ar.q(zVarA);
        z zVarA2 = this.f24492c.A(Math.max(0.0d, Math.min(d7, o.a(alVar, dMax - 1.0d))));
        ar.q(zVarA2);
        float fA = (float) z.a(zVarA, zVarA2);
        float fL = this.f24493d * zVarA.l(zVarA2);
        z zVarB = zVarA.B(zVarA2, 0.5f);
        double dE = zVarB.e();
        double d8 = this.f24495f * 6.283185307179586d;
        double d9 = d8 / 60000.0d;
        double dSin = Math.sin(d9) * dE * 0.0d;
        double dCos = Math.cos(d9) * dE * 0.0d;
        zVarB.f3783a += (int) dSin;
        zVarB.f3784b += (int) dCos;
        double dSin2 = Math.sin(d8 / 137000.0d);
        Location location = new Location("gps");
        location.setLatitude(zVarB.b());
        location.setLongitude(zVarB.d());
        location.setAccuracy((dSin2 > 1.0d ? 500 : 0) + 5.99f);
        location.setTime(this.f24494e);
        Bundle bundle = new Bundle();
        bundle.putInt("signal_possible_in_tunnels", 1);
        location.setExtras(bundle);
        if (Build.VERSION.SDK_INT >= 31) {
            location.setMock(true);
        }
        location.setElapsedRealtimeNanos(TimeUnit.MILLISECONDS.toNanos(this.f24495f));
        location.setSpeed(fL / 2.0f);
        location.setBearing(fA);
        this.f24490a = location;
        return true;
    }
}
