package com.google.android.libraries.navigation.internal.ra;

import android.app.Application;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.renderer.bp;
import com.google.android.libraries.navigation.environment.NavApiEnvironmentManager;
import com.google.android.libraries.navigation.environment.at;
import com.google.android.libraries.navigation.environment.aw;
import com.google.android.libraries.navigation.environment.l;
import com.google.android.libraries.navigation.environment.w;
import com.google.android.libraries.navigation.internal.ael.j;
import com.google.android.libraries.navigation.internal.hl.k;
import com.google.android.libraries.navigation.internal.hl.v;
import com.google.android.libraries.navigation.internal.ku.ai;
import com.google.android.libraries.navigation.internal.wp.x;
import com.google.android.libraries.navigation.internal.xt.ah;
import com.google.android.libraries.navigation.internal.xw.f;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.er;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f33967a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f33968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f33969c;

    public static c a() {
        c cVar;
        d dVar;
        ar.l(b(), "Environment has not been configured. You must call setNavEnvironment() before getOrCreate().");
        c cVar2 = f33969c;
        if (cVar2 != null) {
            return cVar2;
        }
        synchronized (f33967a) {
            try {
                if (f33969c == null && (dVar = f33968b) != null) {
                    boolean zA = com.google.android.libraries.navigation.internal.nn.a.a(((aw) dVar).f5783a, er.r(new com.google.android.libraries.navigation.environment.a(), new w()));
                    com.google.android.libraries.navigation.internal.nl.a.b(2);
                    Application application = ((aw) dVar).f5783a;
                    System.setProperty("org.joda.time.DateTimeZone.Provider", com.google.android.libraries.navigation.internal.mw.c.class.getName());
                    com.google.android.libraries.navigation.internal.mw.d.a(application);
                    com.google.android.libraries.navigation.environment.e eVar = new com.google.android.libraries.navigation.environment.e();
                    Application application2 = ((aw) dVar).f5783a;
                    j.b(application2);
                    eVar.f5890a = application2;
                    String packageName = ((aw) dVar).f5783a.getPackageName();
                    j.b(packageName);
                    eVar.f5891b = packageName;
                    j.a(eVar.f5890a, Application.class);
                    j.a(eVar.f5891b, String.class);
                    final l lVar = new l(eVar.f5890a, eVar.f5891b);
                    com.google.android.libraries.navigation.internal.iw.b.f26748a = new com.google.android.libraries.navigation.environment.c(lVar);
                    final k kVar = new k(lVar.Q(), lVar.f5953h, lVar.f5960n, lVar.f5961o, lVar.f5964r, lVar.H, lVar.f5954i, lVar.F, lVar.f5966t);
                    com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PlatformInitializer.initialize");
                    try {
                        ah ahVarA = f.a();
                        try {
                            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("PlatformInitializer.initializeClientParametersManager");
                            try {
                                kVar.f25914c.a();
                                if (dVarB2 != null) {
                                    Trace.endSection();
                                }
                                ahVarA.close();
                                com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("PlatformInitializer.initializeClientParametersUpdaterController");
                                try {
                                    kVar.f25915d.a();
                                    if (dVarB3 != null) {
                                        Trace.endSection();
                                    }
                                    kVar.f25916e.a();
                                    ((v) kVar.f25916e.a()).c(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.d
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            k kVar2 = kVar;
                                            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("PlatformInitializer.preloadClearcutController");
                                            try {
                                                kVar2.f25913b.a();
                                                if (dVarB4 != null) {
                                                    Trace.endSection();
                                                }
                                            } catch (Throwable th) {
                                                if (dVarB4 != null) {
                                                    try {
                                                        Trace.endSection();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                    }, kVar.f25912a);
                                    ((v) kVar.f25916e.a()).c(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.e
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            k kVar2 = kVar;
                                            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("PlatformInitializer.preloadUserEvent3Reporter");
                                            try {
                                                kVar2.f25920i.a();
                                                if (dVarB4 != null) {
                                                    Trace.endSection();
                                                }
                                            } catch (Throwable th) {
                                                if (dVarB4 != null) {
                                                    try {
                                                        Trace.endSection();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                    }, kVar.f25912a);
                                    kVar.f25912a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.f
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("PlatformInitializer.preloadGlConstants");
                                            try {
                                                bp.a();
                                                if (dVarB4 != null) {
                                                    Trace.endSection();
                                                }
                                            } catch (Throwable th) {
                                                if (dVarB4 != null) {
                                                    try {
                                                        Trace.endSection();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                    });
                                    kVar.f25912a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.g
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            k kVar2 = kVar;
                                            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("PlatformInitializer.preloadLoginController");
                                            try {
                                                kVar2.f25918g.a();
                                                if (dVarB4 != null) {
                                                    Trace.endSection();
                                                }
                                            } catch (Throwable th) {
                                                if (dVarB4 != null) {
                                                    try {
                                                        Trace.endSection();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                    });
                                    kVar.f25912a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.h
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("PlatformInitializer.populateGcorePlayServicesAvailabilityCache");
                                            try {
                                                int i7 = com.google.android.libraries.navigation.internal.gd.b.f24793a;
                                                if (dVarB4 != null) {
                                                    Trace.endSection();
                                                }
                                            } catch (Throwable th) {
                                                if (dVarB4 != null) {
                                                    try {
                                                        Trace.endSection();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                    });
                                    ((v) kVar.f25916e.a()).c(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.i
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            k kVar2 = kVar;
                                            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("PlatformInitializer.preloadGlobalStyleTables");
                                            try {
                                                kVar2.f25917f.a();
                                                if (dVarB4 != null) {
                                                    Trace.endSection();
                                                }
                                            } catch (Throwable th) {
                                                if (dVarB4 != null) {
                                                    try {
                                                        Trace.endSection();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                    }, kVar.f25912a);
                                    ((v) kVar.f25916e.a()).c(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.j
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            k kVar2 = kVar;
                                            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("PlatformInitializer.preloadResourceManager");
                                            try {
                                                ((com.google.android.libraries.navigation.internal.qh.h) kVar2.f25919h.a()).f();
                                                if (dVarB4 != null) {
                                                    Trace.endSection();
                                                }
                                            } catch (Throwable th) {
                                                if (dVarB4 != null) {
                                                    try {
                                                        Trace.endSection();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                    }, kVar.f25912a);
                                    if (dVarB != null) {
                                        Trace.endSection();
                                    }
                                    ai.c();
                                    x.e(((aw) dVar).f5783a);
                                    final Application application3 = ((aw) dVar).f5783a;
                                    lVar.Q().execute(new Runnable() { // from class: com.google.android.libraries.navigation.environment.aq
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            v.a(application3);
                                            com.google.android.libraries.navigation.internal.aeq.a.f18290a.a().a();
                                        }
                                    });
                                    lVar.Q().execute(new Runnable() { // from class: com.google.android.libraries.navigation.environment.an
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            lVar.bn().b(null);
                                        }
                                    });
                                    final com.google.android.libraries.navigation.environment.b bVar = new com.google.android.libraries.navigation.environment.b(lVar.f5945a, com.google.android.libraries.navigation.internal.iv.a.b(new br() { // from class: com.google.android.libraries.navigation.environment.ao
                                        @Override // com.google.android.libraries.navigation.internal.ya.br
                                        public final Object a() {
                                            return lVar.C();
                                        }
                                    }), lVar.bf());
                                    com.google.android.libraries.navigation.environment.b.f5787a = bVar;
                                    if (NavApiEnvironmentManager.f5749a) {
                                        lVar.Q().execute(new Runnable() { // from class: com.google.android.libraries.navigation.environment.as
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                ak akVar = lVar;
                                                akVar.bh().b((com.google.android.libraries.navigation.internal.yw.o) aw.a(akVar, true).v());
                                            }
                                        });
                                        final com.google.android.libraries.navigation.internal.nm.b bVarA = com.google.android.libraries.navigation.internal.nm.b.a();
                                        bVarA.c(new at(lVar));
                                        final aw awVar = (aw) dVar;
                                        com.google.android.libraries.navigation.internal.uv.c.f37796a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.environment.au
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                bVarA.d(awVar.f5783a);
                                            }
                                        });
                                    }
                                    if (zA && NavApiEnvironmentManager.f5749a) {
                                        lVar.Q().execute(new Runnable() { // from class: com.google.android.libraries.navigation.environment.am
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                ak akVar = lVar;
                                                com.google.android.libraries.navigation.internal.nm.e eVarBh = akVar.bh();
                                                com.google.android.libraries.navigation.internal.yu.t tVar = (com.google.android.libraries.navigation.internal.yu.t) com.google.android.libraries.navigation.internal.yu.w.f41429a.q();
                                                if (!tVar.f15117b.G()) {
                                                    tVar.x();
                                                }
                                                com.google.android.libraries.navigation.internal.adh.bi biVar = tVar.f15117b;
                                                com.google.android.libraries.navigation.internal.yu.w wVar = (com.google.android.libraries.navigation.internal.yu.w) biVar;
                                                wVar.f41431b |= 1;
                                                wVar.f41432c = 2;
                                                int i7 = com.google.android.libraries.navigation.internal.yu.v.f41423c;
                                                if (!biVar.G()) {
                                                    tVar.x();
                                                }
                                                com.google.android.libraries.navigation.internal.yu.w wVar2 = (com.google.android.libraries.navigation.internal.yu.w) tVar.f15117b;
                                                int i8 = i7 - 1;
                                                if (i7 == 0) {
                                                    throw null;
                                                }
                                                wVar2.f41433d = i8;
                                                wVar2.f41431b |= 2;
                                                com.google.android.libraries.navigation.internal.yu.w wVar3 = (com.google.android.libraries.navigation.internal.yu.w) tVar.v();
                                                com.google.android.libraries.navigation.internal.yu.cv cvVar = (com.google.android.libraries.navigation.internal.yu.cv) com.google.android.libraries.navigation.internal.yu.da.f41233a.q();
                                                int i9 = com.google.android.libraries.navigation.internal.yu.cz.f41226b;
                                                if (!cvVar.f15117b.G()) {
                                                    cvVar.x();
                                                }
                                                com.google.android.libraries.navigation.internal.adh.bi biVar2 = cvVar.f15117b;
                                                com.google.android.libraries.navigation.internal.yu.da daVar = (com.google.android.libraries.navigation.internal.yu.da) biVar2;
                                                int i10 = i9 - 1;
                                                if (i9 == 0) {
                                                    throw null;
                                                }
                                                daVar.f41236c = i10;
                                                daVar.f41235b |= 1;
                                                int i11 = com.google.android.libraries.navigation.internal.yu.cx.f41221g;
                                                if (!biVar2.G()) {
                                                    cvVar.x();
                                                }
                                                com.google.android.libraries.navigation.internal.adh.bi biVar3 = cvVar.f15117b;
                                                com.google.android.libraries.navigation.internal.yu.da daVar2 = (com.google.android.libraries.navigation.internal.yu.da) biVar3;
                                                int i12 = i11 - 1;
                                                if (i11 == 0) {
                                                    throw null;
                                                }
                                                daVar2.f41237d = i12;
                                                daVar2.f41235b |= 2;
                                                if (!biVar3.G()) {
                                                    cvVar.x();
                                                }
                                                com.google.android.libraries.navigation.internal.yu.da daVar3 = (com.google.android.libraries.navigation.internal.yu.da) cvVar.f15117b;
                                                wVar3.getClass();
                                                daVar3.f41238e = wVar3;
                                                daVar3.f41235b |= 4;
                                                com.google.android.libraries.navigation.internal.yu.da daVar4 = (com.google.android.libraries.navigation.internal.yu.da) cvVar.v();
                                                com.google.android.libraries.navigation.internal.yw.i iVarA = aw.a(akVar, true);
                                                if (!iVarA.f15117b.G()) {
                                                    iVarA.x();
                                                }
                                                com.google.android.libraries.navigation.internal.yw.o oVar = (com.google.android.libraries.navigation.internal.yw.o) iVarA.f15117b;
                                                com.google.android.libraries.navigation.internal.yw.o oVar2 = com.google.android.libraries.navigation.internal.yw.o.f42106a;
                                                daVar4.getClass();
                                                oVar.f42115i = daVar4;
                                                oVar.f42109c |= 67108864;
                                                eVarBh.c((com.google.android.libraries.navigation.internal.yw.o) iVarA.v());
                                            }
                                        });
                                    }
                                    lVar.Q().execute(new Runnable() { // from class: com.google.android.libraries.navigation.environment.ar
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            String strA = bVar.a();
                                            if (com.google.android.libraries.navigation.internal.nl.d.c(strA)) {
                                                ak akVar = lVar;
                                                akVar.bh().d((com.google.android.libraries.navigation.internal.yw.o) aw.a(akVar, true).v());
                                                com.google.android.libraries.navigation.internal.nl.d.a(strA);
                                            }
                                        }
                                    });
                                    lVar.Q().execute(new Runnable() { // from class: com.google.android.libraries.navigation.environment.av
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            String strB = bVar.b();
                                            if (new File(strB, "_google_maps_sdk_developer_exception_").exists()) {
                                                ak akVar = lVar;
                                                com.google.android.libraries.navigation.internal.nm.e eVarBh = akVar.bh();
                                                com.google.android.libraries.navigation.internal.yw.o oVar = (com.google.android.libraries.navigation.internal.yw.o) aw.a(akVar, true).v();
                                                eVarBh.f29337a.c("SdkDeveloperException").a(0L, 1L, com.google.android.libraries.navigation.internal.kq.ad.a(oVar));
                                                eVarBh.a();
                                                com.google.android.libraries.navigation.internal.nm.e.e(oVar);
                                                com.google.android.libraries.navigation.internal.nl.d.b(strB, "_google_maps_sdk_developer_exception_");
                                            }
                                        }
                                    });
                                    f33969c = lVar;
                                } catch (Throwable th) {
                                    if (dVarB3 != null) {
                                        try {
                                            Trace.endSection();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                if (dVarB2 != null) {
                                    try {
                                        Trace.endSection();
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                    }
                                }
                                throw th3;
                            }
                        } catch (Throwable th5) {
                            try {
                                ahVarA.close();
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                            }
                            throw th5;
                        }
                    } catch (Throwable th7) {
                        if (dVarB != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th8) {
                                th7.addSuppressed(th8);
                            }
                        }
                        throw th7;
                    }
                }
                cVar = f33969c;
            } catch (Throwable th9) {
                throw th9;
            }
        }
        return cVar;
    }

    public static boolean b() {
        return f33968b != null;
    }
}
