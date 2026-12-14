package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class af {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final bg f42287c = new bg(af.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ae f42288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f42289b;

    public static void a(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e7) {
            f42287c.a().logp(Level.SEVERE, "com.google.common.util.concurrent.ExecutionList", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e7);
        }
    }
}
