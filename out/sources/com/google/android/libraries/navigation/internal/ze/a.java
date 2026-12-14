package com.google.android.libraries.navigation.internal.ze;

/* JADX INFO: loaded from: classes4.dex */
final class a extends c {
    public a(bh bhVar, Class cls, t tVar) {
        super(bhVar, cls, tVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.c
    public final /* bridge */ /* synthetic */ Object f(Object obj, Throwable th) throws Exception {
        t tVar = (t) obj;
        bh bhVarA = tVar.a(th);
        com.google.android.libraries.navigation.internal.ya.ar.s(bhVarA, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", tVar);
        return bhVarA;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.c
    public final /* synthetic */ void g(Object obj) {
        aC((bh) obj);
    }
}
