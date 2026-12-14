package com.google.android.libraries.navigation.environment;

import android.app.Application;
import com.google.android.libraries.navigation.internal.yu.de;

/* JADX INFO: loaded from: classes4.dex */
public final class aw implements com.google.android.libraries.navigation.internal.ra.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f5783a;

    public aw(Application application) {
        this.f5783a = application;
    }

    public static com.google.android.libraries.navigation.internal.yw.i a(ak akVar, boolean z6) {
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
        int i9 = com.google.android.libraries.navigation.internal.yw.m.f42093g;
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
        if (akVar.am().C() != null) {
            com.google.android.libraries.navigation.internal.adh.bq bqVar = akVar.am().C().f16547h;
            if (!iVar.f15117b.G()) {
                iVar.x();
            }
            com.google.android.libraries.navigation.internal.yw.o oVar3 = (com.google.android.libraries.navigation.internal.yw.o) iVar.f15117b;
            com.google.android.libraries.navigation.internal.adh.bq bqVar2 = oVar3.f42114h;
            if (!bqVar2.c()) {
                oVar3.f42114h = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar2);
            }
            com.google.android.libraries.navigation.internal.adh.b.n(bqVar, oVar3.f42114h);
            com.google.android.libraries.navigation.internal.yu.q qVar = akVar.am().C().f16551l;
            if (qVar == null) {
                qVar = com.google.android.libraries.navigation.internal.yu.q.f41412a;
            }
            if (!iVar.f15117b.G()) {
                iVar.x();
            }
            com.google.android.libraries.navigation.internal.yw.o oVar4 = (com.google.android.libraries.navigation.internal.yw.o) iVar.f15117b;
            qVar.getClass();
            oVar4.f42112f = qVar;
            oVar4.f42109c |= 1048576;
        }
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.yw.o.b((com.google.android.libraries.navigation.internal.yw.o) iVar.f15117b);
        l lVar = (l) akVar;
        String packageName = lVar.f5945a.getPackageName();
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.yw.o oVar5 = (com.google.android.libraries.navigation.internal.yw.o) iVar.f15117b;
        packageName.getClass();
        oVar5.f42110d |= 2048;
        oVar5.f42120n = packageName;
        com.google.android.libraries.navigation.internal.gq.b bVar = (com.google.android.libraries.navigation.internal.gq.b) lVar.f5968v.a();
        if (bVar != null) {
            de deVar = z6 ? bVar.f25112b : bVar.f25111a;
            if (deVar != null && !deVar.f41243b.isEmpty()) {
                if (!iVar.f15117b.G()) {
                    iVar.x();
                }
                com.google.android.libraries.navigation.internal.yw.o oVar6 = (com.google.android.libraries.navigation.internal.yw.o) iVar.f15117b;
                oVar6.f42117k = deVar;
                oVar6.f42109c |= 268435456;
            }
        }
        return iVar;
    }
}
