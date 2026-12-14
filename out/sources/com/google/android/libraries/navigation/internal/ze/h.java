package com.google.android.libraries.navigation.internal.ze;

/* JADX INFO: loaded from: classes4.dex */
final class h extends j {
    public h(bh bhVar, t tVar) {
        super(bhVar, tVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.j
    public final /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) throws Exception {
        t tVar = (t) obj;
        bh bhVarA = tVar.a(obj2);
        com.google.android.libraries.navigation.internal.ya.ar.s(bhVarA, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", tVar);
        return bhVarA;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.j
    public final /* synthetic */ void g(Object obj) {
        aC((bh) obj);
    }
}
