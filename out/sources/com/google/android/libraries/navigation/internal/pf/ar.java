package com.google.android.libraries.navigation.internal.pf;

import android.content.res.Resources;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.geo.mapcore.renderer.LabelRenderer;
import com.google.android.libraries.geo.mapcore.renderer.LayeredLabelRenderer;
import com.google.android.libraries.navigation.internal.ace.ig;
import com.google.android.libraries.navigation.internal.ace.ik;
import com.google.android.libraries.navigation.internal.ace.in;
import com.google.android.libraries.navigation.internal.ace.ix;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
class ar {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f31378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pk.a f31380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f31381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f31382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f31383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f31384j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f31386p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ArrayList f31387q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f31389s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f31390t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f31391u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final float f31392v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f31393w;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f31374k = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pf.ar");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ace.n f31371a = com.google.android.libraries.navigation.internal.ace.n.f12445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ix f31372b = ix.f12360a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.pk.i f31373c = new com.google.android.libraries.navigation.internal.pk.c(0.0f);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.renderer.eq f31375l = new com.google.android.libraries.geo.mapcore.renderer.eq(new ArrayList());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.bg f31376m = new com.google.android.libraries.geo.mapcore.api.model.bg(1.0f, 0.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float[] f31377n = {1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.5f, 0.5f};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f31385o = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicReference f31388r = new AtomicReference(new ap());

    public ar(ArrayList arrayList, com.google.android.libraries.navigation.internal.pk.b bVar, int i7, int i8, int i9, boolean z6, boolean z7) {
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        this.f31393w = z7;
        this.f31378d = arrayList;
        this.f31384j = i7;
        this.f31383i = i9;
        this.f31389s = z6;
        if (arrayList.isEmpty()) {
            f7 = 0.0f;
            f8 = 0.0f;
            f9 = 0.0f;
            f10 = 0.0f;
            f11 = 0.0f;
        } else {
            int size = arrayList.size();
            float fMax = 0.0f;
            float f14 = 0.0f;
            for (int i10 = 0; i10 < size; i10++) {
                List list = (List) arrayList.get(i10);
                int size2 = list.size();
                float f15 = 0.0f;
                float fMax2 = 0.0f;
                for (int i11 = 0; i11 < size2; i11++) {
                    com.google.android.libraries.navigation.internal.pk.i iVarB = ((an) list.get(i11)).b();
                    f15 += iVarB.f31953h;
                    fMax2 = Math.max(fMax2, iVarB.d());
                }
                fMax = Math.max(fMax, f15);
                f14 += fMax2;
            }
            List list2 = (List) arrayList.get(0);
            if (list2.isEmpty()) {
                f12 = 0.0f;
                f13 = 0.0f;
            } else {
                f13 = (i8 == 2 || i8 == 4) ? ((an) list2.get(0)).b().f31953h : 0.0f;
                f12 = (i8 == 3 || i8 == 4) ? ((an) go.d(list2)).b().f31953h : 0.0f;
            }
            List list3 = (List) arrayList.get(0);
            List list4 = (List) go.d(arrayList);
            int size3 = list3.size();
            float fMax3 = 0.0f;
            float fMax4 = 0.0f;
            for (int i12 = 0; i12 < size3; i12++) {
                com.google.android.libraries.navigation.internal.pk.i iVarB2 = ((an) list3.get(i12)).b();
                float fD = iVarB2.d() / 2.0f;
                fMax4 = Math.max(fMax4, fD);
                fMax3 = Math.max(fMax3, fD + iVarB2.c());
            }
            float f16 = fMax3 > fMax4 ? fMax3 - fMax4 : 0.0f;
            int size4 = list4.size();
            float fMax5 = 0.0f;
            float fMax6 = 0.0f;
            for (int i13 = 0; i13 < size4; i13++) {
                com.google.android.libraries.navigation.internal.pk.i iVarB3 = ((an) list4.get(i13)).b();
                float fD2 = iVarB3.d() / 2.0f;
                fMax6 = Math.max(fMax6, fD2);
                fMax5 = Math.max(fMax5, fD2 + iVarB3.k());
            }
            f11 = (fMax5 > fMax6 ? fMax5 - fMax6 : 0.0f) + f14 + f16;
            f10 = fMax;
            f8 = f12;
            f7 = f13;
            f9 = f16;
        }
        this.f31390t = f10;
        this.f31391u = f11;
        this.f31392v = f9;
        this.f31381g = f7;
        this.f31382h = f8;
        if (bVar != null) {
            this.f31380f = new com.google.android.libraries.navigation.internal.pk.d(new com.google.android.libraries.navigation.internal.pg.a(f10, f11, f7, f8, bVar.f31934d, bVar.f31931a, bVar.f31933c.getDisplayMetrics().density, false), bVar.f31932b, bVar.f31933c);
        } else {
            this.f31380f = null;
        }
        int size5 = arrayList.size();
        this.f31387q = ht.e(size5);
        int size6 = 0;
        for (int i14 = 0; i14 < size5; i14++) {
            List list5 = (List) arrayList.get(i14);
            this.f31387q.add(Collections.nCopies(list5.size(), aq.f31370a));
            size6 += list5.size();
        }
        this.f31386p = size6;
        this.f31379e = false;
    }

    private static void A(com.google.android.libraries.navigation.internal.ace.q qVar, float f7, float[] fArr, int i7) {
        if (qVar.f12471b.size() > 0) {
            float[] fArr2 = new com.google.android.libraries.navigation.internal.pz.a(com.google.android.libraries.navigation.internal.yc.er.o(qVar.f12471b)).f33021a;
            int length = fArr2.length;
            float f8 = 1.0f;
            if (length != 0) {
                if (f7 >= 1.0f) {
                    f8 = fArr2[length - 1];
                } else if (f7 <= 0.0f) {
                    f8 = fArr2[0];
                } else {
                    float f9 = f7 * (length - 1);
                    double d7 = f9;
                    int iFloor = (int) Math.floor(d7);
                    int iCeil = (int) Math.ceil(d7);
                    if (iFloor == iCeil) {
                        f8 = fArr2[iFloor];
                    } else {
                        float f10 = fArr2[iFloor];
                        float f11 = f9 - iFloor;
                        float f12 = iCeil - iFloor;
                        f8 = ((1.0f - ((iCeil - f9) / f12)) * fArr2[iCeil]) + ((1.0f - (f11 / f12)) * f10);
                    }
                }
            }
            fArr[i7] = f8;
        }
    }

    public static ar e(com.google.android.libraries.navigation.internal.ace.dt dtVar, ej ejVar, Resources resources, com.google.android.libraries.navigation.internal.ph.a aVar, com.google.android.libraries.navigation.internal.pm.b bVar, com.google.android.libraries.navigation.internal.pk.g gVar, com.google.android.libraries.navigation.internal.qi.g gVar2, com.google.android.libraries.navigation.internal.ph.d dVar) {
        int i7 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
        return w(dtVar, ejVar, 0, lr.f40142a, resources, aVar, bVar, gVar, gVar2, dVar, false, false, false);
    }

    public static ar f(com.google.android.libraries.navigation.internal.ace.dt dtVar, ej ejVar, int i7, com.google.android.libraries.navigation.internal.yc.er erVar, Resources resources, com.google.android.libraries.navigation.internal.ph.a aVar, com.google.android.libraries.navigation.internal.pm.b bVar, com.google.android.libraries.navigation.internal.pk.g gVar, com.google.android.libraries.navigation.internal.qi.g gVar2, com.google.android.libraries.navigation.internal.ph.d dVar, boolean z6) {
        return w(dtVar, ejVar, i7, erVar, resources, aVar, bVar, gVar, gVar2, dVar, true, true, z6);
    }

