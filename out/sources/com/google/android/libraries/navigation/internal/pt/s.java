package com.google.android.libraries.navigation.internal.pt;

import android.graphics.Rect;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ae f32915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.a f32916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.a f32917c;

    public s() {
        ae aeVar = new ae();
        this.f32916b = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);
        this.f32917c = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);
        this.f32915a = aeVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        com.google.android.libraries.navigation.internal.oj.k kVar = qVar.f32910e.f30015b;
        if (kVar == null || !ad.a(qVar, fVar, zVar, bVar, this.f32917c)) {
            return 0.5f;
        }
        com.google.android.libraries.navigation.internal.pi.a aVar = this.f32916b;
        Rect rectB = kVar.b();
        aVar.e(rectB.left, rectB.top, rectB.right, rectB.bottom);
        float fA = 1.0f - ae.a(this.f32916b, this.f32917c);
        er erVarD = kVar.d();
        int size = erVarD.size();
        for (int i7 = 0; i7 < size; i7++) {
            fA += ae.a((com.google.android.libraries.navigation.internal.pi.a) erVarD.get(i7), this.f32917c);
        }
        return Math.min(fA, 1.0f);
    }
}
