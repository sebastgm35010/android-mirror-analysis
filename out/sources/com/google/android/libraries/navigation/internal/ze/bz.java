package com.google.android.libraries.navigation.internal.ze;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
final class bz implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ThreadFactory f42346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f42347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AtomicLong f42348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Boolean f42349d;

    public bz(ThreadFactory threadFactory, String str, AtomicLong atomicLong, Boolean bool) {
        this.f42346a = threadFactory;
        this.f42347b = str;
        this.f42348c = atomicLong;
        this.f42349d = bool;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f42346a.newThread(runnable);
        Objects.requireNonNull(threadNewThread);
        String str = this.f42347b;
        if (str != null) {
            AtomicLong atomicLong = this.f42348c;
            Objects.requireNonNull(atomicLong);
            threadNewThread.setName(String.format(Locale.ROOT, str, Long.valueOf(atomicLong.getAndIncrement())));
        }
        if (this.f42349d != null) {
            threadNewThread.setDaemon(true);
        }
        return threadNewThread;
    }
}
