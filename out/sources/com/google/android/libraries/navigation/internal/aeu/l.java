package com.google.android.libraries.navigation.internal.aeu;

import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
final class l implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f18850a;

    public l(s sVar, Executor executor) {
        this.f18850a = sVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(executor, "appExecutor");
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.s
    public final t a(SocketAddress socketAddress, r rVar, com.google.android.libraries.navigation.internal.aer.g gVar) {
        return new k(this.f18850a.a(socketAddress, rVar, gVar), rVar.f18857a);
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.s
    public final Collection b() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.s
    public final ScheduledExecutorService c() {
        return this.f18850a.c();
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f18850a.close();
    }
}
