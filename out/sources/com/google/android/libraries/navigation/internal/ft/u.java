package com.google.android.libraries.navigation.internal.ft;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24513a;

    public u(com.google.android.libraries.navigation.internal.aff.a aVar) {
        aVar.getClass();
        this.f24513a = aVar;
    }

    public final t a(c cVar) {
        Executor executor = (Executor) this.f24513a.a();
        executor.getClass();
        return new t(executor, cVar);
    }
}
