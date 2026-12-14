package com.google.android.libraries.navigation.internal.aca;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.gs.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gt.e f11218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f11219b;

    public f(e eVar) {
        this.f11219b = eVar.f11215a;
        this.f11218a = new com.google.android.libraries.navigation.internal.gt.e(eVar.f11216b);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.gs.b a(Object obj, com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        return ((com.google.android.libraries.navigation.internal.gs.d) this.f11219b.a()).a((d) obj, this.f11218a, eVar, executor);
    }
}
