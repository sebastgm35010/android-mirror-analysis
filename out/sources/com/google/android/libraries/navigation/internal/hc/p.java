package com.google.android.libraries.navigation.internal.hc;

import com.google.android.libraries.navigation.internal.abb.kr;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements com.google.android.libraries.navigation.internal.gs.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gt.e f25799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25800b;

    public p(o oVar) {
        this.f25800b = oVar.f25796a;
        this.f25799a = new com.google.android.libraries.navigation.internal.gt.e(oVar.f25797b);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.gs.b a(Object obj, com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        return ((com.google.android.libraries.navigation.internal.gs.d) this.f25800b.a()).a((kr) obj, this.f25799a, eVar, executor);
    }
}
