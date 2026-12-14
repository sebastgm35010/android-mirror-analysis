package com.google.android.libraries.navigation.internal.xv;

import com.google.android.libraries.navigation.internal.xt.af;
import com.google.android.libraries.navigation.internal.xt.w;
import com.google.android.libraries.navigation.internal.ze.bh;

/* JADX INFO: loaded from: classes4.dex */
final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f39409a;

    public c(w wVar) {
        this.f39409a = wVar;
    }

    @Override // com.google.android.libraries.navigation.internal.xv.a
    public final bh a(bh bhVar) {
        this.f39409a.a(bhVar);
        return bhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.ah, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f39409a.close();
    }

    public final String toString() {
        w wVar = this.f39409a;
        af afVar = wVar.f39395a;
        return "GMM SpanEndSignal: ".concat(String.valueOf((afVar == null && (afVar = wVar.f39396b) == null) ? "Already closed: ".concat(wVar.toString()) : afVar.b()));
    }
}
