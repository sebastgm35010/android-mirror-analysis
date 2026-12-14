package com.google.android.libraries.navigation.internal.p002do;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.LocationListener;
import android.location.OnNmeaMessageListener;
import android.os.Handler;
import com.google.android.apps.gmm.location.navigation.ao;
import com.google.android.libraries.navigation.internal.kc.a;
import com.google.android.libraries.navigation.internal.kd.ag;
import com.google.android.libraries.navigation.internal.mb.b;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ye.j;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ap implements GpsStatus.Listener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f23011f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final j f23012g = j.e("com.google.android.libraries.navigation.internal.do.ap");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f23013a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f23015c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final al f23017e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LocationListener f23019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ao f23020j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private OnNmeaMessageListener f23022l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dc.a f23023m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23014b = -2000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private GpsStatus f23018h = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f23021k = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f23016d = new u();

    public ap(al alVar, com.google.android.libraries.navigation.internal.dc.a aVar, b bVar) {
        this.f23017e = alVar;
        this.f23023m = aVar;
        this.f23013a = bVar;
    }

    public static float a(float[] fArr) {
        int length = fArr.length;
        if (length == 0) {
            return -1.0f;
        }
        return length < 5 ? fArr[0] : fArr[length - 5];
    }

    public final void b() {
        try {
            if (this.f23019i == null) {
                an anVar = new an();
                this.f23023m.l("gps", 997L, anVar, null);
                this.f23019i = anVar;
            }
            if (this.f23020j == null) {
                ao aoVar = new ao(this);
                if (this.f23023m.k(aoVar, new Handler())) {
                    this.f23020j = aoVar;
                }
            }
        } catch (RuntimeException unused) {
            ((h) j.f40274b.F((char) 385)).p("Encountered exception while starting SatelliteStatusTracker.");
        }
    }

    public final void c() {
        try {
            LocationListener locationListener = this.f23019i;
            if (locationListener != null) {
                this.f23023m.f(locationListener);
            }
            ao aoVar = this.f23020j;
            if (aoVar != null) {
                this.f23023m.h(aoVar);
            }
        } catch (IllegalStateException unused) {
            ((h) j.f40274b.F((char) 387)).p("Ignoring IllegalStateException");
        } catch (SecurityException unused2) {
            ((h) j.f40274b.F((char) 386)).p("Ignoring SecurityException");
        }
        this.f23019i = null;
        this.f23020j = null;
        this.f23021k = false;
        this.f23022l = null;
    }

    public final boolean d() {
        if (this.f23019i != null) {
            return this.f23020j != null || this.f23021k;
        }
        return false;
    }

    public final boolean e(a aVar) {
        this.f23015c = aVar;
        if (d()) {
            return true;
        }
        b();
        boolean zD = d();
        ao.a(aVar, 22, zD);
        return zD;
    }

    @Override // android.location.GpsStatus.Listener
    public final void onGpsStatusChanged(int i7) {
        try {
            GpsStatus gpsStatusB = this.f23023m.b(this.f23018h);
            this.f23018h = gpsStatusB;
            if (gpsStatusB == null) {
                return;
            }
            int maxSatellites = gpsStatusB.getMaxSatellites();
            float[] fArrCopyOf = new float[maxSatellites];
            int i8 = 0;
            int i9 = 0;
            float f7 = -1.0f;
            for (GpsSatellite gpsSatellite : this.f23018h.getSatellites()) {
                float snr = gpsSatellite.getSnr();
                if (f7 < snr) {
                    f7 = snr;
                }
                i9++;
                if (gpsSatellite.usedInFix()) {
                    if (i8 < maxSatellites) {
                        fArrCopyOf[i9] = snr;
                    }
                    i8++;
                }
            }
            if (i8 < maxSatellites) {
                fArrCopyOf = Arrays.copyOf(fArrCopyOf, i8);
            }
            Arrays.sort(fArrCopyOf);
            if (!this.f23016d.a(fArrCopyOf)) {
                this.f23017e.a(i8, i9, f7, a(fArrCopyOf), false);
            } else {
                a aVar = this.f23015c;
                if (aVar != null) {
                    ((com.google.android.libraries.navigation.internal.kb.j) aVar.a(ag.f27341k)).b(19);
                }
            }
        } catch (NullPointerException unused) {
            ((h) j.f40274b.F((char) 384)).p("ignoring crash in LocationManager.getGpsStatus");
        }
    }
}
