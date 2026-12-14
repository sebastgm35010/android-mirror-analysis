package com.google.android.libraries.navigation.internal.ut;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f37777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f37778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f37779c = false;

    public c(Object obj, Executor executor) {
        this.f37777a = obj;
        this.f37778b = executor;
    }

    public final synchronized void a() {
        this.f37779c = true;
    }
}
