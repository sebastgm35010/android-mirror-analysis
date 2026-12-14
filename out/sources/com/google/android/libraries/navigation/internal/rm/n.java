package com.google.android.libraries.navigation.internal.rm;

import com.google.android.libraries.navigation.internal.bs.af;

/* JADX INFO: loaded from: classes4.dex */
final class n implements com.google.android.libraries.navigation.internal.uu.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.uu.h f34195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.uv.b f34196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ o f34197c;

    public n(o oVar, com.google.android.libraries.navigation.internal.uu.h hVar, com.google.android.libraries.navigation.internal.uv.b bVar) {
        this.f34195a = hVar;
        this.f34196b = bVar;
        this.f34197c = oVar;
    }

    @Override // com.google.android.libraries.navigation.internal.uu.f
    public final void a(com.google.android.libraries.navigation.internal.uu.c cVar) {
        this.f34196b.d(cVar);
    }

    @Override // com.google.android.libraries.navigation.internal.uu.f
    public final void b(af afVar) {
        synchronized (this.f34197c) {
            o oVar = this.f34197c;
            oVar.f(com.google.android.libraries.navigation.internal.rl.e.b(afVar, oVar.f34198a), this.f34195a);
        }
        this.f34196b.d(com.google.android.libraries.navigation.internal.uu.c.OK);
    }
}
