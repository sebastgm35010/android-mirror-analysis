package com.google.android.libraries.navigation.internal.sa;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aco.ko;
import com.google.android.libraries.navigation.internal.aef.hu;
import com.google.android.libraries.navigation.internal.yc.jy;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bz.a f34889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f34890b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.re.e f34891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ ag f34892d;

    public ad(ag agVar, com.google.android.libraries.navigation.internal.bz.a aVar) {
        this.f34892d = agVar;
        this.f34889a = aVar;
    }

    private final com.google.android.libraries.navigation.internal.re.e d() {
        double d7 = 0.0d;
        com.google.android.libraries.navigation.internal.re.e eVar = null;
        for (com.google.android.libraries.navigation.internal.re.e eVar2 : this.f34890b) {
            if (eVar2 != this.f34891c) {
                double d8 = eVar2.d();
                if (eVar == null || d8 < d7) {
                    eVar = eVar2;
                    d7 = d8;
                }
            }
        }
        return eVar;
    }

    private final com.google.android.libraries.navigation.internal.re.e e() {
        double d7 = 0.0d;
        com.google.android.libraries.navigation.internal.re.e eVar = null;
        for (com.google.android.libraries.navigation.internal.re.e eVar2 : this.f34890b) {
            if (eVar2 != this.f34891c) {
                double dB = eVar2.b();
                if (eVar == null || dB < d7) {
                    eVar = eVar2;
                    d7 = dB;
                }
            }
        }
        return eVar;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c3  */
    public final af a() {
        com.google.android.libraries.navigation.internal.re.e eVarD;
        com.google.android.libraries.navigation.internal.re.e eVar = this.f34891c;
        com.google.android.libraries.navigation.internal.ya.ar.q(eVar);
        Iterator it = this.f34890b.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.re.e eVar2 = (com.google.android.libraries.navigation.internal.re.e) it.next();
            if (!eVar2.q()) {
                it.remove();
                if (eVar2 == this.f34891c) {
                    z6 = true;
                }
            }
        }
        if (z6) {
            int iA = hu.a(eVar.f34025d.N.f17157m);
            if (iA == 0) {
                iA = hu.f17140b;
            }
            if (iA == hu.f17142d) {
                com.google.android.libraries.navigation.internal.re.e eVar3 = this.f34891c;
                com.google.android.libraries.navigation.internal.ya.ar.q(eVar3);
                this.f34890b.add(eVar3);
                int iMax = Math.max(eVar3.f34025d.N.f17156l - ((int) eVar3.a()), 0);
                EnumMap enumMapH = jy.h(com.google.android.libraries.navigation.internal.bx.a.class);
                enumMapH.put(com.google.android.libraries.navigation.internal.bx.a.TARGET_DISTANCE, Integer.valueOf(iMax));
                if (iMax == 0) {
                    com.google.android.libraries.navigation.internal.bx.a aVar = com.google.android.libraries.navigation.internal.bx.a.TRIP_ORDER;
                    int i7 = hu.f17140b;
                    int i8 = i7 - 1;
                    if (i7 == 0) {
                        throw null;
                    }
                    enumMapH.put(aVar, Integer.valueOf(i8));
                }
                return new af(true, new com.google.android.libraries.navigation.internal.bf.a(enumMapH));
            }
            if (this.f34890b.isEmpty()) {
                this.f34890b.add(eVar);
                return new af(true, null);
            }
            boolean z7 = !eVar.o();
            if (z7) {
                com.google.android.libraries.navigation.internal.ye.j jVar = ag.f34897a;
            }
            if (iA == hu.f17141c) {
                if (z7) {
                    eVarD = e();
                } else {
                    eVarD = e();
                    if (eVarD == null || com.google.android.libraries.navigation.internal.hw.c.f((int) (eVarD.b() - eVar.b())) == 3) {
                        eVarD = null;
                    }
                }
            } else if (z7) {
                eVarD = d();
            } else {
                eVarD = d();
                if (eVarD == null || !eVarD.f34025d.R() || com.google.android.libraries.navigation.internal.hw.t.e((int) Math.round(eVarD.d() - eVar.d()), false) == 3) {
                    eVarD = null;
                }
            }
            if (eVarD == null) {
                this.f34890b.add(eVar);
                return new af(true, null);
            }
            this.f34892d.I(eVarD, false, false, com.google.android.libraries.navigation.internal.rc.v.f33988c);
            ag agVar = this.f34892d;
            if (agVar.f34904h.f10116j) {
                agVar.l(eVarD, null, false);
            }
        }
        return new af(false, null);
    }

    public final com.google.android.libraries.navigation.internal.sn.m b() {
        ko koVar;
        com.google.android.libraries.navigation.internal.bs.bd bdVar;
        ae aeVar = this.f34892d.A;
        if (aeVar == null) {
            bdVar = null;
            koVar = null;
        } else {
            koVar = aeVar.f34894b;
            bdVar = aeVar.f34893a;
        }
        com.google.android.libraries.navigation.internal.bs.bd[] bdVarArr = new com.google.android.libraries.navigation.internal.bs.bd[this.f34890b.size()];
        com.google.android.libraries.navigation.internal.rg.b[] bVarArr = new com.google.android.libraries.navigation.internal.rg.b[this.f34890b.size()];
        int i7 = -1;
        int i8 = -1;
        for (int i9 = 0; i9 < this.f34890b.size(); i9++) {
            com.google.android.libraries.navigation.internal.re.e eVar = (com.google.android.libraries.navigation.internal.re.e) this.f34890b.get(i9);
            bdVarArr[i9] = eVar.f34025d;
            bVarArr[i9] = eVar.l();
            if (eVar == this.f34891c) {
                i7 = i9;
            }
            if (eVar.f34025d == bdVar) {
                i8 = i9;
            }
        }
        ag agVar = this.f34892d;
        com.google.android.libraries.navigation.internal.re.e eVar2 = this.f34891c;
        long jC = Long.MAX_VALUE;
        if (eVar2 != null) {
            double dE = eVar2.e();
            if (dE < 9.223372036854776E18d) {
                jC = agVar.f34900d.c() + ((long) (dE * 1000.0d));
            }
        }
        com.google.android.libraries.navigation.internal.sn.l lVar = new com.google.android.libraries.navigation.internal.sn.l();
        lVar.f35877a = com.google.android.libraries.navigation.internal.bs.be.i(i7, bdVarArr);
        lVar.f35879c = i8;
        lVar.f35878b = bVarArr;
        lVar.f35881e = koVar;
        lVar.f35880d = jC;
        return new com.google.android.libraries.navigation.internal.sn.m(lVar);
    }

    final void c(com.google.android.libraries.navigation.internal.bs.be beVar, boolean z6, boolean z7, int i7, com.google.android.libraries.navigation.internal.di.o oVar) {
        com.google.android.libraries.navigation.internal.ya.ar.k(beVar.k());
        if (!beVar.f().P) {
            ((com.google.android.libraries.navigation.internal.ye.h) ag.f34897a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1533)).p("Attempting to navigate on a non-navigable route.");
            return;
        }
        this.f34890b.clear();
        com.google.android.libraries.navigation.internal.acv.al alVar = beVar.f().f20980h;
        int iA = beVar.a();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationInternal.guideNewRoutes.createRouteGuider");
        for (int i8 = 0; i8 < beVar.d(); i8++) {
            try {
                com.google.android.libraries.navigation.internal.bs.bd bdVarE = beVar.e(i8);
                if (bdVarE.P && bdVarE.f20980h == alVar) {
                    if (i8 == beVar.a()) {
                        iA = this.f34890b.size();
                    }
                    List list = this.f34890b;
                    ag agVar = this.f34892d;
                    list.add(new com.google.android.libraries.navigation.internal.re.e(bdVarE, agVar.f34903g, oVar, agVar.f34899c));
                }
            } catch (Throwable th) {
                if (dVarB != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        if (dVarB != null) {
            Trace.endSection();
        }
        ag agVar2 = this.f34892d;
        com.google.android.libraries.navigation.internal.re.e eVar = (com.google.android.libraries.navigation.internal.re.e) this.f34890b.get(iA);
        int iOrdinal = eVar.f34025d.O.ordinal();
        if (iOrdinal == 0) {
            long jC = agVar2.f34900d.c() - (agVar2.f34900d.g().toEpochMilli() - eVar.f34025d.f20979g);
            agVar2.f34921y = jC;
            agVar2.f34920x = jC;
        } else if (iOrdinal == 2) {
            long jC2 = agVar2.f34900d.c() - agVar2.f34919w;
            agVar2.f34921y = jC2;
            agVar2.f34920x = jC2;
        }
        agVar2.I(eVar, z6, z7, i7);
    }
}
