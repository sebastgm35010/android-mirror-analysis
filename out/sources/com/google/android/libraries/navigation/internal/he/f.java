package com.google.android.libraries.navigation.internal.he;

import com.google.android.libraries.navigation.internal.abb.sf;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.gs.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gt.e f25838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25839b;

    public f(e eVar) {
        this.f25839b = eVar.f25835a;
        this.f25838a = new com.google.android.libraries.navigation.internal.gt.e(eVar.f25836b);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.gs.b a(Object obj, com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        return ((com.google.android.libraries.navigation.internal.gs.d) this.f25839b.a()).a((sf) obj, this.f25838a, eVar, executor);
    }
}
