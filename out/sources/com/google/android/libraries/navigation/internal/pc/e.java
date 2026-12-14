package com.google.android.libraries.navigation.internal.pc;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f31165i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f31157a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.np.m f31158b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ph.c f31159c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nx.c f31160d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ov.j f31161e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31162f = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acg.an f31166j = com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_TRAFFIC_V2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f31163g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f31164h = null;

    public e(a aVar) {
        this.f31165i = aVar;
    }

    public final com.google.android.libraries.navigation.internal.nx.b a() {
        Context context = this.f31157a;
        com.google.android.libraries.navigation.internal.ya.ar.r(context, "Activity context must be set");
        com.google.android.libraries.navigation.internal.np.m mVar = this.f31158b;
        com.google.android.libraries.navigation.internal.ya.ar.r(mVar, "MapConfig must be set");
        com.google.android.libraries.navigation.internal.ph.c cVar = this.f31159c;
        com.google.android.libraries.navigation.internal.ya.ar.r(cVar, "Theme type must be set");
        com.google.android.libraries.navigation.internal.ya.an anVarH = com.google.android.libraries.navigation.internal.ya.an.h(null);
        com.google.android.libraries.navigation.internal.ya.an anVarH2 = com.google.android.libraries.navigation.internal.ya.an.h(this.f31160d);
        com.google.android.libraries.navigation.internal.ya.an anVarH3 = com.google.android.libraries.navigation.internal.ya.an.h(this.f31161e);
        com.google.android.libraries.navigation.internal.ya.an anVarH4 = com.google.android.libraries.navigation.internal.ya.an.h(null);
        Boolean boolValueOf = Boolean.valueOf(this.f31162f);
        com.google.android.libraries.navigation.internal.ke.a aVar = com.google.android.libraries.navigation.internal.ke.a.PRIMARY_MAP;
        com.google.android.libraries.navigation.internal.ya.an anVarH5 = com.google.android.libraries.navigation.internal.ya.an.h(this.f31163g);
        com.google.android.libraries.navigation.internal.ya.an anVarH6 = com.google.android.libraries.navigation.internal.ya.an.h(this.f31164h);
        com.google.android.libraries.navigation.internal.np.u uVar = new com.google.android.libraries.navigation.internal.np.u();
        return this.f31165i.a(context, mVar, cVar, anVarH, anVarH2, anVarH3, anVarH4, boolValueOf, aVar, this.f31166j, anVarH5, anVarH6, uVar).a();
    }
}
