package com.google.android.libraries.navigation.internal.io;

import com.google.android.libraries.navigation.internal.ze.bx;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ae implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f26569a;

    public ae(Executor executor) {
        this.f26569a = new bx(executor);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Runnable runnableB = com.google.android.libraries.navigation.internal.xw.f.b(runnable);
        com.google.android.libraries.navigation.internal.xt.ah ahVarA = com.google.android.libraries.navigation.internal.xw.f.a();
        try {
            this.f26569a.execute(runnableB);
            ahVarA.close();
        } catch (Throwable th) {
            try {
                ahVarA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
