package com.google.android.libraries.geo.navcore.service.base;

import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.ar;
import com.google.android.libraries.navigation.internal.io.ap;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5389e;

    public i(int i7, Class cls, g gVar, ap apVar) {
        super(cls, gVar, apVar);
        this.f5389e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        int i7 = this.f5389e;
        if (i7 == 0) {
            g gVar = (g) this.f26733b;
            com.google.android.libraries.navigation.internal.rw.q qVar = (com.google.android.libraries.navigation.internal.rw.q) aVar;
            ap.NAVIGATION_INTERNAL.f();
            if (gVar.f5370j == com.google.android.libraries.navigation.internal.rl.f.FREE_NAV) {
                je jeVar = qVar.f34831c;
                ar arVarE = ((com.google.android.libraries.navigation.internal.ry.a) gVar.f5365e.a()).e();
                if (arVarE.isEmpty()) {
                    throw null;
                }
                com.google.android.libraries.navigation.internal.re.e eVar = (com.google.android.libraries.navigation.internal.re.e) arVarE.a();
                if (eVar == null) {
                    eVar = (com.google.android.libraries.navigation.internal.re.e) arVarE.get(0);
                }
                gVar.e(eVar, arVarE, null, null);
                return;
            }
            return;
        }
        if (i7 != 1) {
            g gVar2 = (g) this.f26733b;
            ap.NAVIGATION_INTERNAL.f();
            if (gVar2.f5370j != com.google.android.libraries.navigation.internal.rl.f.GUIDED_NAV) {
                return;
            }
            al alVarH = gVar2.f5364d.h();
            if (alVarH == null) {
                alVarH = al.DRIVE;
            }
            gVar2.d(alVarH);
            return;
        }
        g gVar3 = (g) this.f26733b;
        ap.NAVIGATION_INTERNAL.f();
        com.google.android.libraries.navigation.internal.di.o oVarD = ((com.google.android.libraries.navigation.internal.di.p) aVar).d();
        if (oVarD != null) {
            gVar3.f5371k = oVarD;
            if (gVar3.f5370j != null) {
                com.google.android.libraries.navigation.internal.rl.f fVar = com.google.android.libraries.navigation.internal.rl.f.FREE_NAV;
                int iOrdinal = gVar3.f5370j.ordinal();
                if (iOrdinal == 0) {
                    ((com.google.android.libraries.navigation.internal.ry.a) gVar3.f5365e.a()).c(oVarD);
                } else {
                    if (iOrdinal != 1) {
                        return;
                    }
                    gVar3.f5363c.a(oVarD);
                }
            }
        }
    }
}
