package com.google.android.libraries.navigation.internal.hc;

import com.google.android.libraries.navigation.internal.aef.id;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements com.google.android.libraries.navigation.internal.gs.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gt.e f25791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25792b;

    public l(k kVar) {
        this.f25792b = kVar.f25788a;
        this.f25791a = new com.google.android.libraries.navigation.internal.gt.e(kVar.f25789b);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.gs.b a(Object obj, com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        return ((com.google.android.libraries.navigation.internal.gs.d) this.f25792b.a()).a((id) obj, this.f25791a, eVar, executor);
    }
}
