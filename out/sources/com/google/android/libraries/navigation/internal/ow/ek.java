package com.google.android.libraries.navigation.internal.ow;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes4.dex */
final class ek implements com.google.android.libraries.navigation.internal.oj.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.geo.mapcore.renderer.bg f30696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.pm.e f30697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ fi f30698c;

    public ek(fi fiVar, com.google.android.libraries.geo.mapcore.renderer.bg bgVar, com.google.android.libraries.navigation.internal.pm.e eVar) {
        this.f30696a = bgVar;
        this.f30697b = eVar;
        this.f30698c = fiVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final int a() {
        return this.f30696a.a().getHeight();
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final int b() {
        return this.f30696a.a().getWidth();
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final com.google.android.libraries.navigation.internal.oj.t c() {
        return new com.google.android.libraries.navigation.internal.oj.t(this.f30698c.f30735c);
    }

    @Override // com.google.android.libraries.navigation.internal.oj.b
    public final void d(com.google.android.libraries.navigation.internal.ol.d dVar, int i7, TimeInterpolator timeInterpolator) {
        com.google.android.libraries.navigation.internal.oj.t tVar = this.f30698c.f30735c;
        tVar.f5173i = false;
        tVar.z(dVar);
        fi fiVar = this.f30698c;
        fiVar.f30735c.f5173i = true;
        fiVar.I(true);
        com.google.android.libraries.navigation.internal.pm.e eVar = this.f30697b;
        if (eVar.f32141d) {
            eVar.p(eVar.f32140c.a());
        }
        this.f30698c.f30737e.c(dVar, 0, null);
    }
}
