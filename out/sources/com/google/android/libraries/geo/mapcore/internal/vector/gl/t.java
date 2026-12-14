package com.google.android.libraries.geo.mapcore.internal.vector.gl;

import com.google.android.libraries.geo.mapcore.api.model.z;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f4411a = new q();

    public static void a(com.google.android.libraries.navigation.internal.oj.t tVar, z zVar, z zVar2, float f7, boolean z6, boolean z7, float[] fArr) {
        s sVar = (s) f4411a.get();
        z zVar3 = sVar.f4406a;
        z zVar4 = sVar.f4407b;
        z zVar5 = sVar.f4408c;
        z zVar6 = sVar.f4409d;
        boolean zQ = com.google.android.libraries.navigation.internal.oj.j.q(tVar, tVar.q() / 2.0f, tVar.p() / 2.0f, zVar5, sVar.f4410e);
        tVar.y(zVar3);
        if (!zQ) {
            zVar5.U(zVar3);
        }
        z.N(zVar, zVar5, zVar4);
        z.N(zVar5, zVar3, zVar6);
        if (z7) {
            z.F(zVar4, new z((zVar3.f3783a <= 0 || zVar4.f3783a >= 268435456) ? -1073741824 : 1073741824, 0), zVar4);
        }
        if (z6) {
            zVar4.O(zVar4);
        }
        zVar4.Q(zVar6);
        if (zVar2 != null) {
            z.F(zVar4, zVar2, zVar4);
        }
        float fJ = tVar.j();
        fArr[0] = zVar4.f3783a * fJ;
        fArr[1] = zVar4.f3784b * fJ;
        fArr[2] = zVar4.f3785c * fJ;
        fArr[3] = fJ * f7;
    }
}
