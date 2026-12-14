package com.google.android.libraries.navigation.internal.ow;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends ah implements com.google.android.libraries.navigation.internal.nu.n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pf.ag f30301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ny.f f30302d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ace.b f30303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ace.ec f30304h;

    public ab(de deVar, ag agVar, com.google.android.libraries.navigation.internal.pf.ej ejVar, com.google.android.libraries.navigation.internal.ny.f fVar, com.google.android.libraries.navigation.internal.ace.b bVar, com.google.android.libraries.navigation.internal.nu.ag agVar2) {
        super(deVar, agVar, ejVar, agVar2, false);
        this.f30301c = new com.google.android.libraries.navigation.internal.pf.ag();
        this.f30302d = fVar;
        this.f30303g = bVar;
        com.google.android.libraries.navigation.internal.ace.ec ecVarB = com.google.android.libraries.navigation.internal.ace.ec.b(((com.google.android.libraries.navigation.internal.pf.b) ejVar).f31448a.f11873g);
        this.f30304h = ecVarB == null ? com.google.android.libraries.navigation.internal.ace.ec.CENTER_LEFT_TO_CENTER_RIGHT : ecVarB;
    }

    final synchronized void A(com.google.android.libraries.navigation.internal.pf.cb cbVar, float f7, com.google.android.libraries.navigation.internal.ph.d dVar, com.google.android.libraries.navigation.internal.ps.aq aqVar) {
        if (this.f30384b) {
            return;
        }
        this.f30301c.b(cbVar.a(((ah) this).f30312f, this.f30304h, Arrays.hashCode(new Object[]{((ah) this).f30312f, dVar, aqVar}), f7, this.f30303g, dVar, this));
        u();
    }

    public final synchronized boolean B() {
        return this.f30384b;
    }

    final synchronized void C(com.google.android.libraries.navigation.internal.pf.cb cbVar, float f7, com.google.android.libraries.navigation.internal.ph.d dVar, com.google.android.libraries.navigation.internal.ps.aq aqVar) {
        com.google.android.libraries.navigation.internal.pf.ah ahVar;
        if (this.f30384b) {
            return;
        }
        int iHashCode = Arrays.hashCode(new Object[]{((ah) this).f30312f, dVar, aqVar});
        synchronized (this.f30301c.f31320b) {
            ahVar = this.f30301c.f31319a;
        }
        if (ahVar == null || ahVar.z() == iHashCode) {
            return;
        }
        com.google.android.libraries.navigation.internal.pf.ah ahVarA = cbVar.a(((ah) this).f30312f, this.f30304h, iHashCode, f7, this.f30303g, dVar, this);
        this.f30301c.a();
        this.f30301c.b(ahVarA);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.n
    public final void ao() {
        synchronized (this.f30301c.f31320b) {
            try {
                com.google.android.libraries.navigation.internal.pf.ah ahVar = this.f30301c.f31319a;
                if (ahVar != null) {
                    ahVar.t();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.n
    public final void ap(com.google.android.libraries.navigation.internal.nu.m mVar) {
        i(mVar, true);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.n
    public final com.google.android.libraries.geo.mapcore.api.model.z c() {
        com.google.android.libraries.navigation.internal.pf.ch chVar = ((com.google.android.libraries.navigation.internal.pf.b) ((ah) this).f30312f).f31453f;
        if (!chVar.h() && !chVar.g()) {
            return null;
        }
        com.google.android.libraries.navigation.internal.ps.c cVar = ((com.google.android.libraries.navigation.internal.pf.m) chVar).f31816a;
        com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
        return cVar.f32601a;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.n
    public final com.google.android.libraries.navigation.internal.ny.f d() {
        return this.f30302d;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.n
    public final com.google.android.libraries.navigation.internal.ny.i e() {
        com.google.android.libraries.navigation.internal.yc.ev evVarH = com.google.android.libraries.navigation.internal.yc.ez.h(com.google.android.libraries.navigation.internal.ace.b.values().length - 1);
        com.google.android.libraries.navigation.internal.pi.a aVar = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);
        com.google.android.libraries.navigation.internal.ace.ed edVarF = r();
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.acj.k.f13000b);
        edVarF.h(bhVarS);
        Object objK = edVarF.A.k(bhVarS.f15126d);
        float f7 = ((com.google.android.libraries.navigation.internal.acj.f) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f12989c;
        float[] fArr = {0.0f, 0.0f};
        synchronized (this.f30301c.f31320b) {
            try {
                com.google.android.libraries.navigation.internal.pf.ah ahVar = this.f30301c.f31319a;
                if (ahVar != null) {
                    ahVar.t();
                    com.google.android.libraries.navigation.internal.pg.a aVar2 = ahVar.f31325a;
                    if (aVar2 != null) {
                        com.google.android.libraries.navigation.internal.ace.b[] bVarArrValues = com.google.android.libraries.navigation.internal.ace.b.values();
                        int i7 = 0;
                        for (int length = bVarArrValues.length; i7 < length; length = length) {
                            com.google.android.libraries.navigation.internal.ace.b bVar = bVarArrValues[i7];
                            if (!bVar.equals(com.google.android.libraries.navigation.internal.ace.b.CENTER)) {
                                aVar2.c(0.0f, 0.0f, 1.0f, bVar, com.google.android.libraries.navigation.internal.pg.a.a(aVar2.f31873a, bVar, aVar2.f31874b), aVar);
                                com.google.android.libraries.navigation.internal.nw.f.a(0.0f, 0.0f, f7, bVar, fArr);
                                float f8 = aVar.f31899a;
                                float f9 = fArr[0];
                                float f10 = aVar.f31900b;
                                float f11 = fArr[1];
                                evVarH.e(bVar, new com.google.android.libraries.navigation.internal.ny.d(f8 + f9, f10 + f11, aVar.f31901c + f9, aVar.f31902d + f11));
                            }
                            i7++;
                            bVarArrValues = bVarArrValues;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return com.google.android.libraries.navigation.internal.ny.i.c(this.f30302d, evVarH.d());
    }

    @Override // com.google.android.libraries.navigation.internal.nu.n
    public final com.google.android.libraries.navigation.internal.ace.b f() {
        return this.f30303g;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ah, com.google.android.libraries.navigation.internal.ox.d
    public final /* bridge */ /* synthetic */ void g() {
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ah, com.google.android.libraries.navigation.internal.ox.d
    public final synchronized void h() {
        ((ah) this).f30311e.i(this);
        this.f30301c.a();
        super.h();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.n
    public final void i(com.google.android.libraries.navigation.internal.nu.m mVar, boolean z6) {
        com.google.android.libraries.navigation.internal.pf.ag agVar = this.f30301c;
        synchronized (agVar.f31320b) {
            agVar.f31322d.a(mVar);
            agVar.f31321c = true;
        }
        if (z6) {
            ((ah) this).f30311e.g();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ah, com.google.android.libraries.navigation.internal.ox.d
    public final void j() {
        if (I()) {
            return;
        }
        ((ah) this).f30311e.g();
    }
}
