package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
final class bx {
    static com.google.android.libraries.navigation.internal.yw.o a(gx gxVar, String str) {
        return b(gxVar, null, str);
    }

    static com.google.android.libraries.navigation.internal.yw.o b(gx gxVar, @Nullable com.google.android.libraries.navigation.internal.yu.de deVar, String str) {
        return (com.google.android.libraries.navigation.internal.yw.o) c(gxVar, deVar, str).v();
    }

    static com.google.android.libraries.navigation.internal.yw.i c(gx gxVar, @Nullable com.google.android.libraries.navigation.internal.yu.de deVar, String str) {
        com.google.android.libraries.navigation.internal.yw.i iVar = (com.google.android.libraries.navigation.internal.yw.i) com.google.android.libraries.navigation.internal.yw.o.f42106a.q();
        int i7 = com.google.android.libraries.navigation.internal.yw.k.f42078b;
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = iVar.f15117b;
        com.google.android.libraries.navigation.internal.yw.o oVar = (com.google.android.libraries.navigation.internal.yw.o) biVar;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        oVar.f42111e = i8;
        oVar.f42108b |= 32;
        int i9 = com.google.android.libraries.navigation.internal.yw.m.f42097k;
        if (!biVar.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = iVar.f15117b;
        com.google.android.libraries.navigation.internal.yw.o oVar2 = (com.google.android.libraries.navigation.internal.yw.o) biVar2;
        int i10 = i9 - 1;
        if (i9 == 0) {
            throw null;
        }
        oVar2.f42113g = i10;
        oVar2.f42109c |= 4194304;
        if (!biVar2.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.yw.o.c((com.google.android.libraries.navigation.internal.yw.o) iVar.f15117b);
        if (gxVar.f6843k != null) {
            com.google.android.libraries.navigation.internal.yu.q qVar = gxVar.f6843k.f16551l;
            if (qVar == null) {
                qVar = com.google.android.libraries.navigation.internal.yu.q.f41412a;
            }
            if (!iVar.f15117b.G()) {
                iVar.x();
            }
            com.google.android.libraries.navigation.internal.yw.o oVar3 = (com.google.android.libraries.navigation.internal.yw.o) iVar.f15117b;
            qVar.getClass();
            oVar3.f42112f = qVar;
            oVar3.f42109c |= 1048576;
        }
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.yw.o.b((com.google.android.libraries.navigation.internal.yw.o) iVar.f15117b);
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar3 = iVar.f15117b;
        com.google.android.libraries.navigation.internal.yw.o oVar4 = (com.google.android.libraries.navigation.internal.yw.o) biVar3;
        oVar4.f42110d |= 4;
        oVar4.f42118l = true;
        if (!biVar3.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.yw.o oVar5 = (com.google.android.libraries.navigation.internal.yw.o) iVar.f15117b;
        oVar5.f42110d |= 16;
        oVar5.f42119m = 0;
        if (deVar != null && !deVar.f41243b.isEmpty()) {
            com.google.android.libraries.navigation.internal.aad.p.f("DataRequestDispatcher", 3);
            if (!iVar.f15117b.G()) {
                iVar.x();
            }
            com.google.android.libraries.navigation.internal.yw.o oVar6 = (com.google.android.libraries.navigation.internal.yw.o) iVar.f15117b;
            oVar6.f42117k = deVar;
            oVar6.f42109c |= 268435456;
        }
        if (com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().f()) {
            if (!iVar.f15117b.G()) {
                iVar.x();
            }
            com.google.android.libraries.navigation.internal.yw.o oVar7 = (com.google.android.libraries.navigation.internal.yw.o) iVar.f15117b;
            str.getClass();
            oVar7.f42110d |= 2048;
            oVar7.f42120n = str;
        }
        return iVar;
    }
}
