package com.google.android.libraries.navigation.internal.aak;

import com.google.android.libraries.navigation.internal.aaf.fy;

/* JADX INFO: loaded from: classes4.dex */
public final class dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final fy f7458a;

    public dd(fy fyVar) {
        this.f7458a = fyVar;
    }

    public final void a() {
        final fy fyVar = this.f7458a;
        if (fyVar.f6727c.a() != null) {
            final long epochMilli = fyVar.f6730f.g().toEpochMilli();
            final long j7 = epochMilli - fyVar.f6733i;
            fyVar.f6729e.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.ft
                @Override // java.lang.Runnable
                public final void run() {
                    fy fyVar2 = fyVar;
                    com.google.android.libraries.navigation.internal.nm.e eVar = (com.google.android.libraries.navigation.internal.nm.e) fyVar2.f6727c.a();
                    com.google.android.libraries.navigation.internal.yw.o oVarA = bx.a(fyVar2.f6728d, fyVar2.f6726b.getPackageName());
                    com.google.android.libraries.navigation.internal.kq.aj ajVar = eVar.f29339c;
                    com.google.android.libraries.navigation.internal.kq.ad adVarA = com.google.android.libraries.navigation.internal.kq.ad.a(oVarA);
                    com.google.android.libraries.navigation.internal.kq.ak akVar = ajVar.f27701a;
                    akVar.a(akVar.f27801f.a(j7), 1L, adVarA);
                    if (com.google.android.libraries.navigation.internal.aeo.ak.c()) {
                        long j8 = epochMilli - fyVar2.f6735k;
                        synchronized (fyVar2.f6734j) {
                            try {
                                int i7 = fyVar2.f6739o;
                                if (i7 != 1) {
                                    if (!fyVar2.f6737m) {
                                        int i8 = i7 - 1;
                                        if (i7 == 0) {
                                            throw null;
                                        }
                                        if (i8 == 1) {
                                            fyVar2.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_COLD_START_WITH_CACHES_TO_FULL_DISPLAY, (int) j8);
                                        } else if (i8 == 2) {
                                            fyVar2.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_COLD_START_WITHOUT_CACHES_TO_FULL_DISPLAY, (int) j8);
                                        } else if (i8 == 3) {
                                            fyVar2.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_WARM_START_TO_FULL_DISPLAY, (int) j8);
                                        } else if (i8 == 4) {
                                            fyVar2.f6734j.l(com.google.android.libraries.navigation.internal.aav.b.MAP_HOT_START_TO_FULL_DISPLAY, (int) j8);
                                        }
                                        fyVar2.f6737m = true;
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
    }

    public final void b() {
        fy fyVar = this.f7458a;
        if (fyVar.f6727c.a() != null) {
            fyVar.f6733i = fyVar.f6730f.g().toEpochMilli();
        }
    }
}
