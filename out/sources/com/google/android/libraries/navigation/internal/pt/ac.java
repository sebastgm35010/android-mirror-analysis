package com.google.android.libraries.navigation.internal.pt;

import android.graphics.Rect;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class ac implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bg f32790a = new bg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f32791b = new float[8];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.a f32792c = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        com.google.android.libraries.navigation.internal.oj.t tVar = qVar.f32910e;
        com.google.android.libraries.navigation.internal.oj.k kVar = tVar.f30015b;
        if (kVar == null || !com.google.android.libraries.navigation.internal.oj.j.n(tVar, zVar, this.f32790a, this.f32791b)) {
            return 0.5f;
        }
        com.google.android.libraries.navigation.internal.pi.a aVar = this.f32792c;
        Rect rectB = kVar.b();
        aVar.e(rectB.left, rectB.top, rectB.right, rectB.bottom);
        if (!this.f32792c.f(this.f32790a)) {
            return 1.0f;
        }
        er erVarD = kVar.d();
        int size = erVarD.size();
        int i7 = 0;
        while (i7 < size) {
            boolean zF = ((com.google.android.libraries.navigation.internal.pi.a) erVarD.get(i7)).f(this.f32790a);
            i7++;
            if (zF) {
                return 1.0f;
            }
        }
        return 0.0f;
    }
}
