package com.google.android.libraries.navigation.internal.pc;

import com.google.android.libraries.geo.mapcore.renderer.dt;

/* JADX INFO: loaded from: classes4.dex */
public final class am implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f31073a;

    public am(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f31073a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.ya.an anVar = (com.google.android.libraries.navigation.internal.ya.an) ((com.google.android.libraries.navigation.internal.ael.g) this.f31073a).f18183a;
        Object dtVar = anVar.g() ? (com.google.android.libraries.geo.mapcore.renderer.aj) anVar.c() : new dt();
        com.google.android.libraries.navigation.internal.ael.j.d(dtVar);
        return dtVar;
    }
}
