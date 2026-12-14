package com.google.android.libraries.navigation.internal.hl;

import androidx.tracing.Trace;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f25932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f25933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f25934c;

    public t(Runnable runnable, Executor executor, u uVar) {
        this.f25932a = runnable;
        this.f25933b = uVar;
        this.f25934c = executor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f25934c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.hl.s
            @Override // java.lang.Runnable
            public final void run() {
                t tVar = this.f25931a;
                final Runnable runnable = tVar.f25932a;
                final u uVar = tVar.f25933b;
                com.google.android.libraries.navigation.internal.nk.d dVarA = com.google.android.libraries.navigation.internal.nk.e.a(new com.google.android.libraries.navigation.internal.nk.c() { // from class: com.google.android.libraries.navigation.internal.hl.l
                    @Override // com.google.android.libraries.navigation.internal.nk.c
                    public final com.google.android.libraries.navigation.internal.wo.b a() {
                        int i7 = v.f25941k;
                        return com.google.android.libraries.navigation.internal.wo.b.a(com.google.android.libraries.navigation.internal.wo.b.c("Running post-startup task ", runnable.getClass()), com.google.android.libraries.navigation.internal.wo.b.f(" on ", uVar));
                    }
                });
                try {
                    runnable.run();
                    if (dVarA != null) {
                        Trace.endSection();
                    }
                } catch (Throwable th) {
                    if (dVarA != null) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        });
    }
}
