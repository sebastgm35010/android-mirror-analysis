package com.google.android.apps.gmm.location.navigation;

/* JADX INFO: loaded from: classes3.dex */
public final class bo implements com.google.android.libraries.navigation.internal.dd.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f2576a;

    public bo(com.google.android.libraries.navigation.internal.gk.d dVar) {
        this.f2576a = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.dd.i
    public final void a(com.google.android.libraries.navigation.internal.di.n nVar) {
        com.google.android.libraries.navigation.internal.di.o oVarC = nVar.c();
        int i7 = this.f2576a.B().f16512g;
        int i8 = this.f2576a.B().f16513h * 60000;
        com.google.android.libraries.navigation.internal.yn.c cVar = new com.google.android.libraries.navigation.internal.yn.c(com.google.android.libraries.navigation.internal.yn.d.g(com.google.android.libraries.navigation.internal.yn.e.d(oVarC.f22704b, oVarC.f22705c)).h(Math.min(12, i7)));
        com.google.android.libraries.navigation.internal.yn.e eVar = new com.google.android.libraries.navigation.internal.yn.e(com.google.android.libraries.navigation.internal.yn.f.b(cVar.f40503d.j()));
        com.google.android.libraries.navigation.internal.adb.a aVar = new com.google.android.libraries.navigation.internal.adb.a(eVar.a(), eVar.b(), 0.5d * Math.max(cVar.a(0).a(cVar.a(2)), cVar.a(1).a(cVar.a(3))) * 6367000.0d);
        double d7 = aVar.f14928a;
        double d8 = aVar.f14929b;
        double d9 = aVar.f14930c;
        boolean zA = oVarC.A();
        nVar.f22693p = new com.google.android.libraries.navigation.internal.di.z(d7, d8, (float) d9, oVarC, i8, zA, zA ? oVarC.l() : 0L);
    }
}
