package com.google.android.libraries.navigation.internal.hc;

import com.google.android.libraries.navigation.internal.abb.oz;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class al implements com.google.android.libraries.navigation.internal.gs.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gt.e f25762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25763b;

    public al(ak akVar) {
        this.f25763b = akVar.f25759a;
        this.f25762a = new com.google.android.libraries.navigation.internal.gt.e(akVar.f25760b);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.gs.b a(Object obj, com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        return ((com.google.android.libraries.navigation.internal.gs.d) this.f25763b.a()).a((oz) obj, this.f25762a, eVar, executor);
    }
}
