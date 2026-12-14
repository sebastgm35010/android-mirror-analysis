package com.google.android.libraries.navigation.internal.cs;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.aco.ci;
import com.google.android.libraries.navigation.internal.aco.cw;
import com.google.android.libraries.navigation.internal.aco.cz;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aco.ki;
import com.google.android.libraries.navigation.internal.bs.cb;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.ys.cf;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class az extends i {
    public az(com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.bm.b bVar, Context context, com.google.android.libraries.navigation.internal.hw.c cVar, com.google.android.libraries.navigation.an anVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.p003if.h hVar, com.google.android.libraries.navigation.internal.ny.h hVar2) {
        super(aVar, bVar, context, hVar, cVar, hVar2);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.i
    public final void c(f fVar, dw dwVar, boolean z6, com.google.android.libraries.navigation.internal.bs.bd bdVar) {
        com.google.android.libraries.navigation.internal.ya.an anVarI;
        int iA;
        com.google.android.libraries.navigation.internal.ya.an anVarI2;
        k kVar = (k) fVar;
        er erVarB = b(kVar.f22064b, kVar.f22070h, kVar.f22073k);
        if (bdVar.f20977e.k(ki.f14368b)) {
            iA = ((com.google.android.libraries.navigation.internal.ady.a) com.google.android.libraries.navigation.internal.adz.j.f15909n).f15794a;
        } else {
            com.google.android.libraries.navigation.internal.acv.al alVarB = null;
            if (i.g(erVarB, ci.f13558f)) {
                cb cbVar = bdVar.f20977e;
                if ((cbVar.f().f14137b & 1) != 0 && (alVarB = com.google.android.libraries.navigation.internal.acv.al.b(cbVar.f().f14138c)) == null) {
                    alVarB = com.google.android.libraries.navigation.internal.acv.al.DRIVE;
                }
                iA = ((com.google.android.libraries.navigation.internal.ady.a) (com.google.android.libraries.navigation.internal.ya.am.a(alVarB, com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER) ? com.google.android.libraries.navigation.internal.adz.j.f15917v : com.google.android.libraries.navigation.internal.adz.j.f15908m)).f15794a;
            } else {
                com.google.android.libraries.navigation.internal.bs.bd bdVar2 = kVar.f22064b.f21973d;
                if (bdVar2.f20977e.d() != null) {
                    Iterator it = bdVar2.f20977e.d().f13612b.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                            break;
                        }
                        cz czVar = (cz) it.next();
                        int iA2 = cw.a(czVar.f13602c);
                        if (iA2 == 0) {
                            iA2 = cw.f13594a;
                        }
                        boolean z7 = iA2 == cw.f13595b;
                        if (iA2 == 0) {
                            throw null;
                        }
                        if (z7 && (czVar.f13601b & 8) != 0) {
                            anVarI = com.google.android.libraries.navigation.internal.ya.an.i(czVar);
                            break;
                        }
                    }
                } else {
                    anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                }
                if (anVarI.g()) {
                    iA = ((com.google.android.libraries.navigation.internal.ady.a) com.google.android.libraries.navigation.internal.adz.j.f15911p).f15794a;
                } else if (i.g(erVarB, ci.f13554b)) {
                    iA = ((com.google.android.libraries.navigation.internal.ady.a) com.google.android.libraries.navigation.internal.adz.j.f15912q).f15794a;
                } else if (z6) {
                    com.google.android.libraries.navigation.internal.ya.an anVarA = kVar.f22064b.a();
                    if (!anVarA.g()) {
                        anVarI2 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                        break;
                    }
                    com.google.android.libraries.navigation.internal.aco.ap apVar = ((cb) anVarA.c()).f().f14145j;
                    if (apVar == null) {
                        apVar = com.google.android.libraries.navigation.internal.aco.ap.f13377a;
                    }
                    Iterator it2 = apVar.f13379b.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            anVarI2 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                            break;
                        }
                        com.google.android.libraries.navigation.internal.aco.ao aoVar = (com.google.android.libraries.navigation.internal.aco.ao) it2.next();
                        int iA3 = com.google.android.libraries.navigation.internal.aco.an.a(aoVar.f13375b);
                        if (iA3 == 0) {
                            iA3 = com.google.android.libraries.navigation.internal.aco.an.f13364a;
                        }
                        int i7 = com.google.android.libraries.navigation.internal.aco.an.f13364a;
                        if (iA3 != i7) {
                            ig.a aVar = ig.a.DELAY_NODATA;
                            int iA4 = com.google.android.libraries.navigation.internal.aco.an.a(aoVar.f13375b);
                            if (iA4 != 0) {
                                i7 = iA4;
                            }
                            int i8 = i7 - 1;
                            if (i7 == 0) {
                                throw null;
                            }
                            switch (i8) {
                                case 1:
                                    anVarI2 = com.google.android.libraries.navigation.internal.ya.an.i(com.google.android.libraries.navigation.internal.adz.j.f15901f);
                                    break;
                                case 2:
                                    anVarI2 = com.google.android.libraries.navigation.internal.ya.an.i(com.google.android.libraries.navigation.internal.adz.j.f15902g);
                                    break;
                                case 3:
                                    anVarI2 = com.google.android.libraries.navigation.internal.ya.an.i(com.google.android.libraries.navigation.internal.adz.j.f15905j);
                                    break;
                                case 4:
                                    anVarI2 = com.google.android.libraries.navigation.internal.ya.an.i(com.google.android.libraries.navigation.internal.adz.j.f15907l);
                                    break;
                                case 5:
                                    anVarI2 = com.google.android.libraries.navigation.internal.ya.an.i(com.google.android.libraries.navigation.internal.adz.j.f15903h);
                                    break;
                                case 6:
                                    anVarI2 = com.google.android.libraries.navigation.internal.ya.an.i(com.google.android.libraries.navigation.internal.adz.j.f15904i);
                                    break;
                                case 7:
                                    anVarI2 = com.google.android.libraries.navigation.internal.ya.an.i(com.google.android.libraries.navigation.internal.adz.j.f15906k);
                                    break;
                                default:
                                    anVarI2 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                                    break;
                            }
                        }
                    }
                    iA = ((cf) anVarI2.e(com.google.android.libraries.navigation.internal.adz.j.f15910o)).a();
                } else {
                    iA = ((com.google.android.libraries.navigation.internal.ady.a) com.google.android.libraries.navigation.internal.adz.j.f15910o).f15794a;
                }
            }
        }
        if (iA != -1) {
            com.google.android.libraries.navigation.internal.acd.m mVar = (com.google.android.libraries.navigation.internal.acd.m) com.google.android.libraries.navigation.internal.acd.n.f11450a.q();
            if (!mVar.f15117b.G()) {
                mVar.x();
            }
            com.google.android.libraries.navigation.internal.acd.n nVar = (com.google.android.libraries.navigation.internal.acd.n) mVar.f15117b;
            nVar.f11452b |= 8;
            nVar.f11454d = iA;
            String strK = bdVar.K();
            if (!mVar.f15117b.G()) {
                mVar.x();
            }
            com.google.android.libraries.navigation.internal.acd.n nVar2 = (com.google.android.libraries.navigation.internal.acd.n) mVar.f15117b;
            strK.getClass();
            nVar2.f11452b |= 2;
            nVar2.f11453c = strK;
            com.google.android.libraries.navigation.internal.qv.c.f(dwVar, (com.google.android.libraries.navigation.internal.acd.n) mVar.v());
        }
    }
}