    public static void i(List list) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((com.google.android.libraries.geo.mapcore.renderer.eq) list.get(i7)).c();
        }
    }

    static boolean o(com.google.android.libraries.navigation.internal.pm.b bVar, String str, com.google.android.libraries.navigation.internal.ps.ai aiVar) {
        com.google.android.libraries.navigation.internal.ps.bv bvVar;
        if (str != null && str.length() != 0 && bVar != null && (bvVar = aiVar.f32390r) != null) {
            com.google.android.libraries.navigation.internal.ps.o oVar = (com.google.android.libraries.navigation.internal.ps.o) bvVar;
            if (oVar.f32758c > 0 && (oVar.f32756a & ViewCompat.MEASURED_STATE_MASK) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x0179  */
    /* JADX WARN: Code duplicated, block: B:73:0x017f  */
    /* JADX WARN: Multi-variable type inference failed */
    private static ar w(com.google.android.libraries.navigation.internal.ace.dt dtVar, ej ejVar, int i7, com.google.android.libraries.navigation.internal.yc.er erVar, Resources resources, com.google.android.libraries.navigation.internal.ph.a aVar, com.google.android.libraries.navigation.internal.pm.b bVar, com.google.android.libraries.navigation.internal.pk.g gVar, com.google.android.libraries.navigation.internal.qi.g gVar2, com.google.android.libraries.navigation.internal.ph.d dVar, boolean z6, boolean z7, boolean z8) {
        int i8;
        int iB;
        com.google.android.libraries.navigation.internal.ps.bt btVar;
        com.google.android.libraries.navigation.internal.ps.bt btVar2;
        com.google.android.libraries.navigation.internal.ps.m mVar;
        ArrayList arrayList;
        boolean z9;
        int i9;
        int i10;
        com.google.android.libraries.navigation.internal.ace.dt dtVar2 = dtVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(aVar);
        if (dtVar2 == null) {
            return null;
        }
        float f7 = resources.getDisplayMetrics().density;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = dtVar2.f11818c.size();
        int i11 = 1;
        boolean z10 = true;
        boolean z11 = true;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i12 < size) {
            com.google.android.libraries.navigation.internal.ace.dp dpVar = (com.google.android.libraries.navigation.internal.ace.dp) dtVar2.f11818c.get(i12);
            com.google.android.libraries.navigation.internal.ps.ai aiVarA = gVar.a(dpVar, ejVar, i7);
            if (dpVar.f11808h) {
                arrayList2.add(arrayList3);
                arrayList = new ArrayList();
                z9 = false;
            } else {
                arrayList = arrayList3;
                z9 = z11;
            }
            if (aiVarA.f32378f) {
                i9 = i12;
                i10 = i11;
            } else {
                if ((dpVar.f11802b & i11) == 0 || aiVarA.i()) {
                    i9 = i12;
                    i10 = i11;
                    if (aiVarA.i()) {
                        com.google.android.libraries.navigation.internal.pk.e eVarB = com.google.android.libraries.navigation.internal.pk.e.b(aVar, com.google.android.libraries.navigation.internal.yc.er.o(ejVar.n().f11886t), dpVar, aiVarA, dVar, gVar2, z8);
                        if (eVarB == null) {
                            return null;
                        }
                        com.google.android.libraries.navigation.internal.ace.n nVar = aiVarA.A;
                        int i15 = aiVarA.B;
                        if (nVar == null) {
                            nVar = f31371a;
                        }
                        arrayList.add(new k(eVarB, nVar, i15, i10));
                        i13 = ((i9 == 0 ? 0 : i10) ^ 1) | i13;
                        i14 = ((i9 == size + (-1) ? 0 : i10) ^ 1) | i14;
                    } else {
                        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ps.aw.f32474a;
                        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                        dpVar.h(bhVarS);
                        if (dpVar.A.n(bhVarS.f15126d)) {
                            com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                            dpVar.h(bhVarS2);
                            Object objK = dpVar.A.k(bhVarS2.f15126d);
                            com.google.android.libraries.navigation.internal.pk.c cVar = new com.google.android.libraries.navigation.internal.pk.c(((Integer) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK))).intValue() * f7);
                            com.google.android.libraries.navigation.internal.ace.n nVar2 = f31371a;
                            int i16 = com.google.android.libraries.navigation.internal.ace.o.f12451a;
                            int i17 = i16 - 1;
                            if (i16 == 0) {
                                throw null;
                            }
                            arrayList.add(new k(cVar, nVar2, i17, 3));
                        }
                    }
                } else if (o(bVar, dpVar.f11803c, aiVarA)) {
                    String str = dpVar.f11803c;
                    com.google.android.libraries.navigation.internal.ps.bv bvVar = aiVarA.f32390r;
                    int iB2 = (int) com.google.android.libraries.navigation.internal.ph.b.b(bvVar != null ? ((com.google.android.libraries.navigation.internal.ps.o) bvVar).f32758c : 0, dVar, f7);
                    i9 = i12;
                    i10 = i11;
                    com.google.android.libraries.navigation.internal.pk.h hVar = new com.google.android.libraries.navigation.internal.pk.h(bVar, str, aiVarA, iB2, bVar.f(str, aiVarA, iB2));
                    com.google.android.libraries.navigation.internal.ace.n nVar3 = aiVarA.A;
                    int i18 = aiVarA.B;
                    if (nVar3 == null) {
                        nVar3 = f31371a;
                    }
                    arrayList.add(new k(hVar, nVar3, i18, 2));
                } else {
                    i9 = i12;
                    i10 = i11;
                }
                z10 = false;
            }
            i12 = i9 + 1;
            i11 = i10;
            arrayList3 = arrayList;
            z11 = z9;
            dtVar2 = dtVar;
        }
        int i19 = i11;
        com.google.android.libraries.navigation.internal.pk.b bVar2 = null;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(arrayList3);
        }
        if (z10) {
            arrayList2.clear();
        }
        int i20 = i19;
        com.google.android.libraries.navigation.internal.ps.ai aiVarC = gVar.c(dtVar, ejVar, i7);
        if (arrayList2.isEmpty() || !z11) {
            i8 = i20;
        } else if (i13 != 0) {
            btVar2 = aiVarC.f32391s;
            if (btVar2 != null) {
                mVar = (com.google.android.libraries.navigation.internal.ps.m) btVar2;
                if (mVar.f32744n || mVar.f32745o != ik.f12316c) {
                    i8 = i20;
                } else if (i13 != 0) {
                    i8 = i14 != 0 ? 4 : 2;
                } else {
                    i8 = 3;
                }
            } else {
                i8 = i20;
            }
        } else if (i14 != 0) {
            i14 = i20;
            btVar2 = aiVarC.f32391s;
            if (btVar2 != null) {
                mVar = (com.google.android.libraries.navigation.internal.ps.m) btVar2;
                if (mVar.f32744n) {
                    i8 = i20;
                } else {
                    i8 = i20;
                }
            } else {
                i8 = i20;
            }
        } else {
            i8 = i20;
        }
        if (z7 && (btVar = aiVarC.f32391s) != null && !btVar.equals(com.google.android.libraries.navigation.internal.ps.bt.f32579p)) {
            com.google.android.libraries.navigation.internal.ace.d dVar2 = ejVar.n().f11871e;
            if (dVar2 == null) {
                dVar2 = com.google.android.libraries.navigation.internal.ace.d.f11756a;
            }
            com.google.android.libraries.navigation.internal.ace.b bVarB = com.google.android.libraries.navigation.internal.ace.b.b(dVar2.f11760d);
            if (bVarB == null) {
                bVarB = com.google.android.libraries.navigation.internal.ace.b.CENTER;
            }
            com.google.android.libraries.navigation.internal.yc.er.o(ejVar.n().f11886t);
            bVar2 = new com.google.android.libraries.navigation.internal.pk.b(aiVarC, aVar, resources, bVarB);
        }
        if (erVar.isEmpty()) {
            iB = com.google.android.libraries.navigation.internal.ace.ds.c(dtVar.f11821f);
            if (iB == 0) {
                iB = com.google.android.libraries.navigation.internal.ace.ds.f11811a;
            }
        } else {
            iB = ((com.google.android.libraries.navigation.internal.ps.aj) erVar.get(0)).b();
        }
        if (ejVar.M()) {
            i20 = 2;
        }
        return new ar(arrayList2, bVar2, iB, i8, i20, z6, z8);
    }

    private static void x(com.google.android.libraries.navigation.internal.qt.a aVar, float[] fArr, float f7, float f8, int i7, cu cuVar, com.google.android.libraries.geo.mapcore.api.model.bg bgVar, float f9, com.google.android.libraries.navigation.internal.qt.a aVar2) {
        float f10 = fArr[6];
        float[] fArr2 = cuVar.f31673q;
        fArr2[0] = f10;
        fArr2[1] = fArr[7];
        if (i7 == 0) {
            aVar.d(-0.5f, -0.5f);
            aVar.c(f7, f8);
            aVar.d(bgVar.f3713b, bgVar.f3714c);
        }
        aVar.a(fArr2, fArr2);
        aVar2.h();
        aVar2.d(-fArr[6], -fArr[7]);
        aVar2.c(fArr[2] * f7, fArr[3] * f8);
        float f11 = fArr[1];
        aVar2.b((f11 + f11) * 3.1415927f);
        aVar2.d(fArr[4] * f7, fArr[5] * f8);
        aVar2.b(f9);
        aVar2.d(fArr2[0], fArr2[1]);
        aVar.g(aVar2);
    }

    private static void y(com.google.android.libraries.navigation.internal.ace.cp cpVar, float f7, float[] fArr) {
        com.google.android.libraries.navigation.internal.ace.q qVar = cpVar.f11705k;
        if (qVar == null) {
            qVar = com.google.android.libraries.navigation.internal.ace.q.f12469a;
        }
        A(qVar, f7, fArr, 0);
        com.google.android.libraries.navigation.internal.ace.q qVar2 = cpVar.f11704j;
        if (qVar2 == null) {
            qVar2 = com.google.android.libraries.navigation.internal.ace.q.f12469a;
        }
        A(qVar2, f7, fArr, 1);
        com.google.android.libraries.navigation.internal.ace.q qVar3 = cpVar.f11702h;
        if (qVar3 == null) {
            qVar3 = com.google.android.libraries.navigation.internal.ace.q.f12469a;
        }
        A(qVar3, f7, fArr, 2);
        com.google.android.libraries.navigation.internal.ace.q qVar4 = cpVar.f11703i;
        if (qVar4 == null) {
            qVar4 = com.google.android.libraries.navigation.internal.ace.q.f12469a;
        }
        A(qVar4, f7, fArr, 3);
        com.google.android.libraries.navigation.internal.ace.q qVar5 = cpVar.f11700f;
        if (qVar5 == null) {
            qVar5 = com.google.android.libraries.navigation.internal.ace.q.f12469a;
        }
        A(qVar5, f7, fArr, 4);
        com.google.android.libraries.navigation.internal.ace.q qVar6 = cpVar.f11701g;
        if (qVar6 == null) {
            qVar6 = com.google.android.libraries.navigation.internal.ace.q.f12469a;
        }
        A(qVar6, f7, fArr, 5);
        int i7 = cpVar.f11696b;
        if ((i7 & 2) != 0) {
            fArr[6] = cpVar.f11698d;
        }
        if ((i7 & 4) != 0) {
            fArr[7] = cpVar.f11699e;
        }
    }

    private static void z(in inVar, float f7, float[] fArr) {
        com.google.android.libraries.navigation.internal.ace.q qVar = inVar.f12344c;
        if (qVar == null) {
            qVar = com.google.android.libraries.navigation.internal.ace.q.f12469a;
        }
        A(qVar, f7, fArr, 0);
    }

    public final float a() {
        com.google.android.libraries.navigation.internal.pk.a aVar = this.f31380f;
        return aVar != null ? aVar.f31954i : this.f31391u;
    }

    final float b() {
        return ((ap) this.f31388r.get()).f31364g.f3714c;
    }

    public final float c() {
        com.google.android.libraries.navigation.internal.pk.a aVar = this.f31380f;
        return aVar != null ? aVar.f31953h : this.f31390t;
    }

    public final ap d() {
        return (ap) this.f31388r.get();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e8 A[PHI: r4
  0x00e8: PHI (r4v7 com.google.android.libraries.navigation.internal.pk.i) = 
  (r4v16 com.google.android.libraries.navigation.internal.pk.i)
  (r4v17 com.google.android.libraries.navigation.internal.pk.i)
 binds: [B:30:0x00b0, B:32:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g(ar arVar, com.google.android.libraries.navigation.internal.ps.cc ccVar) {
        int size;
        List list;
        int i7;
        int i8;
        List list2;
        ix ixVar;
        com.google.android.libraries.navigation.internal.pk.i iVar;
        com.google.android.libraries.navigation.internal.pk.i eVar;
        ar arVar2 = arVar;
        int size2 = arVar2.f31378d.size();
        int size3 = this.f31378d.size();
        this.f31387q = ht.e(size3);
        int i9 = 0;
        this.f31379e = false;
        int i10 = 0;
        while (i10 < size3) {
            if (i10 < size2) {
                list = (List) arVar2.f31378d.get(i10);
                size = list.size();
            } else {
                size = i9;
                list = null;
            }
            List list3 = (List) this.f31378d.get(i10);
            int size4 = list3.size();
            ArrayList arrayListE = ht.e(size4);
            int i11 = i9;
            while (i11 < size4) {
                int iD = 3;
                if (list == null || i11 >= size) {
                    i7 = size2;
                    i8 = size3;
                    list2 = list;
                    ixVar = null;
                    iVar = null;
                } else {
                    an anVar = (an) list.get(i11);
                    if (ccVar != null) {
                        list2 = list;
                        i7 = size2;
                        i8 = size3;
                        long jA = ((long) ((an) list3.get(i11)).a()) | (((long) anVar.a()) << 32);
                        if (ccVar.f32605a.d(jA)) {
                            ixVar = (ix) ccVar.f32606b.get(ccVar.f32605a.s(jA));
                        }
                        com.google.android.libraries.navigation.internal.pk.i iVarB = anVar.b();
                        iD = anVar.d();
                        iVar = iVarB;
                    } else {
                        i7 = size2;
                        i8 = size3;
                        list2 = list;
                    }
                    ixVar = null;
                    com.google.android.libraries.navigation.internal.pk.i iVarB2 = anVar.b();
                    iD = anVar.d();
                    iVar = iVarB2;
                }
                if (ixVar != null) {
                    boolean z6 = this.f31385o;
                    int i12 = ixVar.f12362b;
                    this.f31385o = z6 | (((i12 & 1) == 0 && (i12 & 2) == 0) ? false : true);
                    boolean z7 = iVar instanceof com.google.android.libraries.navigation.internal.pk.e;
                    com.google.android.libraries.navigation.internal.pk.i iVar2 = iVar;
                    if (z7) {
                        com.google.android.libraries.navigation.internal.pk.e eVar2 = (com.google.android.libraries.navigation.internal.pk.e) iVar;
                        boolean z8 = eVar2.f31946g;
                        iVar2 = eVar2;
                        if (!z8) {
                            eVar = new com.google.android.libraries.navigation.internal.pk.e(eVar2.f31953h, eVar2.f31954i, eVar2.f31943d, eVar2.f31940a, eVar2.f31941b, eVar2.f31942c, eVar2.f31945f, eVar2.f31944e, true);
                        } else {
                            eVar = iVar2;
                        }
                    } else {
                        eVar = iVar2;
                    }
                    aq aqVarE = aq.e(ixVar, eVar, iD);
                    arrayListE.add(aqVarE);
                    this.f31379e = aqVarE.d() | this.f31379e;
                } else {
                    size = size;
                    list3 = list3;
                    arrayListE.add(aq.f31370a);
                }
                i11++;
                ccVar = ccVar;
                size2 = i7;
                list = list2;
                size3 = i8;
                size = size;
                list3 = list3;
            }
            this.f31387q.add(arrayListE);
            i10++;
            arVar2 = arVar;
            i9 = 0;
        }
    }

    public final void h() {
        ((ap) this.f31388r.getAndSet(new ap())).a();
        this.f31378d.clear();
    }

    public final void j(float f7, float f8) {
        ((ap) this.f31388r.get()).f31364g.p(f7, f8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k(com.google.android.libraries.navigation.internal.pz.x xVar) {
        ap apVar = (ap) this.f31388r.get();
        if (!apVar.b()) {
            return false;
        }
        int size = apVar.f31363f.size();
        for (int i7 = 0; i7 < size; i7++) {
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar = (com.google.android.libraries.geo.mapcore.api.model.bg) apVar.f31363f.get(i7);
            com.google.android.libraries.geo.mapcore.renderer.eq eqVar = (com.google.android.libraries.geo.mapcore.renderer.eq) apVar.f31358a.get(i7);
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = apVar.f31364g;
            xVar.f33180i.g(bgVar2.f3713b + bgVar.f3713b, bgVar2.f3714c + bgVar.f3714c, apVar.f31365h, eqVar.f5017a / 2.0f, eqVar.f5018b / 2.0f);
            if (xVar.f33180i.d(xVar.f33173b.f31903e)) {
                return true;
            }
        }
        return false;
    }

    final boolean l() {
        char c7;
        if (!this.f31385o) {
            return true;
        }
        int i7 = 0;
        if (this.f31378d.isEmpty()) {
            this.f31385o = false;
            return true;
        }
        ArrayList arrayListE = ht.e(this.f31378d.size());
        ArrayList arrayListE2 = ht.e(this.f31378d.size());
        int i8 = this.f31386p;
        ArrayList arrayListE3 = ht.e(i8);
        ArrayList arrayListE4 = ht.e(i8);
        for (int i9 = 0; i9 < this.f31378d.size(); i9++) {
            List list = (List) this.f31378d.get(i9);
            List list2 = (List) this.f31387q.get(i9);
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                an anVar = (an) list.get(i10);
                aq aqVar = (aq) list2.get(i10);
                if (anVar.d() != 3) {
                    com.google.android.libraries.geo.mapcore.renderer.eq eqVarJ = anVar.b().j();
                    if (eqVarJ == null) {
                        i(arrayListE);
                        i(arrayListE2);
                        this.f31385o = true;
                        return false;
                    }
                    arrayListE.add(eqVarJ);
                    arrayListE3.add(anVar);
                    arrayListE4.add(aqVar);
                    com.google.android.libraries.geo.mapcore.renderer.eq eqVarJ2 = aqVar.a().j();
                    if (eqVarJ2 == null) {
                        eqVarJ2 = f31375l;
                    }
                    arrayListE2.add(eqVarJ2);
                }
            }
        }
        ArrayList arrayListE5 = ht.e(this.f31378d.size());
        float f7 = this.f31391u - this.f31392v;
        int i11 = 0;
        while (i11 < this.f31378d.size()) {
            List list3 = (List) this.f31378d.get(i11);
            int size2 = list3.size();
            float f8 = 0.0f;
            float fMax = 0.0f;
            for (int i12 = i7; i12 < size2; i12++) {
                com.google.android.libraries.navigation.internal.pk.i iVarB = ((an) list3.get(i12)).b();
                fMax = Math.max(fMax, iVarB.d());
                f8 += iVarB.f31953h;
            }
            int i13 = this.f31384j;
            int i14 = com.google.android.libraries.navigation.internal.ace.ds.f11811a;
            char c8 = Ascii.MIN;
            float f9 = i13 == i14 ? (this.f31390t - f8) / 2.0f : i13 == com.google.android.libraries.navigation.internal.ace.ds.f11813c ? this.f31390t - f8 : 0.0f;
            int size3 = list3.size();
            int i15 = i7;
            while (i15 < size3) {
                com.google.android.libraries.navigation.internal.pk.i iVarB2 = ((an) list3.get(i15)).b();
                if (iVarB2 instanceof com.google.android.libraries.navigation.internal.pk.c) {
                    f9 += iVarB2.f31953h;
                    c7 = c8;
                } else {
                    float f10 = iVarB2.f31953h;
                    float f11 = iVarB2.f31954i;
                    float fD = fMax - iVarB2.d();
                    c7 = Ascii.MIN;
                    float fC = (f7 - (fD / 2.0f)) + iVarB2.c();
                    float f12 = f9 - (this.f31390t * 0.5f);
                    float f13 = fC - (this.f31391u * 0.5f);
                    arrayListE5.add(new com.google.android.libraries.geo.mapcore.api.model.bg((f12 + f10 + f12) * 0.5f, (-((f13 - f11) + f13)) * 0.5f));
                    f9 += iVarB2.f31953h;
                }
                i15++;
                c8 = c7;
                list3 = list3;
                size3 = size3;
                arrayListE2 = arrayListE2;
            }
            f7 -= fMax;
            i11++;
            i7 = 0;
        }
        ((ap) this.f31388r.getAndSet(new ap(this, arrayListE, arrayListE3, arrayListE4, arrayListE2, arrayListE5))).a();
        this.f31385o = false;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean m(com.google.android.libraries.navigation.internal.pz.x xVar) {
        ap apVar = (ap) this.f31388r.get();
        if (!apVar.b()) {
            return false;
        }
        int size = apVar.f31363f.size();
        for (int i7 = 0; i7 < size; i7++) {
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar = (com.google.android.libraries.geo.mapcore.api.model.bg) apVar.f31363f.get(i7);
            com.google.android.libraries.geo.mapcore.renderer.eq eqVar = (com.google.android.libraries.geo.mapcore.renderer.eq) apVar.f31358a.get(i7);
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = apVar.f31364g;
            if (xVar.a(bgVar2.f3713b + bgVar.f3713b, bgVar2.f3714c + bgVar.f3714c, apVar.f31365h, eqVar.f5017a, eqVar.f5018b)) {
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        return this.f31378d.isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0047  */
    /* JADX WARN: Multi-variable type inference failed */
    final boolean p(cu cuVar, LabelRenderer labelRenderer, float f7, double d7, com.google.android.libraries.geo.mapcore.api.model.bg bgVar, float f8, com.google.android.libraries.geo.mapcore.renderer.ag agVar, com.google.android.libraries.navigation.internal.oj.t tVar) {
        float f9;
        ap apVar;
        double d8;
        char c7;
        ap apVar2 = (ap) this.f31388r.get();
        if (apVar2.f31363f.isEmpty()) {
            return true;
        }
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = apVar2.f31364g;
        float f10 = bgVar2.f3713b;
        float f11 = bgVar2.f3714c;
        if (apVar2.f31363f.size() <= 1) {
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = (com.google.android.libraries.geo.mapcore.api.model.bg) apVar2.f31363f.get(0);
            if (bgVar3.c(bgVar3) > 0.1d) {
                ((com.google.android.libraries.navigation.internal.ye.h) f31374k.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 878)).p("Rendering a perspective label with element offsets; this won't work");
            }
        } else {
            ((com.google.android.libraries.navigation.internal.ye.h) f31374k.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 878)).p("Rendering a perspective label with element offsets; this won't work");
        }
        double dCos = Math.cos(d7);
        double dSin = Math.sin(d7);
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = cuVar.f31658b;
        bgVar4.p((float) dCos, (float) dSin);
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar5 = cuVar.f31659c;
        com.google.android.libraries.geo.mapcore.api.model.bg.g((com.google.android.libraries.geo.mapcore.api.model.bg) apVar2.f31363f.get(0), bgVar4, bgVar5);
        com.google.android.libraries.geo.mapcore.renderer.eo eoVarB = ((com.google.android.libraries.geo.mapcore.renderer.eq) apVar2.f31358a.get(0)).b(0);
        com.google.android.libraries.navigation.internal.ya.ar.q(eoVarB);
        if (!com.google.android.libraries.navigation.internal.oj.j.q(tVar, f10 + (bgVar5.f3713b * f7), f11 + (bgVar5.f3714c * f7), cuVar.f31663g, cuVar.f31665i)) {
            return false;
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVar = cuVar.f31663g;
        int i7 = zVar.f3783a;
        int i8 = zVar.f3784b;
        float fL = 1.0f / tVar.l();
        float fA = com.google.android.libraries.geo.mapcore.api.model.w.a(tVar.u().f30062k) * f7;
        float f12 = -bgVar.f3713b;
        float f13 = -bgVar.f3714c;
        float f14 = fA * fL;
        float fB = eoVarB.b() * f14;
        float fA2 = eoVarB.a() * f14;
        double d9 = -dSin;
        double d10 = -dCos;
        if (apVar2.f31369l == null) {
            apVar2.f31369l = new ao();
        }
        float f15 = f13 * f14;
        float f16 = f12 * f14;
        float f17 = fA2 + f15;
        float f18 = fB + f16;
        double d11 = f18 - f16;
        apVar2.f31369l.f31356b.p((float) (d11 * dCos), (float) (d11 * d9));
        double d12 = f17 - f15;
        apVar2.f31369l.f31357c.p((float) (d12 * d9), (float) (d12 * d10));
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = cuVar.f31663g;
        double d13 = i7;
        double d14 = f16;
        double d15 = d14 * dCos;
        double d16 = f17;
        double d17 = d16 * d9;
        double d18 = i8;
        double d19 = d16 * d10;
        double d20 = (d14 * d9) + d18;
        double d21 = d13 + d15;
        zVar2.J((int) (d21 + d17), (int) (d20 + d19));
        if (!com.google.android.libraries.navigation.internal.oj.j.o(tVar, zVar2, cuVar.f31665i)) {
            return false;
        }
        float[] fArr = cuVar.f31665i;
        float f19 = fArr[0];
        float f20 = fArr[1];
        double d22 = f15;
        double d23 = d22 * d9;
        double d24 = d22 * d10;
        zVar2.J((int) (d21 + d23), (int) (d20 + d24));
        apVar2.f31369l.f31355a.U(zVar2);
        if (!com.google.android.libraries.navigation.internal.oj.j.o(tVar, zVar2, cuVar.f31665i)) {
            return false;
        }
        float[] fArr2 = cuVar.f31665i;
        float f21 = fArr2[0];
        float f22 = fArr2[1];
        double d25 = f18;
        double d26 = d18 + (d25 * d9);
        double d27 = d13 + (d25 * dCos);
        zVar2.J((int) (d27 + d23), (int) (d26 + d24));
        if (!com.google.android.libraries.navigation.internal.oj.j.o(tVar, zVar2, cuVar.f31665i)) {
            return false;
        }
        float[] fArr3 = cuVar.f31665i;
        float f23 = fArr3[0];
        float f24 = fArr3[1];
        zVar2.J((int) (d27 + d17), (int) (d26 + d19));
        if (!com.google.android.libraries.navigation.internal.oj.j.o(tVar, zVar2, cuVar.f31665i)) {
            return false;
        }
        float[] fArr4 = cuVar.f31665i;
        float f25 = fArr4[0];
        float f26 = fArr4[1];
        float f27 = eoVarB.f4994b;
        float f28 = eoVarB.f4995c;
        float f29 = eoVarB.f4996d;
        float f30 = eoVarB.f4997e;
        com.google.android.libraries.navigation.internal.ya.an anVarA = labelRenderer.f4458b.a(eoVarB.f5001i, agVar);
        if (anVarA.g()) {
            d8 = d13;
            c7 = 0;
            apVar = apVar2;
            f9 = f15;
            labelRenderer.c(f19, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, f30, f8, (com.google.android.libraries.geo.mapcore.renderer.y) anVarA.c());
            labelRenderer.f4458b.f((com.google.android.libraries.geo.mapcore.renderer.y) anVarA.c());
        } else {
            f9 = f15;
            apVar = apVar2;
            d8 = d13;
            c7 = 0;
        }
        double d28 = f16 + f18;
        double d29 = f9 + f17;
        zVar2.J((int) (d8 + (((d28 * dCos) + (d29 * d9)) * 0.5d)), (int) (d18 + (((d28 * d9) + (d29 * d10)) * 0.5d)));
        if (!com.google.android.libraries.navigation.internal.oj.j.o(tVar, zVar2, cuVar.f31665i)) {
            return true;
        }
        float[] fArr5 = cuVar.f31665i;
        float f31 = fArr5[c7];
        float f32 = fArr5[1];
        double d30 = d29 * 0.5d;
        zVar2.J((int) (d27 + (d30 * d9)), (int) (d26 + (d30 * d10)));
        if (!com.google.android.libraries.navigation.internal.oj.j.o(tVar, zVar2, cuVar.f31665i)) {
            return true;
        }
        float[] fArr6 = cuVar.f31665i;
        float f33 = fArr6[c7];
        float f34 = fArr6[1];
        ap apVar3 = apVar;
        apVar3.f31364g.p(f31, f32);
        apVar3.f31365h = Math.atan2(f34 - f32, f33 - f31);
        apVar3.f31366i = f7;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00bd  */
    public final long q(int i7) {
        int iMax;
        int i8;
        long j7;
        int i9;
        boolean z6 = this.f31393w;
        if (!z6) {
            return 0L;
        }
        boolean z7 = this.f31379e;
        if (z7 && i7 == 2) {
            if (z6 && z7) {
                ArrayList arrayList = this.f31387q;
                int size = arrayList.size();
                int i10 = 0;
                int iMax2 = 0;
                while (i10 < size) {
                    Iterator it = ((List) arrayList.get(i10)).iterator();
                    while (true) {
                        i9 = i10 + 1;
                        if (it.hasNext()) {
                            aq aqVar = (aq) it.next();
                            if (aqVar.d()) {
                                com.google.android.libraries.navigation.internal.ace.ct ctVar = aqVar.b().f12363c;
                                if (ctVar == null) {
                                    ctVar = com.google.android.libraries.navigation.internal.ace.ct.f11723a;
                                }
                                int size2 = ctVar.f11725b.size();
                                int size3 = ctVar.f11726c.size();
                                int iMax3 = Math.max(size2, size3);
                                if (iMax3 != 0) {
                                    com.google.android.libraries.navigation.internal.adh.bz bzVar = ctVar.f11725b;
                                    com.google.android.libraries.navigation.internal.adh.bz bzVar2 = ctVar.f11726c;
                                    for (int i11 = 0; i11 < iMax3; i11++) {
                                        if (i11 < size2) {
                                            iMax2 = Math.max(iMax2, ((com.google.android.libraries.navigation.internal.ace.cp) bzVar.get(i11)).f11697c);
                                        }
                                        if (i11 < size3) {
                                            iMax2 = Math.max(iMax2, ((com.google.android.libraries.navigation.internal.ace.cp) bzVar2.get(i11)).f11697c);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i10 = i9;
                }
                j7 = iMax2;
            } else {
                j7 = 0;
            }
            if (j7 > 0) {
                return j7;
            }
        }
        int iMax4 = 0;
        for (int i12 = 0; i12 < this.f31378d.size(); i12++) {
            List list = (List) this.f31378d.get(i12);
            for (int i13 = 0; i13 < list.size(); i13++) {
                an anVar = (an) list.get(i13);
                int iD = anVar.d() - 1;
                if (iD == 0) {
                    int i14 = i7 - 1;
                    com.google.android.libraries.navigation.internal.ace.cn cnVar = anVar.c().f12448c;
                    if (cnVar == null) {
                        cnVar = com.google.android.libraries.navigation.internal.ace.cn.f11689a;
                    }
                    if (i7 == 0) {
                        throw null;
                    }
                    if (i14 == 1) {
                        Iterator it2 = cnVar.f11691b.iterator();
                        iMax = 0;
                        while (it2.hasNext()) {
                            iMax = Math.max(iMax, ((com.google.android.libraries.navigation.internal.ace.cp) it2.next()).f11697c);
                        }
                    } else if (i14 == 2) {
                        Iterator it3 = cnVar.f11692c.iterator();
                        iMax = 0;
                        while (it3.hasNext()) {
                            iMax = Math.max(iMax, ((com.google.android.libraries.navigation.internal.ace.cp) it3.next()).f11697c);
                        }
                    } else if (i14 != 3) {
                        i8 = 0;
                    } else {
                        Iterator it4 = cnVar.f11693d.iterator();
                        iMax = 0;
                        while (it4.hasNext()) {
                            iMax = Math.max(iMax, ((com.google.android.libraries.navigation.internal.ace.cp) it4.next()).f11697c);
                        }
                    }
                    i8 = iMax;
                } else if (iD != 1) {
                    i8 = 0;
                } else {
                    int i15 = i7 - 1;
                    ig igVar = anVar.c().f12449d;
                    if (igVar == null) {
                        igVar = ig.f12307a;
                    }
                    if (i7 == 0) {
                        throw null;
                    }
                    if (i15 != 1) {
                        if (i15 != 2) {
                            if (i15 == 3 && (igVar.f12309b & 4) != 0) {
                                in inVar = igVar.f12312e;
                                if (inVar == null) {
                                    inVar = in.f12341a;
                                }
                                i8 = inVar.f12343b;
                            } else {
                                i8 = 0;
                            }
                        } else if ((igVar.f12309b & 2) != 0) {
                            in inVar2 = igVar.f12311d;
                            if (inVar2 == null) {
                                inVar2 = in.f12341a;
                            }
                            i8 = inVar2.f12343b;
                        } else {
                            i8 = 0;
                        }
                    } else if ((igVar.f12309b & 1) != 0) {
                        in inVar3 = igVar.f12310c;
                        if (inVar3 == null) {
                            inVar3 = in.f12341a;
                        }
                        i8 = inVar3.f12343b;
                    } else {
                        i8 = 0;
                    }
                }
                iMax4 = Math.max(iMax4, i8);
            }
        }
        return iMax4;
    }

    final boolean r(bi biVar) {
        ap apVar = (ap) this.f31388r.get();
        if (!apVar.b()) {
            biVar.f31512g = 1;
            return false;
        }
        ao aoVar = apVar.f31369l;
        if (aoVar != null) {
            biVar.f31508c.U(aoVar.f31355a);
            biVar.f31510e.q(aoVar.f31356b);
            biVar.f31511f.q(aoVar.f31357c);
            biVar.f31512g = 2;
            return true;
        }
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar = apVar.f31364g;
        double d7 = apVar.f31365h;
        float f7 = apVar.f31366i;
        float f8 = apVar.f31367j * f7;
        float f9 = f7 * apVar.f31368k;
        float fCos = (float) Math.cos(d7);
        float fSin = (float) Math.sin(d7);
        float f10 = fCos * f8;
        float f11 = f8 * fSin;
        biVar.f31510e.p(f10, f11);
        float f12 = (-fSin) * f9;
        float f13 = fCos * f9;
        biVar.f31511f.p(f12, f13);
        biVar.f31509d.p(bgVar.f3713b - ((f10 + f12) / 2.0f), bgVar.f3714c - ((f11 + f13) / 2.0f));
        biVar.f31512g = 3;
        return true;
    }

    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v1 ??, new type: com.google.android.libraries.navigation.internal.yc.er
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v1 ??, new type: com.google.android.libraries.navigation.internal.yc.er
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: com.google.android.libraries.navigation.internal.yc.er
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v3 ??, new type: com.google.android.libraries.navigation.internal.yc.er
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v1 ??, new type: java.util.AbstractCollection
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderAllow(TypeUpdate.java:66)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryWiderObjects(FixTypesVisitor.java:795)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:249)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final void s(com.google.android.libraries.navigation.internal.pf.cu r37, com.google.android.libraries.geo.mapcore.renderer.LabelRenderer r38, double r39, float r41, com.google.android.libraries.geo.mapcore.api.model.bg r42, float r43, com.google.android.libraries.geo.mapcore.renderer.ag r44) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.pf.ar.s(com.google.android.libraries.navigation.internal.pf.cu, com.google.android.libraries.geo.mapcore.renderer.LabelRenderer, double, float, com.google.android.libraries.geo.mapcore.api.model.bg, float, com.google.android.libraries.geo.mapcore.renderer.ag):void");
    }

    public final void t(cu cuVar, LabelRenderer labelRenderer, float f7, float f8, float f9, float f10, com.google.android.libraries.geo.mapcore.renderer.ag agVar) {
        j(f7, f8);
        s(cuVar, labelRenderer, 0.0d, f9, f31376m, f10, agVar);
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0310  */
    /* JADX WARN: Code duplicated, block: B:163:0x0385  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void u(cu cuVar, LabelRenderer labelRenderer, double d7, float f7, com.google.android.libraries.geo.mapcore.api.model.bg bgVar, float f8, com.google.android.libraries.geo.mapcore.renderer.ag agVar, int i7, long j7) {
        char c7;
        char c8;
        char c9;
        char c10;
        int i8;
        com.google.android.libraries.geo.mapcore.renderer.cw cwVar;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar2;
        float f9;
        com.google.android.libraries.navigation.internal.qt.a aVar;
        boolean z6;
        char c11;
        boolean z7;
        boolean z8;
        com.google.android.libraries.navigation.internal.ace.cp cpVar;
        int i9;
        com.google.android.libraries.navigation.internal.ace.cp cpVar2;
        int i10;
        com.google.android.libraries.navigation.internal.ace.cp cpVar3;
        int i11;
        com.google.android.libraries.navigation.internal.qt.a aVar2;
        com.google.android.libraries.geo.mapcore.renderer.eo eoVarB;
        double d8 = d7;
        float f10 = f7;
        ap apVar = (ap) this.f31388r.get();
        apVar.f31365h = d8;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = apVar.f31364g;
        float f11 = bgVar3.f3713b;
        float f12 = bgVar3.f3714c;
        if (labelRenderer.f4457a == null || !(apVar.f31362e == null || this.f31380f == null)) {
            s(cuVar, labelRenderer, d7, f7, bgVar, f8, agVar);
            return;
        }
        apVar.f31366i = f10;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = cuVar.f31662f;
        int size = apVar.f31363f.size();
        int i12 = 0;
        while (i12 < size) {
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar5 = cuVar.f31658b;
            com.google.android.libraries.geo.mapcore.api.model.bg.g((com.google.android.libraries.geo.mapcore.api.model.bg) apVar.f31363f.get(i12), bgVar, bgVar5);
            com.google.android.libraries.geo.mapcore.renderer.eq eqVar = (com.google.android.libraries.geo.mapcore.renderer.eq) apVar.f31358a.get(i12);
            int i13 = size;
            com.google.android.libraries.geo.mapcore.renderer.eq eqVar2 = (com.google.android.libraries.geo.mapcore.renderer.eq) apVar.f31361d.get(i12);
            com.google.android.libraries.navigation.internal.ya.ar.q(eqVar);
            com.google.android.libraries.navigation.internal.ya.ar.q(eqVar2);
            an anVar = (an) apVar.f31359b.get(i12);
            aq aqVar = (aq) apVar.f31360c.get(i12);
            int i14 = i12;
            bgVar4.p((bgVar5.f3713b * f10) + f11, (bgVar5.f3714c * f10) + f12);
            float fMax = eqVar.f5017a;
            float fMax2 = eqVar.f5018b;
            ap apVar2 = apVar;
            float f13 = f11;
            if (i7 == 2 && (aqVar.b().f12362b & 1) != 0) {
                float f14 = eqVar2.f5017a;
                float f15 = eqVar2.f5018b;
                fMax = Math.max(fMax, f14);
                fMax2 = Math.max(fMax2, f15);
            }
            float f16 = fMax;
            float f17 = fMax2;
            float f18 = f16 * f10;
            float f19 = f17 * f10;
            com.google.android.libraries.navigation.internal.qt.a aVar3 = cuVar.f31669m;
            com.google.android.libraries.navigation.internal.qt.a aVar4 = cuVar.f31671o;
            aVar3.h();
            aVar4.h();
            int iMax = Math.max(eqVar.a(), eqVar2.a());
            List list = cuVar.f31675s;
            list.clear();
            int i15 = 0;
            while (true) {
                com.google.android.libraries.geo.mapcore.renderer.eq eqVar3 = eqVar2;
                if (i15 >= iMax || i15 >= 6) {
                    break;
                }
                com.google.android.libraries.geo.mapcore.renderer.cw cwVar2 = cuVar.f31674r[i15];
                list.add(cwVar2);
                com.google.android.libraries.geo.mapcore.renderer.eq eqVar4 = eqVar;
                float f20 = (float) d8;
                float[] fArr = cuVar.f31665i;
                float[] fArr2 = cuVar.f31666j;
                List list2 = list;
                boolean z9 = i7 == 2 && aqVar.d();
                if (z9) {
                    ix ixVarB = aqVar.b();
                    i8 = iMax;
                    float[] fArr3 = f31377n;
                    cwVar = cwVar2;
                    bgVar2 = bgVar4;
                    System.arraycopy(fArr3, 0, fArr2, 0, 8);
                    System.arraycopy(fArr3, 0, fArr, 0, 8);
                    com.google.android.libraries.navigation.internal.ace.ct ctVar = ixVarB.f12363c;
                    if (ctVar == null) {
                        ctVar = com.google.android.libraries.navigation.internal.ace.ct.f11723a;
                    }
                    long jD = i15 < ctVar.f11727d.size() ? ctVar.f11727d.d(i15) : 0L;
                    if (i15 < ctVar.f11725b.size()) {
                        f9 = f12;
                        com.google.android.libraries.navigation.internal.ace.cp cpVar4 = (com.google.android.libraries.navigation.internal.ace.cp) ctVar.f11725b.get(i15);
                        aVar = aVar4;
                        float f21 = j7 / cpVar4.f11697c;
                        if (f21 >= 0.0f) {
                            y(cpVar4, Math.min(f21, 1.0f), fArr2);
                        }
                    } else {
                        f9 = f12;
                        aVar = aVar4;
                    }
                    if (i15 < ctVar.f11726c.size()) {
                        com.google.android.libraries.navigation.internal.ace.cp cpVar5 = (com.google.android.libraries.navigation.internal.ace.cp) ctVar.f11726c.get(i15);
                        float f22 = j7 / cpVar5.f11697c;
                        if (f22 >= 0.0f) {
                            y(cpVar5, Math.min(f22, 1.0f), fArr);
                        }
                    }
                    if (j7 < jD) {
                        z6 = false;
                        z7 = true;
                        c11 = 2;
                        z8 = true;
                    } else {
                        z6 = false;
                        z7 = true;
                        c11 = 2;
                        z8 = false;
                    }
                } else {
                    i8 = iMax;
                    cwVar = cwVar2;
                    bgVar2 = bgVar4;
                    f9 = f12;
                    aVar = aVar4;
                    z6 = false;
                    System.arraycopy(f31377n, 0, fArr, 0, 8);
                    if (anVar.d() != 1 || (anVar.c().f12447b & 1) == 0) {
                        if (anVar.d() != 2) {
                            c11 = 2;
                            z7 = true;
                        } else if ((anVar.c().f12447b & 2) != 0) {
                            int i16 = i7 - 1;
                            ig igVar = anVar.c().f12449d;
                            if (igVar == null) {
                                igVar = ig.f12307a;
                            }
                            if (i7 == 0) {
                                throw null;
                            }
                            if (i16 == 1) {
                                c11 = 2;
                                z7 = true;
                                if ((igVar.f12309b & 1) != 0) {
                                    in inVar = igVar.f12310c;
                                    if (inVar == null) {
                                        inVar = in.f12341a;
                                    }
                                    int i17 = inVar.f12343b;
                                    if (i17 > 0) {
                                        float f23 = j7 / i17;
                                        if (f23 <= 1.0f && f23 >= 0.0f) {
                                            z(inVar, f23, fArr);
                                        }
                                    }
                                }
                            } else if (i16 == 2) {
                                c11 = 2;
                                if ((igVar.f12309b & 2) != 0) {
                                    in inVar2 = igVar.f12311d;
                                    if (inVar2 == null) {
                                        inVar2 = in.f12341a;
                                    }
                                    int i18 = inVar2.f12343b;
                                    if (i18 > 0) {
                                        float f24 = j7 / i18;
                                        if (f24 <= 1.0f && f24 >= 0.0f) {
                                            z(inVar2, f24, fArr);
                                        }
                                    }
                                }
                                z8 = false;
                                z7 = true;
                            } else if (i16 == 3 && (igVar.f12309b & 4) != 0) {
                                in inVar3 = igVar.f12312e;
                                if (inVar3 == null) {
                                    inVar3 = in.f12341a;
                                }
                                int i19 = inVar3.f12343b;
                                if (i19 > 0) {
                                    z(inVar3, (j7 / i19) % 1.0f, fArr);
                                }
                            }
                        } else {
                            z7 = true;
                            c11 = 2;
                        }
                        z8 = false;
                    } else {
                        int i20 = i7 - 1;
                        com.google.android.libraries.navigation.internal.ace.cn cnVar = anVar.c().f12448c;
                        if (cnVar == null) {
                            cnVar = com.google.android.libraries.navigation.internal.ace.cn.f11689a;
                        }
                        if (i7 == 0) {
                            throw null;
                        }
                        if (i20 != 1) {
                            if (i20 != 2) {
                                if (i20 == 3 && cnVar.f11693d.size() > i15 && (i11 = (cpVar3 = (com.google.android.libraries.navigation.internal.ace.cp) cnVar.f11693d.get(i15)).f11697c) > 0) {
                                    y(cpVar3, (j7 / i11) % 1.0f, fArr);
                                }
                            } else if (cnVar.f11692c.size() > i15 && (i10 = (cpVar2 = (com.google.android.libraries.navigation.internal.ace.cp) cnVar.f11692c.get(i15)).f11697c) > 0) {
                                float f25 = j7 / i10;
                                if (f25 <= 1.0f && f25 >= 0.0f) {
                                    y(cpVar2, f25, fArr);
                                }
                            }
                        } else if (cnVar.f11691b.size() > i15 && (i9 = (cpVar = (com.google.android.libraries.navigation.internal.ace.cp) cnVar.f11691b.get(i15)).f11697c) > 0) {
                            float f26 = j7 / i9;
                            if (f26 <= 1.0f && f26 >= 0.0f) {
                                y(cpVar, f26, fArr);
                            }
                        }
                    }
                    z8 = false;
                    z7 = true;
                    c11 = 2;
                }
                com.google.android.libraries.navigation.internal.qt.a aVar5 = cuVar.f31670n;
                boolean z10 = z6;
                int i21 = i8;
                com.google.android.libraries.geo.mapcore.renderer.cw cwVar3 = cwVar;
                aq aqVar2 = aqVar;
                com.google.android.libraries.geo.mapcore.api.model.bg bgVar6 = bgVar2;
                float f27 = f9;
                com.google.android.libraries.navigation.internal.qt.a aVar6 = aVar;
                com.google.android.libraries.navigation.internal.qt.a aVar7 = aVar3;
                ap apVar3 = apVar2;
                x(aVar3, fArr, f18, f19, i15, cuVar, bgVar6, f20, aVar5);
                if (z9) {
                    com.google.android.libraries.navigation.internal.qt.a aVar8 = cuVar.f31672p;
                    x(aVar6, fArr2, f18, f19, i15, cuVar, bgVar6, f20, aVar8);
                    if (z8) {
                        aVar2 = aVar8;
                    } else {
                        aVar2 = aVar5;
                    }
                } else {
                    aVar2 = aVar5;
                }
                cwVar3.f4825a = z8 ? fArr2[z10 ? 1 : 0] : fArr[z10 ? 1 : 0];
                if (z8) {
                    eoVarB = eqVar3.b(i15);
                    eqVar = eqVar4;
                } else {
                    eqVar = eqVar4;
                    eoVarB = eqVar.b(i15);
                }
                cwVar3.f4826b = eoVarB;
                if (eoVarB != null) {
                    float fB = eoVarB.b() / f16;
                    float fA = eoVarB.a() / f17;
                    aVar2.f(0.5f, 0.5f);
                    aVar2.i(fB, fA);
                    aVar2.e();
                    aVar2.f(-0.5f, -0.5f);
                    cwVar3.f4827c.g(aVar2);
                }
                i15++;
                d8 = d7;
                i7 = i7;
                j7 = j7;
                eqVar2 = eqVar3;
                apVar2 = apVar3;
                aqVar = aqVar2;
                iMax = i21;
                bgVar4 = bgVar6;
                list = list2;
                f12 = f27;
                aVar4 = aVar6;
                aVar3 = aVar7;
            }
            List list3 = list;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar7 = bgVar4;
            float f28 = f12;
            ap apVar4 = apVar2;
            LayeredLabelRenderer layeredLabelRenderer = labelRenderer.f4457a;
            if (layeredLabelRenderer != null && list3.size() > 0) {
                float[] fArrCopyOf = Arrays.copyOf(LayeredLabelRenderer.f4467b, 4);
                int i22 = 0;
                com.google.android.libraries.geo.mapcore.renderer.em emVar = null;
                while (true) {
                    c7 = 7;
                    c8 = 5;
                    if (i22 >= list3.size()) {
                        break;
                    }
                    List list4 = list3;
                    com.google.android.libraries.geo.mapcore.renderer.cw cwVar4 = (com.google.android.libraries.geo.mapcore.renderer.cw) list4.get(i22);
                    float[] fArr4 = cwVar4.f4828d;
                    com.google.android.libraries.geo.mapcore.renderer.eo eoVar = cwVar4.f4826b;
                    if (eoVar != null) {
                        cwVar4.f4827c.a(fArr4, LayeredLabelRenderer.f4466a);
                        float fMin = Math.min(fArrCopyOf[0], fArr4[0]);
                        fArrCopyOf[0] = fMin;
                        float fMin2 = Math.min(fMin, fArr4[2]);
                        fArrCopyOf[0] = fMin2;
                        float fMin3 = Math.min(fMin2, fArr4[4]);
                        fArrCopyOf[0] = fMin3;
                        fArrCopyOf[0] = Math.min(fMin3, fArr4[6]);
                        float fMin4 = Math.min(fArrCopyOf[1], fArr4[1]);
                        fArrCopyOf[1] = fMin4;
                        float fMin5 = Math.min(fMin4, fArr4[3]);
                        fArrCopyOf[1] = fMin5;
                        float fMin6 = Math.min(fMin5, fArr4[5]);
                        fArrCopyOf[1] = fMin6;
                        fArrCopyOf[1] = Math.min(fMin6, fArr4[7]);
                        float fMax3 = Math.max(fArrCopyOf[2], fArr4[0]);
                        fArrCopyOf[2] = fMax3;
                        float fMax4 = Math.max(fMax3, fArr4[2]);
                        fArrCopyOf[2] = fMax4;
                        float fMax5 = Math.max(fMax4, fArr4[4]);
                        fArrCopyOf[2] = fMax5;
                        fArrCopyOf[2] = Math.max(fMax5, fArr4[6]);
                        float fMax6 = Math.max(fArrCopyOf[3], fArr4[1]);
                        fArrCopyOf[3] = fMax6;
                        float fMax7 = Math.max(fMax6, fArr4[3]);
                        fArrCopyOf[3] = fMax7;
                        float fMax8 = Math.max(fMax7, fArr4[5]);
                        fArrCopyOf[3] = fMax8;
                        fArrCopyOf[3] = Math.max(fMax8, fArr4[7]);
                        emVar = eoVar.f5001i;
                    }
                    i22++;
                    list3 = list4;
                }
                List list5 = list3;
                if (emVar != null) {
                    com.google.android.libraries.navigation.internal.ya.an anVarA = layeredLabelRenderer.f4469d.a(emVar, agVar);
                    if (anVarA.g()) {
                        Object objC = anVarA.c();
                        List list6 = layeredLabelRenderer.f4470e;
                        list6.clear();
                        int i23 = 0;
                        while (i23 < list5.size()) {
                            com.google.android.libraries.geo.mapcore.renderer.cw cwVar5 = (com.google.android.libraries.geo.mapcore.renderer.cw) list5.get(i23);
                            com.google.android.libraries.navigation.internal.qt.a aVar9 = layeredLabelRenderer.f4471f;
                            float[] fArr5 = cwVar5.f4828d;
                            com.google.android.libraries.geo.mapcore.renderer.eo eoVar2 = cwVar5.f4826b;
                            if (eoVar2 != null) {
                                float[] fArr6 = cwVar5.f4827c.f33881a;
                                float f29 = fArr6[0];
                                float f30 = fArr6[4];
                                float f31 = fArr6[1];
                                float f32 = fArr6[3];
                                float f33 = (f29 * f30) - (f31 * f32);
                                if (f33 != 0.0f) {
                                    float f34 = f30 / f33;
                                    float f35 = (-f31) / f33;
                                    float f36 = (-f32) / f33;
                                    float f37 = f29 / f33;
                                    float f38 = fArr6[2];
                                    float f39 = fArr6[5];
                                    float[] fArr7 = aVar9.f33881a;
                                    fArr7[0] = f34;
                                    fArr7[1] = f35;
                                    fArr7[2] = -((f34 * f38) + (f35 * f39));
                                    fArr7[3] = f36;
                                    fArr7[4] = f37;
                                    fArr7[5] = -((f38 * f36) + (f39 * f37));
                                    list6.add(cwVar5);
                                    fArr5[0] = fArrCopyOf[0];
                                    fArr5[1] = fArrCopyOf[1];
                                    fArr5[2] = fArrCopyOf[0];
                                    fArr5[3] = fArrCopyOf[3];
                                    float f40 = fArrCopyOf[2];
                                    fArr5[4] = f40;
                                    fArr5[5] = fArrCopyOf[1];
                                    fArr5[6] = f40;
                                    fArr5[7] = fArrCopyOf[3];
                                    aVar9.a(fArr5, fArr5);
                                    float[] fArr8 = cwVar5.f4829e;
                                    float f41 = fArr5[0];
                                    float f42 = eoVar2.f4996d;
                                    float f43 = eoVar2.f4994b;
                                    fArr8[0] = (f41 * f42) + f43;
                                    float f44 = fArr5[1];
                                    float f45 = eoVar2.f4997e;
                                    float f46 = eoVar2.f4995c;
                                    fArr8[1] = (f44 * f45) + f46;
                                    fArr8[2] = (fArr5[2] * f42) + f43;
                                    fArr8[3] = (fArr5[3] * f45) + f46;
                                    fArr8[4] = (fArr5[4] * f42) + f43;
                                    c9 = 5;
                                    fArr8[5] = f46 + (fArr5[5] * f45);
                                    fArr8[6] = f43 + (fArr5[6] * f42);
                                    c10 = 7;
                                    fArr8[7] = f46 + (fArr5[7] * f45);
                                } else {
                                    c10 = 7;
                                    c9 = 5;
                                }
                            } else {
                                c9 = c8;
                                c10 = c7;
                            }
                            i23++;
                            c7 = c10;
                            c8 = c9;
                        }
                        com.google.android.libraries.geo.mapcore.renderer.y yVar = (com.google.android.libraries.geo.mapcore.renderer.y) objC;
                        LayeredLabelRenderer.a(fArrCopyOf[0], fArrCopyOf[3], list6, 1, f8, yVar);
                        LayeredLabelRenderer.a(fArrCopyOf[0], fArrCopyOf[1], list6, 0, f8, yVar);
                        LayeredLabelRenderer.a(fArrCopyOf[2], fArrCopyOf[1], list6, 2, f8, yVar);
                        LayeredLabelRenderer.a(fArrCopyOf[2], fArrCopyOf[3], list6, 3, f8, yVar);
                        layeredLabelRenderer.f4469d.f(yVar);
                    }
                }
            }
            i12 = i14 + 1;
            d8 = d7;
            f10 = f7;
            apVar = apVar4;
            size = i13;
            f11 = f13;
            bgVar4 = bgVar7;
            f12 = f28;
        }
    }

    final void v(int i7) {
        boolean z6 = i7 == this.f31384j;
        if (i7 == 0) {
            throw null;
        }
        if (z6) {
            return;
        }
        this.f31384j = i7;
        this.f31385o = true;
        l();
    }
}
