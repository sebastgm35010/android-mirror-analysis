package com.google.android.libraries.navigation.internal.ub;

import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.hl;
import com.google.android.libraries.navigation.internal.aco.hm;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.ax;
import com.mapbox.maps.plugin.scalebar.LocaleUnitResolver;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class j implements com.google.android.libraries.navigation.internal.rc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ l f37303a;

    public j(l lVar) {
        this.f37303a = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00ef  */
    @Override // com.google.android.libraries.navigation.internal.rc.d
    public final void a(com.google.android.libraries.navigation.internal.rc.b bVar) {
        final bm.a aVar;
        com.google.android.libraries.navigation.internal.sn.h hVar = ((com.google.android.libraries.navigation.internal.rc.h) bVar).f33976b;
        if (hVar == null) {
            this.f37303a.d(null);
            this.f37303a.f37310f = false;
            return;
        }
        l lVar = this.f37303a;
        if (!lVar.f37310f) {
            lVar.f37311g.d(new ax() { // from class: com.google.android.libraries.navigation.internal.ub.d
                @Override // com.google.android.libraries.navigation.internal.ya.ax
                public final void a(Object obj) {
                    ((k) obj).a();
                }
            });
            this.f37303a.f37310f = true;
        }
        com.google.android.libraries.navigation.internal.rg.b bVarC = hVar.c();
        l lVar2 = this.f37303a;
        final al alVar = bVarC.f34054b.f20980h;
        if (alVar != lVar2.f37308d) {
            lVar2.f37311g.d(new ax() { // from class: com.google.android.libraries.navigation.internal.ub.b
                @Override // com.google.android.libraries.navigation.internal.ya.ax
                public final void a(Object obj) {
                    ((k) obj).d(alVar);
                }
            });
        }
        lVar2.f37308d = alVar;
        List list = bVarC.f34054b.U;
        boolean z6 = list.contains(LocaleUnitResolver.ImperialCountryCode.US) || list.contains("CA");
        bd bdVar = bVarC.f34054b;
        bm.a aVar2 = bdVar.M;
        if (!bVarC.f34063k) {
            this.f37303a.d(aVar2);
            this.f37303a.f(z6);
            return;
        }
        if (!bdVar.U()) {
            l lVar3 = this.f37303a;
            if (lVar3.f37307c != -1) {
                al alVar2 = bVarC.f34054b.f20980h;
            }
            lVar3.d(aVar2);
            this.f37303a.f(z6);
            return;
        }
        bn bnVar = bVarC.f34055c;
        if (bnVar == null) {
            return;
        }
        bn bnVar2 = bnVar.N;
        if (bnVar2 == null) {
            l lVar4 = this.f37303a;
            if (lVar4.f37309e) {
                return;
            }
            lVar4.d(aVar2);
            this.f37303a.f(z6);
            this.f37303a.f37309e = true;
            return;
        }
        int i7 = bnVar.f21044l - bVarC.f34058f;
        bn bnVar3 = this.f37303a.f37305a;
        if (bnVar3 == null || !bnVar3.equals(bnVar2)) {
            l lVar5 = this.f37303a;
            lVar5.f37305a = bnVar2;
            lVar5.f37306b = -1;
        }
        for (hm hmVar : bnVar2.I) {
            int i8 = hmVar.f14055b;
            if (i8 > this.f37303a.f37306b && i8 <= i7) {
                int iA = hl.a(hmVar.f14057d);
                if (iA == 0) {
                    iA = hl.f14049a;
                }
                if (iA == hl.f14050b) {
                    aVar = bm.a.KILOMETERS;
                } else {
                    int iA2 = hl.a(hmVar.f14057d);
                    if (iA2 == 0) {
                        iA2 = hl.f14049a;
                    }
                    if (iA2 == hl.f14051c) {
                        aVar = bm.a.MILES;
                    } else if (list.size() > 1) {
                        aVar = null;
                    } else if (list.contains(LocaleUnitResolver.ImperialCountryCode.US)) {
                        aVar = bm.a.MILES;
                    } else if (list.contains("AU") || list.contains("BR") || list.contains("CA")) {
                        aVar = bm.a.KILOMETERS;
                    } else {
                        aVar = null;
                    }
                }
                if (aVar == null) {
                    this.f37303a.d(aVar2);
                    this.f37303a.f(z6);
                } else {
                    l lVar6 = this.f37303a;
                    ar.q(hmVar);
                    final int i9 = hmVar.f14056c;
                    final int i10 = hmVar.f14058e;
                    lVar6.f37307c = i9;
                    lVar6.f37311g.d(new ax() { // from class: com.google.android.libraries.navigation.internal.ub.i
                        @Override // com.google.android.libraries.navigation.internal.ya.ax
                        public final void a(Object obj) {
                            int i11 = i9;
                            bm.a aVar3 = aVar;
                            ((k) obj).f(l.a(i11, aVar3), aVar3);
                        }
                    });
                    this.f37303a.f(z6);
                }
            }
        }
        this.f37303a.f37306b = i7;
    }
}
