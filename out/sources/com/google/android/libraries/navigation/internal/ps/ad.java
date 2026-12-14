package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.ed;

/* JADX INFO: loaded from: classes4.dex */
public final class ad {
    public static float a(bx bxVar) {
        int i7;
        com.google.android.libraries.navigation.internal.pb.d dVar = bxVar.f32588d;
        float f7 = 0.0f;
        if (dVar != null && (i7 = dVar.f31052c) != Integer.MIN_VALUE) {
            if (i7 > 0) {
                f7 = 3.0f;
            } else if (i7 < 0) {
                f7 = -3.0f;
            }
        }
        return f7 * ((float) bxVar.d().f3650a.e());
    }

    public static void b(ed edVar, c cVar) {
        float f7;
        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.W;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
        edVar.h(bhVarS);
        if (edVar.A.n(bhVarS.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            edVar.h(bhVarS2);
            Object objK = edVar.A.k(bhVarS2.f15126d);
            com.google.android.libraries.navigation.internal.abv.j jVar = (com.google.android.libraries.navigation.internal.abv.j) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK));
            if (jVar.f11153b.size() > 0) {
                int i7 = ((com.google.android.libraries.navigation.internal.abv.h) jVar.f11153b.get(0)).f11150d;
                if (i7 > 0) {
                    f7 = 3.0f;
                } else {
                    f7 = i7 < 0 ? -3.0f : 0.0f;
                }
                com.google.android.libraries.geo.mapcore.api.model.z zVar = cVar.f32601a;
                zVar.f3785c = (int) (zVar.e() * ((double) f7));
            }
        }
    }
}
