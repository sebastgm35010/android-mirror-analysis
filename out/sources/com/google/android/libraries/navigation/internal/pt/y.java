package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.geo.mapcore.api.model.bg;

/* JADX INFO: loaded from: classes4.dex */
abstract class y implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.a f32942a = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bg f32943b = new bg();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float[] f32944c = new float[8];

    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVarC = c(qVar);
        if (zVarC != null && com.google.android.libraries.navigation.internal.oj.j.n(qVar.f32910e, zVarC, this.f32943b, this.f32944c) && ad.a(qVar, fVar, zVar, bVar, this.f32942a)) {
            return b(this.f32942a, this.f32943b);
        }
        return 0.5f;
    }

    protected abstract float b(com.google.android.libraries.navigation.internal.pi.a aVar, bg bgVar);

    protected abstract com.google.android.libraries.geo.mapcore.api.model.z c(q qVar);
}
