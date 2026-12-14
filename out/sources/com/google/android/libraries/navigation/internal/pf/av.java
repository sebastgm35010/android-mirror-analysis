package com.google.android.libraries.navigation.internal.pf;

import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.afa.fb;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
public final class av extends ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ad f31416a;

    public av(com.google.android.libraries.navigation.internal.gb.f fVar, ad adVar) {
        super(fVar, com.google.android.libraries.navigation.internal.gb.n.POINTS_LABELS);
        this.f31416a = adVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0211  */
    /* JADX WARN: Code duplicated, block: B:104:0x0217  */
    /* JADX WARN: Code duplicated, block: B:106:0x021d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0220  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:110:0x0229  */
    /* JADX WARN: Code duplicated, block: B:112:0x0235  */
    /* JADX WARN: Code duplicated, block: B:113:0x0238  */
    /* JADX WARN: Code duplicated, block: B:115:0x0249  */
    /* JADX WARN: Code duplicated, block: B:117:0x024e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0253  */
    /* JADX WARN: Code duplicated, block: B:119:0x0256  */
    /* JADX WARN: Code duplicated, block: B:121:0x0259  */
    /* JADX WARN: Code duplicated, block: B:123:0x025d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0260  */
    /* JADX WARN: Code duplicated, block: B:125:0x0263  */
    /* JADX WARN: Code duplicated, block: B:127:0x0269  */
    /* JADX WARN: Code duplicated, block: B:128:0x026c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0272  */
    /* JADX WARN: Code duplicated, block: B:132:0x0278  */
    /* JADX WARN: Code duplicated, block: B:133:0x027b  */
    /* JADX WARN: Code duplicated, block: B:134:0x027e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0284  */
    /* JADX WARN: Code duplicated, block: B:138:0x028a  */
    /* JADX WARN: Code duplicated, block: B:139:0x028d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0290  */
    /* JADX WARN: Code duplicated, block: B:142:0x0296  */
    /* JADX WARN: Code duplicated, block: B:143:0x029a  */
    /* JADX WARN: Code duplicated, block: B:145:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:146:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:158:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e1 A[PHI: r6
  0x02e1: PHI (r6v7 com.google.android.libraries.navigation.internal.ow.bc) = 
  (r6v3 com.google.android.libraries.navigation.internal.ow.bc)
  (r6v5 com.google.android.libraries.navigation.internal.ow.bc)
  (r6v5 com.google.android.libraries.navigation.internal.ow.bc)
 binds: [B:160:0x02df, B:163:0x02f2, B:164:0x02f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:162:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x0199  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01df  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:97:0x0201  */
    /* JADX WARN: Code duplicated, block: B:99:0x0208  */
    /* JADX WARN: Multi-variable type inference failed */
    public final ca a(ej ejVar, int i7, int i8, com.google.android.libraries.navigation.internal.ph.a aVar, com.google.android.libraries.navigation.internal.pm.b bVar, com.google.android.libraries.navigation.internal.pk.g gVar, com.google.android.libraries.navigation.internal.qi.g gVar2, Resources resources, com.google.android.libraries.navigation.internal.ph.d dVar, boolean z6) {
        au auVarB;
        com.google.android.libraries.navigation.internal.yc.er erVarD;
        ar arVar;
        com.google.android.libraries.navigation.internal.acj.aq aqVarP;
        ar arVar2;
        com.google.android.libraries.navigation.internal.ace.d dVar2;
        com.google.android.libraries.navigation.internal.ps.d dVarC;
        com.google.android.libraries.navigation.internal.ace.d dVar3;
        com.google.android.libraries.navigation.internal.ace.b bVarB;
        com.google.android.libraries.navigation.internal.acj.x xVarD;
        com.google.android.libraries.navigation.internal.acj.m mVar;
        com.google.android.libraries.geo.mapcore.renderer.ag agVar;
        ad adVar;
        com.google.android.libraries.navigation.internal.ow.bc bcVarQ;
        com.google.android.libraries.navigation.internal.ace.dt dtVar;
        ar arVarF;
        com.google.android.libraries.navigation.internal.ace.dt dtVar2 = ejVar.n().f11869c;
        if (dtVar2 == null) {
            dtVar2 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        }
        com.google.android.libraries.navigation.internal.ace.dt dtVar3 = dtVar2;
        int i9 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
        ar arVarF2 = ar.f(dtVar3, ejVar, i7, lr.f40142a, resources, aVar, bVar, gVar, gVar2, dVar, z6);
        if (arVarF2 != null) {
            if (arVarF2.n()) {
                return ca.f31590b;
            }
            com.google.android.libraries.navigation.internal.ps.ai aiVarD = gVar.d(ejVar, new fb(eh.a(ejVar.n())), i7);
            fs fsVar = new fs();
            com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVar.n();
            com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.acj.k.f13001c;
            com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            edVarN.h(bhVarS);
            if (edVarN.A.n(bhVarS.f15126d)) {
                com.google.android.libraries.navigation.internal.ace.ed edVarN2 = ejVar.n();
                com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                edVarN2.h(bhVarS2);
                Object objK = edVarN2.A.k(bhVarS2.f15126d);
                Object objC = objK == null ? bhVarS2.f15124b : bhVarS2.c(objK);
                com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
                for (com.google.android.libraries.navigation.internal.acj.z zVar : ((com.google.android.libraries.navigation.internal.acj.ab) objC).f12936b) {
                    com.google.android.libraries.navigation.internal.ace.ec ecVarB = com.google.android.libraries.navigation.internal.ace.ec.b(zVar.f13050c);
                    if (ecVarB == null) {
                        ecVarB = com.google.android.libraries.navigation.internal.ace.ec.CENTER_LEFT_TO_CENTER_RIGHT;
                    }
                    int iC = com.google.android.libraries.navigation.internal.ace.ds.c(zVar.f13051d);
                    if (iC == 0) {
                        iC = com.google.android.libraries.navigation.internal.ace.ds.f11812b;
                    }
                    emVar.h(new com.google.android.libraries.navigation.internal.ps.k(ecVarB, iC));
                }
                fsVar.k(emVar.g());
            }
            fsVar.k(aiVarD.f32397y);
            com.google.android.libraries.navigation.internal.yc.er erVarD2 = fsVar.i().d();
            com.google.android.libraries.navigation.internal.ow.bc bcVarQ2 = null;
            if ((ejVar.n().f11868b & 2) == 0) {
                auVarB = null;
            } else if (erVarD2.isEmpty()) {
                com.google.android.libraries.navigation.internal.ace.ec ecVarB2 = com.google.android.libraries.navigation.internal.ace.ec.b(ejVar.n().f11873g);
                if (ecVarB2 == null) {
                    ecVarB2 = com.google.android.libraries.navigation.internal.ace.ec.CENTER_LEFT_TO_CENTER_RIGHT;
                }
                auVarB = ax.b(ecVarB2);
            } else {
                auVarB = ax.b(((com.google.android.libraries.navigation.internal.ps.aj) erVarD2.get(0)).a());
            }
            com.google.android.libraries.navigation.internal.acj.aq aqVarP2 = ejVar.p();
            if (aqVarP2 == null) {
                erVarD = lr.f40142a;
            } else {
                fs fsVar2 = new fs();
                for (com.google.android.libraries.navigation.internal.acj.z zVar2 : aqVarP2.f12970c) {
                    com.google.android.libraries.navigation.internal.ace.ec ecVarB3 = com.google.android.libraries.navigation.internal.ace.ec.b(zVar2.f13050c);
                    if (ecVarB3 == null) {
                        ecVarB3 = com.google.android.libraries.navigation.internal.ace.ec.CENTER_LEFT_TO_CENTER_RIGHT;
                    }
                    int iC2 = com.google.android.libraries.navigation.internal.ace.ds.c(zVar2.f13051d);
                    if (iC2 == 0) {
                        iC2 = com.google.android.libraries.navigation.internal.ace.ds.f11812b;
                    }
                    fsVar2.c(new com.google.android.libraries.navigation.internal.ps.k(ecVarB3, iC2));
                }
                erVarD = fsVar2.i().d();
            }
            au auVarB2 = ejVar.p() == null ? null : erVarD.isEmpty() ? ax.f31426a : ax.b(((com.google.android.libraries.navigation.internal.ps.aj) erVarD.get(0)).a());
            if ((ejVar.n().f11868b & 2) == 0) {
                arVar = null;
                aqVarP = ejVar.p();
                if (aqVarP == null) {
                    arVar2 = null;
                } else {
                    dtVar = aqVarP.f12969b;
                    if (dtVar == null) {
                        dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
                    }
                    arVarF = ar.f(dtVar, ejVar, i7, erVarD, resources, aVar, bVar, gVar, gVar2, dVar, z6);
                    if (arVarF != null) {
                        if (arVarF.n()) {
                            arVar2 = null;
                        } else {
                            arVar2 = arVarF;
                        }
                    }
                }
                if (aiVarD.n()) {
                    dVarC = com.google.android.libraries.navigation.internal.ps.d.c(aiVarD.f32396x);
                } else {
                    dVar2 = ejVar.n().f11871e;
                    if (dVar2 == null) {
                        dVar2 = com.google.android.libraries.navigation.internal.ace.d.f11756a;
                    }
                    if ((dVar2.f11758b & 2) != 0) {
                        dVar3 = ejVar.n().f11871e;
                        if (dVar3 == null) {
                            dVar3 = com.google.android.libraries.navigation.internal.ace.d.f11756a;
                        }
                        bVarB = com.google.android.libraries.navigation.internal.ace.b.b(dVar3.f11760d);
                        if (bVarB == null) {
                            bVarB = com.google.android.libraries.navigation.internal.ace.b.CENTER;
                        }
                        dVarC = com.google.android.libraries.navigation.internal.ps.d.c(bVarB);
                    } else {
                        dVarC = com.google.android.libraries.navigation.internal.ps.d.f32670b;
                    }
                }
                com.google.android.libraries.navigation.internal.ps.d dVar4 = dVarC;
                if (ejVar.G()) {
                    agVar = com.google.android.libraries.geo.mapcore.renderer.cg.SDK_INFO_WINDOW;
                } else if (ejVar.af()) {
                    agVar = com.google.android.libraries.geo.mapcore.renderer.cg.BLUE_DOT_CALLOUT;
                } else if (ejVar.ai()) {
                    agVar = com.google.android.libraries.geo.mapcore.renderer.cg.STARS;
                } else if (com.google.android.libraries.navigation.internal.qk.a.d(ejVar.n()).f13045n) {
                    agVar = com.google.android.libraries.geo.mapcore.renderer.cg.AR_MAPS_LABELS;
                } else {
                    xVarD = com.google.android.libraries.navigation.internal.qk.a.d(ejVar.n());
                    if (com.google.android.libraries.navigation.internal.acj.w.a(xVarD.f13034c) == 5) {
                        mVar = null;
                    } else if (xVarD.f13034c == 4) {
                        mVar = (com.google.android.libraries.navigation.internal.acj.m) xVarD.f13035d;
                    } else {
                        mVar = com.google.android.libraries.navigation.internal.acj.m.f13006a;
                    }
                    if (mVar != null) {
                        if (mVar.f13008b) {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.FRIEND_CLUSTER;
                        } else {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.FRIEND;
                        }
                    } else if (ejVar.ap()) {
                        agVar = com.google.android.libraries.geo.mapcore.renderer.cg.TRANSIT_VEHICLE;
                    } else if (ejVar.u()) {
                        if (ejVar.E()) {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.NAVIGATION_ADS;
                        } else {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.ADS;
                        }
                    } else if (ejVar.J()) {
                        if (ejVar.an()) {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.SEARCH_RESULT_ICONS;
                        } else {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.SEARCH_RESULT_MEASLES;
                        }
                    } else if (ejVar.v()) {
                        agVar = com.google.android.libraries.geo.mapcore.renderer.cg.TRAFFIC_INCIDENTS;
                    } else if (ejVar.D()) {
                        agVar = com.google.android.libraries.geo.mapcore.renderer.cg.MY_MAPS_LABELS;
                    } else if (!ejVar.aj() || com.google.android.libraries.navigation.internal.qk.a.j(ejVar.n())) {
                        agVar = com.google.android.libraries.geo.mapcore.renderer.cg.PLACEMARK_LABELS;
                    } else if (ejVar.aq()) {
                        agVar = com.google.android.libraries.geo.mapcore.renderer.cg.VISUAL_EXPLORE_CLUSTER;
                    } else {
                        agVar = ejVar.ae() ? com.google.android.libraries.geo.mapcore.renderer.cg.BIKESHARING_VEHICLE : com.google.android.libraries.geo.mapcore.renderer.ce.LABELS;
                    }
                }
                com.google.android.libraries.geo.mapcore.renderer.ag agVar2 = agVar;
                ax axVar = (ax) c();
                adVar = this.f31416a;
                if (ejVar.ah()) {
                    com.google.android.libraries.navigation.internal.ow.di diVar = (com.google.android.libraries.navigation.internal.ow.di) adVar;
                    bcVarQ2 = diVar.q(ejVar.n());
                    com.google.android.libraries.navigation.internal.ace.ed edVarM = ejVar.m();
                    if (bcVarQ2 == null || edVarM == null) {
                        bcVarQ = bcVarQ2;
                    } else {
                        bcVarQ = diVar.q(edVarM);
                    }
                } else {
                    bcVarQ = bcVarQ2;
                }
                com.google.android.libraries.navigation.internal.ps.c cVar = ((m) ejVar.g()).f31816a;
                com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
                axVar.c(ejVar, aiVarD, i8, cVar, arVarF2, dVar4, arVar, arVar2, auVarB, auVarB2, ejVar.ag(), ejVar.F(), agVar2, dVar, bcVarQ, erVarD2, erVarD, z6);
                return new ca(axVar);
            }
            com.google.android.libraries.navigation.internal.ace.dt dtVar4 = ejVar.n().f11870d;
            if (dtVar4 == null) {
                dtVar4 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
            }
            ar arVarF3 = ar.f(dtVar4, ejVar, i7, erVarD2, resources, aVar, bVar, gVar, gVar2, dVar, z6);
            if (arVarF3 != null) {
                if (arVarF3.n()) {
                    arVar = null;
                } else {
                    arVar = arVarF3;
                }
                aqVarP = ejVar.p();
                if (aqVarP == null) {
                    arVar2 = null;
                } else {
                    dtVar = aqVarP.f12969b;
                    if (dtVar == null) {
                        dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
                    }
                    arVarF = ar.f(dtVar, ejVar, i7, erVarD, resources, aVar, bVar, gVar, gVar2, dVar, z6);
                    if (arVarF != null) {
                        if (arVarF.n()) {
                            arVar2 = null;
                        } else {
                            arVar2 = arVarF;
                        }
                    }
                }
                if (aiVarD.n()) {
                    dVarC = com.google.android.libraries.navigation.internal.ps.d.c(aiVarD.f32396x);
                } else {
                    dVar2 = ejVar.n().f11871e;
                    if (dVar2 == null) {
                        dVar2 = com.google.android.libraries.navigation.internal.ace.d.f11756a;
                    }
                    if ((dVar2.f11758b & 2) != 0) {
                        dVar3 = ejVar.n().f11871e;
                        if (dVar3 == null) {
                            dVar3 = com.google.android.libraries.navigation.internal.ace.d.f11756a;
                        }
                        bVarB = com.google.android.libraries.navigation.internal.ace.b.b(dVar3.f11760d);
                        if (bVarB == null) {
                            bVarB = com.google.android.libraries.navigation.internal.ace.b.CENTER;
                        }
                        dVarC = com.google.android.libraries.navigation.internal.ps.d.c(bVarB);
                    } else {
                        dVarC = com.google.android.libraries.navigation.internal.ps.d.f32670b;
                    }
                }
                com.google.android.libraries.navigation.internal.ps.d dVar5 = dVarC;
                if (ejVar.G()) {
                    agVar = com.google.android.libraries.geo.mapcore.renderer.cg.SDK_INFO_WINDOW;
                } else if (ejVar.af()) {
                    agVar = com.google.android.libraries.geo.mapcore.renderer.cg.BLUE_DOT_CALLOUT;
                } else if (ejVar.ai()) {
                    agVar = com.google.android.libraries.geo.mapcore.renderer.cg.STARS;
                } else if (com.google.android.libraries.navigation.internal.qk.a.d(ejVar.n()).f13045n) {
                    agVar = com.google.android.libraries.geo.mapcore.renderer.cg.AR_MAPS_LABELS;
                } else {
                    xVarD = com.google.android.libraries.navigation.internal.qk.a.d(ejVar.n());
                    if (com.google.android.libraries.navigation.internal.acj.w.a(xVarD.f13034c) == 5) {
                        mVar = null;
                    } else if (xVarD.f13034c == 4) {
                        mVar = (com.google.android.libraries.navigation.internal.acj.m) xVarD.f13035d;
                    } else {
                        mVar = com.google.android.libraries.navigation.internal.acj.m.f13006a;
                    }
                    if (mVar != null) {
                        if (mVar.f13008b) {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.FRIEND_CLUSTER;
                        } else {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.FRIEND;
                        }
                    } else if (ejVar.ap()) {
                        agVar = com.google.android.libraries.geo.mapcore.renderer.cg.TRANSIT_VEHICLE;
                    } else if (ejVar.u()) {
                        if (ejVar.E()) {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.NAVIGATION_ADS;
                        } else {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.ADS;
                        }
                    } else if (ejVar.J()) {
                        if (ejVar.an()) {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.SEARCH_RESULT_ICONS;
                        } else {
                            agVar = com.google.android.libraries.geo.mapcore.renderer.cg.SEARCH_RESULT_MEASLES;
                        }
                    } else if (ejVar.v()) {
                        agVar = com.google.android.libraries.geo.mapcore.renderer.cg.TRAFFIC_INCIDENTS;
                    } else if (ejVar.D()) {
                        agVar = com.google.android.libraries.geo.mapcore.renderer.cg.MY_MAPS_LABELS;
                    } else if (ejVar.aj()) {
                        agVar = com.google.android.libraries.geo.mapcore.renderer.cg.PLACEMARK_LABELS;
                    } else {
                        agVar = com.google.android.libraries.geo.mapcore.renderer.cg.PLACEMARK_LABELS;
                    }
                }
                com.google.android.libraries.geo.mapcore.renderer.ag agVar3 = agVar;
                ax axVar2 = (ax) c();
                adVar = this.f31416a;
                if (ejVar.ah()) {
                    bcVarQ = bcVarQ2;
                } else {
                    com.google.android.libraries.navigation.internal.ow.di diVar2 = (com.google.android.libraries.navigation.internal.ow.di) adVar;
                    bcVarQ2 = diVar2.q(ejVar.n());
                    com.google.android.libraries.navigation.internal.ace.ed edVarM2 = ejVar.m();
                    if (bcVarQ2 == null) {
                        bcVarQ = bcVarQ2;
                    } else {
                        bcVarQ = bcVarQ2;
                    }
                }
                com.google.android.libraries.navigation.internal.ps.c cVar2 = ((m) ejVar.g()).f31816a;
                com.google.android.libraries.navigation.internal.ya.ar.q(cVar2);
                axVar2.c(ejVar, aiVarD, i8, cVar2, arVarF2, dVar5, arVar, arVar2, auVarB, auVarB2, ejVar.ag(), ejVar.F(), agVar3, dVar, bcVarQ, erVarD2, erVarD, z6);
                return new ca(axVar2);
            }
        }
        return ca.f31589a;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ak
    protected final /* synthetic */ al b() {
        return new ax();
    }
}
