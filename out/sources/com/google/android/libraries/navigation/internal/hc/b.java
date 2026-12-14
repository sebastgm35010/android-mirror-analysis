package com.google.android.libraries.navigation.internal.hc;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.libraries.navigation.internal.gs.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gt.e f25775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25776b;

    public b(a aVar) {
        this.f25776b = aVar.f25739a;
        this.f25775a = new com.google.android.libraries.navigation.internal.gt.e(aVar.f25740b);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.gs.b a(Object obj, com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        return ((com.google.android.libraries.navigation.internal.gs.d) this.f25776b.a()).a((com.google.android.libraries.navigation.internal.aeg.f) obj, this.f25775a, eVar, executor);
    }
}
