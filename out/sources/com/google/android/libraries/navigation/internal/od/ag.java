package com.google.android.libraries.navigation.internal.od;

import com.google.android.libraries.geo.mapcore.renderer.dt;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class ag implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29734a;

    public ag(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f29734a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        an anVar = (an) ((com.google.android.libraries.navigation.internal.ael.g) this.f29734a).f18183a;
        Object dtVar = anVar.g() ? (com.google.android.libraries.geo.mapcore.renderer.aj) anVar.c() : new dt();
        com.google.android.libraries.navigation.internal.ael.j.d(dtVar);
        return dtVar;
    }
}
