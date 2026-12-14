package com.google.android.libraries.navigation.internal.ro;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class di implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dv f34485a;

    public di(dv dvVar) {
        this.f34485a = dvVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            this.f34485a.e();
            return;
        }
        final dv dvVar = this.f34485a;
        dvVar.f34501b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.df
            @Override // java.lang.Runnable
            public final void run() {
                final dv dvVar2 = dvVar;
                Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.de
                    @Override // java.lang.Runnable
                    public final void run() {
                        dv dvVar3 = dvVar2;
                        if (dvVar3.f34518s != null) {
                            dvVar3.f34518s = null;
                            dvVar3.f();
                        }
                    }
                };
                dvVar2.f34518s = runnable;
                dvVar2.f34501b.schedule(runnable, ((com.google.android.libraries.navigation.internal.rp.i) dvVar2.f34510k.f34679l).f34693e, TimeUnit.MILLISECONDS);
            }
        });
    }
}
