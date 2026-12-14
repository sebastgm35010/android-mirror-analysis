package com.google.android.libraries.navigation.internal.io;

import androidx.annotation.GuardedBy;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ag implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f26571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("queue")
    public final Deque f26572b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("queue")
    public boolean f26573c;

    public ag(Executor executor) {
        this.f26571a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.f26572b) {
            try {
                this.f26572b.add(com.google.android.libraries.navigation.internal.xw.f.b(runnable));
                if (this.f26573c) {
                    return;
                }
                this.f26573c = true;
                com.google.android.libraries.navigation.internal.xt.ah ahVarA = com.google.android.libraries.navigation.internal.xw.f.a();
                try {
                    this.f26571a.execute(new af(this));
                    ahVarA.close();
                } catch (Throwable th) {
                    try {
                        ahVarA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
