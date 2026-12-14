package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class bx {
    public static boolean a(com.google.android.libraries.navigation.internal.ol.d dVar, com.google.android.libraries.navigation.internal.ol.d dVar2, int i7, float f7) {
        if (dVar2 == null || dVar == null) {
            return true;
        }
        if (dVar.equals(dVar2)) {
            return false;
        }
        float f8 = dVar.f30062k;
        float f9 = dVar2.f30062k;
        if (((int) (f8 + f8)) == ((int) (f9 + f9)) && Math.abs(f8 - f9) < 0.1f && Math.abs(com.google.android.libraries.navigation.internal.hp.l.e(dVar.f30064m - dVar2.f30064m)) < 3.0f && Math.abs(dVar.f30063l - dVar2.f30063l) < 1.0f) {
            float f10 = com.google.android.libraries.navigation.internal.oj.j.f(f8, i7, f7);
            if (dVar.f30061j.i(dVar2.f30061j) / (f10 * f10) < 0.010000001f) {
                com.google.android.libraries.navigation.internal.ol.e eVar = dVar.f30065n;
                com.google.android.libraries.navigation.internal.ol.e eVar2 = dVar2.f30065n;
                float f11 = eVar.f30069b - eVar2.f30069b;
                float f12 = eVar.f30070c - eVar2.f30070c;
                return (f11 * f11) + (f12 * f12) >= 0.010000001f;
            }
        }
        return true;
    }
}
