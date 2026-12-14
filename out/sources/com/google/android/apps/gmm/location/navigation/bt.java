package com.google.android.apps.gmm.location.navigation;

import com.google.android.libraries.navigation.internal.aco.hq;
import com.google.android.libraries.navigation.internal.aco.hs;
import com.google.android.libraries.navigation.internal.yu.dg;
import com.google.android.libraries.navigation.internal.yu.dj;
import com.google.android.libraries.navigation.internal.yu.dk;
import com.google.android.libraries.navigation.internal.yu.dl;
import com.google.android.libraries.navigation.internal.yu.dm;
import com.google.android.libraries.navigation.internal.yu.dn;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class bt {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f2588j = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.location.navigation.bt");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f2592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.f f2593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.n f2594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f2595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final br f2596h = new br(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SnappingTracerJni f2597i = new SnappingTracerJni();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final bs f2598k;

    public bt(float f7, float f8, bs bsVar, long j7, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.rc.f fVar, com.google.android.libraries.navigation.internal.rc.n nVar, Executor executor) {
        this.f2589a = f7;
        this.f2590b = f8;
        this.f2598k = bsVar;
        this.f2591c = j7;
        this.f2592d = bVar;
        this.f2593e = fVar;
        this.f2594f = nVar;
        this.f2595g = executor;
    }

    private static dg k(byte[] bArr) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        try {
            com.google.android.libraries.navigation.internal.adh.bi biVarV = com.google.android.libraries.navigation.internal.adh.bi.v(dg.f41244a, bArr, 0, bArr.length, com.google.android.libraries.navigation.internal.adh.ar.b());
            com.google.android.libraries.navigation.internal.adh.bi.I(biVarV);
            return (dg) biVarV;
        } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2588j.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 281)).p("Failed to parse SnappingTrace.");
            return null;
        }
    }

    public final long a() {
        SnappingTracerJni snappingTracerJni = this.f2597i;
        if (snappingTracerJni == null) {
            return 0L;
        }
        if (snappingTracerJni.c()) {
            return snappingTracerJni.f2435c;
        }
        ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 282)).p("SnappingTracerJni called getNativeSnappingTracerPtr() when stopped");
        return 0L;
    }

    public final void b() {
        dg dgVarK;
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        SnappingTracerJni snappingTracerJni = this.f2597i;
        if (snappingTracerJni == null) {
            return;
        }
        byte[] bArr = null;
        if (snappingTracerJni.c()) {
            byte[] bArrNativeFlush = snappingTracerJni.nativeFlush(snappingTracerJni.f2435c);
            if (bArrNativeFlush.length > 0) {
                bArr = bArrNativeFlush;
            }
        } else {
            ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 296)).p("SnappingTracerJni called flush() when stopped");
        }
        if (bArr == null || (dgVarK = k(bArr)) == null) {
            return;
        }
        this.f2598k.a(dgVarK);
    }

    public final void c() {
        dg dgVarK;
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        SnappingTracerJni snappingTracerJni = this.f2597i;
        if (snappingTracerJni == null) {
            return;
        }
        long jC = this.f2592d.c();
        byte[] bArr = null;
        if (snappingTracerJni.c()) {
            byte[] bArrNativeMaybeFlush = snappingTracerJni.nativeMaybeFlush(snappingTracerJni.f2435c, jC);
            if (bArrNativeMaybeFlush.length > 0) {
                bArr = bArrNativeMaybeFlush;
            }
        } else {
            ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 297)).p("SnappingTracerJni called maybeFlush() when stopped");
        }
        if (bArr == null || (dgVarK = k(bArr)) == null) {
            return;
        }
        this.f2598k.a(dgVarK);
    }

    public final void d(com.google.android.libraries.navigation.internal.di.o oVar) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        SnappingTracerJni snappingTracerJni = this.f2597i;
        if (snappingTracerJni != null) {
            double d7 = oVar.f22704b;
            double d8 = oVar.f22705c;
            float f7 = oVar.s() ? oVar.f22706d : Float.NaN;
            float f8 = oVar.y() ? oVar.f22708f : Float.NaN;
            float f9 = oVar.u() ? oVar.f() : Float.NaN;
            String str = oVar.f22703a;
            long jK = oVar.k();
            if (snappingTracerJni.c()) {
                snappingTracerJni.nativeOnRawLocation(snappingTracerJni.f2435c, d7, d8, f7, f8, f9, str, jK);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 290)).p("SnappingTracerJni called onRawLocation() when stopped");
            }
        }
    }

    public final void e() {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        SnappingTracerJni snappingTracerJni = this.f2597i;
        if (snappingTracerJni != null) {
            long jC = this.f2592d.c();
            if (snappingTracerJni.c()) {
                snappingTracerJni.nativeOnRawLocationTimeout(snappingTracerJni.f2435c, jC);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 291)).p("SnappingTracerJni called onRawLocationTimeout() when stopped");
            }
        }
    }

    public final void f(com.google.android.libraries.navigation.internal.rq.c cVar) {
        SnappingTracerJni snappingTracerJni = this.f2597i;
        if (snappingTracerJni == null) {
            return;
        }
        int i7 = cVar.f34723d;
        int i8 = i7 - 1;
        int i9 = dj.f41251a;
        if (i7 == 0) {
            throw null;
        }
        if (i8 == 0) {
            i9 = dj.f41252b;
        } else if (i8 == 1) {
            i9 = dj.f41253c;
        } else if (i8 == 2) {
            i9 = dj.f41254d;
        } else if (i8 == 3) {
            i9 = dj.f41255e;
        }
        long jC = this.f2592d.c();
        if (!snappingTracerJni.c()) {
            ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 286)).p("SnappingTracerJni called onGuidanceAlertEnded() when stopped");
            return;
        }
        long j7 = snappingTracerJni.f2435c;
        int i10 = i9 - 1;
        if (i9 == 0) {
            throw null;
        }
        snappingTracerJni.nativeOnGuidanceAlertEnded(j7, i10, jC);
    }

    public final void g(com.google.android.libraries.navigation.internal.rq.d dVar) {
        if (this.f2597i == null) {
            return;
        }
        dm dmVar = (dm) dn.f41261a.q();
        com.google.android.libraries.navigation.internal.zp.l lVar = dVar.f34724a.f21036d;
        if (!dmVar.f15117b.G()) {
            dmVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = dmVar.f15117b;
        dn dnVar = (dn) biVar;
        dnVar.f41264c = lVar.F;
        dnVar.f41263b |= 1;
        hs hsVar = dVar.f34724a.f21038f;
        if (!biVar.G()) {
            dmVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = dmVar.f15117b;
        dn dnVar2 = (dn) biVar2;
        dnVar2.f41265d = hsVar.f14082j;
        dnVar2.f41263b |= 2;
        hq hqVar = dVar.f34724a.f21037e;
        if (!biVar2.G()) {
            dmVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar3 = dmVar.f15117b;
        dn dnVar3 = (dn) biVar3;
        dnVar3.f41266e = hqVar.f14070d;
        dnVar3.f41263b |= 4;
        String str = dVar.f34725b;
        if (str != null) {
            if (dVar.f34724a.f21036d != com.google.android.libraries.navigation.internal.zp.l.DESTINATION) {
                if (!biVar3.G()) {
                    dmVar.x();
                }
                dn dnVar4 = (dn) dmVar.f15117b;
                dnVar4.f41263b |= 8;
                dnVar4.f41267f = str;
            } else {
                if (!biVar3.G()) {
                    dmVar.x();
                }
                dn dnVar5 = (dn) dmVar.f15117b;
                dnVar5.f41263b |= 16;
                dnVar5.f41268g = true;
            }
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVar = dVar.f34724a.f21035c;
        SnappingTracerJni snappingTracerJni = this.f2597i;
        byte[] bArrM = ((dn) dmVar.v()).m();
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f2592d;
        double dB = zVar.b();
        double d7 = zVar.d();
        long jC = bVar.c();
        if (snappingTracerJni.c()) {
            snappingTracerJni.nativeOnGuidanceAlertQueued(snappingTracerJni.f2435c, bArrM, dB, d7, jC);
        } else {
            ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 287)).p("SnappingTracerJni called onGuidanceAlertQueued() when stopped");
        }
    }

    public final void h(com.google.android.libraries.navigation.internal.rq.e eVar) {
        if (this.f2597i == null) {
            return;
        }
        int i7 = (int) eVar.f34726a;
        dk dkVar = (dk) dl.f41257a.q();
        if (i7 != -1) {
            if (!dkVar.f15117b.G()) {
                dkVar.x();
            }
            dl dlVar = (dl) dkVar.f15117b;
            dlVar.f41259b |= 1;
            dlVar.f41260c = i7;
        }
        SnappingTracerJni snappingTracerJni = this.f2597i;
        byte[] bArrM = ((dl) dkVar.v()).m();
        long jC = this.f2592d.c();
        if (snappingTracerJni.c()) {
            snappingTracerJni.nativeOnGuidanceAlertStarted(snappingTracerJni.f2435c, bArrM, jC);
        } else {
            ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 288)).p("SnappingTracerJni called onGuidanceAlertStarted() when stopped");
        }
    }

    public final void i(com.google.android.libraries.navigation.internal.sp.b bVar) {
        SnappingTracerJni snappingTracerJni = this.f2597i;
        if (snappingTracerJni != null) {
            boolean z6 = bVar.f36022c;
            long jC = this.f2592d.c();
            if (snappingTracerJni.c()) {
                snappingTracerJni.nativeOnForegroundnessChanged(snappingTracerJni.f2435c, z6, jC);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 284)).p("SnappingTracerJni called onForegroundnessChanged() when stopped");
            }
        }
    }

    public final void j() {
        if (this.f2597i == null) {
            return;
        }
        throw null;
    }
}
