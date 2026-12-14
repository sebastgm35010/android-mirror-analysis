package com.google.android.libraries.navigation.environment;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ak f5778a;

    public final void a() {
        final ak akVar = this.f5778a;
        akVar.Q().execute(new Runnable() { // from class: com.google.android.libraries.navigation.environment.ap
            @Override // java.lang.Runnable
            public final void run() {
                ak akVar2 = akVar;
                com.google.android.libraries.navigation.internal.nm.e eVarBh = akVar2.bh();
                com.google.android.libraries.navigation.internal.yw.o oVar = (com.google.android.libraries.navigation.internal.yw.o) aw.a(akVar2, false).v();
                eVarBh.f29337a.c("ApplicationProcessCrashed").a(0L, 1L, com.google.android.libraries.navigation.internal.kq.ad.a(oVar));
                eVarBh.a();
                com.google.android.libraries.navigation.internal.nm.e.e(oVar);
            }
        });
    }
}
