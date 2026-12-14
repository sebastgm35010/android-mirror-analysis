package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public interface bl extends ScheduledExecutorService, bk {
    bj e(Runnable runnable, long j7, TimeUnit timeUnit);

    bj f(Callable callable, long j7, TimeUnit timeUnit);

    bj g(Runnable runnable, long j7, long j8, TimeUnit timeUnit);
}
