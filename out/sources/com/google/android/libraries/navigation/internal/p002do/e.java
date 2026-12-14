package com.google.android.libraries.navigation.internal.p002do;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.apps.gmm.location.navigation.ao;
import com.google.android.libraries.navigation.internal.kc.a;
import com.google.android.libraries.navigation.internal.kd.ag;
import com.google.android.libraries.navigation.internal.kd.l;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ye.j;
import com.umeng.analytics.pro.f;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class e implements LocationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f23030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f23035f = -4611686018427387904L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f23036g;

    public e(f fVar, String str, int i7, boolean z6) {
        this.f23030a = fVar;
        this.f23031b = str;
        this.f23036g = i7;
        this.f23032c = z6;
    }

    final void a() {
        if (this.f23033d) {
            try {
                this.f23030a.f23057t.f(this);
                int i7 = l.f27522a;
            } catch (SecurityException unused) {
                ((h) j.f40274b.F((char) 335)).p("SecurityException from cancelLocationUpdates");
            }
        }
        this.f23033d = false;
    }

    final void b(Looper looper) {
        if (this.f23033d) {
            return;
        }
        List listD = this.f23030a.f23057t.d();
        boolean z6 = false;
        if (listD == null || !listD.contains(this.f23031b)) {
            this.f23033d = false;
            if (this.f23034e) {
                return;
            }
            ao.a(this.f23030a.f23040c, this.f23036g, false);
            this.f23034e = true;
            return;
        }
        try {
            this.f23030a.f23057t.l(this.f23031b, 900L, this, looper);
            this.f23033d = true;
            int i7 = l.f27522a;
            z6 = true;
        } catch (SecurityException unused) {
            ((h) j.f40274b.F((char) 342)).p("SecurityException from requestLocationUpdates");
            this.f23033d = false;
        }
        if (this.f23034e) {
            return;
        }
        ao.a(this.f23030a.f23040c, this.f23036g, z6);
        this.f23034e = true;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        if (location != null) {
            try {
                long jD = this.f23030a.f23039b.d();
                if ((jD - this.f23035f) / 1000000 < 800) {
                    return;
                }
                long j7 = (-500000000) + jD;
                if (location.getElapsedRealtimeNanos() < j7) {
                    location.setElapsedRealtimeNanos(j7);
                    a aVar = this.f23030a.f23040c;
                    if (aVar != null) {
                        ((com.google.android.libraries.navigation.internal.kb.j) aVar.a(ag.f27341k)).b(18);
                    }
                }
                this.f23030a.f23038a.a(new a(location));
                this.f23035f = jD;
                f fVar = this.f23030a;
                a aVar2 = fVar.f23040c;
                if (aVar2 != null && this.f23032c && jD - fVar.f23044g < 1300000000) {
                    ((com.google.android.libraries.navigation.internal.kb.j) aVar2.a(ag.f27341k)).b(23);
                }
                if (this.f23032c) {
                    this.f23030a.d();
                }
            } catch (RuntimeException unused) {
                ((h) j.f40274b.F((char) 337)).p("Exception in onLocationChanged. Ignoring.");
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

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g(f.M, this.f23031b);
        return akVarB.e("updatesActive", this.f23033d).toString();
    }
}
