package com.google.android.libraries.navigation.internal.p002do;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.libraries.navigation.internal.abd.db;
import com.google.android.libraries.navigation.internal.hi.d;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.io.l;
import com.google.android.libraries.navigation.internal.ir.e;
import com.google.android.libraries.navigation.internal.kc.a;
import com.google.android.libraries.navigation.internal.mb.b;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.mapbox.common.location.LiveTrackingClientAccuracyCategory;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements ac {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final j f23037u = j.e("com.google.android.libraries.navigation.internal.do.f");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f23038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f23039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f23040c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bl f23042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f23043f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f23045h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f23046i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    d f23050m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final db f23051n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.dn.a f23055r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dc.a f23057t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Context f23058v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Looper f23059w = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23041d = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ab f23060x = ab.GPS_AND_NETWORK;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Future f23061y = ax.e();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f23044g = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final e f23047j = new e(this, "gps", 1, true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final e f23048k = new e(this, "network", 3, false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final e f23049l = new e(this, LiveTrackingClientAccuracyCategory.PASSIVE, 5, false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f23052o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f23053p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public an f23054q = com.google.android.libraries.navigation.internal.ya.a.f39427a;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f23056s = 3;

    public f(Context context, e eVar, d dVar, com.google.android.libraries.navigation.internal.dc.a aVar, b bVar, bl blVar, bl blVar2) {
        this.f23058v = context;
        this.f23038a = eVar;
        this.f23057t = aVar;
        this.f23039b = bVar;
        this.f23042e = blVar;
        this.f23043f = l.a(blVar2);
        dVar.x(y.ci, false);
        this.f23051n = db.f10161a;
    }

    @Override // com.google.android.libraries.navigation.internal.p002do.ac
    public final void a() {
        ap.LOCATION_SENSORS.f();
        b();
    }

    public final void b() {
        ap.LOCATION_SENSORS.f();
        if (this.f23059w == null) {
            this.f23059w = new Handler().getLooper();
        }
        int iOrdinal = this.f23060x.ordinal();
        if (iOrdinal == 0) {
            this.f23049l.b(this.f23059w);
            this.f23047j.a();
            this.f23048k.a();
        } else if (iOrdinal == 1) {
            this.f23047j.b(this.f23059w);
            this.f23048k.a();
            this.f23049l.a();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            this.f23047j.b(this.f23059w);
            this.f23048k.b(this.f23059w);
            this.f23049l.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    @Override // com.google.android.libraries.navigation.internal.p002do.ac
    public final void c(ab abVar, a aVar) {
        int i7;
        this.f23045h = this.f23039b.g().toEpochMilli();
        this.f23046i = this.f23039b.c();
        this.f23052o = 0;
        this.f23053p = true;
        if (Build.VERSION.SDK_INT < 34) {
            this.f23055r = new com.google.android.libraries.navigation.internal.dn.a();
        } else {
            int iA = this.f23057t.a();
            if (iA != 1) {
                i7 = 2;
                if (iA != 2) {
                    i7 = 3;
                }
            } else {
                i7 = 1;
            }
            this.f23056s = i7;
            if (i7 == 3) {
                this.f23055r = new com.google.android.libraries.navigation.internal.dn.a();
            }
        }
        this.f23040c = aVar;
        int i8 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
        if (this.f23041d) {
            return;
        }
        this.f23060x = abVar;
        b();
        d();
        this.f23041d = true;
    }

    public final void d() {
        ap.LOCATION_SENSORS.f();
        this.f23061y.cancel(false);
        this.f23061y = this.f23042e.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.do.c
            @Override // java.lang.Runnable
            public final void run() {
                ap.LOCATION_SENSORS.f();
                final f fVar = this.f23029a;
                if (fVar.f23041d) {
                    fVar.f23047j.a();
                    fVar.f23048k.a();
                    fVar.f23049l.a();
                    fVar.f23042e.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.do.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            ap.LOCATION_SENSORS.f();
                            f fVar2 = fVar;
                            if (fVar2.f23041d) {
                                fVar2.b();
                                fVar2.f23044g = fVar2.f23039b.d();
                                fVar2.f23038a.a(new ar(EasyDriveProp.LOC));
                                fVar2.d();
                            }
                        }
                    }, 1L, TimeUnit.SECONDS);
                }
            }
        }, 57L, TimeUnit.SECONDS);
    }

    @Override // com.google.android.libraries.navigation.internal.p002do.ac
    public final void e() {
        int i7 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
        ap.LOCATION_SENSORS.f();
        if (this.f23041d) {
            this.f23061y.cancel(false);
            this.f23049l.a();
            this.f23047j.a();
            this.f23048k.a();
            f();
            this.f23041d = false;
        }
    }

    final void f() {
        d dVar;
        ap.LOCATION_SENSORS.f();
        if (Build.VERSION.SDK_INT < 31 || (dVar = this.f23050m) == null) {
            return;
        }
        try {
            this.f23057t.g(dVar);
        } catch (SecurityException unused) {
            ((h) j.f40274b.F((char) 349)).p("SecurityException from unregisterGnssMeasurementsCallback");
        }
        this.f23050m = null;
        this.f23054q = com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }

    @Override // com.google.android.libraries.navigation.internal.p002do.ac
    public final void g(ab abVar) {
        this.f23060x = abVar;
        b();
    }

    @Override // com.google.android.libraries.navigation.internal.p002do.ac
    public final boolean h() {
        return true;
    }

    public final String toString() {
        ak akVarE = al.b(this).e("isStarted", this.f23041d);
        akVarE.g("preferredProviders", this.f23060x);
        akVarE.g("gps", this.f23047j.toString());
        akVarE.g("network", this.f23048k.toString());
        akVarE.g(LiveTrackingClientAccuracyCategory.PASSIVE, this.f23049l.toString());
        return akVarE.toString();
    }
}
