package com.google.android.libraries.navigation.internal.hc;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class y implements com.google.android.libraries.navigation.internal.gs.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gt.e f25815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25816b;

    public y(x xVar) {
        this.f25816b = xVar.f25812a;
        this.f25815a = new com.google.android.libraries.navigation.internal.gt.e(xVar.f25813b);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.gs.b a(Object obj, com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        return ((com.google.android.libraries.navigation.internal.gs.d) this.f25816b.a()).a((com.google.android.libraries.navigation.internal.acg.aj) obj, this.f25815a, eVar, executor);
    }
}
