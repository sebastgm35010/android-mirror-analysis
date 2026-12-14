package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.cx;
import com.google.android.libraries.navigation.internal.ace.cz;
import com.google.android.libraries.navigation.internal.ace.eq;
import com.google.android.libraries.navigation.internal.ace.er;
import com.google.android.libraries.navigation.internal.ace.fd;
import com.google.android.libraries.navigation.internal.ace.fe;
import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f32442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.ak[] f32445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bn f32446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bn f32447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32448g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f32449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f32450i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acj.ad f32451j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acj.ao f32452k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acj.au f32453l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pb.f f32454m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ads.d f32455n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.ba f32456o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f32457p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f32458s;

    public ar(float f7, int i7, int i8, com.google.android.libraries.geo.mapcore.api.model.ak[] akVarArr, bn bnVar, bn bnVar2, ba baVar, int i9, int i10, int i11, int i12, com.google.android.libraries.navigation.internal.acj.ad adVar, com.google.android.libraries.navigation.internal.acj.ao aoVar, com.google.android.libraries.navigation.internal.acj.au auVar, com.google.android.libraries.navigation.internal.pb.f fVar, com.google.android.libraries.navigation.internal.ads.d dVar, com.google.android.libraries.navigation.internal.ace.ba baVar2, boolean z6, int i13) {
        super(baVar, i13);
        this.f32442a = f7;
        this.f32443b = i7;
        this.f32444c = i8;
        this.f32445d = akVarArr;
        this.f32458s = i12;
        this.f32446e = bnVar;
        this.f32447f = bnVar2;
        this.f32448g = i9;
        this.f32449h = i10;
        this.f32450i = i11;
        this.f32451j = adVar;
        this.f32452k = aoVar;
        this.f32453l = auVar;
        this.f32456o = baVar2;
        this.f32454m = fVar;
        this.f32455n = null;
        this.f32457p = z6;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0331  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f1  */
    public static void d(fe feVar, com.google.android.libraries.geo.mapcore.api.model.o oVar, bc bcVar, by byVar, boolean z6, List list, ey eyVar) throws IOException {
        com.google.android.libraries.geo.mapcore.api.model.ak[] akVarArr;
        bn bnVarJ;
        bn bnVar;
        List arrayList;
        List arrayList2;
        com.google.android.libraries.navigation.internal.acj.au auVar;
        com.google.android.libraries.navigation.internal.acj.ad adVar;
        com.google.android.libraries.navigation.internal.acj.ao aoVar;
        com.google.android.libraries.navigation.internal.ace.ba baVar;
        bn bnVar2;
        bn bnVar3;
        bn bnVar4;
        ba baVar2;
        int i7;
        int i8;
        int length;
        List arrayList3;
        com.google.android.libraries.navigation.internal.adh.x xVar = feVar.f12017c;
        int i9 = feVar.f12018d;
        com.google.android.libraries.navigation.internal.adh.bq bqVar = feVar.f12019e;
        int[] iArrO = oVar.o(xVar, i9);
        int length2 = iArrO.length;
        int iD = oVar.d();
        int iE = oVar.e();
        int iF = oVar.f();
        int i10 = length2 >> 1;
        int i11 = 2;
        if (bqVar.isEmpty()) {
            akVarArr = i10 >= 2 ? new com.google.android.libraries.geo.mapcore.api.model.ak[]{new com.google.android.libraries.geo.mapcore.api.model.ak(iArrO, iD, iE, iF)} : com.google.android.libraries.geo.mapcore.api.model.o.f3759a;
        } else {
            ArrayList arrayList4 = new ArrayList();
            int size = bqVar.size() + 1;
            int i12 = 0;
            int i13 = 0;
            while (i12 < size) {
                int iIntValue = i12 < bqVar.size() ? ((Integer) bqVar.get(i12)).intValue() : i10;
                if (iIntValue > i10) {
                    throw new IOException("Invalid break");
                }
                int i14 = i10;
                if (iIntValue - i13 >= i11) {
                    arrayList4.add(new com.google.android.libraries.geo.mapcore.api.model.ak(Arrays.copyOfRange(iArrO, i13 + i13, iIntValue + iIntValue), iD, iE, iF));
                }
                i12++;
                i13 = iIntValue;
                i10 = i14;
                i11 = 2;
            }
            akVarArr = new com.google.android.libraries.geo.mapcore.api.model.ak[arrayList4.size()];
            arrayList4.toArray(akVarArr);
        }
        if (akVarArr.length == 0) {
            return;
        }
        int i15 = byVar != null ? byVar.f32595a.f32585a : 0;
        float fE = ay.e(i15, feVar.f12025k);
        if (!z6 || bcVar == null) {
            bnVarJ = null;
        } else {
            com.google.android.libraries.navigation.internal.adh.bh bhVar = er.f11944f;
            com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            feVar.h(bhVarS);
            if (feVar.A.n(bhVarS.f15126d)) {
                com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                feVar.h(bhVarS2);
                Object objK = feVar.A.k(bhVarS2.f15126d);
                bnVarJ = bcVar.d(((eq) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK))).f11938c, eyVar);
            } else {
                int i16 = feVar.f12016b;
                if ((i16 & 256) != 0) {
                    bnVarJ = bcVar.k(feVar.f12027m);
                } else if ((i16 & 512) != 0) {
                    bnVarJ = bcVar.j(feVar.f12028n);
                } else {
                    bnVarJ = null;
                }
            }
        }
        int i17 = feVar.f12016b;
        boolean z7 = ((i17 & 512) == 0 && (i17 & 256) == 0 && bnVarJ == null) ? false : true;
        ba baVarE = new az().b(feVar).e();
        int i18 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
        List list2 = lr.f40142a;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(er.f11945g);
        feVar.h(bhVarS3);
        Object objK2 = feVar.A.k(bhVarS3.f15126d);
        List list3 = (List) (objK2 == null ? bhVarS3.f15124b : bhVarS3.c(objK2));
        com.google.android.libraries.navigation.internal.adh.bh bhVarS4 = com.google.android.libraries.navigation.internal.adh.bi.s(er.f11946h);
        feVar.h(bhVarS4);
        Object objK3 = feVar.A.k(bhVarS4.f15126d);
        List list4 = (List) (objK3 == null ? bhVarS4.f15124b : bhVarS4.c(objK3));
        if (list3.isEmpty()) {
            int size2 = feVar.f12020f.size();
            if (size2 > 0) {
                arrayList2 = new ArrayList();
                arrayList3 = new ArrayList();
                int i19 = 0;
                while (i19 < size2) {
                    if (!z6 || bcVar == null) {
                        az azVar = new az();
                        azVar.f32483a = feVar.f12020f.a(i19);
                        arrayList3.add(azVar.e());
                    } else {
                        arrayList2.add(bcVar.k((int) feVar.f12020f.a(i19)));
                    }
                    i19++;
                    bnVarJ = bnVarJ;
                }
                bnVar = bnVarJ;
            } else {
                bnVar = bnVarJ;
                arrayList2 = list2;
                arrayList3 = arrayList2;
            }
            arrayList = list2;
            list2 = arrayList3;
        } else {
            bnVar = bnVarJ;
            ArrayList arrayList5 = new ArrayList();
            arrayList = new ArrayList();
            if (bcVar != null) {
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList5.add(bcVar.d(((eq) it.next()).f11938c, eyVar));
                }
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList.add(bcVar.d(((eq) it2.next()).f11938c, eyVar));
                }
            }
            arrayList2 = arrayList5;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVar2 = com.google.android.libraries.navigation.internal.ace.bh.f11606x;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS5 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
        feVar.h(bhVarS5);
        if (feVar.A.n(bhVarS5.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS6 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
            feVar.h(bhVarS6);
            Object objK4 = feVar.A.k(bhVarS6.f15126d);
            cx cxVar = (cx) (objK4 == null ? bhVarS6.f15124b : bhVarS6.c(objK4));
            if (cxVar.f11738e.isEmpty()) {
                adVar = null;
            } else {
                com.google.android.libraries.navigation.internal.acj.ac acVar = (com.google.android.libraries.navigation.internal.acj.ac) com.google.android.libraries.navigation.internal.acj.ad.f12937a.q();
                String str = cxVar.f11736c;
                if (!acVar.f15117b.G()) {
                    acVar.x();
                }
                com.google.android.libraries.navigation.internal.acj.ad adVar2 = (com.google.android.libraries.navigation.internal.acj.ad) acVar.f15117b;
                str.getClass();
                adVar2.f12939b |= 1;
                adVar2.f12940c = str;
                String str2 = cxVar.f11737d;
                if (!acVar.f15117b.G()) {
                    acVar.x();
                }
                com.google.android.libraries.navigation.internal.acj.ad adVar3 = (com.google.android.libraries.navigation.internal.acj.ad) acVar.f15117b;
                str2.getClass();
                adVar3.f12939b |= 2;
                adVar3.f12941d = str2;
                String str3 = cxVar.f11738e;
                if (!acVar.f15117b.G()) {
                    acVar.x();
                }
                com.google.android.libraries.navigation.internal.acj.ad adVar4 = (com.google.android.libraries.navigation.internal.acj.ad) acVar.f15117b;
                str3.getClass();
                adVar4.f12939b |= 4;
                adVar4.f12942e = str3;
                adVar = (com.google.android.libraries.navigation.internal.acj.ad) acVar.v();
            }
            if (cxVar.f11747n) {
                com.google.android.libraries.navigation.internal.acj.at atVar = (com.google.android.libraries.navigation.internal.acj.at) com.google.android.libraries.navigation.internal.acj.au.f12976a.q();
                String strF = new com.google.android.libraries.geo.mapcore.api.model.j(cxVar.f11739f, cxVar.f11740g).f();
                if (!atVar.f15117b.G()) {
                    atVar.x();
                }
                com.google.android.libraries.navigation.internal.acj.au auVar2 = (com.google.android.libraries.navigation.internal.acj.au) atVar.f15117b;
                auVar2.f12978b |= 1;
                auVar2.f12979c = strF;
                auVar = (com.google.android.libraries.navigation.internal.acj.au) atVar.v();
            } else {
                auVar = null;
            }
        } else {
            auVar = null;
            adVar = null;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVar3 = com.google.android.libraries.navigation.internal.ace.bh.f11603u;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS7 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
        feVar.h(bhVarS7);
        if (feVar.A.n(bhVarS7.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS8 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
            feVar.h(bhVarS8);
            Object objK5 = feVar.A.k(bhVarS8.f15126d);
            com.google.android.libraries.navigation.internal.zl.b bVar = (com.google.android.libraries.navigation.internal.zl.b) (objK5 == null ? bhVarS8.f15124b : bhVarS8.c(objK5));
            if ((bVar.f42501b & 1) != 0) {
                com.google.android.libraries.navigation.internal.acj.an anVar = (com.google.android.libraries.navigation.internal.acj.an) com.google.android.libraries.navigation.internal.acj.ao.f12962a.q();
                String str4 = bVar.f42502c;
                if (!anVar.f15117b.G()) {
                    anVar.x();
                }
                com.google.android.libraries.navigation.internal.acj.ao aoVar2 = (com.google.android.libraries.navigation.internal.acj.ao) anVar.f15117b;
                str4.getClass();
                aoVar2.f12964b |= 1;
                aoVar2.f12965c = str4;
                int i20 = bVar.f42503d;
                if (!anVar.f15117b.G()) {
                    anVar.x();
                }
                com.google.android.libraries.navigation.internal.acj.ao aoVar3 = (com.google.android.libraries.navigation.internal.acj.ao) anVar.f15117b;
                aoVar3.f12964b |= 2;
                aoVar3.f12966d = i20;
                aoVar = (com.google.android.libraries.navigation.internal.acj.ao) anVar.v();
            } else {
                aoVar = null;
            }
        } else {
            aoVar = null;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS9 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
        feVar.h(bhVarS9);
        boolean z8 = feVar.A.n(bhVarS9.f15126d) || aoVar != null;
        com.google.android.libraries.navigation.internal.adh.bh bhVar4 = com.google.android.libraries.navigation.internal.ace.bh.A;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS10 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
        feVar.h(bhVarS10);
        if (feVar.A.n(bhVarS10.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS11 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
            feVar.h(bhVarS11);
            Object objK6 = feVar.A.k(bhVarS11.f15126d);
            baVar = (com.google.android.libraries.navigation.internal.ace.ba) (objK6 == null ? bhVarS11.f15124b : bhVarS11.c(objK6));
        } else {
            baVar = null;
        }
        int i21 = feVar.f12030p ^ Integer.MIN_VALUE;
        int size3 = z6 ? arrayList2.size() : list2.size();
        if (z7 || (size3 == (length = akVarArr.length) && length != 0)) {
            if (true == z7) {
                size3 = 1;
            }
            if (z7) {
                if (bnVar == null) {
                    bnVar2 = bn.f32553a;
                } else {
                    bnVar.l();
                    bnVar2 = bnVar;
                }
                int i22 = feVar.f12029o;
                bn bnVar5 = bn.f32553a;
                int iA = fd.a(feVar.f12021g);
                if (iA == 0) {
                    iA = fd.f12009b;
                }
                int iA2 = fd.a(feVar.f12022h);
                if (iA2 == 0) {
                    iA2 = fd.f12009b;
                }
                int iA3 = cz.a(feVar.f12023i);
                if (iA3 == 0) {
                    iA3 = cz.f11752a;
                }
                int i23 = iA2 - 1;
                if (iA2 == 0) {
                    throw null;
                }
                int i24 = iA - 1;
                if (iA == 0) {
                    throw null;
                }
                int i25 = feVar.f12024j;
                int i26 = iA3 - 1;
                if (iA3 == 0) {
                    throw null;
                }
                list.add(new ar(fE, i22, i21, akVarArr, bnVar2, bnVar5, baVarE, i24, i23, i26, i25, adVar, aoVar, auVar, null, null, baVar, z8, i15));
                return;
            }
            int i27 = size3 - 1;
            int i28 = 0;
            while (i28 < size3) {
                if (z6) {
                    bn bnVar6 = (bn) arrayList2.get(i28);
                    bnVar4 = i28 < arrayList.size() ? (bn) arrayList.get(i28) : bn.f32553a;
                    bnVar3 = bnVar6;
                    baVar2 = ba.f32492a;
                } else {
                    bnVar3 = bn.f32553a;
                    bnVar4 = bnVar3;
                    baVar2 = (ba) list2.get(i28);
                }
                List list5 = arrayList;
                int i29 = feVar.f12029o;
                com.google.android.libraries.geo.mapcore.api.model.ak[] akVarArr2 = {akVarArr[i28]};
                if (i28 == 0) {
                    int iA4 = fd.a(feVar.f12021g);
                    if (iA4 == 0) {
                        iA4 = fd.f12009b;
                    }
                    i7 = iA4 - 1;
                    if (iA4 == 0) {
                        throw null;
                    }
                } else {
                    int i30 = fd.f12008a;
                    i7 = i30 - 1;
                    if (i30 == 0) {
                        throw null;
                    }
                }
                int i31 = i7;
                if (i28 == i27) {
                    int iA5 = fd.a(feVar.f12022h);
                    if (iA5 == 0) {
                        iA5 = fd.f12009b;
                    }
                    i8 = iA5 - 1;
                    if (iA5 == 0) {
                        throw null;
                    }
                } else {
                    int i32 = fd.f12008a;
                    i8 = i32 - 1;
                    if (i32 == 0) {
                        throw null;
                    }
                }
                int i33 = i8;
                int iA6 = cz.a(feVar.f12023i);
                if (iA6 == 0) {
                    iA6 = cz.f11752a;
                }
                int i34 = i27;
                int i35 = feVar.f12024j;
                int i36 = iA6 - 1;
                if (iA6 == 0) {
                    throw null;
                }
                ar arVar = new ar(fE, i29, i21, akVarArr2, bnVar3, bnVar4, baVar2, i31, i33, i36, i35, adVar, aoVar, auVar, null, null, baVar, z8, i15);
                arVar.f32446e.l();
                list.add(arVar);
                i28++;
                arrayList2 = arrayList2;
                arrayList = list5;
                list2 = list2;
                i27 = i34;
            }
        }
    }

    public static boolean e(bl blVar, ai aiVar) {
        return blVar.a() == 8 && aiVar.f32387o.length != 0;
    }

    public static boolean f(bl blVar, ai aiVar) {
        if (blVar.a() != 8) {
            return false;
        }
        ar arVar = (ar) blVar;
        com.google.android.libraries.navigation.internal.acj.ad adVar = arVar.f32451j;
        if ((adVar != null && !adVar.f12942e.isEmpty()) || arVar.f32453l != null || arVar.f32452k != null) {
            return true;
        }
        if (ay.f(arVar.f32458s, 1)) {
            return false;
        }
        for (bm bmVar : aiVar.f32387o) {
            if (bmVar.f32547h != 0.0f) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bl
    public final int a() {
        return 8;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bl
    public final int b() {
        return this.f32443b;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bl
    public final int c() {
        return this.f32444c;
    }
}
