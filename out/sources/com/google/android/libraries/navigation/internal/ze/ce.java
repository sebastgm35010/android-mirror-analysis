package com.google.android.libraries.navigation.internal.ze;

/* JADX INFO: loaded from: classes4.dex */
final class ce extends bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cg f42358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f42359b;

    public ce(cg cgVar, s sVar) {
        this.f42358a = cgVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(sVar);
        this.f42359b = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final /* bridge */ /* synthetic */ Object a() throws Exception {
        s sVar = this.f42359b;
        bh bhVarA = sVar.a();
        com.google.android.libraries.navigation.internal.ya.ar.s(bhVarA, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", sVar);
        return bhVarA;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final String b() {
        return this.f42359b.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final void d(Throwable th) {
        this.f42358a.an(th);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final /* bridge */ /* synthetic */ void e(Object obj) {
        this.f42358a.aC((bh) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final boolean g() {
        return this.f42358a.isDone();
    }
}
