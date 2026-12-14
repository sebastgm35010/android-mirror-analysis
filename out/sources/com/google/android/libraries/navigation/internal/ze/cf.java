package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class cf extends bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cg f42360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Callable f42361b;

    public cf(cg cgVar, Callable callable) {
        this.f42360a = cgVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(callable);
        this.f42361b = callable;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final Object a() throws Exception {
        return this.f42361b.call();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final String b() {
        return this.f42361b.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final void d(Throwable th) {
        this.f42360a.an(th);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final void e(Object obj) {
        this.f42360a.d(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final boolean g() {
        return this.f42360a.isDone();
    }
}
