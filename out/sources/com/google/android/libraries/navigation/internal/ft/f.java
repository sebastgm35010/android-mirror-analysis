package com.google.android.libraries.navigation.internal.ft;

import android.location.Location;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.fu.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f24448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f24449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f24450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f24451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t f24452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private t f24453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Location f24454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final u f24455h;

    public f(com.google.android.libraries.navigation.internal.ir.e eVar, u uVar, com.google.android.libraries.navigation.internal.mb.b bVar, q qVar, x xVar) {
        this.f24448a = eVar;
        this.f24455h = uVar;
        this.f24449b = bVar;
        this.f24450c = qVar;
        this.f24451d = xVar;
    }

    @Override // com.google.android.libraries.navigation.internal.fu.a
    public final synchronized void a() {
        t tVar = this.f24452e;
        if (tVar != null) {
            tVar.a();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.fu.a
    public final synchronized void b() {
        t tVar = this.f24452e;
        if (tVar != null) {
            tVar.b();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.fu.a
    public final void c(com.google.android.libraries.geo.mapcore.api.model.r rVar) {
        t tVar = this.f24452e;
        boolean z6 = false;
        if (tVar != null && tVar != this.f24453f) {
            z6 = true;
        }
        if (rVar != null) {
            Location location = new Location("gps");
            location.setLatitude(rVar.f3765a);
            location.setLongitude(rVar.f3766b);
            location.setAccuracy(9.99f);
            location.setElapsedRealtimeNanos(TimeUnit.MILLISECONDS.toNanos(this.f24449b.c()));
            this.f24454g = location;
            this.f24453f = this.f24455h.a(this.f24450c.a(location));
        } else {
            this.f24454g = null;
            this.f24453f = null;
        }
        if (z6) {
            return;
        }
        e(this.f24453f);
    }

    @Override // com.google.android.libraries.navigation.internal.fu.a
    public final void d(bd bdVar, float f7, double d7) {
        x xVar = this.f24451d;
        com.google.android.libraries.navigation.internal.ir.e eVar = (com.google.android.libraries.navigation.internal.ir.e) xVar.f24520a.a();
        eVar.getClass();
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) xVar.f24521b.a();
        bVar.getClass();
        bdVar.getClass();
        e(this.f24455h.a(new w(eVar, bVar, bdVar, f7, d7)));
    }

    final synchronized void e(t tVar) {
        try {
            t tVar2 = this.f24452e;
            if (tVar2 != null) {
                tVar2.d();
            }
            if (tVar != null) {
                if (this.f24452e == null) {
                    this.f24448a.f();
                }
                this.f24452e = tVar;
                tVar.c(this);
            }
            b();
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void f(t tVar) {
        if (tVar == this.f24452e) {
            this.f24452e = null;
            this.f24448a.d();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.fu.a
    public final synchronized void g() {
        try {
            if (this.f24453f != null) {
                ar.q(this.f24454g);
                this.f24453f = this.f24455h.a(this.f24450c.a(this.f24454g));
            }
            e(this.f24453f);
        } catch (Throwable th) {
            throw th;
        }
    }
}
