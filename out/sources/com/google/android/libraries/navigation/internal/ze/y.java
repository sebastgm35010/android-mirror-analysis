package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class y extends aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ab f42409a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f42410c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ab abVar, s sVar, Executor executor) {
        super(abVar, executor);
        this.f42409a = abVar;
        this.f42410c = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final /* bridge */ /* synthetic */ Object a() throws Exception {
        s sVar = this.f42410c;
        bh bhVarA = sVar.a();
        com.google.android.libraries.navigation.internal.ya.ar.s(bhVarA, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", sVar);
        return bhVarA;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final String b() {
        return this.f42410c.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.aa
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        this.f42409a.aC((bh) obj);
    }
}
