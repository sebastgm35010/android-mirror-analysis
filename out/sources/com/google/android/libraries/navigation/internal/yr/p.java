package com.google.android.libraries.navigation.internal.yr;

import com.google.android.libraries.navigation.internal.ze.ca;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ScheduledExecutorService f40636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadFactory f40637b;

    static {
        ca caVar = new ca();
        caVar.f42353a = "RetryingFuture-Timer-%d";
        caVar.b();
        ThreadFactory threadFactoryA = ca.a(caVar);
        f40637b = threadFactoryA;
        f40636a = Executors.newSingleThreadScheduledExecutor(threadFactoryA);
    }
}
