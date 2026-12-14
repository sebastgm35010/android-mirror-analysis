package com.google.android.libraries.navigation.internal.ye;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class ak extends ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f40256a = new ai();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f40257b = new aj();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicInteger f40258e = new AtomicInteger();

    @Override // com.google.android.libraries.navigation.internal.ye.ah
    public final void a() {
        this.f40258e.decrementAndGet();
    }
}
