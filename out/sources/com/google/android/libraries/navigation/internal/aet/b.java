package com.google.android.libraries.navigation.internal.aet;

import com.google.android.libraries.navigation.internal.aeu.av;
import com.google.android.libraries.navigation.internal.aeu.eo;
import com.google.android.libraries.navigation.internal.aeu.et;
import com.google.android.libraries.navigation.internal.aeu.r;
import com.google.android.libraries.navigation.internal.aeu.s;
import com.google.android.libraries.navigation.internal.aeu.t;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
final class b implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f18477b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f18479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final et f18480e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f18476a = (ScheduledExecutorService) eo.a(av.f18552c);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18478c = 4194304;

    public b(c cVar, Executor executor, int i7, et etVar) {
        this.f18479d = cVar;
        ar.r(executor, "executor");
        this.f18477b = executor;
        this.f18480e = etVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.s
    public final t a(SocketAddress socketAddress, r rVar, com.google.android.libraries.navigation.internal.aer.g gVar) {
        return new g((InetSocketAddress) socketAddress, rVar.f18858b, this.f18477b, this.f18480e);
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.s
    public final Collection b() {
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.s
    public final ScheduledExecutorService c() {
        return this.f18476a;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.s, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        eo.d(av.f18552c, this.f18476a);
    }
}
