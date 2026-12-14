package com.google.android.libraries.navigation.internal.hd;

import com.google.android.libraries.navigation.internal.gs.g;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gt.e f25822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f25823b;

    public c(b bVar) {
        this.f25823b = bVar.f25819a;
        this.f25822a = new com.google.android.libraries.navigation.internal.gt.e(bVar.f25820b);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.g
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.gs.b a(Object obj, com.google.android.libraries.navigation.internal.gs.e eVar, Executor executor) {
        return ((com.google.android.libraries.navigation.internal.gs.d) this.f25823b.a()).a((com.google.android.libraries.navigation.internal.gv.d) obj, this.f25822a, eVar, executor);
    }
}
