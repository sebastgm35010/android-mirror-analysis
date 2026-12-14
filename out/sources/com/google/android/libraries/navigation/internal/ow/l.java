package com.google.android.libraries.navigation.internal.ow;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes4.dex */
final class l implements com.google.android.libraries.navigation.internal.oj.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f30898a;

    public l(m mVar) {
        this.f30898a = mVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final int a() {
        return this.f30898a.f30901b.getHeight();
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final int b() {
        return this.f30898a.f30901b.getWidth();
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final com.google.android.libraries.navigation.internal.oj.t c() {
        com.google.android.libraries.navigation.internal.oj.t tVar = new com.google.android.libraries.navigation.internal.oj.t(this.f30898a.f30902c);
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a(tVar.u());
        if (this.f30898a.f30900a.h(aVar)) {
            tVar.z(aVar.a());
        }
        return tVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final void d(com.google.android.libraries.navigation.internal.ol.d dVar, int i7, TimeInterpolator timeInterpolator) {
        this.f30898a.f30900a.c(dVar, i7, timeInterpolator);
    }
}
