package com.google.android.libraries.navigation.internal.ro;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class bl implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bo f34323a;

    public bl(bo boVar) {
        this.f34323a = boVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        bo boVar = this.f34323a;
        int i7 = boVar.f34345q;
        if (i7 == 0 || boVar.f34346r == 0) {
            return null;
        }
        return new com.google.android.libraries.navigation.internal.rq.a(i7);
    }
}
