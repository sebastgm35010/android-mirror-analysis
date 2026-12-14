package com.google.android.libraries.navigation.internal.ix;

import e6.m;
import java.util.Date;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class g extends m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f26757a;

    public g(Executor executor, com.google.android.libraries.navigation.internal.aei.a aVar) {
        super(executor);
        this.f26757a = aVar;
    }

    private static long a(Date date) {
        if (date != null) {
            return TimeUnit.MILLISECONDS.toNanos(date.getTime());
        }
        return 0L;
    }

    public final void onRequestFinished(m mVar) {
        throw null;
    }
}
