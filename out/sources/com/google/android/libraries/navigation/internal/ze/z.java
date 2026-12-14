package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class z extends aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ab f42411a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Callable f42412c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(ab abVar, Callable callable, Executor executor) {
        super(abVar, executor);
        this.f42411a = abVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(callable);
        this.f42412c = callable;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final Object a() throws Exception {
        return this.f42412c.call();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final String b() {
        return this.f42412c.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.aa
    public final void c(Object obj) {
        this.f42411a.d(obj);
    }
}
