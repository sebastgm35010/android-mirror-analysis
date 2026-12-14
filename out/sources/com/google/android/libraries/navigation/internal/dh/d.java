package com.google.android.libraries.navigation.internal.dh;

import android.location.LocationListener;
import android.os.Looper;
import com.google.android.libraries.navigation.internal.dd.k;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.kd.l;
import com.google.android.libraries.navigation.internal.p002do.ai;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yc.fv;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f22564h = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f22565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f22566b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Looper f22572i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dc.a f22575l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c f22573j = new c(this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final b f22574k = new b(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f22567c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22568d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22569e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22570f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final LocationListener f22571g = new a(this);

    public d(an anVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ir.e eVar, Looper looper) {
        this.f22575l = (com.google.android.libraries.navigation.internal.dc.a) anVar.f();
        this.f22565a = bVar;
        this.f22566b = eVar;
        this.f22572i = looper;
    }

    @Override // com.google.android.libraries.navigation.internal.dd.k
    public final void a() {
        fv fvVar = new fv();
        c cVar = this.f22573j;
        ap apVar = ap.LOCATION_SENSORS;
        fvVar.b(com.google.android.libraries.navigation.internal.oz.a.class, new g(com.google.android.libraries.navigation.internal.oz.a.class, cVar, apVar));
        this.f22566b.c(cVar, fvVar.a());
        fv fvVar2 = new fv();
        b bVar = this.f22574k;
        fvVar2.b(ai.class, new f(ai.class, bVar, apVar));
        this.f22566b.c(bVar, fvVar2.a());
    }

    @Override // com.google.android.libraries.navigation.internal.dd.k
    public final void b() {
        this.f22566b.e(this.f22573j);
        this.f22566b.e(this.f22574k);
        synchronized (this.f22567c) {
            this.f22569e = false;
            this.f22568d = false;
            c();
        }
    }

    public final void c() {
        if (this.f22569e && this.f22568d) {
            if (this.f22570f) {
                return;
            }
            try {
                int i7 = l.f27522a;
                this.f22575l.l("network", f22564h, this.f22571g, this.f22572i);
                this.f22570f = true;
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (this.f22570f) {
            try {
                int i8 = l.f27522a;
                this.f22575l.f(this.f22571g);
                this.f22570f = false;
            } catch (Exception unused2) {
            }
        }
    }
}
