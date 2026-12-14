package com.google.android.libraries.navigation.internal.aad;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class ag implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f6071b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6072c;

    public ag(String str, int i7) {
        this.f6070a = str;
        this.f6072c = i7;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f6070a + "-" + this.f6071b.incrementAndGet());
        thread.setPriority(this.f6072c);
        return thread;
    }
}
