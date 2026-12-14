package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.navigation.internal.ps.bh;
import com.google.android.libraries.navigation.internal.ps.bj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.ak f32921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f32922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f32923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f32924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f32925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final bg f32926f = new bg();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f32927g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.a f32928h = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final bg[] f32929i = {new bg(), new bg(), new bg(), new bg()};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.ap f32930j = new com.google.android.libraries.geo.mapcore.api.model.ap(new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final bg f32931k = new bg();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final bg f32932l = new bg();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final bg f32933m = new bg();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f32934n = new com.google.android.libraries.geo.mapcore.api.model.z();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f32935o = new com.google.android.libraries.geo.mapcore.api.model.z();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f32936p = new com.google.android.libraries.geo.mapcore.api.model.z();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final bg[] f32937q = {new bg(), new bg()};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final bg f32938r = new bg();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final bg f32939s = new bg();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final bg f32940t = new bg();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final bg f32941u = new bg();

    public x(com.google.android.libraries.geo.mapcore.api.model.ak akVar, List list, float f7, float f8) {
        this.f32921a = akVar;
        this.f32922b = list;
        this.f32923c = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.f32923c.add(new bj((com.google.android.libraries.geo.mapcore.api.model.ak) it.next()));
        }
        this.f32924d = f7;
        this.f32925e = f8;
    }

    private final bg b(q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.geo.mapcore.api.model.z zVar2) {
        for (int i7 = 0; i7 < 7; i7++) {
            this.f32936p.U(zVar.B(zVar2, 0.5f));
            com.google.android.libraries.navigation.internal.oj.j.n(qVar.f32910e, this.f32936p, this.f32933m, this.f32927g);
            bg bgVar = this.f32933m;
            if (Float.isNaN(bgVar.f3713b) || Float.isNaN(bgVar.f3714c)) {
                zVar2.U(this.f32936p);
            } else {
                zVar.U(this.f32936p);
            }
        }
        bg bgVar2 = this.f32933m;
        if (Float.isNaN(bgVar2.f3713b) || Float.isNaN(bgVar2.f3714c)) {
            com.google.android.libraries.navigation.internal.oj.j.n(qVar.f32910e, zVar, bgVar2, this.f32927g);
        }
        return this.f32933m;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0251 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x024c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x018b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0198  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:64:0x0203  */
    /* JADX WARN: Code duplicated, block: B:72:0x0228  */
    /* JADX WARN: Code duplicated, block: B:74:0x022d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0230  */
    /* JADX WARN: Code duplicated, block: B:78:0x0244  */
    /* JADX WARN: Code duplicated, block: B:83:0x0258  */
    /* JADX WARN: Code duplicated, block: B:84:0x0263  */
    /* JADX WARN: Code duplicated, block: B:86:0x0267  */
    /* JADX WARN: Code duplicated, block: B:88:0x026f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0275  */
    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        int i7;
        int i8;
        bg bgVar;
        bg bgVar2;
        com.google.android.libraries.navigation.internal.pi.a aVar;
        bg[] bgVarArr;
        bg[] bgVarArr2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float fB;
        bg bgVar3;
        bg bgVar4;
        bg bgVar5;
        bg bgVar6;
        q qVar2 = qVar;
        float fL = this.f32924d * qVar2.f32910e.l();
        if (!com.google.android.libraries.navigation.internal.oj.j.n(qVar2.f32910e, zVar, this.f32926f, this.f32927g) || !ad.a(qVar2, fVar, zVar, bVar, this.f32928h)) {
            return 0.5f;
        }
        int i14 = 0;
        while (true) {
            if (i14 >= 4) {
                break;
            }
            this.f32928h.d(i14, this.f32929i[i14]);
            i14++;
        }
        float fC = com.google.android.libraries.navigation.internal.oj.j.c(qVar2.f32910e) * fL;
        com.google.android.libraries.navigation.internal.oj.t tVar = qVar2.f32910e;
        bg[] bgVarArr3 = this.f32929i;
        com.google.android.libraries.geo.mapcore.api.model.ap apVar = this.f32930j;
        float[] fArr = this.f32927g;
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int i15 = 0;
        int iMax2 = Integer.MIN_VALUE;
        for (i7 = 4; i15 < i7; i7 = 4) {
            bg bgVar7 = bgVarArr3[i15];
            com.google.android.libraries.navigation.internal.oj.j.q(tVar, bgVar7.f3713b, bgVar7.f3714c, zVar2, fArr);
            int i16 = zVar2.f3783a;
            iMin = Math.min(iMin, i16);
            iMax = Math.max(iMax, i16);
            int i17 = zVar2.f3784b;
            iMin2 = Math.min(iMin2, i17);
            iMax2 = Math.max(iMax2, i17);
            i15++;
        }
        apVar.o(Math.round(iMin - fC), Math.round(iMin2 - fC), Math.round(iMax + fC), Math.round(iMax2 + fC));
        float f7 = 0.0f;
        float f8 = 0.0f;
        int i18 = 0;
        boolean z6 = false;
        while (i18 < this.f32922b.size()) {
            bj bjVar = (bj) this.f32923c.get(i18);
            com.google.android.libraries.geo.mapcore.api.model.ap apVar2 = this.f32930j;
            ArrayList<com.google.android.libraries.geo.mapcore.api.model.au> arrayList = new ArrayList();
            bh bhVar = new bh(bjVar, apVar2, bjVar.a(0));
            int i19 = -1;
            int i20 = -2;
            while (true) {
                i8 = 1;
                if (!bhVar.hasNext()) {
                    break;
                }
                int iIntValue = bhVar.next().intValue();
                if (iIntValue - i20 > 1) {
                    if (i19 >= 0) {
                        arrayList.add(new com.google.android.libraries.geo.mapcore.api.model.au(bjVar.f32532c, bjVar.b(i19), Math.min(bjVar.b(i20) + 9, bjVar.f32532c.e())));
                    }
                    i19 = iIntValue;
                }
                i20 = iIntValue;
            }
            if (i19 >= 0) {
                arrayList.add(new com.google.android.libraries.geo.mapcore.api.model.au(bjVar.f32532c, bjVar.b(i19), Math.min(bjVar.b(i20) + 9, bjVar.f32532c.e())));
            }
            for (com.google.android.libraries.geo.mapcore.api.model.au auVar : arrayList) {
                auVar.e(0, this.f32934n);
                com.google.android.libraries.navigation.internal.oj.j.n(qVar2.f32910e, this.f32934n, this.f32932l, this.f32927g);
                int i21 = i8;
                while (i21 < auVar.a()) {
                    this.f32935o.U(this.f32934n);
                    this.f32931k.q(this.f32932l);
                    auVar.e(i21, this.f32934n);
                    com.google.android.libraries.navigation.internal.oj.j.n(qVar2.f32910e, this.f32934n, this.f32932l, this.f32927g);
                    bg bgVar8 = this.f32931k;
                    int i22 = (Float.isNaN(bgVar8.f3713b) || Float.isNaN(bgVar8.f3714c)) ? i8 : 0;
                    bg bgVar9 = this.f32932l;
                    int i23 = (Float.isNaN(bgVar9.f3713b) || Float.isNaN(bgVar9.f3714c)) ? i8 : 0;
                    if (i22 == 0) {
                        if (i22 != 0) {
                            bgVar8.q(b(qVar2, this.f32934n, this.f32935o));
                        }
                        if (i23 != 0) {
                            this.f32932l.q(b(qVar2, this.f32935o, this.f32934n));
                        }
                        if (fL > f7 && !((com.google.android.libraries.geo.mapcore.api.model.ak) this.f32922b.get(i18)).equals(this.f32921a)) {
                            bgVar4 = this.f32931k;
                            bgVar5 = this.f32932l;
                            bgVar6 = this.f32926f;
                            if (bg.e(bgVar6, bgVar5) <= fL * fL) {
                                bg bgVar10 = this.f32938r;
                                bgVar10.p(bgVar4.f3714c - bgVar5.f3714c, bgVar5.f3713b - bgVar4.f3713b);
                                bg.m(bgVar10, bgVar10);
                                bg.k(bgVar10, fL, bgVar10);
                                bg.j(bgVar6, this.f32938r, this.f32939s);
                                bg.r(bgVar6, this.f32938r, this.f32940t);
                                if (bg.h(bgVar4, bgVar5, this.f32939s, this.f32940t, this.f32941u)) {
                                    if (this.f32922b.indexOf(this.f32921a) <= i18) {
                                        return 1.0f;
                                    }
                                    z6 = true;
                                }
                            } else {
                                if (this.f32922b.indexOf(this.f32921a) <= i18) {
                                    return 1.0f;
                                }
                                z6 = true;
                            }
                        }
                        bgVar = this.f32931k;
                        bgVar2 = this.f32932l;
                        aVar = this.f32928h;
                        bgVarArr = this.f32929i;
                        bgVarArr2 = this.f32937q;
                        if (aVar.f(bgVar) || !aVar.f(bgVar2)) {
                            i9 = 4;
                            i10 = 0;
                            i11 = 0;
                            while (true) {
                                if (i10 >= i9) {
                                    i12 = 2;
                                    break;
                                }
                                i12 = 2;
                                if (i11 >= 2) {
                                    break;
                                }
                                bgVar3 = bgVarArr[i10];
                                i10++;
                                float f9 = fL;
                                boolean z7 = z6;
                                if (bg.h(bgVar, bgVar2, bgVar3, bgVarArr[i10 % 4], bgVarArr2[i11])) {
                                    i11++;
                                }
                                z6 = z7;
                                fL = f9;
                                i9 = 4;
                            }
                            if (i11 == i12) {
                                i13 = 1;
                                fB = bg.b(bgVarArr2[0], bgVarArr2[1]);
                            } else {
                                i13 = 1;
                                if (i11 == 1) {
                                    bg bgVar11 = bgVarArr2[0];
                                    if (true != aVar.f(bgVar)) {
                                        bgVar = bgVar2;
                                    }
                                    fB = bg.b(bgVar11, bgVar);
                                } else {
                                    fB = 0.0f;
                                }
                            }
                        } else {
                            fB = bg.b(bgVar, bgVar2);
                            fL = fL;
                            z6 = z6;
                            i13 = 1;
                        }
                        f8 += fB;
                        z6 = z6;
                    } else if (i23 != 0) {
                        fL = fL;
                        i13 = i8;
                    } else {
                        i23 = 0;
                        if (i22 != 0) {
                            bgVar8.q(b(qVar2, this.f32934n, this.f32935o));
                        }
                        if (i23 != 0) {
                            this.f32932l.q(b(qVar2, this.f32935o, this.f32934n));
                        }
                        if (fL > f7) {
                            bgVar4 = this.f32931k;
                            bgVar5 = this.f32932l;
                            bgVar6 = this.f32926f;
                            if (bg.e(bgVar6, bgVar5) <= fL * fL) {
                                bg bgVar12 = this.f32938r;
                                bgVar12.p(bgVar4.f3714c - bgVar5.f3714c, bgVar5.f3713b - bgVar4.f3713b);
                                bg.m(bgVar12, bgVar12);
                                bg.k(bgVar12, fL, bgVar12);
                                bg.j(bgVar6, this.f32938r, this.f32939s);
                                bg.r(bgVar6, this.f32938r, this.f32940t);
                                if (bg.h(bgVar4, bgVar5, this.f32939s, this.f32940t, this.f32941u)) {
                                    if (this.f32922b.indexOf(this.f32921a) <= i18) {
                                        return 1.0f;
                                    }
                                    z6 = true;
                                }
                            } else {
                                if (this.f32922b.indexOf(this.f32921a) <= i18) {
                                    return 1.0f;
                                }
                                z6 = true;
                            }
                        }
                        bgVar = this.f32931k;
                        bgVar2 = this.f32932l;
                        aVar = this.f32928h;
                        bgVarArr = this.f32929i;
                        bgVarArr2 = this.f32937q;
                        if (aVar.f(bgVar)) {
                            i9 = 4;
                            i10 = 0;
                            i11 = 0;
                            while (true) {
                                if (i10 >= i9) {
                                    i12 = 2;
                                    break;
                                }
                                i12 = 2;
                                if (i11 >= 2) {
                                    break;
                                    break;
                                }
                                bgVar3 = bgVarArr[i10];
                                i10++;
                                float f10 = fL;
                                boolean z8 = z6;
                                if (bg.h(bgVar, bgVar2, bgVar3, bgVarArr[i10 % 4], bgVarArr2[i11])) {
                                    i11++;
                                }
                                z6 = z8;
                                fL = f10;
                                i9 = 4;
                            }
                            if (i11 == i12) {
                                i13 = 1;
                                fB = bg.b(bgVarArr2[0], bgVarArr2[1]);
                            } else {
                                i13 = 1;
                                if (i11 == 1) {
                                    bg bgVar13 = bgVarArr2[0];
                                    if (true != aVar.f(bgVar)) {
                                        bgVar = bgVar2;
                                    }
                                    fB = bg.b(bgVar13, bgVar);
                                } else {
                                    fB = 0.0f;
                                }
                            }
                        } else {
                            i9 = 4;
                            i10 = 0;
                            i11 = 0;
                            while (true) {
                                if (i10 >= i9) {
                                    i12 = 2;
                                    break;
                                }
                                i12 = 2;
                                if (i11 >= 2) {
                                    break;
                                    break;
                                }
                                bgVar3 = bgVarArr[i10];
                                i10++;
                                float f11 = fL;
                                boolean z9 = z6;
                                if (bg.h(bgVar, bgVar2, bgVar3, bgVarArr[i10 % 4], bgVarArr2[i11])) {
                                    i11++;
                                }
                                z6 = z9;
                                fL = f11;
                                i9 = 4;
                            }
                            if (i11 == i12) {
                                i13 = 1;
                                fB = bg.b(bgVarArr2[0], bgVarArr2[1]);
                            } else {
                                i13 = 1;
                                if (i11 == 1) {
                                    bg bgVar14 = bgVarArr2[0];
                                    if (true != aVar.f(bgVar)) {
                                        bgVar = bgVar2;
                                    }
                                    fB = bg.b(bgVar14, bgVar);
                                } else {
                                    fB = 0.0f;
                                }
                            }
                        }
                        f8 += fB;
                        z6 = z6;
                    }
                    i21++;
                    qVar2 = qVar;
                    i8 = i13;
                    fL = fL;
                    f7 = 0.0f;
                }
                qVar2 = qVar;
            }
            i18++;
            qVar2 = qVar;
            f7 = 0.0f;
        }
        bg[] bgVarArr4 = this.f32929i;
        float fB2 = bg.b(bgVarArr4[0], bgVarArr4[2]);
        return Math.min(0.99f, (fB2 > 0.0f ? f8 / fB2 : 0.0f) + (z6 ? this.f32925e : 0.0f));
    }
}
