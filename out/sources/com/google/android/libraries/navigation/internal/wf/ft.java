package com.google.android.libraries.navigation.internal.wf;

import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class ft implements fj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f38529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f38530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f38531c = new EnumMap(com.google.android.libraries.navigation.internal.aeg.d.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.al f38532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.xi.k f38533e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f38534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hc.b f38535i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f38528g = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.wf.ft");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final fo f38527f = new fo();

    public ft(com.google.android.libraries.navigation.internal.hc.b bVar, Executor executor, ScheduledExecutorService scheduledExecutorService, Executor executor2, com.google.android.libraries.navigation.internal.xi.k kVar, com.google.android.libraries.navigation.internal.ze.al alVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(bVar);
        this.f38535i = bVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(executor);
        this.f38534h = executor;
        this.f38530b = scheduledExecutorService;
        this.f38529a = executor2;
        this.f38533e = kVar;
        this.f38532d = alVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.fj
    public final boolean a() {
        boolean zF = f(com.google.android.libraries.navigation.internal.aeg.d.NAVIGATION_SET_WAYPOINTS);
        if (!zF) {
            b(1);
        }
        return zF;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.fj
    public final void b(int i7) {
        com.google.android.libraries.navigation.internal.aeg.b bVar = (com.google.android.libraries.navigation.internal.aeg.b) com.google.android.libraries.navigation.internal.aeg.e.f18027a.q();
        com.google.android.libraries.navigation.internal.aeg.d dVar = com.google.android.libraries.navigation.internal.aeg.d.NAVIGATION_SET_WAYPOINTS;
        if (!bVar.f15117b.G()) {
            bVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = bVar.f15117b;
        com.google.android.libraries.navigation.internal.aeg.e eVar = (com.google.android.libraries.navigation.internal.aeg.e) biVar;
        eVar.f18030c = dVar.f17977j;
        eVar.f18029b |= 1;
        if (!biVar.G()) {
            bVar.x();
        }
        com.google.android.libraries.navigation.internal.aeg.e eVar2 = (com.google.android.libraries.navigation.internal.aeg.e) bVar.f15117b;
        eVar2.f18029b |= 8;
        eVar2.f18031d = i7;
        g(bVar, 0);
    }

    @Override // com.google.android.libraries.navigation.internal.wf.fj
    public final void c(int i7) {
        com.google.android.libraries.navigation.internal.aeg.b bVar = (com.google.android.libraries.navigation.internal.aeg.b) com.google.android.libraries.navigation.internal.aeg.e.f18027a.q();
        com.google.android.libraries.navigation.internal.aeg.d dVar = com.google.android.libraries.navigation.internal.aeg.d.NAVIGATION_SET_WAYPOINTS_WITH_ROUTE_TOKEN;
        if (!bVar.f15117b.G()) {
            bVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = bVar.f15117b;
        com.google.android.libraries.navigation.internal.aeg.e eVar = (com.google.android.libraries.navigation.internal.aeg.e) biVar;
        eVar.f18030c = dVar.f17977j;
        eVar.f18029b |= 1;
        if (!biVar.G()) {
            bVar.x();
        }
        com.google.android.libraries.navigation.internal.aeg.e eVar2 = (com.google.android.libraries.navigation.internal.aeg.e) bVar.f15117b;
        eVar2.f18029b |= 8;
        eVar2.f18031d = i7;
        g(bVar, 0);
    }

    public final void d() {
        if (this.f38533e == null || !com.google.android.libraries.navigation.internal.aeq.g.c()) {
            return;
        }
        com.google.android.libraries.navigation.internal.ze.ax.m(this.f38532d.a(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.wf.fn
            @Override // com.google.android.libraries.navigation.internal.ze.s
            public final com.google.android.libraries.navigation.internal.ze.bh a() {
                final ft ftVar = this.f38521a;
                return ftVar.f38533e.b(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.wf.fm
                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                    public final Object a(Object obj) {
                        com.google.android.libraries.navigation.internal.wj.b bVar = (com.google.android.libraries.navigation.internal.wj.b) obj;
                        com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) bVar.H(5);
                        bbVar.z(bVar);
                        com.google.android.libraries.navigation.internal.wj.a aVar = (com.google.android.libraries.navigation.internal.wj.a) bbVar;
                        ft ftVar2 = ftVar;
                        boolean zF = ftVar2.f(com.google.android.libraries.navigation.internal.aeg.d.NAVIGATION_SET_WAYPOINTS);
                        if (!aVar.f15117b.G()) {
                            aVar.x();
                        }
                        com.google.android.libraries.navigation.internal.wj.b bVar2 = (com.google.android.libraries.navigation.internal.wj.b) aVar.f15117b;
                        com.google.android.libraries.navigation.internal.wj.b bVar3 = com.google.android.libraries.navigation.internal.wj.b.f38698a;
                        bVar2.f38700b |= 1;
                        bVar2.f38701c = zF;
                        boolean zF2 = ftVar2.f(com.google.android.libraries.navigation.internal.aeg.d.NAVIGATION_SET_WAYPOINTS_WITH_ROUTE_TOKEN);
                        if (!aVar.f15117b.G()) {
                            aVar.x();
                        }
                        com.google.android.libraries.navigation.internal.wj.b bVar4 = (com.google.android.libraries.navigation.internal.wj.b) aVar.f15117b;
                        bVar4.f38700b |= 2;
                        bVar4.f38702d = zF2;
                        return (com.google.android.libraries.navigation.internal.wj.b) aVar.v();
                    }
                }, ftVar.f38529a);
            }
        }, this.f38529a), new fq(), this.f38529a);
    }

    public final void e(com.google.android.libraries.navigation.internal.aeg.d dVar, boolean z6) {
        this.f38531c.put(dVar, Boolean.valueOf(z6));
        if (dVar != com.google.android.libraries.navigation.internal.aeg.d.NAVIGATION_INIT) {
            d();
        }
    }

    public final boolean f(com.google.android.libraries.navigation.internal.aeg.d dVar) {
        Boolean bool = (Boolean) this.f38531c.get(dVar);
        return bool == null || bool.booleanValue();
    }

    public final void g(com.google.android.libraries.navigation.internal.aeg.b bVar, int i7) {
        com.google.android.libraries.navigation.internal.aeg.a aVar = (com.google.android.libraries.navigation.internal.aeg.a) com.google.android.libraries.navigation.internal.aeg.f.f18034a.q();
        aVar.c(bVar);
        this.f38535i.a((com.google.android.libraries.navigation.internal.aeg.f) aVar.v(), new fs(this, bVar, i7), this.f38534h);
    }
}
