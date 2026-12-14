package com.google.android.apps.gmm.location.navigation;

import com.google.android.libraries.navigation.internal.yc.fu;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final fu f2652g = fu.r("70.00.021", "70.00.100", "70.00.120", "70.00.200");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    bf f2656f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f2657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f2658i;

    public g(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.a aVar, k kVar) {
        super(bVar, aVar, kVar);
        this.f2653c = false;
        this.f2654d = false;
        this.f2657h = 0;
        this.f2655e = false;
        this.f2658i = -4611686018427387904L;
    }

    @Override // com.google.android.apps.gmm.location.navigation.a
    public final boolean c(com.google.android.libraries.navigation.internal.di.n nVar) {
        if (!b(nVar)) {
            return true;
        }
        com.google.android.libraries.navigation.internal.di.o oVarC = nVar.c();
        if (oVarC.k() - this.f2658i < 900) {
            return true;
        }
        boolean zC = super.c(nVar);
        if (!zC) {
            this.f2658i = oVarC.k();
        }
        return zC;
    }

    public final void e(bf bfVar) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        this.f2656f = bfVar;
    }
}
