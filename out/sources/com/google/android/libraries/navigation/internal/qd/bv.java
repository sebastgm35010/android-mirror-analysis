package com.google.android.libraries.navigation.internal.qd;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class bv implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33461i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f33462j;

    public bv(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6, com.google.android.libraries.navigation.internal.aff.a aVar7, com.google.android.libraries.navigation.internal.aff.a aVar8, com.google.android.libraries.navigation.internal.aff.a aVar9, com.google.android.libraries.navigation.internal.aff.a aVar10) {
        this.f33453a = aVar;
        this.f33454b = aVar2;
        this.f33455c = aVar3;
        this.f33456d = aVar4;
        this.f33457e = aVar5;
        this.f33458f = aVar6;
        this.f33459g = aVar7;
        this.f33460h = aVar8;
        this.f33461i = aVar9;
        this.f33462j = aVar10;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) this.f33453a.a();
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) this.f33454b.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(this.f33455c);
        bu buVar = (bu) this.f33456d.a();
        com.google.android.libraries.navigation.internal.ne.a aVar = (com.google.android.libraries.navigation.internal.ne.a) this.f33457e.a();
        bt btVar = (bt) this.f33458f.a();
        com.google.android.libraries.navigation.internal.qj.a aVar2 = (com.google.android.libraries.navigation.internal.qj.a) this.f33459g.a();
        final com.google.android.libraries.geo.mapcore.internal.store.diskcache.k kVar = new com.google.android.libraries.geo.mapcore.internal.store.diskcache.k(context, (com.google.android.libraries.navigation.internal.hp.i) this.f33462j.a(), buVar, (com.google.android.libraries.geo.mapcore.api.model.ba) this.f33460h.a(), bVar, aVar2, aVarC, ((com.google.android.libraries.navigation.internal.mz.b) this.f33461i).a(), new com.google.android.libraries.geo.mapcore.internal.store.diskcache.c(), aVar, btVar);
        kVar.f4247d.a(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.store.diskcache.i
            @Override // java.lang.Runnable
            public final void run() {
                k kVar2 = kVar;
                k.j(kVar2.f(true), false);
                k.j(kVar2.f(false), false);
                k.j(new File(kVar2.f4245b.getFilesDir(), "gst"), true);
            }
        });
        return kVar;
    }
}
