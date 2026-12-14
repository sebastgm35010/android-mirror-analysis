package com.google.android.libraries.navigation.internal.hc;

import com.google.android.libraries.navigation.internal.abb.nl;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ad implements com.google.android.libraries.navigation.internal.gs.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gt.e f25746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25747b;

    public ad(ac acVar) {
        this.f25747b = acVar.f25743a;
        this.f25746a = new com.google.android.libraries.navigation.internal.gt.e(acVar.f25744b);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.gs.b a(Object obj, com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        return ((com.google.android.libraries.navigation.internal.gs.d) this.f25747b.a()).a((nl) obj, this.f25746a, eVar, executor);
    }
}
