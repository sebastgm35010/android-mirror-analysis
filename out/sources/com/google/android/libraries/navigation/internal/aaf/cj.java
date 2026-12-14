package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
final class cj extends com.google.android.libraries.navigation.internal.lq.aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final fy f6403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vg.d f6404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ep f6405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vg.d f6406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vg.e f6407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ec f6408f;

    public cj(fy fyVar, com.google.android.libraries.navigation.internal.vg.d dVar, ep epVar, m mVar, com.google.android.libraries.navigation.internal.vg.d dVar2, ec ecVar) {
        this.f6403a = fyVar;
        this.f6404b = dVar;
        this.f6405c = epVar;
        this.f6406d = dVar2;
        this.f6407e = mVar.f7008l;
        com.google.android.libraries.navigation.internal.aeo.d.p();
        this.f6408f = ecVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.ax
    public final void a() {
        try {
            final fy fyVar = this.f6403a;
            if (fyVar.f6727c.a() != null) {
                final long epochMilli = fyVar.f6730f.g().toEpochMilli();
                final long j7 = epochMilli - fyVar.f6732h;
                fyVar.f6729e.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.fv
                    @Override // java.lang.Runnable
                    public final void run() {
                        fy fyVar2 = fyVar;
                        com.google.android.libraries.navigation.internal.nm.e eVar = (com.google.android.libraries.navigation.internal.nm.e) fyVar2.f6727c.a();
                        com.google.android.libraries.navigation.internal.yw.o oVarA = bx.a(fyVar2.f6728d, fyVar2.f6726b.getPackageName());
                        com.google.android.libraries.navigation.internal.kq.aj ajVar = eVar.f29338b;
                        com.google.android.libraries.navigation.internal.kq.ad adVarA = com.google.android.libraries.navigation.internal.kq.ad.a(oVarA);
                        com.google.android.libraries.navigation.internal.kq.ak akVar = ajVar.f27701a;
                        akVar.a(akVar.f27801f.a(j7), 1L, adVarA);
                        if (com.google.android.libraries.navigation.internal.aeo.ak.c()) {
                            long j8 = epochMilli - fyVar2.f6735k;
                            synchronized (fyVar2.f6734j) {
                                try {
                                    int i7 = fyVar2.f6739o;
                                    if (i7 != 1) {
                                        if (!fyVar2.f6738n) {
                                            int i8 = i7 - 1;
                                            if (i7 == 0) {
                                                throw null;
                                            }
                                            if (i8 == 1) {
                                                fyVar2.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_COLD_START_WITH_CACHES_TO_MAP_LOAD, (int) j8);
                                            } else if (i8 == 2) {
                                                fyVar2.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_COLD_START_WITHOUT_CACHES_TO_MAP_LOAD, (int) j8);
                                            } else if (i8 == 3) {
                                                fyVar2.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_WARM_START_TO_MAP_LOAD, (int) j8);
                                            } else if (i8 == 4) {
                                                fyVar2.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_HOT_START_TO_MAP_LOAD, (int) j8);
                                            }
                                            fyVar2.f6738n = true;
                                        }
                                        fyVar2.a();
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }
                });
            }
            ep epVar = this.f6405c;
            epVar.f6604c = true;
            epVar.d();
            if (com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().d() && this.f6408f.Q()) {
                this.f6406d.b(0);
                this.f6407e.e(com.google.android.libraries.navigation.internal.aav.b.MAP_READY);
            } else {
                this.f6404b.b(0);
                this.f6407e.e(com.google.android.libraries.navigation.internal.aav.b.STYLED_MAP_READY);
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }
}
