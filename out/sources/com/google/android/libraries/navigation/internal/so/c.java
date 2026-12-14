package com.google.android.libraries.navigation.internal.so;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aco.hq;
import com.google.android.libraries.navigation.internal.aco.hs;
import com.google.android.libraries.navigation.internal.bs.bm;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f35932q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f35933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.au.k f35934b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f35936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f35937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rg.b f35938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f35939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f35941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f35942j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.st.f f35943k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f35944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public bn f35945m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kb.d f35948p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Service f35949r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f35950s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f35951t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f35952u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final e f35953v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f35954w;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Runnable f35946n = new a(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Runnable f35947o = new b(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f35935c = new Handler(Looper.getMainLooper());

    static {
        f35932q = Build.VERSION.SDK_INT >= 26 ? 201326592 : 134217728;
    }

    public c(Service service, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.au.k kVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.aei.a aVar4, com.google.android.libraries.navigation.internal.kc.b bVar2, e eVar) {
        this.f35949r = service;
        this.f35933a = bVar;
        this.f35934b = kVar;
        this.f35950s = aVar;
        this.f35951t = aVar2;
        this.f35936d = aVar3;
        this.f35937e = aVar4;
        this.f35952u = bVar2;
        this.f35948p = bVar2.c();
        this.f35953v = eVar;
    }

    private final boolean f() {
        return (this.f35944l == 0 || this.f35940h) ? false : true;
    }

    private final boolean g() {
        return (!this.f35939g || this.f35940h || this.f35934b.a().a()) ? false : true;
    }

    public final PendingIntent a() {
        Intent intent = this.f35953v.f35966c;
        if (intent != null) {
            return PendingIntent.getActivity(this.f35949r, 0, intent, f35932q);
        }
        return null;
    }

    public final void b() {
        com.google.android.libraries.navigation.internal.st.f fVar = this.f35943k;
        if (fVar != null) {
            fVar.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:? A[SYNTHETIC] */
    public final void c(com.google.android.libraries.navigation.internal.rc.b bVar) throws Throwable {
        Throwable th;
        com.google.android.libraries.navigation.internal.bo.d.a aVar;
        com.google.android.libraries.navigation.internal.rc.m mVar = com.google.android.libraries.navigation.internal.rc.m.GUIDING;
        com.google.android.libraries.navigation.internal.rc.m mVar2 = com.google.android.libraries.navigation.internal.rc.m.CRUISING;
        com.google.android.libraries.navigation.internal.rc.h hVar = (com.google.android.libraries.navigation.internal.rc.h) bVar;
        com.google.android.libraries.navigation.internal.rc.m mVar3 = hVar.f33975a;
        boolean z6 = mVar3 == mVar;
        boolean z7 = mVar3 == mVar2;
        Bitmap bitmap = null;
        if (!z6) {
            if (this.f35938f != null && z7 && this.f35934b.a().a()) {
                b();
            }
            this.f35938f = null;
        }
        if (!z6) {
            if (!z7) {
                b();
                return;
            }
            com.google.android.libraries.navigation.internal.sq.c cVar = (com.google.android.libraries.navigation.internal.sq.c) this.f35951t.a();
            com.google.android.libraries.navigation.internal.sn.f fVar = hVar.f33977c;
            ar.q(fVar);
            PendingIntent pendingIntentA = a();
            cVar.f36036b.f();
            com.google.android.libraries.navigation.internal.sq.b bVar2 = cVar.f36037c;
            if (bVar2 != null) {
                com.google.android.libraries.navigation.internal.sq.i iVarA = bVar2.f36028a.a(fVar);
                if (!iVarA.equals(bVar2.f36029b)) {
                    bVar2.f36029b = iVarA;
                    cVar.f36037c.a(pendingIntentA);
                }
            } else {
                com.google.android.libraries.navigation.internal.sq.e eVar = cVar.f36035a;
                Intent intent = (Intent) eVar.f36040a.a();
                intent.getClass();
                com.google.android.libraries.navigation.internal.sq.g gVar = (com.google.android.libraries.navigation.internal.sq.g) eVar.f36041b.a();
                gVar.getClass();
                com.google.android.libraries.navigation.internal.vd.a aVar2 = (com.google.android.libraries.navigation.internal.vd.a) eVar.f36042c.a();
                aVar2.getClass();
                com.google.android.libraries.navigation.internal.st.d dVar = (com.google.android.libraries.navigation.internal.st.d) eVar.f36043d.a();
                dVar.getClass();
                com.google.android.libraries.navigation.internal.vd.g gVar2 = (com.google.android.libraries.navigation.internal.vd.g) eVar.f36044e.a();
                gVar2.getClass();
                com.google.android.libraries.navigation.internal.au.k kVar = (com.google.android.libraries.navigation.internal.au.k) eVar.f36045f.a();
                kVar.getClass();
                Service service = (Service) eVar.f36046g.a();
                service.getClass();
                com.google.android.libraries.navigation.internal.sq.b bVar3 = new com.google.android.libraries.navigation.internal.sq.b(intent, gVar, aVar2, dVar, gVar2, kVar, service, fVar);
                cVar.f36037c = bVar3;
                bVar3.a(pendingIntentA);
            }
            d(cVar);
            return;
        }
        com.google.android.libraries.navigation.internal.sn.h hVar2 = hVar.f33976b;
        ar.q(hVar2);
        com.google.android.libraries.navigation.internal.rg.b bVarC = hVar2.c();
        this.f35938f = bVarC;
        if (this.f35945m != bVarC.f34055c) {
            this.f35944l = 0L;
        }
        com.google.android.libraries.navigation.internal.sr.e eVar2 = (com.google.android.libraries.navigation.internal.sr.e) this.f35950s.a();
        boolean zG = g();
        long j7 = f() ? this.f35944l : 0L;
        boolean z8 = this.f35942j;
        PendingIntent pendingIntentA2 = a();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GuidedNavNotificationContentController.showNotification");
        try {
            bn bnVar = hVar2.c().f34055c;
            if (bnVar != null) {
                boolean zE = hVar2.e();
                com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("NavigationManeuverIndicatorUtils.getStepManeuver");
                try {
                    bn bnVar2 = bnVar.N;
                    if (zE && bnVar2 != null && bnVar2.b() != null) {
                        bm bmVarA = bnVar.a();
                        bmVarA.f21007a = com.google.android.libraries.navigation.internal.zp.l.STRAIGHT;
                        bmVarA.f21008b = hq.SIDE_UNSPECIFIED;
                        bmVarA.f21009c = hs.TURN_STRAIGHT;
                        bnVar = new bn(bmVarA);
                    }
                    com.google.android.libraries.navigation.internal.bo.d.a aVarF = com.google.android.libraries.navigation.internal.bo.d.f(bnVar);
                    if (dVarB2 != null) {
                        Trace.endSection();
                    }
                    aVar = aVarF;
                } catch (Throwable th2) {
                    if (dVarB2 == null) {
                        throw th2;
                    }
                    try {
                        Trace.endSection();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } else {
                aVar = null;
            }
            if (aVar != null) {
                com.google.android.libraries.navigation.internal.sr.l lVar = eVar2.f36099e;
                int iE = com.google.android.libraries.navigation.internal.sr.e.f36095a.e(eVar2.f36096b);
                int i7 = eVar2.f36098d.f36151a;
                if (aVar != lVar.f36124b || lVar.f36125c == null || iE != lVar.f36123a) {
                    lVar.f36124b = aVar;
                    lVar.f36123a = iE;
                    com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("NavigationManeuverIndicatorUtils.getManeuverBitmap");
                    try {
                        Drawable drawableB = com.google.android.libraries.navigation.internal.bo.d.b(aVar, -1);
                        ar.q(drawableB);
                        ar.a(iE > 0);
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap bitmapB = com.google.android.libraries.navigation.internal.hm.f.b(drawableB, iE, iE, config);
                        if (Build.VERSION.SDK_INT >= 31) {
                            bitmapB = bitmapB.asShared();
                        } else {
                            Bitmap bitmapCopy = bitmapB.copy(config, false);
                            if (bitmapCopy != null) {
                                bitmapB = bitmapCopy;
                            }
                        }
                        if (dVarB3 != null) {
                            Trace.endSection();
                        }
                        lVar.f36125c = bitmapB;
                    } catch (Throwable th4) {
                        if (dVarB3 == null) {
                            throw th4;
                        }
                        try {
                            Trace.endSection();
                            throw th4;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                            throw th4;
                        }
                    }
                }
                bitmap = lVar.f36125c;
            }
            Bitmap bitmap2 = bitmap;
            com.google.android.libraries.navigation.internal.sr.d dVar2 = eVar2.f36102h;
            if (dVar2 != null) {
                dVar2.b(hVar2, aVar, bitmap2, zG, j7, z8, pendingIntentA2);
            } else {
                com.google.android.libraries.navigation.internal.sr.g gVar3 = eVar2.f36097c;
                com.google.android.libraries.navigation.internal.p003if.h hVar3 = eVar2.f36101g;
                bl blVar = eVar2.f36100f;
                Intent intent2 = (Intent) gVar3.f36108a.a();
                intent2.getClass();
                com.google.android.libraries.navigation.internal.st.d dVar3 = (com.google.android.libraries.navigation.internal.st.d) gVar3.f36109b.a();
                dVar3.getClass();
                Service service2 = (Service) gVar3.f36110c.a();
                service2.getClass();
                com.google.android.libraries.navigation.internal.vd.c cVar2 = (com.google.android.libraries.navigation.internal.vd.c) gVar3.f36111d.a();
                cVar2.getClass();
                ((com.google.android.libraries.navigation.internal.sr.i) gVar3.f36112e.a()).getClass();
                com.google.android.libraries.navigation.internal.vd.g gVar4 = (com.google.android.libraries.navigation.internal.vd.g) gVar3.f36113f.a();
                gVar4.getClass();
                com.google.android.libraries.navigation.internal.sr.m mVar4 = (com.google.android.libraries.navigation.internal.sr.m) gVar3.f36114g.a();
                mVar4.getClass();
                hVar3.getClass();
                try {
                    com.google.android.libraries.navigation.internal.sr.d dVar4 = new com.google.android.libraries.navigation.internal.sr.d(intent2, dVar3, service2, cVar2, gVar4, mVar4, hVar2, aVar, bitmap2, blVar);
                    eVar2.f36102h = dVar4;
                    dVar4.a(zG, j7, z8, pendingIntentA2);
                } catch (Throwable th6) {
                    th = th6;
                    th = th;
                    if (dVarB != null) {
                        throw th;
                    }
                    try {
                        Trace.endSection();
                        throw th;
                    } catch (Throwable th7) {
                        th.addSuppressed(th7);
                        throw th;
                    }
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            d(eVar2);
            this.f35942j = false;
            if (this.f35954w || !this.f35941i) {
                return;
            }
            this.f35954w = true;
        } catch (Throwable th8) {
            th = th8;
            th = th;
            if (dVarB != null) {
                throw th;
            }
            Trace.endSection();
            throw th;
        }
    }

    public final void d(com.google.android.libraries.navigation.internal.st.f fVar) {
        com.google.android.libraries.navigation.internal.st.f fVar2 = this.f35943k;
        if (fVar2 != null && fVar2 != fVar) {
            fVar2.b();
        }
        this.f35943k = fVar;
    }

    final void e() {
        com.google.android.libraries.navigation.internal.st.f fVar = this.f35943k;
        if (fVar != null) {
            fVar.c(g(), f() ? this.f35944l : 0L, this.f35942j, a());
            this.f35942j = false;
        }
    }
}
