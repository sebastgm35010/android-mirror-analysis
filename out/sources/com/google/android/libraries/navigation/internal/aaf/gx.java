package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.BuildConfig;
import com.google.android.libraries.navigation.internal.aef.mf;
import com.google.android.libraries.navigation.internal.yc.mm;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class gx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6832a = "gx";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f6833b = {"DATA_ServerControlledParametersManager.data"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ScheduledExecutorService f6834c = com.google.android.libraries.navigation.internal.aad.ah.e("scpm");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final List f6835w;
    private final com.google.android.libraries.navigation.internal.ya.br A;
    private final com.google.android.libraries.navigation.internal.aad.ah D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile ArrayList f6836d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f6839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile String f6840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.acg.aj f6841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile List f6842j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.aef.ca f6843k;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Context f6850r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public gt f6851s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f6852t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f6853u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aef.y f6854v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile boolean f6856y;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile HashMap f6837e = new HashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile HashMap f6855x = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile HashMap f6838f = new HashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile ScheduledFuture f6844l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f6845m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f6846n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f6847o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f6848p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f6849q = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6857z = false;
    private final List B = new ArrayList();
    private final Set C = new HashSet();

    static {
        ArrayList arrayList = new ArrayList();
        f6835w = arrayList;
        arrayList.add(com.google.android.libraries.navigation.internal.aef.em.PREFETCHER_SETTINGS);
        arrayList.add(com.google.android.libraries.navigation.internal.aef.em.VECTOR_MAPS);
        arrayList.add(com.google.android.libraries.navigation.internal.aef.em.API);
        arrayList.add(com.google.android.libraries.navigation.internal.aef.em.PAINT_PARAMETERS);
        arrayList.add(com.google.android.libraries.navigation.internal.aef.em.IMAGERY_VIEWER);
        arrayList.add(com.google.android.libraries.navigation.internal.aef.em.TILE_ZOOM_PROGRESSION);
        arrayList.add(com.google.android.libraries.navigation.internal.aef.em.MAPS_API_PARAMETERS);
        arrayList.add(com.google.android.libraries.navigation.internal.aef.em.LOGGING);
    }

    @VisibleForTesting
    public gx(@NonNull final Context context, @NonNull com.google.android.libraries.navigation.internal.ya.br brVar, @NonNull final bk bkVar, @NonNull final com.google.android.libraries.navigation.internal.aae.x xVar, @NonNull ScheduledExecutorService scheduledExecutorService, com.google.android.libraries.navigation.internal.aad.ah ahVar, final Cif cif) {
        com.google.android.libraries.navigation.internal.aad.s.k(context, "clientApplicationContext");
        this.f6850r = context;
        com.google.android.libraries.navigation.internal.aad.s.k(brVar, "dispatcher");
        this.A = brVar;
        com.google.android.libraries.navigation.internal.aad.s.k(xVar, "util");
        com.google.android.libraries.navigation.internal.aad.s.k(scheduledExecutorService, "mapsApiClientParamsExecutorService");
        final String packageName = context.getPackageName();
        this.D = ahVar;
        this.f6852t = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.aaf.gp
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() throws Throwable {
                int i7 = cif.f6979c;
                com.google.android.libraries.navigation.internal.aae.x xVar2 = xVar;
                Context context2 = context;
                String str = packageName;
                PackageInfo packageInfoA = xVar2.a(context2, str);
                com.google.android.libraries.navigation.internal.aad.s.k(packageInfoA, "packageInfo");
                com.google.android.libraries.navigation.internal.acg.aa aaVar = (com.google.android.libraries.navigation.internal.acg.aa) com.google.android.libraries.navigation.internal.acg.ab.f12532a.q();
                String strC = xVar2.c(com.google.android.libraries.navigation.internal.aad.e.f6098h);
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.acg.ab abVar = (com.google.android.libraries.navigation.internal.acg.ab) aaVar.f15117b;
                strC.getClass();
                abVar.f12534b |= 2;
                abVar.f12536d = strC;
                String strB = xVar2.b(context2);
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.acg.ab abVar2 = (com.google.android.libraries.navigation.internal.acg.ab) aaVar.f15117b;
                abVar2.f12534b |= 4;
                abVar2.f12537e = strB;
                String strValueOf = String.valueOf(Build.VERSION.SDK_INT);
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.acg.ab abVar3 = (com.google.android.libraries.navigation.internal.acg.ab) aaVar.f15117b;
                strValueOf.getClass();
                abVar3.f12534b |= 8;
                abVar3.f12538f = strValueOf;
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.acg.ab abVar4 = (com.google.android.libraries.navigation.internal.acg.ab) aaVar.f15117b;
                str.getClass();
                abVar4.f12534b |= 16;
                abVar4.f12539g = str;
                String strValueOf2 = String.valueOf(packageInfoA.versionCode);
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.acg.ab abVar5 = (com.google.android.libraries.navigation.internal.acg.ab) aaVar.f15117b;
                strValueOf2.getClass();
                abVar5.f12534b |= 64;
                abVar5.f12540h = strValueOf2;
                double d7 = com.google.android.libraries.navigation.internal.aad.e.f6094d;
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar = aaVar.f15117b;
                com.google.android.libraries.navigation.internal.acg.ab abVar6 = (com.google.android.libraries.navigation.internal.acg.ab) biVar;
                abVar6.f12534b |= 1024;
                abVar6.f12543k = (float) d7;
                boolean z6 = com.google.android.libraries.navigation.internal.aad.e.f6091a;
                if (!biVar.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar2 = aaVar.f15117b;
                com.google.android.libraries.navigation.internal.acg.ab abVar7 = (com.google.android.libraries.navigation.internal.acg.ab) biVar2;
                abVar7.f12534b |= 2048;
                abVar7.f12545m = z6;
                com.google.android.libraries.navigation.internal.acg.c cVar = com.google.android.libraries.navigation.internal.acg.c.COMPACT_MULTIZOOM_STYLE_TABLE;
                if (!biVar2.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar3 = aaVar.f15117b;
                com.google.android.libraries.navigation.internal.acg.ab abVar8 = (com.google.android.libraries.navigation.internal.acg.ab) biVar3;
                abVar8.f12547o = cVar.f12802d;
                abVar8.f12534b |= 8192;
                if (!biVar3.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.acg.ab.d((com.google.android.libraries.navigation.internal.acg.ab) aaVar.f15117b);
                com.google.android.libraries.navigation.internal.aeo.d dVar = com.google.android.libraries.navigation.internal.aeo.d.f18233a;
                if (dVar.a().i()) {
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.acg.ab abVar9 = (com.google.android.libraries.navigation.internal.acg.ab) aaVar.f15117b;
                    abVar9.f12534b |= 128;
                    abVar9.f12541i = BuildConfig.VERSION_NAME;
                } else {
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.acg.ab abVar10 = (com.google.android.libraries.navigation.internal.acg.ab) aaVar.f15117b;
                    abVar10.f12534b |= 128;
                    abVar10.f12541i = BuildConfig.VERSION_NAME;
                }
                if (dVar.a().b()) {
                    if (!aaVar.f15117b.G()) {
                        aaVar.x();
                    }
                    com.google.android.libraries.navigation.internal.acg.ab abVar11 = (com.google.android.libraries.navigation.internal.acg.ab) aaVar.f15117b;
                    abVar11.f12534b |= 65536;
                    abVar11.f12549q = "9.0.0";
                }
                bk bkVar2 = bkVar;
                if (!bkVar2.f6331b.isEmpty()) {
                    aaVar.c(bkVar2.f6331b);
                }
                return (com.google.android.libraries.navigation.internal.acg.ab) aaVar.v();
            }
        });
        com.google.android.libraries.navigation.internal.aad.ah.f6074b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.gq
            @Override // java.lang.Runnable
            public final void run() {
                String[] strArr = gx.f6833b;
                int length = strArr.length;
                String str = strArr[0];
                Context context2 = this.f6824a.f6850r;
                context2.deleteFile(str + FileUtils.FILE_EXTENSION_SEPARATOR + context2.getPackageName());
            }
        });
        this.f6853u = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.aaf.gr
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return new com.google.android.libraries.navigation.internal.aad.h(context, "DATA_ServerControlledParametersManager.data.v1.".concat(String.valueOf(packageName)), (com.google.android.libraries.navigation.internal.adh.dg) com.google.android.libraries.navigation.internal.aef.y.f17677a.H(7));
            }
        });
        com.google.android.libraries.navigation.internal.aad.ah.f6073a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.gs
            @Override // java.lang.Runnable
            public final void run() {
                gx gxVar = this.f6827a;
                if (gxVar.f6836d != null) {
                    return;
                }
                gxVar.f6836d = new ArrayList();
                ArrayList arrayList = gxVar.f6836d;
                com.google.android.libraries.navigation.internal.aef.en enVar = com.google.android.libraries.navigation.internal.aef.en.f16800a;
                com.google.android.libraries.navigation.internal.aef.ek ekVar = (com.google.android.libraries.navigation.internal.aef.ek) enVar.q();
                com.google.android.libraries.navigation.internal.aef.em emVar = com.google.android.libraries.navigation.internal.aef.em.PREFETCHER_SETTINGS;
                if (!ekVar.f15117b.G()) {
                    ekVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar = ekVar.f15117b;
                com.google.android.libraries.navigation.internal.aef.en enVar2 = (com.google.android.libraries.navigation.internal.aef.en) biVar;
                enVar2.f16804e = emVar.dX;
                enVar2.f16801b |= 1;
                com.google.android.libraries.navigation.internal.aef.fc fcVar = com.google.android.libraries.navigation.internal.aef.fc.f16889a;
                if (!biVar.G()) {
                    ekVar.x();
                }
                com.google.android.libraries.navigation.internal.aef.en enVar3 = (com.google.android.libraries.navigation.internal.aef.en) ekVar.f15117b;
                fcVar.getClass();
                enVar3.f16808i = fcVar;
                enVar3.f16801b |= 128;
                arrayList.add((com.google.android.libraries.navigation.internal.aef.en) ekVar.v());
                ArrayList arrayList2 = gxVar.f6836d;
                com.google.android.libraries.navigation.internal.aef.ek ekVar2 = (com.google.android.libraries.navigation.internal.aef.ek) enVar.q();
                com.google.android.libraries.navigation.internal.aef.em emVar2 = com.google.android.libraries.navigation.internal.aef.em.VECTOR_MAPS;
                if (!ekVar2.f15117b.G()) {
                    ekVar2.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar2 = ekVar2.f15117b;
                com.google.android.libraries.navigation.internal.aef.en enVar4 = (com.google.android.libraries.navigation.internal.aef.en) biVar2;
                enVar4.f16804e = emVar2.dX;
                enVar4.f16801b |= 1;
                mf mfVar = mf.f17574a;
                if (!biVar2.G()) {
                    ekVar2.x();
                }
                com.google.android.libraries.navigation.internal.aef.en enVar5 = (com.google.android.libraries.navigation.internal.aef.en) ekVar2.f15117b;
                mfVar.getClass();
                enVar5.f16809j = mfVar;
                enVar5.f16801b |= 256;
                arrayList2.add((com.google.android.libraries.navigation.internal.aef.en) ekVar2.v());
                ArrayList arrayList3 = gxVar.f6836d;
                com.google.android.libraries.navigation.internal.aef.ek ekVar3 = (com.google.android.libraries.navigation.internal.aef.ek) enVar.q();
                com.google.android.libraries.navigation.internal.aef.em emVar3 = com.google.android.libraries.navigation.internal.aef.em.API;
                if (!ekVar3.f15117b.G()) {
                    ekVar3.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar3 = ekVar3.f15117b;
                com.google.android.libraries.navigation.internal.aef.en enVar6 = (com.google.android.libraries.navigation.internal.aef.en) biVar3;
                enVar6.f16804e = emVar3.dX;
                enVar6.f16801b |= 1;
                com.google.android.libraries.navigation.internal.aef.d dVar = com.google.android.libraries.navigation.internal.aef.d.f16625a;
                if (!biVar3.G()) {
                    ekVar3.x();
                }
                com.google.android.libraries.navigation.internal.aef.en enVar7 = (com.google.android.libraries.navigation.internal.aef.en) ekVar3.f15117b;
                dVar.getClass();
                enVar7.f16810k = dVar;
                enVar7.f16801b |= 4096;
                arrayList3.add((com.google.android.libraries.navigation.internal.aef.en) ekVar3.v());
                ArrayList arrayList4 = gxVar.f6836d;
                com.google.android.libraries.navigation.internal.aef.ek ekVar4 = (com.google.android.libraries.navigation.internal.aef.ek) enVar.q();
                com.google.android.libraries.navigation.internal.aef.em emVar4 = com.google.android.libraries.navigation.internal.aef.em.PAINT_PARAMETERS;
                if (!ekVar4.f15117b.G()) {
                    ekVar4.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar4 = ekVar4.f15117b;
                com.google.android.libraries.navigation.internal.aef.en enVar8 = (com.google.android.libraries.navigation.internal.aef.en) biVar4;
                enVar8.f16804e = emVar4.dX;
                enVar8.f16801b |= 1;
                com.google.android.libraries.navigation.internal.acg.af afVar = com.google.android.libraries.navigation.internal.acg.af.f12558a;
                if (!biVar4.G()) {
                    ekVar4.x();
                }
                com.google.android.libraries.navigation.internal.aef.en enVar9 = (com.google.android.libraries.navigation.internal.aef.en) ekVar4.f15117b;
                afVar.getClass();
                enVar9.f16819t = afVar;
                enVar9.f16802c |= 64;
                arrayList4.add((com.google.android.libraries.navigation.internal.aef.en) ekVar4.v());
                ArrayList arrayList5 = gxVar.f6836d;
                com.google.android.libraries.navigation.internal.aef.ek ekVar5 = (com.google.android.libraries.navigation.internal.aef.ek) enVar.q();
                com.google.android.libraries.navigation.internal.aef.em emVar5 = com.google.android.libraries.navigation.internal.aef.em.IMAGERY_VIEWER;
                if (!ekVar5.f15117b.G()) {
                    ekVar5.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar5 = ekVar5.f15117b;
                com.google.android.libraries.navigation.internal.aef.en enVar10 = (com.google.android.libraries.navigation.internal.aef.en) biVar5;
                enVar10.f16804e = emVar5.dX;
                enVar10.f16801b |= 1;
                com.google.android.libraries.navigation.internal.aef.bm bmVar = com.google.android.libraries.navigation.internal.aef.bm.f16488a;
                if (!biVar5.G()) {
                    ekVar5.x();
                }
                com.google.android.libraries.navigation.internal.aef.en enVar11 = (com.google.android.libraries.navigation.internal.aef.en) ekVar5.f15117b;
                bmVar.getClass();
                enVar11.f16823x = bmVar;
                enVar11.f16802c |= 16384;
                arrayList5.add((com.google.android.libraries.navigation.internal.aef.en) ekVar5.v());
                ArrayList arrayList6 = gxVar.f6836d;
                com.google.android.libraries.navigation.internal.aef.ek ekVar6 = (com.google.android.libraries.navigation.internal.aef.ek) enVar.q();
                com.google.android.libraries.navigation.internal.aef.em emVar6 = com.google.android.libraries.navigation.internal.aef.em.MAPS_API_PARAMETERS;
                if (!ekVar6.f15117b.G()) {
                    ekVar6.x();
                }
                com.google.android.libraries.navigation.internal.aef.en enVar12 = (com.google.android.libraries.navigation.internal.aef.en) ekVar6.f15117b;
                enVar12.f16804e = emVar6.dX;
                enVar12.f16801b |= 1;
                arrayList6.add((com.google.android.libraries.navigation.internal.aef.en) ekVar6.v());
                ArrayList arrayList7 = gxVar.f6836d;
                com.google.android.libraries.navigation.internal.aef.ek ekVar7 = (com.google.android.libraries.navigation.internal.aef.ek) enVar.q();
                com.google.android.libraries.navigation.internal.aef.em emVar7 = com.google.android.libraries.navigation.internal.aef.em.LOGGING;
                if (!ekVar7.f15117b.G()) {
                    ekVar7.x();
                }
                com.google.android.libraries.navigation.internal.aef.en enVar13 = (com.google.android.libraries.navigation.internal.aef.en) ekVar7.f15117b;
                enVar13.f16804e = emVar7.dX;
                enVar13.f16801b |= 1;
                arrayList7.add((com.google.android.libraries.navigation.internal.aef.en) ekVar7.v());
                gxVar.f6837e = new HashMap();
                com.google.android.libraries.navigation.internal.aef.y yVarB = gxVar.b();
                gxVar.f6854v = yVarB;
                if (yVarB != null) {
                    synchronized (gxVar) {
                        try {
                            Iterator it = gxVar.f6854v.f17680c.iterator();
                            while (it.hasNext()) {
                                gxVar.i((com.google.android.libraries.navigation.internal.aef.en) it.next());
                            }
                            Iterator it2 = gxVar.f6836d.iterator();
                            while (it2.hasNext()) {
                                gxVar.j((com.google.android.libraries.navigation.internal.aef.en) it2.next());
                            }
                            gxVar.f6849q = true;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    gxVar.d();
                }
            }
        });
    }

    @NonNull
    @VisibleForTesting
    static void k(@Nullable com.google.android.libraries.navigation.internal.aef.w wVar) {
        com.google.android.libraries.navigation.internal.aef.u uVar;
        if (wVar == null) {
            return;
        }
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(wVar);
        int i7 = 0;
        while (true) {
            uVar = (com.google.android.libraries.navigation.internal.aef.u) wVar;
            if (i7 >= ((com.google.android.libraries.navigation.internal.aef.v) uVar.f15117b).f17671c.size()) {
                break;
            }
            ajVarF.g(com.google.android.libraries.navigation.internal.b.b.b(i7, "ParameterGroup$"), m((com.google.android.libraries.navigation.internal.aef.en) ((com.google.android.libraries.navigation.internal.aef.v) uVar.f15117b).f17671c.get(i7)));
            i7++;
        }
        com.google.android.libraries.navigation.internal.aef.v vVar = (com.google.android.libraries.navigation.internal.aef.v) uVar.f15117b;
        if ((vVar.f17670b & 1) != 0) {
            com.google.android.libraries.navigation.internal.aef.t tVar = vVar.f17672d;
            if (tVar == null) {
                tVar = com.google.android.libraries.navigation.internal.aef.t.f17652a;
            }
            com.google.android.libraries.navigation.internal.aad.aj ajVarF2 = com.google.android.libraries.navigation.internal.aad.aj.f(tVar);
            if ((tVar.f17654b & 1) != 0) {
                ajVarF2.e("opengl_es_1x_supported", tVar.f17655c);
            }
            if ((tVar.f17654b & 2) != 0) {
                ajVarF2.e("opengl_es_2x_supported", tVar.f17656d);
            }
            if ((tVar.f17654b & 8) != 0) {
                ajVarF2.e("full_base_zoom_table_supported", tVar.f17658f);
            }
            if ((tVar.f17654b & 32) != 0) {
                com.google.android.libraries.navigation.internal.acg.ab abVar = tVar.f17660h;
                if (abVar == null) {
                    abVar = com.google.android.libraries.navigation.internal.acg.ab.f12532a;
                }
                com.google.android.libraries.navigation.internal.aad.aj ajVarF3 = com.google.android.libraries.navigation.internal.aad.aj.f(tVar);
                if ((abVar.f12534b & 2) != 0) {
                    ajVarF3.g("client_platform", abVar.f12536d);
                }
                if ((abVar.f12534b & 4) != 0) {
                    ajVarF3.g("distribution_channel", abVar.f12537e);
                }
                if ((abVar.f12534b & 8) != 0) {
                    ajVarF3.g(com.umeng.analytics.pro.bc.f46044y, abVar.f12538f);
                }
                if ((abVar.f12534b & 16) != 0) {
                    ajVarF3.g("application_name", abVar.f12539g);
                }
                if ((abVar.f12534b & 64) != 0) {
                    ajVarF3.g("application_version", abVar.f12540h);
                }
                if ((abVar.f12534b & 128) != 0) {
                    ajVarF3.g("maps_api_version", abVar.f12541i);
                }
                if ((abVar.f12534b & 1024) != 0) {
                    ajVarF3.b("dpi_ratio", abVar.f12543k);
                }
                if ((abVar.f12534b & 2048) != 0) {
                    ajVarF3.e("include_copyrights", abVar.f12545m);
                }
                ajVarF2.g("paintfe_client_properties", ajVarF3.toString());
            }
            ajVarF.g("request_info", ajVarF2.toString());
        }
        ajVarF.toString();
    }

    @NonNull
    @VisibleForTesting
    static void l(@Nullable com.google.android.libraries.navigation.internal.aef.z zVar) {
        if (zVar == null) {
            return;
        }
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(zVar);
        int i7 = 0;
        while (true) {
            com.google.android.libraries.navigation.internal.aef.y yVar = (com.google.android.libraries.navigation.internal.aef.y) zVar;
            if (i7 >= yVar.f17680c.size()) {
                ajVarF.toString();
                return;
            } else {
                ajVarF.g(com.google.android.libraries.navigation.internal.b.b.b(i7, "ParameterGroup$"), m((com.google.android.libraries.navigation.internal.aef.en) yVar.f17680c.get(i7)));
                i7++;
            }
        }
    }

    @NonNull
    private static String m(@Nullable com.google.android.libraries.navigation.internal.aef.eo eoVar) {
        if (eoVar == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(eoVar);
        com.google.android.libraries.navigation.internal.aef.en enVar = (com.google.android.libraries.navigation.internal.aef.en) eoVar;
        if ((enVar.f16801b & 1) != 0) {
            com.google.android.libraries.navigation.internal.aef.em emVarB = com.google.android.libraries.navigation.internal.aef.em.b(enVar.f16804e);
            if (emVarB == null) {
                emVarB = com.google.android.libraries.navigation.internal.aef.em.UNKNOWN_TYPE;
            }
            ajVarF.g("type", emVarB);
        }
        if ((enVar.f16801b & 2) != 0) {
            ajVarF.d("hash", enVar.f16805f);
        }
        return ajVarF.toString();
    }

    private final synchronized void n(boolean z6) {
        com.google.android.libraries.navigation.internal.abd.bv bvVar = (com.google.android.libraries.navigation.internal.abd.bv) com.google.android.libraries.navigation.internal.abd.bw.f10063a.q();
        bvVar.c(new ArrayList(this.C));
        h(z6, (com.google.android.libraries.navigation.internal.abd.bw) bvVar.v());
    }

    final com.google.android.libraries.navigation.internal.yc.fu a(String str) {
        return this.f6855x.containsKey(str) ? com.google.android.libraries.navigation.internal.yc.fu.n((Collection) this.f6855x.get(str)) : new mm(com.google.android.libraries.navigation.internal.abd.bp.UNKNOWN_MAP_FACTS_TYPE);
    }

    @Nullable
    final synchronized com.google.android.libraries.navigation.internal.aef.y b() {
        if (this.f6857z) {
            return this.f6854v;
        }
        com.google.android.libraries.navigation.internal.aef.y yVar = (com.google.android.libraries.navigation.internal.aef.y) ((com.google.android.libraries.navigation.internal.aad.h) this.f6853u.a()).a();
        this.f6854v = yVar;
        this.f6857z = true;
        return yVar;
    }

    public final void c(gu guVar) {
        synchronized (this) {
            try {
                if (!this.f6848p && !this.f6849q) {
                    this.B.add(guVar);
                    guVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (guVar != null) {
            guVar.k();
        }
    }

    public final void d() {
        ArrayList arrayList;
        new ArrayList();
        synchronized (this) {
            arrayList = new ArrayList(this.B);
            this.B.clear();
        }
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((gu) arrayList.get(i7)).k();
        }
    }

    public final synchronized void e() {
        n(true);
    }

    public final synchronized void f(String str) {
        final com.google.android.libraries.navigation.internal.abd.bw bwVar;
        try {
            if (str.isEmpty()) {
                com.google.android.libraries.navigation.internal.abd.bv bvVar = (com.google.android.libraries.navigation.internal.abd.bv) com.google.android.libraries.navigation.internal.abd.bw.f10063a.q();
                bvVar.c(new ArrayList(this.C));
                bwVar = (com.google.android.libraries.navigation.internal.abd.bw) bvVar.v();
            } else {
                com.google.android.libraries.navigation.internal.abd.bv bvVar2 = (com.google.android.libraries.navigation.internal.abd.bv) com.google.android.libraries.navigation.internal.abd.bw.f10063a.q();
                bvVar2.d(str);
                bwVar = (com.google.android.libraries.navigation.internal.abd.bw) bvVar2.v();
                this.C.add(str);
            }
            com.google.android.libraries.navigation.internal.aad.ah.f6073a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.go
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6816a.h(true, bwVar);
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void g() {
        n(false);
    }

    public final synchronized void h(boolean z6, com.google.android.libraries.navigation.internal.abd.bw bwVar) {
        synchronized (this.f6847o) {
            try {
                if (this.f6844l != null) {
                    this.f6844l.cancel(false);
                    this.f6844l = null;
                }
                if (!this.f6846n || z6) {
                    this.f6846n = true;
                    this.f6845m = false;
                    ((com.google.android.libraries.navigation.internal.aae.q) this.A.a()).j(new gw(this, z6, bwVar));
                } else {
                    this.f6845m = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(com.google.android.libraries.navigation.internal.aef.en enVar) {
        com.google.android.libraries.navigation.internal.aef.em emVarB = com.google.android.libraries.navigation.internal.aef.em.b(enVar.f16804e);
        if (emVarB == null) {
            emVarB = com.google.android.libraries.navigation.internal.aef.em.UNKNOWN_TYPE;
        }
        if (f6835w.contains(emVarB)) {
            ArrayList arrayList = new ArrayList(this.f6836d);
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                com.google.android.libraries.navigation.internal.aef.en enVar2 = (com.google.android.libraries.navigation.internal.aef.en) arrayList.get(i7);
                com.google.android.libraries.navigation.internal.aef.em emVarB2 = com.google.android.libraries.navigation.internal.aef.em.b(enVar2.f16804e);
                if (emVarB2 == null) {
                    emVarB2 = com.google.android.libraries.navigation.internal.aef.em.UNKNOWN_TYPE;
                }
                i7++;
                if (emVarB == emVarB2) {
                    this.f6836d.remove(enVar2);
                    break;
                }
            }
            this.f6836d.add(enVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean j(com.google.android.libraries.navigation.internal.aef.en enVar) {
        com.google.android.libraries.navigation.internal.aef.em emVarB = com.google.android.libraries.navigation.internal.aef.em.b(enVar.f16804e);
        if (emVarB == null) {
            emVarB = com.google.android.libraries.navigation.internal.aef.em.UNKNOWN_TYPE;
        }
        if ((!emVarB.equals(com.google.android.libraries.navigation.internal.aef.em.PREFETCHER_SETTINGS) || (enVar.f16801b & 128) == 0) && (!emVarB.equals(com.google.android.libraries.navigation.internal.aef.em.IMAGERY_VIEWER) || (enVar.f16802c & 16384) == 0)) {
            if (emVarB.equals(com.google.android.libraries.navigation.internal.aef.em.VECTOR_MAPS) && (enVar.f16801b & 256) != 0) {
                mf mfVar = enVar.f16809j;
                if (mfVar == null) {
                    mfVar = mf.f17574a;
                }
                this.f6856y = mfVar.f17578e;
                this.f6840h = mfVar.f17582i;
                return true;
            }
            if (emVarB.equals(com.google.android.libraries.navigation.internal.aef.em.API) && (enVar.f16801b & 4096) != 0) {
                com.google.android.libraries.navigation.internal.aef.d dVar = enVar.f16810k;
                if (dVar == null) {
                    dVar = com.google.android.libraries.navigation.internal.aef.d.f16625a;
                }
                this.f6839g = dVar.f16627b;
                return true;
            }
            if (emVarB.equals(com.google.android.libraries.navigation.internal.aef.em.PAINT_PARAMETERS) && (enVar.f16802c & 64) != 0) {
                com.google.android.libraries.navigation.internal.acg.af afVar = enVar.f16819t;
                if (afVar == null) {
                    afVar = com.google.android.libraries.navigation.internal.acg.af.f12558a;
                }
                com.google.android.libraries.navigation.internal.acg.ar arVar = afVar.f12561c;
                if (arVar == null) {
                    arVar = com.google.android.libraries.navigation.internal.acg.ar.f12640a;
                }
                com.google.android.libraries.navigation.internal.acg.aj ajVar = arVar.f12642b;
                if (ajVar == null) {
                    ajVar = com.google.android.libraries.navigation.internal.acg.aj.f12580a;
                }
                this.f6841i = ajVar;
                com.google.android.libraries.navigation.internal.acg.af afVar2 = enVar.f16819t;
                if (afVar2 == null) {
                    afVar2 = com.google.android.libraries.navigation.internal.acg.af.f12558a;
                }
                this.f6842j = afVar2.f12566h;
                return true;
            }
            if (!emVarB.equals(com.google.android.libraries.navigation.internal.aef.em.MAPS_API_PARAMETERS) || (enVar.f16803d & 262144) == 0) {
                if (!emVarB.equals(com.google.android.libraries.navigation.internal.aef.em.LOGGING) || (enVar.f16801b & 65536) == 0) {
                    com.google.android.libraries.navigation.internal.aad.p.f(f6832a, 3);
                    return false;
                }
                com.google.android.libraries.navigation.internal.aef.ca caVar = enVar.f16811l;
                if (caVar == null) {
                    caVar = com.google.android.libraries.navigation.internal.aef.ca.f16539a;
                }
                this.f6843k = caVar;
                return true;
            }
            if (com.google.android.libraries.navigation.internal.aeo.ab.c()) {
                com.google.android.libraries.navigation.internal.abd.cg cgVar = enVar.Q;
                if (cgVar == null) {
                    cgVar = com.google.android.libraries.navigation.internal.abd.cg.f10081a;
                }
                for (String str : Collections.unmodifiableMap(cgVar.f10085d).keySet()) {
                    if (!com.google.android.libraries.navigation.internal.ya.aq.c(str)) {
                        com.google.android.libraries.navigation.internal.abd.bu buVar = com.google.android.libraries.navigation.internal.abd.bu.f10056a;
                        str.getClass();
                        com.google.android.libraries.navigation.internal.adh.cs csVar = cgVar.f10085d;
                        if (csVar.containsKey(str)) {
                            buVar = (com.google.android.libraries.navigation.internal.abd.bu) csVar.get(str);
                        }
                        int iA = com.google.android.libraries.navigation.internal.abd.bt.a(buVar.f10058b);
                        if (iA == 0) {
                            iA = com.google.android.libraries.navigation.internal.abd.bt.f10052a;
                        }
                        int i7 = iA - 1;
                        if (iA == 0) {
                            throw null;
                        }
                        this.f6837e.put(str, i7 != 1 ? i7 != 2 ? en.TIER_UNSPECIFIED : en.TIER_PREMIUM : en.TIER_BASIC);
                    }
                }
            }
        }
        return true;
    }
}
