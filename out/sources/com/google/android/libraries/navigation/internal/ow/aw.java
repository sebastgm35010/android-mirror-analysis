package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.geo.mapcore.internal.vector.gl.GeometryUtil;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class aw implements gr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f30350a = Float.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f30351b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f30352c = -3.4028235E38f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f30353d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ az f30354e;

    protected aw(az azVar) {
        this.f30354e = azVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gr
    public final float a() {
        return this.f30353d;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gr
    public final com.google.android.libraries.geo.mapcore.api.model.z b() {
        return new com.google.android.libraries.geo.mapcore.api.model.z(Math.round(this.f30350a), Math.round(this.f30351b));
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gr
    public final com.google.android.libraries.geo.mapcore.renderer.fb c(List list, boolean z6, float[] fArr, float[] fArr2, float[] fArr3, float f7, GeometryUtil geometryUtil, com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.p pVar, com.google.android.libraries.geo.mapcore.internal.vector.gl.v vVar) {
        float f8 = this.f30350a;
        float f9 = this.f30351b;
        az azVar = this.f30354e;
        return com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.u.c(list, f8, f9, azVar.f30376t, azVar.f30369m, z6, fArr, fArr2, fArr3, f7, vVar, geometryUtil, pVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ow.gr
    public final void d(com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.s sVar) {
        float[] fArr;
        Iterator it = sVar.f4187b.iterator();
        while (it.hasNext()) {
            float[] fArr2 = ((com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.t) it.next()).f4194c;
            int length = fArr2.length;
            if (length == 0 || (length & 1) != 0) {
                fArr = new float[]{0.0f, 0.0f, 0.0f};
            } else {
                float fMin = Float.MAX_VALUE;
                float fMax = -3.4028235E38f;
                float fMin2 = Float.MAX_VALUE;
                for (int i7 = 0; i7 < fArr2.length; i7 += 2) {
                    float f7 = fArr2[i7];
                    fMin = Math.min(f7, fMin);
                    fMax = Math.max(f7, fMax);
                    fMin2 = Math.min(fArr2[i7 + 1], fMin2);
                }
                fArr = new float[]{fMin, fMax, fMin2};
            }
            float fMin3 = Math.min(fArr[0], this.f30350a);
            this.f30350a = fMin3;
            float fMax2 = Math.max(fArr[1], this.f30352c);
            this.f30352c = fMax2;
            this.f30351b = Math.min(fArr[2], this.f30351b);
            this.f30353d = fMax2 - fMin3;
        }
    }
}
