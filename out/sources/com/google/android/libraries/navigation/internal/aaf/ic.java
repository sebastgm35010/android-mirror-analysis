package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
final class ic extends com.google.android.libraries.navigation.internal.nm.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ExecutorService f6972i;

    public ic(Context context, com.google.android.libraries.navigation.internal.mb.b bVar, ExecutorService executorService, com.google.android.libraries.navigation.internal.kq.k kVar) {
        super(context, bVar, executorService, kVar);
        this.f6972i = executorService;
        com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().D();
    }

    @Override // com.google.android.libraries.navigation.internal.nm.e
    public final void a() {
        final Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.ia
            @Override // java.lang.Runnable
            public final void run() {
                this.f6969a.f();
            }
        };
        com.google.android.libraries.navigation.internal.lw.o oVarA = hw.a();
        if (oVarA != null) {
            oVarA.h(new com.google.android.libraries.navigation.internal.lw.m() { // from class: com.google.android.libraries.navigation.internal.aaf.ib
                @Override // com.google.android.libraries.navigation.internal.lw.m
                public final void a(Object obj) {
                    if (!((com.google.android.libraries.navigation.internal.lx.o) obj).a()) {
                        com.google.android.libraries.navigation.internal.aad.p.f("MonitoringLogger", 4);
                        return;
                    }
                    Runnable runnable2 = runnable;
                    ic icVar = this.f6970a;
                    com.google.android.libraries.navigation.internal.aad.p.f("MonitoringLogger", 4);
                    icVar.f6972i.execute(runnable2);
                }
            });
        }
    }

    final /* synthetic */ void f() {
        super.a();
    }
}
