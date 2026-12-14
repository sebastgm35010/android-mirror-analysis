package com.google.android.apps.gmm.location.navigation;

import com.google.android.libraries.navigation.internal.yc.fv;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class az implements com.google.android.libraries.navigation.internal.dd.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f2550a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f2551g = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.location.navigation.az");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f2552p = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f2553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final au f2554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f2555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List f2557f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ay f2558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ax f2559i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final aw f2560j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final av f2561k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f2562l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f2563m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f2564n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List f2565o;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        timeUnit.toMillis(30L);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        timeUnit2.toMillis(2L);
        f2550a = timeUnit2.toMillis(1L);
        timeUnit.toMillis(10L);
        timeUnit.toMillis(30L);
    }

    public az(com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.kc.a aVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        ay ayVar = new ay(this);
        this.f2558h = ayVar;
        ax axVar = new ax(this);
        this.f2559i = axVar;
        aw awVar = new aw(this);
        this.f2560j = awVar;
        av avVar = new av(this);
        this.f2561k = avVar;
        this.f2562l = new ArrayList();
        this.f2563m = new ArrayList();
        this.f2564n = new ArrayList();
        this.f2565o = new ArrayList();
        new ArrayList();
        new ArrayList();
        this.f2555d = false;
        new ArrayList();
        this.f2556e = 25.0f;
        this.f2557f = new ArrayList();
        this.f2553b = bVar;
        com.google.android.libraries.navigation.internal.aef.br brVar = dVar.B().f16510e;
        brVar = brVar == null ? com.google.android.libraries.navigation.internal.aef.br.f16495a : brVar;
        boolean z6 = brVar.f16497b;
        com.google.android.libraries.navigation.internal.aef.br brVar2 = dVar.B().f16510e;
        int i7 = (brVar2 == null ? com.google.android.libraries.navigation.internal.aef.br.f16495a : brVar2).f16503h;
        float f7 = brVar.f16498c;
        if (f7 != 0.0f) {
            this.f2556e = f7;
        }
        fv fvVar = new fv();
        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
        fvVar.b(com.google.android.libraries.navigation.internal.oz.a.class, new bd(com.google.android.libraries.navigation.internal.oz.a.class, ayVar, apVar));
        eVar.c(ayVar, fvVar.a());
        fv fvVar2 = new fv();
        fvVar2.b(com.google.android.libraries.navigation.internal.p002do.ai.class, new bc(com.google.android.libraries.navigation.internal.p002do.ai.class, axVar, apVar));
        eVar.c(axVar, fvVar2.a());
        fv fvVar3 = new fv();
        fvVar3.b(com.google.android.libraries.navigation.internal.dh.h.class, new bb(com.google.android.libraries.navigation.internal.dh.h.class, awVar, apVar));
        eVar.c(awVar, fvVar3.a());
        fv fvVar4 = new fv();
        fvVar4.b(com.google.android.libraries.navigation.internal.o.c.class, new ba(0, com.google.android.libraries.navigation.internal.o.c.class, avVar, apVar));
        fvVar4.b(com.google.android.libraries.navigation.internal.eb.c.class, new ba(1, com.google.android.libraries.navigation.internal.eb.c.class, avVar, apVar));
        eVar.c(avVar, fvVar4.a());
        this.f2554c = new au(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.dd.i
    public final void a(com.google.android.libraries.navigation.internal.di.n nVar) {
        nVar.c();
    }
}
