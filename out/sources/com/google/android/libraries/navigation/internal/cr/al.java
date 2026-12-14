package com.google.android.libraries.navigation.internal.cr;

import android.content.Context;
import android.content.res.Resources;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.aco.ik;
import com.google.android.libraries.navigation.internal.aef.mf;
import com.google.android.libraries.navigation.internal.yc.da;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
public class al {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21642r = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.cr.al");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f21643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.em.b f21644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f21645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f21647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f21648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f21649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f21650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f21651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f21652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f21653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f21654l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f21655m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f21656n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f21657o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final j f21658p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final bi f21659q;

    public al(final com.google.android.libraries.navigation.internal.aei.a aVar, final com.google.android.libraries.navigation.internal.aei.a aVar2, final Context context, com.google.android.libraries.navigation.internal.em.b bVar, bi biVar, com.google.android.libraries.navigation.internal.gk.d dVar, final com.google.android.libraries.navigation.internal.ya.an anVar) {
        this.f21644b = bVar;
        this.f21645c = aVar2;
        this.f21659q = biVar;
        this.f21646d = dVar.z() != null && dVar.z().f16390d;
        this.f21647e = false;
        mf mfVarT = dVar.T();
        final boolean z6 = mfVarT != null ? mfVarT.J : false;
        this.f21648f = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.y
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                boolean z7 = z6;
                return al.c(z7 ? com.google.android.libraries.navigation.internal.qa.c.f33190f : com.google.android.libraries.navigation.internal.qa.c.f33187c, al.a(z7), com.google.android.libraries.navigation.internal.qa.c.f33185a, context.getResources(), (com.google.android.libraries.navigation.internal.nu.au) aVar2.a(), 1);
            }
        };
        this.f21649g = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.ab
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.libraries.navigation.internal.aei.a aVar3 = aVar2;
                Context context2 = context;
                boolean z7 = z6;
                return al.c(al.b(z7), al.b(z7), com.google.android.libraries.navigation.internal.qa.c.f33186b, context2.getResources(), (com.google.android.libraries.navigation.internal.nu.au) aVar3.a(), 1);
            }
        };
        this.f21650h = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.ac
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.libraries.navigation.internal.aei.a aVar3 = aVar2;
                return al.c(com.google.android.libraries.navigation.internal.qa.c.f33203s, com.google.android.libraries.navigation.internal.qa.c.f33204t, com.google.android.libraries.navigation.internal.qa.c.f33201q, context.getResources(), (com.google.android.libraries.navigation.internal.nu.au) aVar3.a(), 2);
            }
        };
        this.f21651i = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.ad
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.libraries.navigation.internal.aei.a aVar3 = aVar2;
                Context context2 = context;
                boolean z7 = z6;
                return al.c(al.a(z7), al.a(z7), com.google.android.libraries.navigation.internal.qa.c.f33185a, context2.getResources(), (com.google.android.libraries.navigation.internal.nu.au) aVar3.a(), 1);
            }
        };
        this.f21652j = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.ae
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.libraries.navigation.internal.aei.a aVar3 = aVar2;
                return al.c(com.google.android.libraries.navigation.internal.qa.c.f33203s, com.google.android.libraries.navigation.internal.qa.c.f33204t, com.google.android.libraries.navigation.internal.qa.c.f33202r, context.getResources(), (com.google.android.libraries.navigation.internal.nu.au) aVar3.a(), 2);
            }
        };
        this.f21653k = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.af
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.libraries.navigation.internal.aei.a aVar3 = aVar2;
                Context context2 = context;
                boolean z7 = z6;
                return al.c(al.b(z7), al.b(z7), com.google.android.libraries.navigation.internal.qa.c.f33186b, context2.getResources(), (com.google.android.libraries.navigation.internal.nu.au) aVar3.a(), 1);
            }
        };
        this.f21654l = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.ag
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.libraries.navigation.internal.aei.a aVar3 = aVar2;
                return cb.c(((com.google.android.libraries.navigation.internal.nu.au) aVar3.a()).f(ev.LEGEND_STYLE_PRIMARY_ROUTE), ((com.google.android.libraries.navigation.internal.nu.au) aVar3.a()).f(ev.LEGEND_STYLE_PRIMARY_ROUTE_INACTIVE), ((com.google.android.libraries.navigation.internal.nu.au) aVar3.a()).f(ev.LEGEND_STYLE_SECONDARY_ROUTE));
            }
        };
        this.f21655m = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.ah
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                com.google.android.libraries.navigation.internal.nu.au auVar = (com.google.android.libraries.navigation.internal.nu.au) aVar2.a();
                ev evVar = cf.f21755a;
                com.google.android.libraries.navigation.internal.ze.by byVar = new com.google.android.libraries.navigation.internal.ze.by();
                EnumMap enumMap = new EnumMap(ik.class);
                EnumMap enumMap2 = new EnumMap(ik.class);
                EnumMap enumMap3 = new EnumMap(ik.class);
                EnumMap enumMap4 = new EnumMap(ik.class);
                com.google.android.libraries.navigation.internal.nu.an anVarF = auVar.f(cf.f21755a);
                ik ikVar = ik.UNKNOWN_STYLE;
                enumMap.put(ikVar, anVarF);
                ik ikVar2 = ik.TRAFFIC_JAM;
                enumMap.put(ikVar2, auVar.f(cf.f21756b));
                ik ikVar3 = ik.SLOWER_TRAFFIC;
                enumMap.put(ikVar3, auVar.f(cf.f21757c));
                com.google.android.libraries.navigation.internal.nu.an anVarF2 = auVar.f(cf.f21758d);
                enumMap2.put(ikVar, anVarF2);
                enumMap2.put(ikVar2, auVar.f(cf.f21759e));
                enumMap2.put(ikVar3, auVar.f(cf.f21760f));
                com.google.android.libraries.navigation.internal.nu.an anVarF3 = auVar.f(cf.f21761g);
                enumMap3.put(ikVar, anVarF3);
                enumMap3.put(ikVar2, auVar.f(cf.f21762h));
                enumMap3.put(ikVar3, auVar.f(cf.f21763i));
                com.google.android.libraries.navigation.internal.nu.an anVarF4 = auVar.f(cf.f21764j);
                enumMap4.put(ikVar, anVarF4);
                enumMap4.put(ikVar2, auVar.f(cf.f21765k));
                enumMap4.put(ikVar3, auVar.f(cf.f21766l));
                com.google.android.libraries.navigation.internal.xw.c.c(com.google.android.libraries.navigation.internal.ze.ax.d(ap.b(anVarF), ap.b(anVarF2), ap.b(anVarF3), ap.b(anVarF4)), new ce(byVar, enumMap, anVarF, enumMap2, anVarF2, enumMap3, anVarF3, enumMap4, anVarF4), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                return byVar;
            }
        };
        this.f21656n = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.ai
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return com.google.android.libraries.navigation.internal.ze.ax.g(new cj((com.google.android.libraries.navigation.internal.nu.au) aVar2.a()));
            }
        };
        this.f21657o = com.google.android.libraries.navigation.internal.ya.an.i(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.z
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                final com.google.android.libraries.navigation.internal.cx.r rVarA = com.google.android.libraries.navigation.internal.cx.q.a((com.google.android.libraries.navigation.internal.nu.au) aVar2.a(), context.getResources());
                return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: com.google.android.libraries.navigation.internal.cr.bm
                    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
                    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                        com.google.android.libraries.navigation.internal.cx.r rVar = rVarA;
                        com.google.android.libraries.navigation.internal.xw.c.c(com.google.android.libraries.navigation.internal.ze.ax.c(da.c(rVar.b()).d(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.cr.bn
                            @Override // com.google.android.libraries.navigation.internal.ya.aa
                            public final Object a(Object obj) {
                                return ap.b((com.google.android.libraries.navigation.internal.nu.an) obj);
                            }
                        }).e()), new bo(completer, rVar), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                        return "RouteDecorationPolylineStylesImpl future";
                    }
                });
            }
        });
        this.f21658p = new o((com.google.android.libraries.navigation.internal.nu.au) aVar2.a());
        this.f21643a = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.cr.aa
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                return new com.google.android.libraries.navigation.internal.nw.h((com.google.android.libraries.navigation.internal.nu.y) aVar.a());
            }
        });
    }

    public static int a(boolean z6) {
        return z6 ? com.google.android.libraries.navigation.internal.qa.c.f33189e : com.google.android.libraries.navigation.internal.qa.c.f33188d;
    }

    public static int b(boolean z6) {
        return z6 ? com.google.android.libraries.navigation.internal.qa.c.f33192h : com.google.android.libraries.navigation.internal.qa.c.f33191g;
    }

    public static com.google.android.libraries.navigation.internal.ze.bh c(int i7, int i8, int i9, Resources resources, com.google.android.libraries.navigation.internal.nu.au auVar, int i10) {
        return cb.c(ap.a(resources, i7, auVar, com.google.android.libraries.geo.mapcore.renderer.cj.POLYLINE, i10), ap.a(resources, i8, auVar, com.google.android.libraries.geo.mapcore.renderer.cj.POLYLINE_DIMMED, i10), ap.a(resources, i9, auVar, com.google.android.libraries.geo.mapcore.renderer.cj.POLYLINE_DEACTIVATED_WITH_STAMPS, i10));
    }
}
