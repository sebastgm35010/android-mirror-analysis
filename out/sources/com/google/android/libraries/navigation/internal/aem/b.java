package com.google.android.libraries.navigation.internal.aem;

import com.google.android.libraries.navigation.internal.adn.i;
import com.google.android.libraries.navigation.internal.gs.g;
import com.google.android.libraries.navigation.internal.gt.e;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f18198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f18199b;

    public b(a aVar) {
        this.f18199b = aVar.f18195a;
        this.f18198a = new e(aVar.f18196b);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.gs.b a(Object obj, com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        return ((com.google.android.libraries.navigation.internal.gs.d) this.f18199b.a()).a((i) obj, this.f18198a, eVar, executor);
    }
}
