package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class ae {
    public static final float a(com.google.android.libraries.navigation.internal.pi.a aVar, com.google.android.libraries.navigation.internal.pi.a aVar2) {
        if (aVar.g(aVar2)) {
            float f7 = aVar.f31899a;
            float f8 = aVar2.f31899a;
            if (f7 <= f8 && aVar.f31900b <= aVar2.f31900b && aVar.f31901c >= aVar2.f31901c && aVar.f31902d >= aVar2.f31902d) {
                return 1.0f;
            }
            float fMax = Math.max(f8, f7);
            float fMin = Math.min(aVar2.f31901c, aVar.f31901c);
            float f9 = fMin - fMax;
            float fMin2 = Math.min(aVar2.f31902d, aVar.f31902d) - Math.max(aVar2.f31900b, aVar.f31900b);
            if (f9 >= 0.0f && fMin2 >= 0.0f) {
                return (fMin2 * f9) / (aVar2.a() * aVar2.b());
            }
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean b(com.google.android.libraries.navigation.internal.ny.f fVar, q qVar, o oVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, p pVar) {
        com.google.android.libraries.navigation.internal.ny.j jVarA;
        er erVar = qVar.f32912g;
        int size = erVar.size();
        com.google.android.libraries.navigation.internal.ace.b bVar = null;
        float f7 = 0.0f;
        for (int i7 = 0; i7 < size; i7++) {
            com.google.android.libraries.navigation.internal.ace.b bVar2 = (com.google.android.libraries.navigation.internal.ace.b) erVar.get(i7);
            float fA = oVar.a(fVar, qVar, zVar, bVar2);
            if (fA > f7) {
                bVar = bVar2;
            }
            if (fA > f7) {
                f7 = fA;
            }
        }
        if (f7 <= 0.0f || bVar == null || (jVarA = qVar.f32914i.a(qVar.f32913h, fVar, zVar, bVar)) == null) {
            return false;
        }
        com.google.android.libraries.navigation.internal.ny.d dVar = (com.google.android.libraries.navigation.internal.ny.d) jVarA;
        qVar.f32911f.b(qVar.f32906a, new com.google.android.libraries.navigation.internal.pi.a(dVar.f29691a, dVar.f29692b, dVar.f29693c, dVar.f29694d));
        pVar.a(zVar);
        pVar.f32905b = bVar;
        return true;
    }
}
