package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.adh.bi;

/* JADX INFO: loaded from: classes4.dex */
public final class t {
    public static com.google.android.libraries.navigation.internal.ado.g a(double d7, double d8, float f7) {
        com.google.android.libraries.navigation.internal.ado.g gVar = (com.google.android.libraries.navigation.internal.ado.g) com.google.android.libraries.navigation.internal.ado.h.f15459a.q();
        com.google.android.libraries.navigation.internal.ado.c cVar = (com.google.android.libraries.navigation.internal.ado.c) com.google.android.libraries.navigation.internal.ado.d.f15449a.q();
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        bi biVar = cVar.f15117b;
        com.google.android.libraries.navigation.internal.ado.d dVar = (com.google.android.libraries.navigation.internal.ado.d) biVar;
        dVar.f15451b |= 1;
        dVar.f15452c = (int) (d7 * 1.0E7d);
        double d9 = d8 * 1.0E7d;
        if (!biVar.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.ado.d dVar2 = (com.google.android.libraries.navigation.internal.ado.d) cVar.f15117b;
        dVar2.f15451b |= 2;
        dVar2.f15453d = (int) d9;
        com.google.android.libraries.navigation.internal.ado.d dVar3 = (com.google.android.libraries.navigation.internal.ado.d) cVar.v();
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        com.google.android.libraries.navigation.internal.ado.h hVar = (com.google.android.libraries.navigation.internal.ado.h) gVar.f15117b;
        dVar3.getClass();
        hVar.f15465f = dVar3;
        hVar.f15461b |= 16;
        if (f7 > 0.0f) {
            float f8 = f7 * 1000.0f;
            if (!gVar.f15117b.G()) {
                gVar.x();
            }
            com.google.android.libraries.navigation.internal.ado.h hVar2 = (com.google.android.libraries.navigation.internal.ado.h) gVar.f15117b;
            hVar2.f15461b |= 128;
            hVar2.f15466g = f8;
        }
        return gVar;
    }
}
