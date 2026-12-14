package com.google.android.libraries.navigation.internal.cx;

import android.content.Context;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.abd.eo;
import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.aco.aj;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aco.ec;
import com.google.android.libraries.navigation.internal.aco.ed;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.fd;
import com.google.android.libraries.navigation.internal.aco.fe;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.aco.fn;
import com.google.android.libraries.navigation.internal.aco.gl;
import com.google.android.libraries.navigation.internal.adh.by;
import com.google.android.libraries.navigation.internal.cs.ag;
import com.google.android.libraries.navigation.internal.cs.ah;
import com.google.android.libraries.navigation.internal.cv.u;
import com.google.android.libraries.navigation.internal.cv.y;
import com.google.android.libraries.navigation.internal.cv.z;
import com.google.android.libraries.navigation.internal.cy.aa;
import com.google.android.libraries.navigation.internal.cy.ac;
import com.google.android.libraries.navigation.internal.hi.v;
import com.google.android.libraries.navigation.internal.hw.t;
import com.google.android.libraries.navigation.internal.nu.au;
import com.google.android.libraries.navigation.internal.pt.af;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.as;
import com.google.android.libraries.navigation.internal.yc.bn;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.gh;
import com.google.android.libraries.navigation.internal.yc.ln;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.lw;
import com.google.android.libraries.navigation.internal.yc.ni;
import com.google.android.libraries.navigation.internal.yc.nj;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.zq.ad;
import com.google.android.libraries.navigation.internal.zq.ae;
import com.google.android.libraries.navigation.internal.zq.ak;
import com.google.android.libraries.navigation.internal.zq.w;
import j$.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import java.util.stream.Stream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f22243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ah f22244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f22245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final an f22246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.cv.n f22247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f22248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final an f22249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.eg.h f22250h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private er f22251i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private er f22252j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private er f22253k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private er f22254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ez f22255m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22256n;

    public o(Context context, com.google.android.libraries.navigation.internal.cv.n nVar, an anVar, com.google.android.libraries.navigation.internal.aei.a aVar, an anVar2, com.google.android.libraries.navigation.internal.eg.h hVar) {
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        this.f22251i = erVar;
        this.f22252j = erVar;
        this.f22253k = erVar;
        this.f22254l = erVar;
        this.f22255m = lw.f40155b;
        this.f22245c = context;
        this.f22246d = anVar;
        this.f22247e = nVar;
        this.f22248f = aVar;
        this.f22249g = anVar2;
        com.google.android.libraries.navigation.internal.cv.b bVar = (com.google.android.libraries.navigation.internal.cv.b) nVar;
        this.f22256n = bVar.f22145e;
        this.f22250h = hVar;
        au auVar = bVar.f22146f;
        if (auVar != null) {
            this.f22244b = new ah(context, auVar, bVar.f22144d);
        }
    }

    private static String g(int i7) {
        double dRound = Math.round((((double) i7) * 0.0011d) * 10.0d) / 10.0d;
        return dRound == Math.floor(dRound) ? Integer.toString((int) dRound) : Double.toString(dRound);
    }

    /* JADX WARN: Code duplicated, block: B:162:0x037a  */
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:250:0x0562  */
    /* JADX WARN: Code duplicated, block: B:252:0x056a  */
    /* JADX WARN: Code duplicated, block: B:276:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x056d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x010d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0113  */
    /* JADX WARN: Code duplicated, block: B:77:0x0116  */
    /* JADX WARN: Code duplicated, block: B:79:0x011a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0126  */
    /* JADX WARN: Code duplicated, block: B:84:0x012c  */
    /* JADX WARN: Code duplicated, block: B:85:0x012e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0131 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0133  */
    /* JADX WARN: Code duplicated, block: B:91:0x0138  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void h() {
        int i7;
        ev evVar;
        cf cfVar;
        nj njVar;
        Iterator it;
        Iterator it2;
        String string;
        String string2;
        aa aaVarC;
        er erVar;
        int i8;
        er erVar2;
        int i9;
        int i10;
        int i11;
        int i12;
        com.google.android.libraries.navigation.internal.cy.m mVar;
        int iA;
        boolean z6;
        com.google.android.libraries.navigation.internal.abf.c cVar;
        o oVar = this;
        u uVar = oVar.f22243a;
        if (uVar == null) {
            return;
        }
        er erVar3 = oVar.f22251i;
        er erVar4 = oVar.f22252j;
        com.google.android.libraries.navigation.internal.yc.ev evVar2 = new com.google.android.libraries.navigation.internal.yc.ev();
        int i13 = 0;
        while (i13 < erVar3.size()) {
            com.google.android.libraries.navigation.internal.abg.j jVar = (com.google.android.libraries.navigation.internal.abg.j) erVar3.get(i13);
            com.google.android.libraries.navigation.internal.yc.ev evVar3 = new com.google.android.libraries.navigation.internal.yc.ev();
            int i14 = 0;
            while (i14 < jVar.f10491e.size()) {
                com.google.android.libraries.navigation.internal.abg.f fVar = (com.google.android.libraries.navigation.internal.abg.f) jVar.f10491e.get(i14);
                em emVar = new em();
                for (com.google.android.libraries.navigation.internal.abg.d dVar : fVar.f10480e) {
                    if (!erVar4.isEmpty()) {
                        String str = dVar.f10473e;
                        if (i13 < erVar4.size()) {
                            com.google.android.libraries.navigation.internal.abf.h hVar = (com.google.android.libraries.navigation.internal.abf.h) erVar4.get(i13);
                            if (i14 >= hVar.f10431c.size() || (cVar = (com.google.android.libraries.navigation.internal.abf.c) Collections.unmodifiableMap(new by(((com.google.android.libraries.navigation.internal.abf.f) hVar.f10431c.get(i14)).f10426c, com.google.android.libraries.navigation.internal.abf.f.f10423d)).get(str)) == null) {
                                cVar = com.google.android.libraries.navigation.internal.abf.c.DECORATION_RELEVANCE_STATE_UNSPECIFIED;
                            }
                        } else {
                            cVar = com.google.android.libraries.navigation.internal.abf.c.DECORATION_RELEVANCE_STATE_UNSPECIFIED;
                        }
                        if (cVar == com.google.android.libraries.navigation.internal.abf.c.PASSED) {
                            continue;
                        }
                    }
                    com.google.android.libraries.navigation.internal.zq.an anVar = dVar.f10474f;
                    if (anVar == null) {
                        anVar = com.google.android.libraries.navigation.internal.zq.an.f42659a;
                    }
                    int i15 = anVar.f42661b;
                    if (i15 == 1) {
                        mVar = com.google.android.libraries.navigation.internal.cy.m.HEIGHT_RESTRICTION;
                    } else if (i15 == 2) {
                        mVar = com.google.android.libraries.navigation.internal.cy.m.WEIGHT_RESTRICTION;
                    } else if (i15 == 7) {
                        mVar = com.google.android.libraries.navigation.internal.cy.m.HAZMAT_RESTRICTION;
                    } else if (i15 == 6) {
                        mVar = com.google.android.libraries.navigation.internal.cy.m.TRUCKS_PROHIBITED_RESTRICTION;
                    } else if (i15 == 3) {
                        mVar = com.google.android.libraries.navigation.internal.cy.m.MARKED_BIKE_LANE;
                    } else if (i15 == 4) {
                        mVar = com.google.android.libraries.navigation.internal.cy.m.COMBINED_BIKE_LANE;
                    } else if (i15 == 5) {
                        mVar = com.google.android.libraries.navigation.internal.cy.m.STAIRS;
                    } else if (i15 == 8) {
                        mVar = com.google.android.libraries.navigation.internal.cy.m.HOV;
                    } else if (i15 == 11) {
                        mVar = com.google.android.libraries.navigation.internal.cy.m.LOW_DATA_QUALITY_ZONE;
                    } else if (i15 == 10) {
                        mVar = com.google.android.libraries.navigation.internal.cy.m.FLYOVER;
                    } else if (i15 == 9) {
                        mVar = com.google.android.libraries.navigation.internal.cy.m.UNPAVED_ROAD;
                    } else if (i15 != 12) {
                        i12 = anVar.f42661b;
                        if (i12 == 13) {
                            mVar = com.google.android.libraries.navigation.internal.cy.m.NARROW_ROAD;
                        } else if (i12 != 14) {
                            mVar = com.google.android.libraries.navigation.internal.cy.m.UNKNOWN;
                        } else {
                            iA = ad.a(((ae) anVar.f42662c).f42646b);
                            if (iA == 0) {
                                iA = ad.f42641a;
                            }
                            if (iA != ad.f42642b) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (iA != 0) {
                                throw null;
                            }
                            if (z6) {
                                mVar = com.google.android.libraries.navigation.internal.cy.m.ETC_ONLY_TOLL_GATE;
                            } else {
                                mVar = com.google.android.libraries.navigation.internal.cy.m.UNKNOWN;
                            }
                        }
                    } else {
                        int iA2 = com.google.android.libraries.navigation.internal.zp.p.a(((w) anVar.f42662c).f42692b);
                        if (iA2 == 0) {
                            iA2 = com.google.android.libraries.navigation.internal.zp.p.f42607a;
                        }
                        boolean z7 = iA2 == com.google.android.libraries.navigation.internal.zp.p.f42609c;
                        if (iA2 == 0) {
                            throw null;
                        }
                        if (z7) {
                            mVar = com.google.android.libraries.navigation.internal.cy.m.ICY_ROAD;
                        } else {
                            i12 = anVar.f42661b;
                            if (i12 == 13) {
                                mVar = com.google.android.libraries.navigation.internal.cy.m.NARROW_ROAD;
                            } else if (i12 != 14) {
                                mVar = com.google.android.libraries.navigation.internal.cy.m.UNKNOWN;
                            } else {
                                iA = ad.a(((ae) anVar.f42662c).f42646b);
                                if (iA == 0) {
                                    iA = ad.f42641a;
                                }
                                if (iA != ad.f42642b) {
                                    z6 = false;
                                } else {
                                    z6 = true;
                                }
                                if (iA != 0) {
                                    throw null;
                                }
                                if (z6) {
                                    mVar = com.google.android.libraries.navigation.internal.cy.m.ETC_ONLY_TOLL_GATE;
                                } else {
                                    mVar = com.google.android.libraries.navigation.internal.cy.m.UNKNOWN;
                                }
                            }
                        }
                    }
                    int iOrdinal = mVar.ordinal();
                    if (iOrdinal == 6 || iOrdinal == 7 || iOrdinal == 8 || iOrdinal == 10) {
                        com.google.android.libraries.navigation.internal.zq.an anVar2 = dVar.f10474f;
                        if (anVar2 == null) {
                            anVar2 = com.google.android.libraries.navigation.internal.zq.an.f42659a;
                        }
                        com.google.android.libraries.navigation.internal.abg.c cVar2 = dVar.f10471c == 3 ? (com.google.android.libraries.navigation.internal.abg.c) dVar.f10472d : com.google.android.libraries.navigation.internal.abg.c.f10463a;
                        com.google.android.libraries.navigation.internal.cy.g gVar = new com.google.android.libraries.navigation.internal.cy.g();
                        gVar.e(cVar2.f10466c);
                        gVar.d(cVar2.f10467d);
                        gVar.c(dVar.f10473e);
                        gVar.b(mVar);
                        gVar.f22342b = anVar2;
                        emVar.h(gVar.a());
                        erVar3 = erVar3;
                    }
                }
                er erVar5 = erVar3;
                er erVarT = er.t(com.google.android.libraries.navigation.internal.cy.m.HEIGHT_RESTRICTION, com.google.android.libraries.navigation.internal.cy.m.WEIGHT_RESTRICTION, com.google.android.libraries.navigation.internal.cy.m.HAZMAT_RESTRICTION, com.google.android.libraries.navigation.internal.cy.m.TRUCKS_PROHIBITED_RESTRICTION);
                if (emVar.g().isEmpty()) {
                    erVar = erVar4;
                } else {
                    er erVarG = emVar.g();
                    ArrayList arrayList = new ArrayList();
                    int i16 = ((lr) erVarT).f40144c;
                    ni niVarF = ni.f();
                    int i17 = 0;
                    while (i17 < i16) {
                        com.google.android.libraries.navigation.internal.cy.m mVar2 = (com.google.android.libraries.navigation.internal.cy.m) erVarT.get(i17);
                        int i18 = ((lr) erVarG).f40144c;
                        er erVar6 = erVarT;
                        int i19 = 0;
                        while (true) {
                            i8 = i17 + 1;
                            if (i19 < i18) {
                                ac acVar = (ac) erVarG.get(i19);
                                er erVar7 = erVar4;
                                if (acVar.c() != mVar2) {
                                    erVar2 = erVarG;
                                    i9 = i16;
                                } else {
                                    ni niVarF2 = ni.f();
                                    erVar2 = erVarG;
                                    int iB = acVar.b();
                                    i9 = i16;
                                    int iB2 = acVar.b() + acVar.a();
                                    if (iB < iB2) {
                                        niVarF2.a(ln.c(Integer.valueOf(iB), Integer.valueOf(iB2)));
                                        niVarF2.d(niVarF.e());
                                        Iterator it3 = niVarF2.e().iterator();
                                        int i20 = 0;
                                        while (it3.hasNext()) {
                                            ln lnVar = (ln) it3.next();
                                            Iterator it4 = it3;
                                            com.google.android.libraries.navigation.internal.cy.g gVar2 = new com.google.android.libraries.navigation.internal.cy.g();
                                            gVar2.e(((Integer) lnVar.e()).intValue());
                                            gVar2.d(((Integer) lnVar.f()).intValue() - ((Integer) lnVar.e()).intValue());
                                            gVar2.c(String.format(Locale.US, "%s-%d", acVar.f(), Integer.valueOf(i20)));
                                            gVar2.b(mVar2);
                                            gVar2.f22342b = acVar.d();
                                            acVar.e();
                                            gVar2.f22341a = null;
                                            arrayList.add(gVar2.a());
                                            i18 = i18;
                                            it3 = it4;
                                            i20++;
                                            i17 = i17;
                                        }
                                        i10 = i17;
                                        i11 = i18;
                                        niVarF.b(niVarF2.e());
                                    }
                                    i19++;
                                    erVar4 = erVar7;
                                    erVarG = erVar2;
                                    i18 = i11;
                                    i16 = i9;
                                    i17 = i10;
                                }
                                i10 = i17;
                                i11 = i18;
                                i19++;
                                erVar4 = erVar7;
                                erVarG = erVar2;
                                i18 = i11;
                                i16 = i9;
                                i17 = i10;
                            }
                        }
                        erVarT = erVar6;
                        i17 = i8;
                    }
                    erVar = erVar4;
                    Collections.sort(arrayList, new Comparator() { // from class: com.google.android.libraries.navigation.internal.cr.bq
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return Integer.compare(((com.google.android.libraries.navigation.internal.cy.ac) obj).b(), ((com.google.android.libraries.navigation.internal.cy.ac) obj2).b());
                        }
                    });
                    evVar3.e(Integer.valueOf(i14), er.o(arrayList));
                }
                i14++;
                erVar3 = erVar5;
                erVar4 = erVar;
            }
            er erVar8 = erVar3;
            er erVar9 = erVar4;
            if (!evVar3.d().isEmpty()) {
                evVar2.e(Long.valueOf(jVar.f10489c), evVar3.d());
            }
            i13++;
            erVar3 = erVar8;
            erVar4 = erVar9;
        }
        ez ezVarD = evVar2.d();
        com.google.android.libraries.navigation.internal.yc.ev evVar4 = new com.google.android.libraries.navigation.internal.yc.ev();
        nj njVarListIterator = ezVarD.entrySet().listIterator();
        while (njVarListIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) njVarListIterator.next();
            com.google.android.libraries.navigation.internal.yc.ev evVar5 = new com.google.android.libraries.navigation.internal.yc.ev();
            Iterator it5 = ((Map) entry.getValue()).entrySet().iterator();
            while (it5.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it5.next();
                em emVar2 = new em();
                Iterator it6 = ((List) entry2.getValue()).iterator();
                while (it6.hasNext()) {
                    ac acVar2 = (ac) it6.next();
                    Context context = oVar.f22245c;
                    com.google.android.libraries.navigation.internal.zq.an anVarD = acVar2.d();
                    if (anVarD == null) {
                        njVar = njVarListIterator;
                        it = it5;
                        it2 = it6;
                    } else {
                        int i21 = anVarD.f42661b;
                        if (i21 == 1) {
                            int iA3 = com.google.android.libraries.navigation.internal.zo.b.a(((com.google.android.libraries.navigation.internal.zq.k) anVarD.f42662c).f42678c);
                            if (iA3 == 0) {
                                iA3 = com.google.android.libraries.navigation.internal.zo.b.f42508a;
                            }
                            if (iA3 == com.google.android.libraries.navigation.internal.zo.b.f42510c) {
                                evVar = ev.LEGEND_STYLE_ROUTE_DECORATION_TRUCK_HEIGHT_RESTRICTION_YELLOW_CAUTION_CALLOUT_ICON;
                            } else if (iA3 == com.google.android.libraries.navigation.internal.zo.b.f42511d) {
                                evVar = ev.LEGEND_STYLE_ROUTE_DECORATION_TRUCK_HEIGHT_RESTRICTION_RED_HAZARD_CALLOUT_ICON;
                            } else {
                                evVar = null;
                            }
                            i7 = 6;
                        } else if (i21 == 2) {
                            int iA4 = com.google.android.libraries.navigation.internal.zo.b.a(((ak) anVarD.f42662c).f42655c);
                            if (iA4 == 0) {
                                iA4 = com.google.android.libraries.navigation.internal.zo.b.f42508a;
                            }
                            if (iA4 == com.google.android.libraries.navigation.internal.zo.b.f42511d) {
                                evVar = ev.LEGEND_STYLE_ROUTE_DECORATION_TRUCK_WEIGHT_RESTRICTION_RED_HAZARD_CALLOUT_ICON;
                            } else {
                                evVar = null;
                            }
                            i7 = 6;
                        } else if (i21 == 7) {
                            evVar = ev.LEGEND_STYLE_ROUTE_DECORATION_TRUCK_HAZMAT_RESTRICTION_RED_HAZARD_CALLOUT_ICON;
                            i7 = 6;
                        } else {
                            i7 = 6;
                            evVar = i21 == 6 ? ev.LEGEND_STYLE_ROUTE_DECORATION_TRUCK_PROHIBITED_RESTRICTION_RED_HAZARD_CALLOUT_ICON : null;
                        }
                        int iOrdinal2 = acVar2.c().ordinal();
                        if (iOrdinal2 == i7) {
                            cfVar = com.google.android.libraries.navigation.internal.adz.j.f15914s;
                        } else if (iOrdinal2 == 7) {
                            cfVar = com.google.android.libraries.navigation.internal.adz.j.f15916u;
                        } else if (iOrdinal2 != 8) {
                            cfVar = iOrdinal2 != 10 ? null : com.google.android.libraries.navigation.internal.adz.j.f15915t;
                        } else {
                            cfVar = com.google.android.libraries.navigation.internal.adz.j.f15913r;
                        }
                        int i22 = anVarD.f42661b;
                        njVar = njVarListIterator;
                        if (i22 == 1) {
                            int i23 = ((com.google.android.libraries.navigation.internal.zq.k) anVarD.f42662c).f42677b;
                            if (i23 > 0) {
                                Integer[] numArrL = l(i23);
                                it = it5;
                                Integer num = numArrL[0];
                                num.intValue();
                                Integer num2 = numArrL[1];
                                if (num2.intValue() > 0) {
                                    it2 = it6;
                                    string = context.getResources().getString(com.google.android.libraries.navigation.internal.ca.g.f21535x, num, num2);
                                } else {
                                    it2 = it6;
                                    string = context.getResources().getString(com.google.android.libraries.navigation.internal.ca.g.f21534w, num);
                                }
                            } else {
                                it = it5;
                                it2 = it6;
                                string = context.getString(com.google.android.libraries.navigation.internal.ca.g.A);
                            }
                        } else {
                            it = it5;
                            it2 = it6;
                            if (i22 == 2) {
                                int i24 = ((ak) anVarD.f42662c).f42654b;
                                string = i24 > 0 ? context.getResources().getString(com.google.android.libraries.navigation.internal.ca.g.J, g(i24)) : context.getString(com.google.android.libraries.navigation.internal.ca.g.I);
                            } else if (i22 == 7) {
                                string = context.getString(com.google.android.libraries.navigation.internal.ca.g.f21533v);
                            } else {
                                string = i22 == 6 ? context.getString(com.google.android.libraries.navigation.internal.ca.g.G) : null;
                            }
                        }
                        int i25 = anVarD.f42661b;
                        if (i25 == 1) {
                            Object obj = anVarD.f42662c;
                            if (((com.google.android.libraries.navigation.internal.zq.k) obj).f42677b > 0) {
                                Integer[] numArrL2 = l((i25 == 1 ? (com.google.android.libraries.navigation.internal.zq.k) obj : com.google.android.libraries.navigation.internal.zq.k.f42675a).f42677b);
                                Integer num3 = numArrL2[0];
                                num3.intValue();
                                Integer num4 = numArrL2[1];
                                string2 = context.getString(com.google.android.libraries.navigation.internal.ca.g.f21515d, num4.intValue() > 0 ? context.getResources().getString(com.google.android.libraries.navigation.internal.ca.g.f21536y, num3, num4) : context.getResources().getString(com.google.android.libraries.navigation.internal.ca.g.f21537z, num3));
                            } else {
                                string2 = context.getString(com.google.android.libraries.navigation.internal.ca.g.f21514c);
                            }
                        } else {
                            if (i25 == 2) {
                                Object obj2 = anVarD.f42662c;
                                string2 = ((ak) obj2).f42654b > 0 ? context.getString(com.google.android.libraries.navigation.internal.ca.g.f21518g, context.getResources().getString(com.google.android.libraries.navigation.internal.ca.g.K, g((i25 == 2 ? (ak) obj2 : ak.f42652a).f42654b))) : context.getString(com.google.android.libraries.navigation.internal.ca.g.f21517f);
                            } else if (i25 == 7) {
                                string2 = context.getString(com.google.android.libraries.navigation.internal.ca.g.f21513b);
                            } else {
                                string2 = i25 == 6 ? context.getString(com.google.android.libraries.navigation.internal.ca.g.f21516e) : "";
                            }
                            if (evVar != null || cfVar == null) {
                                uVar = uVar;
                                evVar4 = evVar4;
                                aaVarC = null;
                            } else if (string != null) {
                                af afVar = af.POLYLINE_DECORATION;
                                String strF = acVar2.f();
                                int iB3 = acVar2.b();
                                int iA5 = acVar2.a();
                                uVar = uVar;
                                com.google.android.libraries.navigation.internal.cy.m mVarC = acVar2.c();
                                com.google.android.libraries.navigation.internal.zq.an anVarD2 = acVar2.d();
                                evVar4 = evVar4;
                                com.google.android.libraries.navigation.internal.cy.p pVarA = aa.r().a(ev.LEGEND_STYLE_ROUTE_DECORATION_CALLOUT_LAYOUT);
                                pVarA.e(evVar);
                                pVarA.g(ev.LEGEND_STYLE_ROUTE_DECORATION_CALLOUT_TITLE);
                                com.google.android.libraries.navigation.internal.cy.c cVar3 = (com.google.android.libraries.navigation.internal.cy.c) pVarA;
                                cVar3.f22289d = string;
                                cVar3.f22290e = string2;
                                cVar3.f22288c = 0;
                                pVarA.h(afVar);
                                cVar3.f22291f = cfVar;
                                pVarA.b(iB3);
                                pVarA.f(iA5);
                                pVarA.d(strF);
                                cVar3.f22293h = mVarC;
                                cVar3.f22294i = anVarD2;
                                cVar3.f22295j = null;
                                aaVarC = pVarA.c();
                            }
                            if (aaVarC != null) {
                                emVar2.h(aaVarC);
                            }
                            oVar = this;
                            njVarListIterator = njVar;
                            it5 = it;
                            it6 = it2;
                            uVar = uVar;
                            evVar4 = evVar4;
                        }
                        if (evVar != null) {
                            uVar = uVar;
                            evVar4 = evVar4;
                            aaVarC = null;
                        } else {
                            uVar = uVar;
                            evVar4 = evVar4;
                            aaVarC = null;
                        }
                        if (aaVarC != null) {
                            emVar2.h(aaVarC);
                        }
                        oVar = this;
                        njVarListIterator = njVar;
                        it5 = it;
                        it6 = it2;
                        uVar = uVar;
                        evVar4 = evVar4;
                    }
                    aaVarC = null;
                    if (aaVarC != null) {
                        emVar2.h(aaVarC);
                    }
                    oVar = this;
                    njVarListIterator = njVar;
                    it5 = it;
                    it6 = it2;
                    uVar = uVar;
                    evVar4 = evVar4;
                }
                evVar5.e((Integer) entry2.getKey(), emVar2.g());
                oVar = this;
                uVar = uVar;
            }
            com.google.android.libraries.navigation.internal.yc.ev evVar6 = evVar4;
            evVar6.e((Long) entry.getKey(), evVar5.d());
            oVar = this;
            evVar4 = evVar6;
            njVarListIterator = njVarListIterator;
            uVar = uVar;
        }
        u uVar2 = uVar;
        ez ezVarD2 = evVar4.d();
        ez[] ezVarArr = {lw.f40155b};
        com.google.android.libraries.navigation.internal.yc.ev evVar7 = new com.google.android.libraries.navigation.internal.yc.ev();
        evVar7.b(ezVarD2);
        nj njVarListIterator2 = ezVarArr[0].entrySet().listIterator();
        while (njVarListIterator2.hasNext()) {
            Map.Entry entry3 = (Map.Entry) njVarListIterator2.next();
            Map map = (Map) ezVarD2.get(entry3.getKey());
            if (map == null) {
                evVar7.f(entry3);
            } else {
                com.google.android.libraries.navigation.internal.yc.ev evVar8 = new com.google.android.libraries.navigation.internal.yc.ev();
                evVar8.b(map);
                for (Integer num5 : ((Map) entry3.getValue()).keySet()) {
                    num5.intValue();
                    List list = (List) map.get(num5);
                    if (list == null) {
                        evVar8.e(num5, (List) ((Map) entry3.getValue()).get(num5));
                    } else {
                        em emVar3 = new em();
                        emVar3.j(list);
                        emVar3.j((Iterable) ((Map) entry3.getValue()).get(num5));
                        evVar8.e(num5, emVar3.g());
                    }
                }
                evVar7.e((Long) entry3.getKey(), evVar8.c());
            }
        }
        ez ezVarC = evVar7.c();
        Stream streamFlatMap = this.f22255m.values().stream().flatMap(new Function() { // from class: com.google.android.libraries.navigation.internal.cx.f
            @Override // java.util.function.Function
            public final Object apply(Object obj3) {
                return ((Map) obj3).values().stream();
            }
        }).flatMap(new Function() { // from class: com.google.android.libraries.navigation.internal.cx.g
            @Override // java.util.function.Function
            public final Object apply(Object obj3) {
                return ((List) obj3).stream();
            }
        });
        int i26 = er.f39868d;
        Collector collector = bn.f39750a;
        if (j((er) streamFlatMap.collect(collector), (er) ezVarC.values().stream().flatMap(new Function() { // from class: com.google.android.libraries.navigation.internal.cx.h
            @Override // java.util.function.Function
            public final Object apply(Object obj3) {
                return ((Map) obj3).values().stream();
            }
        }).flatMap(new Function() { // from class: com.google.android.libraries.navigation.internal.cx.i
            @Override // java.util.function.Function
            public final Object apply(Object obj3) {
                return ((List) obj3).stream();
            }
        }).collect(collector))) {
            uVar2.l(ezVarC);
            this.f22255m = ezVarC;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0290  */
    /* JADX WARN: Code duplicated, block: B:102:0x0295  */
    /* JADX WARN: Code duplicated, block: B:105:0x029b  */
    /* JADX WARN: Code duplicated, block: B:110:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:115:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:124:0x0314  */
    /* JADX WARN: Code duplicated, block: B:127:0x031a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0320  */
    /* JADX WARN: Code duplicated, block: B:130:0x0325  */
    /* JADX WARN: Code duplicated, block: B:133:0x032b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0331  */
    /* JADX WARN: Code duplicated, block: B:143:0x034a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0350  */
    /* JADX WARN: Code duplicated, block: B:146:0x0354  */
    /* JADX WARN: Code duplicated, block: B:148:0x0358  */
    /* JADX WARN: Code duplicated, block: B:149:0x035b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0360 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0362  */
    /* JADX WARN: Code duplicated, block: B:156:0x0368  */
    /* JADX WARN: Code duplicated, block: B:157:0x037f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0388  */
    /* JADX WARN: Code duplicated, block: B:161:0x038e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0393  */
    /* JADX WARN: Code duplicated, block: B:165:0x0399  */
    /* JADX WARN: Code duplicated, block: B:168:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:170:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:171:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:174:0x03af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:178:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:180:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:219:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:222:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:225:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:227:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:228:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:231:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:234:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:236:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:239:0x0509  */
    /* JADX WARN: Code duplicated, block: B:243:0x051d  */
    /* JADX WARN: Code duplicated, block: B:254:0x0541  */
    /* JADX WARN: Code duplicated, block: B:352:0x076b  */
    /* JADX WARN: Code duplicated, block: B:354:0x077c  */
    /* JADX WARN: Code duplicated, block: B:360:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:363:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:364:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:366:0x0807 A[LOOP:2: B:365:0x0805->B:366:0x0807, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:370:0x0829  */
    /* JADX WARN: Code duplicated, block: B:372:0x083e A[LOOP:0: B:10:0x0033->B:372:0x083e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:395:0x053b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x085f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x0859 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x077f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x022f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0237  */
    /* JADX WARN: Code duplicated, block: B:74:0x023d  */
    /* JADX WARN: Code duplicated, block: B:75:0x023f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0244  */
    /* JADX WARN: Code duplicated, block: B:80:0x0248  */
    /* JADX WARN: Code duplicated, block: B:81:0x024d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0253  */
    /* JADX WARN: Code duplicated, block: B:86:0x0259  */
    /* JADX WARN: Code duplicated, block: B:88:0x025d  */
    /* JADX WARN: Code duplicated, block: B:91:0x026a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0274  */
    /* JADX WARN: Code duplicated, block: B:94:0x0279  */
    /* JADX WARN: Code duplicated, block: B:97:0x027f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0286  */
    /* JADX WARN: Multi-variable type inference failed */
    private final void i(final int i7) {
        er erVar;
        ArrayList arrayList;
        int i8;
        y yVar;
        er erVarG;
        com.google.android.libraries.navigation.internal.oc.j jVar;
        er erVarB;
        int i9;
        int i10;
        boolean z6;
        int i11;
        com.google.android.libraries.navigation.internal.cy.i iVar;
        com.google.android.libraries.navigation.internal.cy.k kVar;
        com.google.android.libraries.navigation.internal.cv.p pVarA;
        fs fsVar;
        er erVar2;
        int size;
        int i12;
        com.google.android.libraries.navigation.internal.oc.j jVarC;
        er erVar3;
        er erVarQ;
        com.google.android.libraries.navigation.internal.cv.r rVar;
        em emVar;
        com.google.android.libraries.navigation.internal.cv.b bVar;
        au auVar;
        com.google.android.libraries.navigation.internal.mb.b bVar2;
        er erVar4;
        au auVar2;
        Context context;
        com.google.android.libraries.navigation.internal.mb.b bVar3;
        com.google.android.libraries.navigation.internal.gk.d dVar;
        ah ahVar;
        ej ejVar;
        au auVar3;
        Context context2;
        com.google.android.libraries.navigation.internal.mb.b bVar4;
        fn fnVarB;
        boolean z7;
        com.google.android.libraries.navigation.internal.aco.ev evVar;
        int i13;
        int i14;
        ff ffVar;
        fe feVar;
        com.google.android.libraries.navigation.internal.bt.e eVarB;
        final com.google.android.libraries.navigation.internal.cw.b bVar5;
        String strD;
        com.google.android.libraries.navigation.internal.cw.a aVar;
        String strE;
        ff ffVar2;
        fe feVar2;
        com.google.android.libraries.navigation.internal.aco.ez ezVar;
        com.google.android.libraries.navigation.internal.aco.ez ezVar2;
        com.google.android.libraries.navigation.internal.hi.d dVar2;
        eo eoVarC;
        String string;
        com.google.android.libraries.navigation.internal.zp.d dVar3;
        com.google.android.libraries.navigation.internal.zp.d dVar4;
        int i15;
        String string2;
        dm dmVarB;
        dm dmVarB2;
        cf cfVar;
        Integer num;
        Integer num2;
        String str;
        ej ejVar2;
        Boolean bool;
        ff ffVar3;
        fe feVar3;
        ed edVar;
        gl glVar;
        aj ajVar;
        boolean z8;
        ed edVar2;
        ec ecVar;
        ed edVar3;
        bm bmVar;
        o oVar = this;
        u uVar = oVar.f22243a;
        if (uVar == null) {
            return;
        }
        em emVar2 = new em();
        ah ahVar2 = oVar.f22244b;
        if (ahVar2 != null && ((Boolean) oVar.f22249g.b(new b()).e(Boolean.FALSE)).booleanValue()) {
            er erVar5 = oVar.f22253k;
            int i16 = ((lr) erVar5).f40144c;
            int i17 = 0;
            while (i17 < i16) {
                y yVar2 = (y) erVar5.get(i17);
                ArrayList arrayList2 = new ArrayList();
                final com.google.android.libraries.navigation.internal.cv.n nVar = oVar.f22247e;
                Context context3 = oVar.f22245c;
                com.google.android.libraries.navigation.internal.eg.h hVar = oVar.f22250h;
                com.google.android.libraries.navigation.internal.cv.p pVarA2 = yVar2.a();
                if (pVarA2 == null || (auVar = (bVar = (com.google.android.libraries.navigation.internal.cv.b) nVar).f22146f) == null || (bVar2 = bVar.f22147g) == null) {
                    erVar = erVar5;
                } else {
                    erVar = erVar5;
                    com.google.android.libraries.navigation.internal.gk.d dVar5 = bVar.f22148h;
                    if (dVar5 != null) {
                        uVar = uVar;
                        er erVar6 = (er) ((com.google.android.libraries.navigation.internal.cv.d) pVarA2).f22155a.stream().filter(new Predicate() { // from class: com.google.android.libraries.navigation.internal.cx.j
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                if (((com.google.android.libraries.navigation.internal.cv.b) nVar).f22151k == null) {
                                    return false;
                                }
                                a.a().booleanValue();
                                return true;
                            }
                        }).collect(bn.f39750a);
                        com.google.android.libraries.navigation.internal.cr.g gVar = new com.google.android.libraries.navigation.internal.cr.g();
                        emVar2 = emVar2;
                        gVar.f21813a = yVar2.c().longValue();
                        gVar.f21829q = (byte) (gVar.f21829q | 1);
                        Objects.requireNonNull(erVar6);
                        gVar.f21814b = erVar6;
                        gVar.f21815c = auVar;
                        Objects.requireNonNull(context3);
                        gVar.f21816d = context3;
                        gVar.f21817e = bVar2;
                        gVar.f21818f = dVar5;
                        gVar.f21822j = ahVar2;
                        gVar.f21819g = bVar.f22149i;
                        gVar.f21820h = null;
                        gVar.f21821i = k(nVar) ? Integer.valueOf(oVar.f22256n) : null;
                        boolean z9 = bVar.f22142b;
                        gVar.f21823k = !z9;
                        byte b7 = gVar.f21829q;
                        gVar.f21824l = z9;
                        gVar.f21826n = bVar.f22144d;
                        gVar.f21829q = (byte) (b7 | 22);
                        gVar.f21825m = yVar2.d();
                        gVar.f21829q = (byte) (gVar.f21829q | 8);
                        Objects.requireNonNull(hVar);
                        gVar.f21827o = hVar;
                        boolean z10 = bVar.f22143c;
                        gVar.f21828p = z10;
                        int i18 = gVar.f21829q | 32;
                        gVar.f21829q = (byte) i18;
                        if (i18 != 63 || (erVar4 = gVar.f21814b) == null || (auVar2 = gVar.f21815c) == null || (context = gVar.f21816d) == null || (bVar3 = gVar.f21817e) == null || (dVar = gVar.f21818f) == null || (ahVar = gVar.f21822j) == null) {
                            throw new IllegalStateException();
                        }
                        ahVar2 = ahVar2;
                        com.google.android.libraries.navigation.internal.cr.h hVar2 = new com.google.android.libraries.navigation.internal.cr.h(gVar.f21813a, erVar4, auVar2, context, bVar3, dVar, gVar.f21819g, null, gVar.f21821i, ahVar, gVar.f21823k, gVar.f21824l, gVar.f21825m, gVar.f21826n, hVar, z10);
                        em emVar3 = new em();
                        er erVar7 = hVar2.f21831b;
                        int size2 = erVar7.size();
                        int i19 = 0;
                        int i20 = 0;
                        while (i19 < size2) {
                            ej ejVar3 = (ej) erVar7.get(i19);
                            com.google.android.libraries.navigation.internal.cw.c cVar = new com.google.android.libraries.navigation.internal.cw.c();
                            Objects.requireNonNull(ejVar3);
                            cVar.f22215a = ejVar3;
                            au auVar4 = hVar2.f21832c;
                            Objects.requireNonNull(auVar4);
                            cVar.f22216b = auVar4;
                            Context context4 = hVar2.f21833d;
                            Objects.requireNonNull(context4);
                            cVar.f22217c = context4;
                            com.google.android.libraries.navigation.internal.mb.b bVar6 = hVar2.f21834e;
                            Objects.requireNonNull(bVar6);
                            cVar.f22218d = bVar6;
                            com.google.android.libraries.navigation.internal.gk.d dVar6 = hVar2.f21835f;
                            Objects.requireNonNull(dVar6);
                            cVar.f22219e = dVar6;
                            cVar.f22220f = hVar2.f21836g;
                            cVar.f22223i = hVar2.f21840k;
                            byte b8 = cVar.f22226l;
                            cVar.f22224j = hVar2.f21843n;
                            cVar.f22226l = (byte) (b8 | 3);
                            cVar.f22221g = null;
                            cVar.f22222h = hVar2.f21838i;
                            com.google.android.libraries.navigation.internal.eg.h hVar3 = hVar2.f21844o;
                            Objects.requireNonNull(hVar3);
                            cVar.f22225k = hVar3;
                            if (cVar.f22226l == 3 && (ejVar = cVar.f22215a) != null && (auVar3 = cVar.f22216b) != null && (context2 = cVar.f22217c) != null && (bVar4 = cVar.f22218d) != null) {
                                er erVar8 = erVar7;
                                com.google.android.libraries.navigation.internal.gk.d dVar7 = cVar.f22219e;
                                if (dVar7 != null) {
                                    int i21 = size2;
                                    int i22 = i17;
                                    ArrayList arrayList3 = arrayList2;
                                    com.google.android.libraries.navigation.internal.cw.d dVar8 = new com.google.android.libraries.navigation.internal.cw.d(ejVar, auVar3, context2, bVar4, dVar7, cVar.f22220f, null, cVar.f22222h, cVar.f22223i, cVar.f22224j, hVar3);
                                    ej ejVar4 = dVar8.f22227a;
                                    au auVar5 = dVar8.f22228b;
                                    Context context5 = dVar8.f22229c;
                                    com.google.android.libraries.navigation.internal.gk.d dVar9 = dVar8.f22231e;
                                    boolean z11 = dVar8.f22236j;
                                    ff ffVar4 = ejVar4.f13731c == 22 ? (ff) ejVar4.f13732d : ff.f13822a;
                                    fu fuVarC = com.google.android.libraries.navigation.internal.bu.l.c(ejVar4);
                                    com.google.android.libraries.navigation.internal.zp.d dVar10 = ffVar4.f13826d;
                                    if ((dVar10 == null ? com.google.android.libraries.navigation.internal.zp.d.f42550a : dVar10).f42553c <= 0) {
                                        fnVarB = fn.b(ejVar4.f13735g);
                                        if (fnVarB == null) {
                                            fnVarB = fn.UNKNOWN;
                                        }
                                        if (fnVarB == fn.ON_ROUTE_PROBLEM) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (z7) {
                                            if (ejVar4.f13731c == 30) {
                                                edVar3 = (ed) ejVar4.f13732d;
                                            } else {
                                                edVar3 = ed.f13711a;
                                            }
                                            bmVar = edVar3.f13714c;
                                            if (bmVar == null) {
                                                bmVar = bm.f13465a;
                                            }
                                            i13 = bmVar.f13468c;
                                            i14 = 0;
                                        } else {
                                            evVar = ffVar4.f13831i;
                                            if (evVar == null) {
                                                evVar = com.google.android.libraries.navigation.internal.aco.ev.f13791a;
                                            }
                                            int i23 = evVar.f13794c;
                                            int i24 = evVar.f13795d;
                                            i13 = i23;
                                            i14 = i24;
                                        }
                                        if (z7) {
                                            if (ejVar4.f13731c == 30) {
                                                edVar2 = (ed) ejVar4.f13732d;
                                            } else {
                                                edVar2 = ed.f13711a;
                                            }
                                            ecVar = edVar2.f13715d;
                                            if (ecVar == null) {
                                                ecVar = ec.f13706a;
                                            }
                                            eVarB = com.google.android.libraries.navigation.internal.bt.e.a(ecVar, auVar5);
                                        } else {
                                            if (ejVar4.f13731c == 22) {
                                                ffVar = (ff) ejVar4.f13732d;
                                            } else {
                                                ffVar = ff.f13822a;
                                            }
                                            feVar = ffVar.f13833k;
                                            if (feVar == null) {
                                                feVar = fe.f13816a;
                                            }
                                            eVarB = com.google.android.libraries.navigation.internal.bt.e.b(feVar, auVar5);
                                        }
                                        if (eVarB.f21235b) {
                                            if ((ejVar4.f13730b & 131072) != 0) {
                                                strD = com.google.android.libraries.navigation.internal.bu.l.d(ejVar4, z11);
                                                if (aq.c(strD)) {
                                                    emVar3 = emVar3;
                                                    aVar = new com.google.android.libraries.navigation.internal.cw.a();
                                                    aVar.f22197a = Integer.valueOf(i13);
                                                    aVar.f22198b = Integer.valueOf(i14);
                                                    Objects.requireNonNull(strD);
                                                    aVar.f22199c = strD;
                                                    aVar.f22200d = ejVar4;
                                                    if (dVar8.f22235i || com.google.android.libraries.navigation.internal.bu.l.e(ejVar4).isEmpty()) {
                                                        strE = null;
                                                    } else {
                                                        strE = com.google.android.libraries.navigation.internal.bu.l.f(ejVar4).isEmpty() ? com.google.android.libraries.navigation.internal.bu.l.e(ejVar4) : com.google.android.libraries.navigation.internal.bu.l.e(ejVar4) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + com.google.android.libraries.navigation.internal.bu.l.f(ejVar4);
                                                        strE.isEmpty();
                                                    }
                                                    aVar.f22204h = strE;
                                                    if (z7) {
                                                        if (eVarB.f21236c) {
                                                            dVar3 = ffVar4.f13826d;
                                                            if (dVar3 == null) {
                                                                dVar4 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                                                            } else {
                                                                dVar4 = dVar3;
                                                            }
                                                            if (dVar4.f42553c != 0) {
                                                                if (dVar3 == null) {
                                                                    dVar3 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                                                                }
                                                                i15 = dVar3.f42553c;
                                                                if (i15 > 0) {
                                                                    string2 = context5.getString(com.google.android.libraries.navigation.internal.qa.e.f33220h, t.c(context5.getResources(), i15, 2).toString());
                                                                } else {
                                                                    string2 = null;
                                                                }
                                                                aVar.f22203g = string2;
                                                                aVar.a(Boolean.TRUE);
                                                            } else {
                                                                if (ejVar4.f13731c == 22) {
                                                                    ffVar2 = (ff) ejVar4.f13732d;
                                                                } else {
                                                                    ffVar2 = ff.f13822a;
                                                                }
                                                                feVar2 = ffVar2.f13833k;
                                                                if (feVar2 == null) {
                                                                    feVar2 = fe.f13816a;
                                                                }
                                                                if (com.google.android.libraries.navigation.internal.bt.e.b(feVar2, auVar5).f21236c) {
                                                                    ezVar = ffVar2.f13835m;
                                                                    if (ezVar == null) {
                                                                        ezVar2 = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                                                    } else {
                                                                        ezVar2 = ezVar;
                                                                    }
                                                                    if (ezVar2.f13804c <= 0) {
                                                                        aVar.a(Boolean.TRUE);
                                                                    } else {
                                                                        if (ezVar == null) {
                                                                            ezVar = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                                                        }
                                                                        if (ezVar.f13807f) {
                                                                            com.google.android.libraries.navigation.internal.mb.b bVar7 = dVar8.f22230d;
                                                                            dVar2 = dVar8.f22232f;
                                                                            com.google.android.libraries.navigation.internal.eg.h hVar4 = dVar8.f22237k;
                                                                            aVar.a(Boolean.TRUE);
                                                                            if (dVar2 == null) {
                                                                            }
                                                                        } else {
                                                                            aVar.a(Boolean.TRUE);
                                                                        }
                                                                    }
                                                                } else {
                                                                    aVar.a(Boolean.TRUE);
                                                                }
                                                            }
                                                        } else {
                                                            if (ejVar4.f13731c == 22) {
                                                                ffVar2 = (ff) ejVar4.f13732d;
                                                            } else {
                                                                ffVar2 = ff.f13822a;
                                                            }
                                                            feVar2 = ffVar2.f13833k;
                                                            if (feVar2 == null) {
                                                                feVar2 = fe.f13816a;
                                                            }
                                                            if (com.google.android.libraries.navigation.internal.bt.e.b(feVar2, auVar5).f21236c) {
                                                                aVar.a(Boolean.TRUE);
                                                            } else {
                                                                ezVar = ffVar2.f13835m;
                                                                if (ezVar == null) {
                                                                    ezVar2 = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                                                } else {
                                                                    ezVar2 = ezVar;
                                                                }
                                                                if (ezVar2.f13804c <= 0) {
                                                                    aVar.a(Boolean.TRUE);
                                                                } else {
                                                                    if (ezVar == null) {
                                                                        ezVar = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                                                    }
                                                                    if (ezVar.f13807f) {
                                                                        com.google.android.libraries.navigation.internal.mb.b bVar8 = dVar8.f22230d;
                                                                        dVar2 = dVar8.f22232f;
                                                                        com.google.android.libraries.navigation.internal.eg.h hVar5 = dVar8.f22237k;
                                                                        aVar.a(Boolean.TRUE);
                                                                        if (dVar2 == null && dVar9.u().g() && !hVar5.e(dVar9.u().f()).isEmpty() && dVar9.H().f16710h) {
                                                                            com.google.android.libraries.navigation.internal.aco.ez ezVar3 = (ejVar4.f13731c == 22 ? (ff) ejVar4.f13732d : ff.f13822a).f13835m;
                                                                            if (ezVar3 == null) {
                                                                                ezVar3 = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                                                            }
                                                                            long j7 = ezVar3.f13804c;
                                                                            if (j7 >= 1 && (eoVarC = dVar9.u().c()) != null) {
                                                                                int i25 = eoVarC.f10268b;
                                                                                if ((i25 & 2) != 0 && (i25 & 4) != 0) {
                                                                                    gh ghVarW = gh.w(da.c(eoVarC.f10270d).b(new as() { // from class: com.google.android.libraries.navigation.internal.cw.e
                                                                                        @Override // com.google.android.libraries.navigation.internal.ya.as
                                                                                        public final boolean a(Object obj) {
                                                                                            return ((Long) obj).longValue() > 0;
                                                                                        }
                                                                                    }).e());
                                                                                    Long lValueOf = Long.valueOf(j7);
                                                                                    an anVarH = an.h((Long) ghVarW.floor(lValueOf));
                                                                                    Long l6 = (Long) anVarH.e(lValueOf);
                                                                                    long jLongValue = l6.longValue();
                                                                                    v vVar = com.google.android.libraries.navigation.internal.hi.y.bT;
                                                                                    List listK = dVar2.k(vVar, new ArrayList());
                                                                                    if (listK.size() < eoVarC.f10269c) {
                                                                                        string = context5.getString(anVarH.g() ? com.google.android.libraries.navigation.internal.qa.e.f33217e : com.google.android.libraries.navigation.internal.qa.e.f33219g, l6);
                                                                                        long epochMilli = bVar8.g().toEpochMilli();
                                                                                        final long millis = epochMilli - Duration.ofDays(1L).toMillis();
                                                                                        if (!da.c(listK).h(new as() { // from class: com.google.android.libraries.navigation.internal.cw.f
                                                                                            @Override // com.google.android.libraries.navigation.internal.ya.as
                                                                                            public final boolean a(Object obj) {
                                                                                                return Long.parseLong((String) obj) > millis;
                                                                                            }
                                                                                        })) {
                                                                                            listK.add(Long.toString(epochMilli));
                                                                                            dVar2.t(vVar, listK);
                                                                                        }
                                                                                    } else {
                                                                                        string = anVarH.g() ? context5.getString(com.google.android.libraries.navigation.internal.qa.e.f33218f, l6) : Long.toString(jLongValue);
                                                                                    }
                                                                                    aVar.f22203g = string;
                                                                                    aVar.f22202f = z11 ? eoVarC.f10272f : eoVarC.f10271e;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        aVar.a(Boolean.TRUE);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        dmVarB = dm.b(ejVar4.f13749u);
                                                        if (dmVarB == null) {
                                                            dmVarB = dm.INCIDENT_OTHER;
                                                        }
                                                        if (dmVarB != dm.INCIDENT_ROAD_CLOSED) {
                                                            if (ejVar4.f13731c == 22) {
                                                                ffVar3 = (ff) ejVar4.f13732d;
                                                            } else {
                                                                ffVar3 = ff.f13822a;
                                                            }
                                                            feVar3 = ffVar3.f13833k;
                                                            if (feVar3 == null) {
                                                                feVar3 = fe.f13816a;
                                                            }
                                                            if (fd.a(feVar3.f13819c) == 2) {
                                                                cfVar = com.google.android.libraries.navigation.internal.adz.f.f15826b;
                                                            }
                                                            cf cfVar2 = cfVar;
                                                            Objects.requireNonNull(cfVar2);
                                                            aVar.f22201e = cfVar2;
                                                            num = aVar.f22197a;
                                                            if (num != null || (num2 = aVar.f22198b) == null || (str = aVar.f22199c) == null || (ejVar2 = aVar.f22200d) == null || (bool = aVar.f22205i) == null) {
                                                                throw new IllegalStateException();
                                                            }
                                                            bVar5 = new com.google.android.libraries.navigation.internal.cw.b(num, num2, str, ejVar2, cfVar2, aVar.f22202f, aVar.f22203g, aVar.f22204h, bool);
                                                        }
                                                        EnumMap enumMap = com.google.android.libraries.navigation.internal.sx.e.f36243b;
                                                        dmVarB2 = dm.b(ejVar4.f13749u);
                                                        if (dmVarB2 == null) {
                                                            dmVarB2 = dm.INCIDENT_OTHER;
                                                        }
                                                        cfVar = (cf) enumMap.getOrDefault(dmVarB2, com.google.android.libraries.navigation.internal.adz.o.f15992g);
                                                        cf cfVar3 = cfVar;
                                                        Objects.requireNonNull(cfVar3);
                                                        aVar.f22201e = cfVar3;
                                                        num = aVar.f22197a;
                                                        if (num != null) {
                                                        }
                                                        throw new IllegalStateException();
                                                    }
                                                    if (ejVar4.f13731c == 30) {
                                                        edVar = (ed) ejVar4.f13732d;
                                                    } else {
                                                        edVar = ed.f13711a;
                                                    }
                                                    glVar = edVar.f13716e;
                                                    if (glVar == null) {
                                                        glVar = gl.f13977a;
                                                    }
                                                    ajVar = glVar.f13981d;
                                                    if (ajVar == null) {
                                                        ajVar = aj.f13356a;
                                                    }
                                                    z8 = eVarB.f21236c;
                                                    String str2 = ajVar.f13359c;
                                                    if (z8 || str2.isEmpty()) {
                                                        aVar.a(Boolean.TRUE);
                                                    } else {
                                                        aVar.f22203g = str2;
                                                        aVar.a(Boolean.FALSE);
                                                    }
                                                    dmVarB = dm.b(ejVar4.f13749u);
                                                    if (dmVarB == null) {
                                                        dmVarB = dm.INCIDENT_OTHER;
                                                    }
                                                    if (dmVarB != dm.INCIDENT_ROAD_CLOSED) {
                                                        if (ejVar4.f13731c == 22) {
                                                            ffVar3 = (ff) ejVar4.f13732d;
                                                        } else {
                                                            ffVar3 = ff.f13822a;
                                                        }
                                                        feVar3 = ffVar3.f13833k;
                                                        if (feVar3 == null) {
                                                            feVar3 = fe.f13816a;
                                                        }
                                                        if (fd.a(feVar3.f13819c) == 2) {
                                                            cfVar = com.google.android.libraries.navigation.internal.adz.f.f15826b;
                                                        }
                                                        cf cfVar4 = cfVar;
                                                        Objects.requireNonNull(cfVar4);
                                                        aVar.f22201e = cfVar4;
                                                        num = aVar.f22197a;
                                                        if (num != null) {
                                                        }
                                                        throw new IllegalStateException();
                                                    }
                                                    EnumMap enumMap2 = com.google.android.libraries.navigation.internal.sx.e.f36243b;
                                                    dmVarB2 = dm.b(ejVar4.f13749u);
                                                    if (dmVarB2 == null) {
                                                        dmVarB2 = dm.INCIDENT_OTHER;
                                                    }
                                                    cfVar = (cf) enumMap2.getOrDefault(dmVarB2, com.google.android.libraries.navigation.internal.adz.o.f15992g);
                                                    cf cfVar5 = cfVar;
                                                    Objects.requireNonNull(cfVar5);
                                                    aVar.f22201e = cfVar5;
                                                    num = aVar.f22197a;
                                                    if (num != null) {
                                                    }
                                                    throw new IllegalStateException();
                                                }
                                            } else {
                                                emVar3 = emVar3;
                                                i20 = i20;
                                                bVar5 = null;
                                            }
                                        }
                                        bVar5 = null;
                                    } else {
                                        if (dVar10 == null) {
                                            dVar10 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                                        }
                                        if (dVar10.f42553c <= 59) {
                                            i19 = i19;
                                            yVar2 = yVar2;
                                        } else {
                                            fnVarB = fn.b(ejVar4.f13735g);
                                            if (fnVarB == null) {
                                                fnVarB = fn.UNKNOWN;
                                            }
                                            if (fnVarB == fn.ON_ROUTE_PROBLEM) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            if (z7) {
                                                if (ejVar4.f13731c == 30) {
                                                    edVar3 = (ed) ejVar4.f13732d;
                                                } else {
                                                    edVar3 = ed.f13711a;
                                                }
                                                bmVar = edVar3.f13714c;
                                                if (bmVar == null) {
                                                    bmVar = bm.f13465a;
                                                }
                                                i13 = bmVar.f13468c;
                                                i14 = 0;
                                            } else {
                                                evVar = ffVar4.f13831i;
                                                if (evVar == null) {
                                                    evVar = com.google.android.libraries.navigation.internal.aco.ev.f13791a;
                                                }
                                                int i26 = evVar.f13794c;
                                                int i27 = evVar.f13795d;
                                                i13 = i26;
                                                i14 = i27;
                                            }
                                            if (z7) {
                                                if (ejVar4.f13731c == 30) {
                                                    edVar2 = (ed) ejVar4.f13732d;
                                                } else {
                                                    edVar2 = ed.f13711a;
                                                }
                                                ecVar = edVar2.f13715d;
                                                if (ecVar == null) {
                                                    ecVar = ec.f13706a;
                                                }
                                                eVarB = com.google.android.libraries.navigation.internal.bt.e.a(ecVar, auVar5);
                                            } else {
                                                if (ejVar4.f13731c == 22) {
                                                    ffVar = (ff) ejVar4.f13732d;
                                                } else {
                                                    ffVar = ff.f13822a;
                                                }
                                                feVar = ffVar.f13833k;
                                                if (feVar == null) {
                                                    feVar = fe.f13816a;
                                                }
                                                eVarB = com.google.android.libraries.navigation.internal.bt.e.b(feVar, auVar5);
                                            }
                                            if (eVarB.f21235b) {
                                                if ((ejVar4.f13730b & 131072) != 0) {
                                                    strD = com.google.android.libraries.navigation.internal.bu.l.d(ejVar4, z11);
                                                    if (aq.c(strD)) {
                                                        emVar3 = emVar3;
                                                        aVar = new com.google.android.libraries.navigation.internal.cw.a();
                                                        aVar.f22197a = Integer.valueOf(i13);
                                                        aVar.f22198b = Integer.valueOf(i14);
                                                        Objects.requireNonNull(strD);
                                                        aVar.f22199c = strD;
                                                        aVar.f22200d = ejVar4;
                                                        if (dVar8.f22235i) {
                                                            strE = null;
                                                        } else {
                                                            strE = null;
                                                        }
                                                        aVar.f22204h = strE;
                                                        if (z7) {
                                                            if (eVarB.f21236c) {
                                                                if (ejVar4.f13731c == 22) {
                                                                    ffVar2 = (ff) ejVar4.f13732d;
                                                                } else {
                                                                    ffVar2 = ff.f13822a;
                                                                }
                                                                feVar2 = ffVar2.f13833k;
                                                                if (feVar2 == null) {
                                                                    feVar2 = fe.f13816a;
                                                                }
                                                                if (com.google.android.libraries.navigation.internal.bt.e.b(feVar2, auVar5).f21236c) {
                                                                    aVar.a(Boolean.TRUE);
                                                                } else {
                                                                    ezVar = ffVar2.f13835m;
                                                                    if (ezVar == null) {
                                                                        ezVar2 = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                                                    } else {
                                                                        ezVar2 = ezVar;
                                                                    }
                                                                    if (ezVar2.f13804c <= 0) {
                                                                        aVar.a(Boolean.TRUE);
                                                                    } else {
                                                                        if (ezVar == null) {
                                                                            ezVar = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                                                        }
                                                                        if (ezVar.f13807f) {
                                                                            com.google.android.libraries.navigation.internal.mb.b bVar9 = dVar8.f22230d;
                                                                            dVar2 = dVar8.f22232f;
                                                                            com.google.android.libraries.navigation.internal.eg.h hVar6 = dVar8.f22237k;
                                                                            aVar.a(Boolean.TRUE);
                                                                            if (dVar2 == null) {
                                                                            }
                                                                        } else {
                                                                            aVar.a(Boolean.TRUE);
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                dVar3 = ffVar4.f13826d;
                                                                if (dVar3 == null) {
                                                                    dVar4 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                                                                } else {
                                                                    dVar4 = dVar3;
                                                                }
                                                                if (dVar4.f42553c != 0) {
                                                                    if (dVar3 == null) {
                                                                        dVar3 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                                                                    }
                                                                    i15 = dVar3.f42553c;
                                                                    if (i15 > 0) {
                                                                        string2 = context5.getString(com.google.android.libraries.navigation.internal.qa.e.f33220h, t.c(context5.getResources(), i15, 2).toString());
                                                                    } else {
                                                                        string2 = null;
                                                                    }
                                                                    aVar.f22203g = string2;
                                                                    aVar.a(Boolean.TRUE);
                                                                } else {
                                                                    if (ejVar4.f13731c == 22) {
                                                                        ffVar2 = (ff) ejVar4.f13732d;
                                                                    } else {
                                                                        ffVar2 = ff.f13822a;
                                                                    }
                                                                    feVar2 = ffVar2.f13833k;
                                                                    if (feVar2 == null) {
                                                                        feVar2 = fe.f13816a;
                                                                    }
                                                                    if (com.google.android.libraries.navigation.internal.bt.e.b(feVar2, auVar5).f21236c) {
                                                                        aVar.a(Boolean.TRUE);
                                                                    } else {
                                                                        ezVar = ffVar2.f13835m;
                                                                        if (ezVar == null) {
                                                                            ezVar2 = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                                                        } else {
                                                                            ezVar2 = ezVar;
                                                                        }
                                                                        if (ezVar2.f13804c <= 0) {
                                                                            aVar.a(Boolean.TRUE);
                                                                        } else {
                                                                            if (ezVar == null) {
                                                                                ezVar = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                                                                            }
                                                                            if (ezVar.f13807f) {
                                                                                com.google.android.libraries.navigation.internal.mb.b bVar10 = dVar8.f22230d;
                                                                                dVar2 = dVar8.f22232f;
                                                                                com.google.android.libraries.navigation.internal.eg.h hVar7 = dVar8.f22237k;
                                                                                aVar.a(Boolean.TRUE);
                                                                                if (dVar2 == null) {
                                                                                }
                                                                            } else {
                                                                                aVar.a(Boolean.TRUE);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            dmVarB = dm.b(ejVar4.f13749u);
                                                            if (dmVarB == null) {
                                                                dmVarB = dm.INCIDENT_OTHER;
                                                            }
                                                            if (dmVarB != dm.INCIDENT_ROAD_CLOSED) {
                                                                if (ejVar4.f13731c == 22) {
                                                                    ffVar3 = (ff) ejVar4.f13732d;
                                                                } else {
                                                                    ffVar3 = ff.f13822a;
                                                                }
                                                                feVar3 = ffVar3.f13833k;
                                                                if (feVar3 == null) {
                                                                    feVar3 = fe.f13816a;
                                                                }
                                                                if (fd.a(feVar3.f13819c) == 2) {
                                                                    cfVar = com.google.android.libraries.navigation.internal.adz.f.f15826b;
                                                                }
                                                                cf cfVar6 = cfVar;
                                                                Objects.requireNonNull(cfVar6);
                                                                aVar.f22201e = cfVar6;
                                                                num = aVar.f22197a;
                                                                if (num != null) {
                                                                }
                                                                throw new IllegalStateException();
                                                            }
                                                            EnumMap enumMap3 = com.google.android.libraries.navigation.internal.sx.e.f36243b;
                                                            dmVarB2 = dm.b(ejVar4.f13749u);
                                                            if (dmVarB2 == null) {
                                                                dmVarB2 = dm.INCIDENT_OTHER;
                                                            }
                                                            cfVar = (cf) enumMap3.getOrDefault(dmVarB2, com.google.android.libraries.navigation.internal.adz.o.f15992g);
                                                            cf cfVar7 = cfVar;
                                                            Objects.requireNonNull(cfVar7);
                                                            aVar.f22201e = cfVar7;
                                                            num = aVar.f22197a;
                                                            if (num != null) {
                                                            }
                                                            throw new IllegalStateException();
                                                        }
                                                        if (ejVar4.f13731c == 30) {
                                                            edVar = (ed) ejVar4.f13732d;
                                                        } else {
                                                            edVar = ed.f13711a;
                                                        }
                                                        glVar = edVar.f13716e;
                                                        if (glVar == null) {
                                                            glVar = gl.f13977a;
                                                        }
                                                        ajVar = glVar.f13981d;
                                                        if (ajVar == null) {
                                                            ajVar = aj.f13356a;
                                                        }
                                                        z8 = eVarB.f21236c;
                                                        String str3 = ajVar.f13359c;
                                                        if (z8) {
                                                            aVar.a(Boolean.TRUE);
                                                        } else {
                                                            aVar.a(Boolean.TRUE);
                                                        }
                                                        dmVarB = dm.b(ejVar4.f13749u);
                                                        if (dmVarB == null) {
                                                            dmVarB = dm.INCIDENT_OTHER;
                                                        }
                                                        if (dmVarB != dm.INCIDENT_ROAD_CLOSED) {
                                                            if (ejVar4.f13731c == 22) {
                                                                ffVar3 = (ff) ejVar4.f13732d;
                                                            } else {
                                                                ffVar3 = ff.f13822a;
                                                            }
                                                            feVar3 = ffVar3.f13833k;
                                                            if (feVar3 == null) {
                                                                feVar3 = fe.f13816a;
                                                            }
                                                            if (fd.a(feVar3.f13819c) == 2) {
                                                                cfVar = com.google.android.libraries.navigation.internal.adz.f.f15826b;
                                                            }
                                                            cf cfVar8 = cfVar;
                                                            Objects.requireNonNull(cfVar8);
                                                            aVar.f22201e = cfVar8;
                                                            num = aVar.f22197a;
                                                            if (num != null) {
                                                            }
                                                            throw new IllegalStateException();
                                                        }
                                                        EnumMap enumMap4 = com.google.android.libraries.navigation.internal.sx.e.f36243b;
                                                        dmVarB2 = dm.b(ejVar4.f13749u);
                                                        if (dmVarB2 == null) {
                                                            dmVarB2 = dm.INCIDENT_OTHER;
                                                        }
                                                        cfVar = (cf) enumMap4.getOrDefault(dmVarB2, com.google.android.libraries.navigation.internal.adz.o.f15992g);
                                                        cf cfVar9 = cfVar;
                                                        Objects.requireNonNull(cfVar9);
                                                        aVar.f22201e = cfVar9;
                                                        num = aVar.f22197a;
                                                        if (num != null) {
                                                        }
                                                        throw new IllegalStateException();
                                                    }
                                                } else {
                                                    emVar3 = emVar3;
                                                    i20 = i20;
                                                    bVar5 = null;
                                                }
                                            }
                                        }
                                        bVar5 = null;
                                    }
                                    if (bVar5 != null) {
                                        ah ahVar3 = hVar2.f21839j;
                                        long j8 = hVar2.f21830a;
                                        int i28 = i20 + 1;
                                        boolean z12 = hVar2.f21841l;
                                        final boolean z13 = hVar2.f21842m;
                                        boolean z14 = hVar2.f21845p;
                                        com.google.android.libraries.navigation.internal.ya.aa aaVar = new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.cr.br
                                            @Override // com.google.android.libraries.navigation.internal.ya.aa
                                            public final Object a(Object obj) {
                                                com.google.android.libraries.navigation.internal.cy.y yVar3 = (com.google.android.libraries.navigation.internal.cy.y) obj;
                                                com.google.android.libraries.geo.mapcore.api.model.ak akVarB = yVar3.b();
                                                com.google.android.libraries.navigation.internal.oq.s sVarC = yVar3.c();
                                                com.google.android.libraries.navigation.internal.bs.bd bdVarA = yVar3.a();
                                                if (akVarB == null || sVarC == null || bdVarA == null) {
                                                    return null;
                                                }
                                                return new bs(((com.google.android.libraries.navigation.internal.cw.b) bVar5).f22209d, akVarB, z13, sVarC, bdVarA);
                                            }
                                        };
                                        ag agVar = z12 ? ag.CAR : ag.PHONE;
                                        String str4 = bVar5.f22211f;
                                        boolean z15 = bVar5.f22212g != null;
                                        com.google.android.libraries.navigation.internal.cy.p pVarB = aa.r().b(bVar5.f22206a.intValue());
                                        pVarB.f(bVar5.f22207b.intValue());
                                        pVarB.d(String.format(Locale.US, "jamcident_%d_%d", Long.valueOf(j8), Integer.valueOf(i20)));
                                        pVarB.a(ev.LEGEND_STYLE_ROUTE_DECORATION_CALLOUT_LAYOUT);
                                        pVarB.e(ev.LEGEND_STYLE_UNDEFINED);
                                        pVarB.g(ev.LEGEND_STYLE_ROUTE_DECORATION_CALLOUT_TITLE);
                                        com.google.android.libraries.navigation.internal.cy.r rVarA = new com.google.android.libraries.navigation.internal.cy.e().a(ahVar3.b());
                                        com.google.android.libraries.navigation.internal.nx.d dVarH = ahVar3.h();
                                        Objects.requireNonNull(dVarH);
                                        com.google.android.libraries.navigation.internal.cy.e eVar = (com.google.android.libraries.navigation.internal.cy.e) rVarA;
                                        eVar.f22321a = dVarH;
                                        com.google.android.libraries.navigation.internal.nu.an anVarC = ahVar3.c(bVar5.f22208c, agVar);
                                        Objects.requireNonNull(anVarC);
                                        eVar.f22322b = anVarC;
                                        com.google.android.libraries.navigation.internal.nx.d dVarI = ahVar3.i(bVar5.f22208c, agVar);
                                        Objects.requireNonNull(dVarI);
                                        eVar.f22323c = dVarI;
                                        eVar.f22324d = z15 ? ahVar3.d() : null;
                                        eVar.f22325e = z15 ? ahVar3.j() : null;
                                        eVar.f22326f = str4 != null ? ahVar3.e(str4, agVar) : null;
                                        eVar.f22327g = str4 != null ? ahVar3.k(str4, agVar) : null;
                                        eVar.f22328h = z15 ? (bVar5.f22214i.booleanValue() && str4 == null) ? ahVar3.f(agVar) : ahVar3.g(agVar) : null;
                                        eVar.f22329i = z15 ? (bVar5.f22214i.booleanValue() && str4 == null) ? ahVar3.l(agVar) : ahVar3.m(agVar) : null;
                                        com.google.android.libraries.navigation.internal.cy.w wVarB = rVarA.b();
                                        com.google.android.libraries.navigation.internal.cy.f fVar = (com.google.android.libraries.navigation.internal.cy.f) wVarB;
                                        com.google.android.libraries.navigation.internal.nu.an anVar = fVar.f22335e;
                                        if (!(anVar == null && fVar.f22336f == null) && (anVar == null || fVar.f22336f == null)) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        com.google.android.libraries.navigation.internal.nu.an anVar2 = fVar.f22337g;
                                        if (!(anVar2 == null && fVar.f22338h == null) && (anVar2 == null || fVar.f22338h == null)) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        com.google.android.libraries.navigation.internal.nu.an anVar3 = fVar.f22339i;
                                        if (!(anVar3 == null && fVar.f22340j == null) && (anVar3 == null || fVar.f22340j == null)) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        com.google.android.libraries.navigation.internal.cy.c cVar2 = (com.google.android.libraries.navigation.internal.cy.c) pVarB;
                                        cVar2.f22286a = wVarB;
                                        cVar2.f22289d = bVar5.f22212g;
                                        cVar2.f22290e = bVar5.f22213h;
                                        pVarB.h(af.JAMCIDENTS);
                                        cVar2.f22291f = bVar5.f22210e;
                                        cVar2.f22292g = bVar5.f22209d.f13733e;
                                        com.google.android.libraries.navigation.internal.acl.i iVar2 = (com.google.android.libraries.navigation.internal.acl.i) com.google.android.libraries.navigation.internal.acl.j.f13067a.q();
                                        com.google.android.libraries.navigation.internal.acn.ae aeVar = (com.google.android.libraries.navigation.internal.acn.ae) com.google.android.libraries.navigation.internal.acn.ah.f13160a.q();
                                        com.google.android.libraries.navigation.internal.yt.i iVar3 = (com.google.android.libraries.navigation.internal.yt.i) com.google.android.libraries.navigation.internal.yt.l.f40919a.q();
                                        int i29 = z14 ? com.google.android.libraries.navigation.internal.yt.k.f40917c : com.google.android.libraries.navigation.internal.yt.k.f40916b;
                                        if (!iVar3.f15117b.G()) {
                                            iVar3.x();
                                        }
                                        com.google.android.libraries.navigation.internal.yt.l lVar = (com.google.android.libraries.navigation.internal.yt.l) iVar3.f15117b;
                                        int i30 = i29 - 1;
                                        if (i29 == 0) {
                                            throw null;
                                        }
                                        lVar.f40922c = i30;
                                        lVar.f40921b |= 1;
                                        if (!aeVar.f15117b.G()) {
                                            aeVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.acn.ah ahVar4 = (com.google.android.libraries.navigation.internal.acn.ah) aeVar.f15117b;
                                        com.google.android.libraries.navigation.internal.yt.l lVar2 = (com.google.android.libraries.navigation.internal.yt.l) iVar3.v();
                                        lVar2.getClass();
                                        ahVar4.f13167g = lVar2;
                                        ahVar4.f13162b |= 524288;
                                        if (!iVar2.f15117b.G()) {
                                            iVar2.x();
                                        }
                                        com.google.android.libraries.navigation.internal.acl.j jVar2 = (com.google.android.libraries.navigation.internal.acl.j) iVar2.f15117b;
                                        com.google.android.libraries.navigation.internal.acn.ah ahVar5 = (com.google.android.libraries.navigation.internal.acn.ah) aeVar.v();
                                        ahVar5.getClass();
                                        jVar2.f13070c = ahVar5;
                                        jVar2.f13069b |= 1;
                                        cVar2.f22295j = (com.google.android.libraries.navigation.internal.acl.j) iVar2.v();
                                        cVar2.f22287b = aaVar;
                                        emVar3 = emVar3;
                                        emVar3.h(pVarB.c());
                                        i20 = i28;
                                    } else {
                                        emVar3 = emVar3;
                                        i20 = i20;
                                    }
                                    i19++;
                                    yVar2 = yVar2;
                                    erVar7 = erVar8;
                                    size2 = i21;
                                    i17 = i22;
                                    arrayList2 = arrayList3;
                                }
                            }
                            throw new IllegalStateException();
                        }
                        i8 = i17;
                        yVar = yVar2;
                        arrayList = arrayList2;
                        jVar = null;
                        erVarG = emVar3.g();
                    }
                    erVarB = yVar.b();
                    i9 = ((lr) erVarB).f40144c;
                    i10 = 0;
                    z6 = false;
                    while (i10 < i9) {
                        rVar = (com.google.android.libraries.navigation.internal.cv.r) erVarB.get(i10);
                        emVar = new em();
                        if (rVar.a() == 0) {
                            emVar.j(erVarG);
                        }
                        com.google.android.libraries.navigation.internal.cy.n nVarC = com.google.android.libraries.navigation.internal.cy.o.c();
                        nVarC.c(rVar.a());
                        nVarC.b(emVar.g());
                        arrayList.add(nVarC.a());
                        i10++;
                        z6 = true;
                    }
                    ArrayList arrayList4 = arrayList;
                    if (!erVarG.isEmpty() || z6) {
                        i11 = 0;
                    } else {
                        com.google.android.libraries.navigation.internal.cy.n nVarC2 = com.google.android.libraries.navigation.internal.cy.o.c();
                        i11 = 0;
                        nVarC2.c(0);
                        nVarC2.b(erVarG);
                        arrayList4.add(nVarC2.a());
                    }
                    Collections.sort(arrayList4, Comparator.comparingInt(new ToIntFunction() { // from class: com.google.android.libraries.navigation.internal.cx.k
                        @Override // java.util.function.ToIntFunction
                        public final int applyAsInt(Object obj) {
                            return ((com.google.android.libraries.navigation.internal.cy.o) obj).a();
                        }
                    }));
                    iVar = new com.google.android.libraries.navigation.internal.cy.i();
                    iVar.f22354a = yVar.c().longValue();
                    iVar.f22356c = (byte) 1;
                    kVar = new com.google.android.libraries.navigation.internal.cy.k();
                    kVar.f22359a = 3;
                    er erVarO = er.o(arrayList4);
                    Objects.requireNonNull(erVarO);
                    kVar.f22361c = erVarO;
                    pVarA = yVar.a();
                    if (pVarA == null) {
                        jVarC = jVar;
                    } else {
                        fsVar = new fs();
                        erVar2 = ((com.google.android.libraries.navigation.internal.cv.d) pVarA).f22155a;
                        size = erVar2.size();
                        for (i12 = i11; i12 < size; i12++) {
                            fsVar.k(com.google.android.libraries.navigation.internal.bu.l.c((ej) erVar2.get(i12)));
                        }
                        jVarC = com.google.android.libraries.navigation.internal.oc.j.c(com.google.android.libraries.navigation.internal.cs.u.a(fsVar.i()));
                    }
                    kVar.f22360b = jVarC;
                    erVar3 = kVar.f22361c;
                    if (erVar3 != null) {
                        throw new IllegalStateException();
                    }
                    erVarQ = er.q(new com.google.android.libraries.navigation.internal.cy.l(kVar.f22359a, jVarC, erVar3));
                    Objects.requireNonNull(erVarQ);
                    iVar.f22355b = erVarQ;
                    if (iVar.f22356c == 1) {
                        throw new IllegalStateException();
                    }
                    com.google.android.libraries.navigation.internal.cy.j jVar3 = new com.google.android.libraries.navigation.internal.cy.j(iVar.f22354a, erVarQ);
                    em emVar4 = emVar2;
                    emVar4.h(jVar3);
                    i17 = i8 + 1;
                    emVar2 = emVar4;
                    erVar5 = erVar;
                    i16 = i16;
                    uVar = uVar;
                    ahVar2 = ahVar2;
                    oVar = this;
                }
                i8 = i17;
                yVar = yVar2;
                arrayList = arrayList2;
                jVar = null;
                erVarG = lr.f40142a;
                erVarB = yVar.b();
                i9 = ((lr) erVarB).f40144c;
                i10 = 0;
                z6 = false;
                while (i10 < i9) {
                    rVar = (com.google.android.libraries.navigation.internal.cv.r) erVarB.get(i10);
                    emVar = new em();
                    if (rVar.a() == 0) {
                        emVar.j(erVarG);
                    }
                    com.google.android.libraries.navigation.internal.cy.n nVarC3 = com.google.android.libraries.navigation.internal.cy.o.c();
                    nVarC3.c(rVar.a());
                    nVarC3.b(emVar.g());
                    arrayList.add(nVarC3.a());
                    i10++;
                    z6 = true;
                }
                ArrayList arrayList5 = arrayList;
                if (erVarG.isEmpty()) {
                    i11 = 0;
                } else {
                    i11 = 0;
                }
                Collections.sort(arrayList5, Comparator.comparingInt(new ToIntFunction() { // from class: com.google.android.libraries.navigation.internal.cx.k
                    @Override // java.util.function.ToIntFunction
                    public final int applyAsInt(Object obj) {
                        return ((com.google.android.libraries.navigation.internal.cy.o) obj).a();
                    }
                }));
                iVar = new com.google.android.libraries.navigation.internal.cy.i();
                iVar.f22354a = yVar.c().longValue();
                iVar.f22356c = (byte) 1;
                kVar = new com.google.android.libraries.navigation.internal.cy.k();
                kVar.f22359a = 3;
                er erVarO2 = er.o(arrayList5);
                Objects.requireNonNull(erVarO2);
                kVar.f22361c = erVarO2;
                pVarA = yVar.a();
                if (pVarA == null) {
                    jVarC = jVar;
                } else {
                    fsVar = new fs();
                    erVar2 = ((com.google.android.libraries.navigation.internal.cv.d) pVarA).f22155a;
                    size = erVar2.size();
                    while (i12 < size) {
                        fsVar.k(com.google.android.libraries.navigation.internal.bu.l.c((ej) erVar2.get(i12)));
                    }
                    jVarC = com.google.android.libraries.navigation.internal.oc.j.c(com.google.android.libraries.navigation.internal.cs.u.a(fsVar.i()));
                }
                kVar.f22360b = jVarC;
                erVar3 = kVar.f22361c;
                if (erVar3 != null) {
                    throw new IllegalStateException();
                }
                erVarQ = er.q(new com.google.android.libraries.navigation.internal.cy.l(kVar.f22359a, jVarC, erVar3));
                Objects.requireNonNull(erVarQ);
                iVar.f22355b = erVarQ;
                if (iVar.f22356c == 1) {
                    throw new IllegalStateException();
                }
                com.google.android.libraries.navigation.internal.cy.j jVar4 = new com.google.android.libraries.navigation.internal.cy.j(iVar.f22354a, erVarQ);
                em emVar5 = emVar2;
                emVar5.h(jVar4);
                i17 = i8 + 1;
                emVar2 = emVar5;
                erVar5 = erVar;
                i16 = i16;
                uVar = uVar;
                ahVar2 = ahVar2;
                oVar = this;
            }
        }
        u uVar2 = uVar;
        er erVarG2 = emVar2.g();
        Stream streamFlatMap = this.f22254l.stream().flatMap(new Function() { // from class: com.google.android.libraries.navigation.internal.cx.l
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((com.google.android.libraries.navigation.internal.cy.ag) obj).b().stream();
            }
        }).flatMap(new Function() { // from class: com.google.android.libraries.navigation.internal.cx.m
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((com.google.android.libraries.navigation.internal.cy.af) obj).b().stream();
            }
        }).flatMap(new Function() { // from class: com.google.android.libraries.navigation.internal.cx.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((com.google.android.libraries.navigation.internal.cy.o) obj).b().stream();
            }
        });
        Collector collector = bn.f39750a;
        if (j((er) streamFlatMap.collect(collector), (er) erVarG2.stream().flatMap(new Function() { // from class: com.google.android.libraries.navigation.internal.cx.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((com.google.android.libraries.navigation.internal.cy.ag) obj).b().stream();
            }
        }).flatMap(new Function() { // from class: com.google.android.libraries.navigation.internal.cx.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((com.google.android.libraries.navigation.internal.cy.af) obj).b().stream();
            }
        }).flatMap(new Function() { // from class: com.google.android.libraries.navigation.internal.cx.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((com.google.android.libraries.navigation.internal.cy.o) obj).b().stream();
            }
        }).collect(collector))) {
            uVar2.k(erVarG2);
            this.f22254l = erVarG2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean j(er erVar, er erVar2) {
        if (erVar.size() != erVar2.size()) {
            return true;
        }
        for (int i7 = 0; i7 < erVar.size(); i7++) {
            aa aaVar = (aa) erVar.get(i7);
            aa other = (aa) erVar2.get(i7);
            Intrinsics.j(other, "other");
            if (aaVar.b() != other.b() || aaVar.a() != other.a() || !Intrinsics.e(aaVar.o(), other.o()) || aaVar.j() != other.j() || aaVar.i() != other.i() || aaVar.k() != other.k() || !Intrinsics.e(aaVar.d(), other.d()) || aaVar.e() != other.e() || !Intrinsics.e(aaVar.m(), other.m()) || !Intrinsics.e(aaVar.p(), other.p()) || !Intrinsics.e(aaVar.n(), other.n()) || !Intrinsics.e(aaVar.g(), other.g()) || !Intrinsics.e(aaVar.q(), other.q()) || aaVar.c() != other.c() || !Intrinsics.e(aaVar.h(), other.h()) || !Intrinsics.e(aaVar.l(), other.l())) {
                return true;
            }
        }
        return false;
    }

    private static boolean k(com.google.android.libraries.navigation.internal.cv.n nVar) {
        com.google.android.libraries.navigation.internal.cv.b bVar = (com.google.android.libraries.navigation.internal.cv.b) nVar;
        return bVar.f22143c && !bVar.f22142b;
    }

    private static Integer[] l(int i7) {
        Integer numValueOf;
        double d7 = ((double) i7) * 0.001d * 3.2808399200439453d;
        int iFloor = (int) Math.floor(d7);
        int iRound = (int) Math.round((d7 - ((double) iFloor)) * 12.0d);
        if (iRound == 12) {
            numValueOf = Integer.valueOf(iFloor + 1);
            iRound = 0;
        } else {
            numValueOf = Integer.valueOf(iFloor);
        }
        return new Integer[]{numValueOf, Integer.valueOf(iRound)};
    }

    @Override // com.google.android.libraries.navigation.internal.cv.z
    public final void a(u uVar) {
        this.f22243a = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.z
    public final void b(com.google.android.libraries.navigation.internal.cv.w wVar) {
        com.google.android.libraries.navigation.internal.cv.j jVar = (com.google.android.libraries.navigation.internal.cv.j) wVar;
        this.f22251i = jVar.f22182b;
        this.f22252j = jVar.f22183c;
        this.f22253k = jVar.f22181a;
        i(((com.google.android.libraries.navigation.internal.cv.b) this.f22247e).f22145e);
        h();
    }

    @Override // com.google.android.libraries.navigation.internal.cv.z
    public final boolean c() {
        return ((Boolean) this.f22249g.b(new b()).e(Boolean.FALSE)).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.cv.z
    public final boolean d() {
        return ((Boolean) this.f22249g.b(new b()).e(Boolean.FALSE)).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.cv.z
    public final void e(int i7) {
        if (k(this.f22247e)) {
            if (i7 - this.f22256n > 100) {
                this.f22256n = i7;
            }
            i(i7);
            h();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ok.d
    public final void f() {
    }
}
