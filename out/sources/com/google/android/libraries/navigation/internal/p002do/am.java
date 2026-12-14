package com.google.android.libraries.navigation.internal.p002do;

import com.google.android.libraries.navigation.internal.eb.c;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ir.e;
import com.google.android.libraries.navigation.internal.kc.a;
import com.google.android.libraries.navigation.internal.mb.b;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ap f23001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f23002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f23003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f23004d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bl f23007g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f23005e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Future f23006f = ax.e();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f23008h = 0;

    public am(e eVar, com.google.android.libraries.navigation.internal.dc.a aVar, b bVar, bl blVar) {
        this.f23002b = eVar;
        this.f23004d = bVar;
        this.f23007g = blVar;
        this.f23001a = new ap(new al(this), aVar, bVar);
    }

    public final void a() {
        boolean zD = this.f23001a.d();
        this.f23001a.b();
        boolean zD2 = this.f23001a.d();
        if (zD || !zD2) {
            return;
        }
        this.f23002b.a(new c(true));
    }

    public final void b() {
        ap.LOCATION_SENSORS.f();
        this.f23006f.cancel(false);
        this.f23006f = this.f23007g.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.do.ak
            @Override // java.lang.Runnable
            public final void run() {
                ap.LOCATION_SENSORS.f();
                final am amVar = this.f22999a;
                if (amVar.f23005e) {
                    amVar.f23001a.c();
                    amVar.f23007g.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.do.aj
                        @Override // java.lang.Runnable
                        public final void run() {
                            ap.LOCATION_SENSORS.f();
                            am amVar2 = amVar;
                            if (amVar2.f23005e) {
                                amVar2.f23001a.e(amVar2.f23003c);
                                amVar2.f23008h = amVar2.f23004d.d();
                                amVar2.f23002b.a(new ar("satellite"));
                                amVar2.b();
                            }
                        }
                    }, 1L, TimeUnit.SECONDS);
                }
            }
        }, 57L, TimeUnit.SECONDS);
    }
}
