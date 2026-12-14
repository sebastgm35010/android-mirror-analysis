package com.google.android.libraries.navigation.internal.ln;

import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.kw.bl;

/* JADX INFO: loaded from: classes4.dex */
final class y extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.lw.r f28452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.lm.s f28453b;

    public y(com.google.android.libraries.navigation.internal.lw.r rVar, com.google.android.libraries.navigation.internal.lm.s sVar) {
        this.f28452a = rVar;
        this.f28453b = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ln.j
    public final void e(f fVar) {
        bl.a(fVar.f28439a, this.f28452a);
    }

    @Override // com.google.android.libraries.navigation.internal.ln.j
    public final void f() throws RemoteException {
        this.f28453b.g();
    }
}
