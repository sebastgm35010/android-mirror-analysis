package com.google.android.libraries.geo.navcore.service.base;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.yc.fv;

/* JADX INFO: loaded from: classes4.dex */
public final class NavigationService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.so.k f5337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rt.b f5338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.kc.b f5339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.sp.a f5340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aei.a f5341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rt.f f5342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m f5343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5344h = false;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        com.google.android.libraries.navigation.environment.c cVar = com.google.android.libraries.navigation.internal.iw.b.f26748a;
        q qVar = (q) (cVar == null ? null : (com.google.android.libraries.navigation.internal.iw.f) q.class.cast(new com.google.android.libraries.navigation.environment.q(new com.google.android.libraries.navigation.environment.p(((com.google.android.libraries.navigation.environment.l) cVar.f5833b).f5946b).f5976a, this)));
        if (qVar == null) {
            stopSelf();
            return;
        }
        qVar.a(this);
        com.google.android.libraries.navigation.internal.so.k kVar = this.f5337a;
        kVar.f35983l.a().g(kVar.f35980i, kVar.f35976e);
        kVar.f35979h = true;
        kVar.f35973b.c(kVar.f35977f, kVar.f35976e);
        com.google.android.libraries.navigation.internal.ir.e eVar = kVar.f35972a;
        com.google.android.libraries.navigation.internal.so.j jVar = kVar.f35981j;
        fv fvVar = new fv();
        ap apVar = ap.UI_THREAD;
        fvVar.b(com.google.android.libraries.navigation.internal.rf.b.class, new com.google.android.libraries.navigation.internal.so.l(0, com.google.android.libraries.navigation.internal.rf.b.class, jVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sp.b.class, new com.google.android.libraries.navigation.internal.so.l(1, com.google.android.libraries.navigation.internal.sp.b.class, jVar, apVar));
        eVar.c(jVar, fvVar.a());
        kVar.f35984m.c(kVar.f35982k, kVar.f35976e);
        this.f5339c.h();
        this.f5344h = true;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        if (this.f5344h) {
            com.google.android.libraries.navigation.internal.so.k kVar = this.f5337a;
            if (kVar.f35979h) {
                kVar.f35983l.a().h(kVar.f35980i);
            }
            kVar.f35972a.e(kVar.f35981j);
            kVar.f35973b.d(kVar.f35977f);
            kVar.f35984m.d(kVar.f35982k);
            kVar.f35974c.a();
            com.google.android.libraries.navigation.internal.so.c cVar = kVar.f35975d;
            cVar.f35935c.removeCallbacks(cVar.f35947o);
            cVar.f35935c.removeCallbacks(cVar.f35946n);
            com.google.android.libraries.navigation.internal.st.f fVar = cVar.f35943k;
            if (fVar != null) {
                fVar.a();
            }
            ((com.google.android.libraries.navigation.internal.vd.g) cVar.f35937e.a()).a();
            cVar.f35944l = 0L;
            cVar.f35938f = null;
            this.f5342f.c();
            this.f5339c.i();
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i8) {
        if (this.f5344h && intent != null) {
            if (intent.hasExtra("abortcurrentsession")) {
                this.f5338b.b(true);
                return 2;
            }
            if (!this.f5340d.a(intent) && Build.VERSION.SDK_INT >= 31) {
                com.google.android.libraries.navigation.internal.so.c cVar = this.f5337a.f35975d;
                com.google.android.libraries.navigation.internal.ss.b bVar = (com.google.android.libraries.navigation.internal.ss.b) cVar.f35936d.a();
                PendingIntent pendingIntentA = cVar.a();
                bVar.f36142a.f();
                com.google.android.libraries.navigation.internal.ss.a aVarB = ((com.google.android.libraries.navigation.internal.ss.d) bVar.f36143b).a();
                bVar.f36144c = aVarB;
                aVarB.a(pendingIntentA);
                cVar.d(bVar);
                cVar.f35941i = true;
            }
            this.f5342f.d();
        }
        return 2;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        com.google.android.libraries.navigation.internal.au.j jVarA;
        if (!this.f5344h || this.f5343g.b() || com.google.android.libraries.navigation.internal.au.j.CONNECTED == (jVarA = ((com.google.android.libraries.navigation.internal.au.k) this.f5341e.a()).a()) || com.google.android.libraries.navigation.internal.au.j.CONNECTED_AND_DISPLAY_ACTIVE == jVarA) {
            return;
        }
        this.f5338b.b(true);
    }
}
