package com.google.android.libraries.navigation.internal.aaf;

import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.Lifecycle;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final bc f6997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Cif f6998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final gi f6999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ho f7000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final hn f7001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final gx f7002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aac.f f7003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final gk f7004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.nv.q f7005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f7006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ExecutorService f7007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.vg.e f7008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.vy.c f7009m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7010n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final l f7011o;

    @VisibleForTesting
    public m(@NonNull bc bcVar, @NonNull Cif cif, @NonNull gi giVar, @NonNull ho hoVar, @NonNull hn hnVar, @NonNull gx gxVar, @NonNull com.google.android.libraries.navigation.internal.aac.f fVar, @Nullable gk gkVar, @NonNull l lVar, com.google.android.libraries.navigation.internal.ya.br brVar, @NonNull ExecutorService executorService, @NonNull com.google.android.libraries.navigation.internal.vg.e eVar, @NonNull com.google.android.libraries.navigation.internal.vy.c cVar, boolean z6) {
        this.f6997a = bcVar;
        com.google.android.libraries.navigation.internal.aad.s.k(cif, "versionManager");
        this.f6998b = cif;
        this.f6999c = giVar;
        this.f7001e = hnVar;
        this.f7000d = hoVar;
        this.f7002f = gxVar;
        this.f7003g = fVar;
        this.f7004h = gkVar;
        this.f7005i = new eh(gxVar);
        com.google.android.libraries.navigation.internal.aad.s.k(lVar, "mapsLifecycleOwner");
        this.f7011o = lVar;
        this.f7006j = brVar;
        this.f7007k = executorService;
        this.f7008l = eVar;
        this.f7009m = cVar;
        this.f7010n = z6;
    }

    @VisibleForTesting
    public static m c(@NonNull final Context context, @NonNull final Cif cif, @Nullable gk gkVar, @NonNull final i iVar, @Nullable com.google.android.libraries.navigation.internal.vg.e eVar, @NonNull com.google.android.libraries.navigation.internal.vy.c cVar) {
        com.google.android.libraries.navigation.internal.yc.er erVarO;
        final com.google.android.libraries.navigation.internal.ya.br brVar;
        com.google.android.libraries.navigation.internal.vg.e ieVar;
        Bundle bundle;
        com.google.android.libraries.navigation.internal.aad.s.k(context, "clientApplicationContext");
        com.google.android.libraries.navigation.internal.aad.s.k(cif, "versionManager");
        com.google.android.libraries.navigation.internal.aad.s.d(com.google.android.libraries.navigation.internal.aad.r.a(context, context.getApplicationContext()), "The provided context is not an application context");
        com.google.android.libraries.navigation.internal.aad.ah.f6073a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.e
            @Override // java.lang.Runnable
            public final void run() {
                int i7 = com.google.android.libraries.navigation.internal.aad.o.f6117b;
            }
        });
        final boolean zA = com.google.android.libraries.navigation.internal.nn.a.a(context, com.google.android.libraries.navigation.internal.yc.er.q(new com.google.android.libraries.navigation.internal.aai.a()));
        Locale locale = Locale.getDefault();
        com.google.android.libraries.navigation.internal.aad.l lVar = new com.google.android.libraries.navigation.internal.aad.l();
        Matcher matcher = com.google.android.libraries.navigation.internal.aad.m.f6113a.matcher(locale.toString());
        if (matcher.matches()) {
            lVar.f6110a = matcher.group(1);
            lVar.f6111b = matcher.group(3);
            if (matcher.group(2) != null && !matcher.group(2).isEmpty()) {
                lVar.f6112c = matcher.group(2);
            }
        } else {
            lVar.f6110a = locale.getLanguage();
            if (!locale.getCountry().isEmpty()) {
                lVar.f6112c = locale.getCountry();
            }
        }
        if (lVar.f6110a.equals("en")) {
            String str = lVar.f6112c;
            if (str.equals("AU") || str.equals("NZ")) {
                lVar.f6112c = "GB";
            }
        }
        com.google.android.libraries.navigation.internal.aad.e.f6097g = lVar.toString();
        com.google.android.libraries.navigation.internal.aad.e.f6092b = context.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch.distinct");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        com.google.android.libraries.navigation.internal.aad.e.f6093c = displayMetrics.densityDpi;
        com.google.android.libraries.navigation.internal.aad.e.f6094d = displayMetrics.density;
        float f7 = com.google.android.libraries.navigation.internal.aad.e.f6093c;
        if (Math.abs(displayMetrics.xdpi - f7) / f7 > 0.25d || Math.abs(displayMetrics.ydpi - f7) / f7 > 0.25d) {
            com.google.android.libraries.navigation.internal.aad.e.f6095e = f7;
            com.google.android.libraries.navigation.internal.aad.e.f6096f = f7;
        } else {
            com.google.android.libraries.navigation.internal.aad.e.f6095e = displayMetrics.xdpi;
            com.google.android.libraries.navigation.internal.aad.e.f6096f = displayMetrics.ydpi;
        }
        com.google.android.libraries.navigation.internal.aad.e.f6091a = Math.hypot((double) (((float) displayMetrics.widthPixels) / com.google.android.libraries.navigation.internal.aad.e.f6095e), (double) (((float) displayMetrics.heightPixels) / com.google.android.libraries.navigation.internal.aad.e.f6096f)) >= 7.0d;
        com.google.android.libraries.navigation.internal.aad.e.f6098h = context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
        com.google.android.libraries.navigation.internal.aad.e.f6099i = ((UiModeManager) context.getSystemService("uimode")).getCurrentModeType() == 3;
        final ScheduledExecutorService scheduledExecutorServiceE = com.google.android.libraries.navigation.internal.aad.ah.e("lses");
        String packageName = context.getPackageName();
        ScheduledExecutorService scheduledExecutorServiceE2 = com.google.android.libraries.navigation.internal.aad.ah.e("appenvironment");
        com.google.android.libraries.navigation.internal.aad.a aVar = com.google.android.libraries.navigation.internal.aad.a.f6067a;
        Random random = new Random();
        String strB = com.google.android.libraries.navigation.internal.aad.d.f6088a.b(context, packageName);
        com.google.android.libraries.navigation.internal.aac.f fVar = new com.google.android.libraries.navigation.internal.aac.f(context, strB, aVar, random, scheduledExecutorServiceE2, new com.google.android.libraries.navigation.internal.aac.i(context), new com.google.android.libraries.navigation.internal.aac.c(context, strB, packageName), com.google.android.libraries.navigation.internal.aad.ah.a());
        com.google.android.libraries.navigation.internal.vf.b bVarA = com.google.android.libraries.navigation.internal.vf.b.a();
        bc bcVar = new bc(context, cif, fVar, bVarA, cVar);
        com.google.android.libraries.navigation.internal.ya.br brVar2 = bcVar.f6303b;
        bp.a(context);
        com.google.android.libraries.navigation.internal.aad.s.k(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getApplicationContext().getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            String string = (applicationInfo == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("com.google.android.gms.maps.API_OPTIONS")) ? null : applicationInfo.metaData.getString("com.google.android.gms.maps.API_OPTIONS");
            if (string == null) {
                erVarO = lr.f40142a;
            } else {
                ArrayList arrayList = new ArrayList();
                for (String str2 : com.google.android.libraries.navigation.internal.ya.bj.b(',').g(string)) {
                    if (arrayList.size() == 10) {
                        com.google.android.libraries.navigation.internal.aad.p.c(String.format("Maximum number of API options exceeded. Only using the first %s options.", 10));
                        break;
                    }
                    if (str2.matches("^[A-Z0-9]{14}$")) {
                        arrayList.add(str2);
                    } else {
                        com.google.android.libraries.navigation.internal.aad.p.c(String.format("Ignoring invalid API option: %s.", str2));
                    }
                }
                com.google.android.libraries.navigation.internal.aad.p.f(bk.f6330a, 3);
                erVarO = com.google.android.libraries.navigation.internal.yc.er.o(arrayList);
            }
            l lVar2 = null;
            final gx gxVar = new gx(context, brVar2, new bk(erVarO), com.google.android.libraries.navigation.internal.aae.x.f6204b, Executors.newSingleThreadScheduledExecutor(), com.google.android.libraries.navigation.internal.aad.ah.f6075c, cif);
            Application applicationA = com.google.android.libraries.navigation.internal.aad.b.a(context);
            com.google.android.libraries.navigation.internal.ya.bv bvVar = new com.google.android.libraries.navigation.internal.ya.bv(null);
            if (applicationA != null) {
                l lVar3 = new l();
                final com.google.android.libraries.navigation.internal.ya.br brVarA = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.aaf.f
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        Context context2 = context;
                        hw.e(context2);
                        com.google.android.libraries.navigation.internal.kq.k kVarA = dr.a(context2, "GMM_REALTIME_COUNTERS");
                        if (kVarA == null) {
                            return null;
                        }
                        ExecutorService executorService = scheduledExecutorServiceE;
                        final gx gxVar2 = gxVar;
                        kVarA.f(new com.google.android.libraries.navigation.internal.kq.i() { // from class: com.google.android.libraries.navigation.internal.aaf.dq
                            @Override // com.google.android.libraries.navigation.internal.kq.i
                            public final com.google.android.libraries.navigation.internal.kq.j a(com.google.android.libraries.navigation.internal.kq.j jVar) {
                                gx gxVar3 = gxVar2;
                                return (com.google.android.libraries.navigation.internal.kq.j) jVar.a(gxVar3.f6843k == null ? new int[0] : com.google.android.libraries.navigation.internal.za.i.f(gxVar3.f6843k.f16547h));
                            }
                        });
                        return new ic(context2, dr.f6525a, executorService, kVarA);
                    }
                });
                applicationA.registerComponentCallbacks(new h(lVar3));
                com.google.android.libraries.navigation.internal.aad.ah.f6073a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.g
                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                });
                lVar3.f6995c = brVarA;
                int i7 = bi.f6328b;
                com.google.android.libraries.navigation.internal.yu.de deVar = bVarA != null ? bVarA.f37974a : null;
                final com.google.android.libraries.navigation.internal.yu.de deVar2 = deVar;
                brVar = brVarA;
                scheduledExecutorServiceE.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.bf
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i8 = bi.f6328b;
                        com.google.android.libraries.navigation.internal.ya.br brVar3 = brVarA;
                        if (brVar3.a() != null) {
                            Context context2 = context;
                            com.google.android.libraries.navigation.internal.yu.de deVar3 = deVar2;
                            gx gxVar2 = gxVar;
                            com.google.android.libraries.navigation.internal.nm.e eVar2 = (com.google.android.libraries.navigation.internal.nm.e) brVar3.a();
                            com.google.android.libraries.navigation.internal.yw.i iVarC = bx.c(gxVar2, deVar3, context2.getPackageName());
                            if (eVar2.f29343g == null) {
                                SharedPreferences sharedPreferences = eVar2.f29342f.getSharedPreferences("GeoMonitoringSharedPref", 0);
                                eVar2.f29343g = sharedPreferences;
                                eVar2.f29344h = sharedPreferences.getLong("InitializedEventPreviousEventMsPrefKey", -1L);
                            }
                            long j7 = eVar2.f29344h;
                            if (j7 != -1) {
                                if (!iVarC.f15117b.G()) {
                                    iVarC.x();
                                }
                                com.google.android.libraries.navigation.internal.yw.o oVar = (com.google.android.libraries.navigation.internal.yw.o) iVarC.f15117b;
                                com.google.android.libraries.navigation.internal.yw.o oVar2 = com.google.android.libraries.navigation.internal.yw.o.f42106a;
                                oVar.f42109c |= 134217728;
                                oVar.f42116j = j7;
                            }
                            boolean z6 = zA;
                            eVar2.f29344h = eVar2.f29341e.g().toEpochMilli();
                            eVar2.b((com.google.android.libraries.navigation.internal.yw.o) iVarC.v());
                            if (z6) {
                                com.google.android.libraries.navigation.internal.nm.e eVar3 = (com.google.android.libraries.navigation.internal.nm.e) brVar3.a();
                                String packageName2 = context2.getPackageName();
                                int iB = (int) com.google.android.libraries.navigation.internal.aeo.a.b();
                                com.google.android.libraries.navigation.internal.yu.t tVar = (com.google.android.libraries.navigation.internal.yu.t) com.google.android.libraries.navigation.internal.yu.w.f41429a.q();
                                if (!tVar.f15117b.G()) {
                                    tVar.x();
                                }
                                com.google.android.libraries.navigation.internal.adh.bi biVar = tVar.f15117b;
                                com.google.android.libraries.navigation.internal.yu.w wVar = (com.google.android.libraries.navigation.internal.yu.w) biVar;
                                wVar.f41431b |= 1;
                                wVar.f41432c = iB;
                                int i9 = com.google.android.libraries.navigation.internal.yu.v.f41423c;
                                if (!biVar.G()) {
                                    tVar.x();
                                }
                                com.google.android.libraries.navigation.internal.yu.w wVar2 = (com.google.android.libraries.navigation.internal.yu.w) tVar.f15117b;
                                int i10 = i9 - 1;
                                if (i9 == 0) {
                                    throw null;
                                }
                                wVar2.f41433d = i10;
                                wVar2.f41431b |= 2;
                                com.google.android.libraries.navigation.internal.yu.w wVar3 = (com.google.android.libraries.navigation.internal.yu.w) tVar.v();
                                com.google.android.libraries.navigation.internal.yu.cv cvVar = (com.google.android.libraries.navigation.internal.yu.cv) com.google.android.libraries.navigation.internal.yu.da.f41233a.q();
                                int i11 = com.google.android.libraries.navigation.internal.yu.cz.f41226b;
                                if (!cvVar.f15117b.G()) {
                                    cvVar.x();
                                }
                                com.google.android.libraries.navigation.internal.adh.bi biVar2 = cvVar.f15117b;
                                com.google.android.libraries.navigation.internal.yu.da daVar = (com.google.android.libraries.navigation.internal.yu.da) biVar2;
                                int i12 = i11 - 1;
                                if (i11 == 0) {
                                    throw null;
                                }
                                daVar.f41236c = i12;
                                daVar.f41235b |= 1;
                                int i13 = com.google.android.libraries.navigation.internal.yu.cx.f41221g;
                                if (!biVar2.G()) {
                                    cvVar.x();
                                }
                                com.google.android.libraries.navigation.internal.adh.bi biVar3 = cvVar.f15117b;
                                com.google.android.libraries.navigation.internal.yu.da daVar2 = (com.google.android.libraries.navigation.internal.yu.da) biVar3;
                                int i14 = i13 - 1;
                                if (i13 == 0) {
                                    throw null;
                                }
                                daVar2.f41237d = i14;
                                daVar2.f41235b |= 2;
                                if (!biVar3.G()) {
                                    cvVar.x();
                                }
                                com.google.android.libraries.navigation.internal.yu.da daVar3 = (com.google.android.libraries.navigation.internal.yu.da) cvVar.f15117b;
                                wVar3.getClass();
                                daVar3.f41238e = wVar3;
                                daVar3.f41235b |= 4;
                                com.google.android.libraries.navigation.internal.yu.da daVar4 = (com.google.android.libraries.navigation.internal.yu.da) cvVar.v();
                                com.google.android.libraries.navigation.internal.yw.i iVarC2 = bx.c(gxVar2, deVar3, packageName2);
                                if (!iVarC2.f15117b.G()) {
                                    iVarC2.x();
                                }
                                com.google.android.libraries.navigation.internal.yw.o oVar3 = (com.google.android.libraries.navigation.internal.yw.o) iVarC2.f15117b;
                                com.google.android.libraries.navigation.internal.yw.o oVar4 = com.google.android.libraries.navigation.internal.yw.o.f42106a;
                                daVar4.getClass();
                                oVar3.f42115i = daVar4;
                                oVar3.f42109c |= 67108864;
                                eVar3.c((com.google.android.libraries.navigation.internal.yw.o) iVarC2.v());
                            }
                        }
                    }
                });
                final String absolutePath = context.getFilesDir().getAbsolutePath();
                if (com.google.android.libraries.navigation.internal.nl.d.c(absolutePath)) {
                    final com.google.android.libraries.navigation.internal.yu.de deVar3 = deVar;
                    scheduledExecutorServiceE.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.bg
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i8 = bi.f6328b;
                            com.google.android.libraries.navigation.internal.ya.br brVar3 = brVar;
                            if (brVar3.a() != null) {
                                String str3 = absolutePath;
                                Context context2 = context;
                                com.google.android.libraries.navigation.internal.yu.de deVar4 = deVar3;
                                ((com.google.android.libraries.navigation.internal.nm.e) brVar3.a()).d(bx.b(gxVar, deVar4, context2.getPackageName()));
                                com.google.android.libraries.navigation.internal.nl.d.a(str3);
                            }
                        }
                    });
                }
                com.google.android.libraries.navigation.internal.aeo.ak.e();
                lVar2 = lVar3;
            } else {
                brVar = bvVar;
            }
            bi.f6327a = context;
            com.google.android.libraries.navigation.internal.aad.s.k(context, "context");
            com.google.android.libraries.navigation.internal.aad.s.k(brVar2, "drd");
            gi giVar = new gi(brVar2, new gg(brVar2), new com.google.android.libraries.navigation.internal.aad.h(context.getApplicationContext(), "com.google.android.gms.maps._m_u", (com.google.android.libraries.navigation.internal.adh.dg) com.google.android.libraries.navigation.internal.aeg.f.f18034a.H(7)));
            ho hoVar = new ho(giVar, com.google.android.libraries.navigation.internal.aad.a.f6067a, com.google.android.libraries.navigation.internal.aad.z.f6127a);
            hn hnVar = new hn(brVar2);
            giVar.e(com.google.android.libraries.navigation.internal.aeg.d.STREETVIEW_CREATE_DYNAMIC, hnVar);
            if (eVar == null) {
                com.google.android.libraries.navigation.internal.aeo.ak.f18224a.a().d();
                ieVar = new ie(context, new com.google.android.libraries.navigation.internal.ks.h(context, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.ks.c
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        return Boolean.FALSE;
                    }
                }), cVar);
            } else {
                ieVar = eVar;
            }
            lVar2.f6996d = ieVar;
            return new m(bcVar, cif, giVar, hoVar, hnVar, gxVar, fVar, gkVar, lVar2, brVar, scheduledExecutorServiceE, ieVar, cVar, zA && com.google.android.libraries.navigation.internal.aeo.a.f18210a.a().c());
        } catch (PackageManager.NameNotFoundException e7) {
            throw new AssertionError(e7);
        }
    }

    public final void a() {
        int i7;
        l lVar = this.f7011o;
        synchronized (lVar) {
            i7 = lVar.f6994b - 1;
            lVar.f6994b = i7;
        }
        if (i7 == 0) {
            lVar.a();
        }
    }

    public final void b() {
        int i7;
        final l lVar = this.f7011o;
        synchronized (lVar) {
            i7 = lVar.f6994b;
            lVar.f6994b = i7 + 1;
        }
        if (i7 == 0) {
            com.google.android.libraries.navigation.internal.aad.ah.a().execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.j
                @Override // java.lang.Runnable
                public final void run() {
                    lVar.f6993a.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                }
            });
        }
        this.f7008l.i();
    }
}
