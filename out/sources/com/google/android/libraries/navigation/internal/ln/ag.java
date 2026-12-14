package com.google.android.libraries.navigation.internal.ln;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
final class ag extends com.google.android.libraries.navigation.internal.lm.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f28416a;

    public ag(w wVar) {
        this.f28416a = wVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lm.s
    public final void e(com.google.android.libraries.navigation.internal.lm.v vVar) throws RemoteException {
        this.f28416a.b().b(new ae(vVar));
    }

    @Override // com.google.android.libraries.navigation.internal.lm.s
    public final void f(com.google.android.libraries.navigation.internal.lm.ab abVar) throws RemoteException {
        this.f28416a.b().b(new ad(abVar));
    }

    @Override // com.google.android.libraries.navigation.internal.lm.s
    public final void g() {
        this.f28416a.b().b(new af(this));
    }
}
