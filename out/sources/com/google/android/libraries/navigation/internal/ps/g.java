package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.cx;
import com.google.android.libraries.navigation.internal.ace.eq;
import com.google.android.libraries.navigation.internal.ace.er;
import com.google.android.libraries.navigation.internal.ace.gi;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f32674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f32675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final at f32678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.j f32679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.be f32680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bn f32681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f32682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acj.ad f32683j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acj.j f32684k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f32685l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ez f32686m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pb.a f32687n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pb.f f32688o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.ba f32689p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int[] f32690s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int[] f32691t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f32692u;

    public g(float f7, float f8, int i7, int i8, at atVar, com.google.android.libraries.geo.mapcore.api.model.j jVar, com.google.android.libraries.geo.mapcore.api.model.be beVar, int[] iArr, int[] iArr2, ba baVar, int i9, bn bnVar, int i10, com.google.android.libraries.navigation.internal.pb.a aVar, com.google.android.libraries.navigation.internal.pb.f fVar, com.google.android.libraries.navigation.internal.acj.ad adVar, ez ezVar, com.google.android.libraries.navigation.internal.ace.ba baVar2, com.google.android.libraries.navigation.internal.acj.j jVar2, boolean z6, boolean z7) {
        super(baVar, i9);
        this.f32674a = f7;
        this.f32675b = f8;
        this.f32676c = i7;
        this.f32677d = i8;
        this.f32678e = atVar;
        this.f32679f = jVar;
        this.f32680g = beVar;
        this.f32690s = iArr;
        this.f32691t = iArr2;
        this.f32681h = bnVar;
        this.f32682i = i10;
        this.f32687n = aVar;
        this.f32688o = fVar;
        this.f32683j = adVar;
        this.f32686m = null;
        this.f32689p = baVar2;
        this.f32684k = jVar2;
        this.f32692u = z6;
        this.f32685l = z7;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02da  */
    /* JADX WARN: Code duplicated, block: B:281:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:283:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:284:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:288:0x0615  */
    /* JADX WARN: Code duplicated, block: B:290:0x0626  */
    /* JADX WARN: Code duplicated, block: B:291:0x0629  */
    /* JADX WARN: Code duplicated, block: B:293:0x0632  */
    /* JADX WARN: Code duplicated, block: B:296:0x064b  */
    /* JADX WARN: Code duplicated, block: B:297:0x0655  */
    /* JADX WARN: Multi-variable type inference failed */
    public static g d(com.google.android.libraries.navigation.internal.ace.ao aoVar, com.google.android.libraries.geo.mapcore.api.model.o oVar, bc bcVar, by byVar, boolean z6) throws Throwable {
        int iB;
        int iB2;
        int i7;
        int i8;
        int i9;
        com.google.android.libraries.geo.mapcore.api.model.be beVar;
        int i10;
        int[] iArr;
        int[] iArrF;
        int i11;
        bn bnVar;
        int i12;
        com.google.android.libraries.navigation.internal.pb.a aVar;
        com.google.android.libraries.navigation.internal.pb.f fVarA;
        boolean z7;
        com.google.android.libraries.navigation.internal.acj.ad adVar;
        at atVar;
        com.google.android.libraries.navigation.internal.adh.bh bhVar;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS;
        com.google.android.libraries.navigation.internal.adh.bh bhVar2;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS2;
        com.google.android.libraries.navigation.internal.ace.ba baVar;
        boolean z8;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS3;
        Object objK;
        Object objC;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS4;
        Object objK2;
        Object objC2;
        com.google.android.libraries.geo.mapcore.api.model.q qVar;
        com.google.android.libraries.navigation.internal.pb.a aVar2;
        com.google.android.libraries.geo.mapcore.api.model.bl blVar;
        com.google.android.libraries.navigation.internal.pb.c cVar;
        bn bnVarJ;
        int[] iArrF2;
        gi giVar = aoVar.f11487c;
        if (giVar == null) {
            giVar = gi.f12135a;
        }
        boolean z9 = z6 && (giVar.f12137b & 8) != 0 && giVar.f12145j >= 0;
        if (aoVar.f11488d) {
            int iMax = 256 << Math.max(4, byVar.a());
            int iMin = byVar.f32595a.f32591g + Math.min(0, 4 - byVar.a());
            bx bxVar = byVar.f32595a;
            beVar = new com.google.android.libraries.geo.mapcore.api.model.be(new int[]{0, 0, 0, iMax, iMax, iMax, iMax, 0}, com.google.android.libraries.geo.mapcore.api.model.be.f3700a, null, com.google.android.libraries.geo.mapcore.api.model.be.g(0, 4), 8, bxVar.f32589e, bxVar.f32590f, iMin);
        } else {
            boolean z10 = !z9;
            int iMin2 = z6 ? 0 : byVar.f32595a.f32591g + Math.min(0, 4 - byVar.a());
            int i13 = z6 ? 0 : byVar.f32595a.f32589e;
            int i14 = z6 ? 0 : byVar.f32595a.f32590f;
            float[] fArr = com.google.android.libraries.geo.mapcore.api.model.be.f3700a;
            com.google.android.libraries.geo.mapcore.api.model.y yVar = new com.google.android.libraries.geo.mapcore.api.model.y();
            yVar.f3775a = oVar instanceof com.google.android.libraries.geo.mapcore.api.model.at;
            yVar.f3778d = oVar.b(giVar.f12138c);
            yVar.f3782h = null;
            if (giVar.f12140e.size() > 0) {
                yVar.f3782h = com.google.android.libraries.navigation.internal.za.b.c(giVar.f12140e);
            }
            int iB3 = giVar.f12141f;
            if (iB3 == 0) {
                iB3 = (giVar.f12137b & 1) != 0 ? oVar.b(giVar.f12138c) : 0;
                if ((giVar.f12137b & 16) != 0) {
                    iB3 += oVar.b(giVar.f12146k);
                }
                if ((giVar.f12137b & 32) != 0) {
                    iB3 += oVar.b(giVar.f12148m);
                }
            }
            int i15 = iB3 + iB3;
            if (yVar.f3775a) {
                float[] fArr2 = new float[i15];
                yVar.f3777c = fArr2;
                oVar.i(giVar.f12138c, 0, fArr2);
            } else {
                int[] iArr2 = new int[i15];
                yVar.f3776b = iArr2;
                oVar.l(giVar.f12138c, 0, iArr2);
            }
            yVar.a(giVar, oVar, z10);
            int i16 = giVar.f12137b;
            int i17 = i16 & 16;
            if (i17 != 0 || (i16 & 32) != 0) {
                com.google.android.libraries.navigation.internal.ya.ar.a((i17 == 0 && (i16 & 32) == 0) ? false : true);
                if ((giVar.f12137b & 16) != 0) {
                    iB = oVar.b(giVar.f12146k);
                    if (yVar.f3775a) {
                        com.google.android.libraries.navigation.internal.adh.x xVar = giVar.f12146k;
                        int i18 = yVar.f3778d;
                        float[] fArr3 = yVar.f3780f;
                        com.google.android.libraries.navigation.internal.ya.ar.q(fArr3);
                        oVar.i(xVar, i18, fArr3);
                    } else {
                        com.google.android.libraries.navigation.internal.adh.x xVar2 = giVar.f12146k;
                        int i19 = yVar.f3778d;
                        int[] iArr3 = yVar.f3779e;
                        com.google.android.libraries.navigation.internal.ya.ar.q(iArr3);
                        oVar.l(xVar2, i19, iArr3);
                    }
                } else {
                    iB = 0;
                }
                if ((giVar.f12137b & 32) != 0) {
                    iB2 = oVar.b(giVar.f12148m);
                    if (yVar.f3775a) {
                        com.google.android.libraries.navigation.internal.adh.x xVar3 = giVar.f12148m;
                        int i20 = yVar.f3778d + iB;
                        float[] fArr4 = yVar.f3780f;
                        com.google.android.libraries.navigation.internal.ya.ar.q(fArr4);
                        oVar.i(xVar3, i20, fArr4);
                    } else {
                        com.google.android.libraries.navigation.internal.adh.x xVar4 = giVar.f12148m;
                        int i21 = yVar.f3778d + iB;
                        int[] iArr4 = yVar.f3779e;
                        com.google.android.libraries.navigation.internal.ya.ar.q(iArr4);
                        oVar.l(xVar4, i21, iArr4);
                    }
                } else {
                    iB2 = 0;
                }
                if (iB > 2) {
                    int size = giVar.f12147l.size() + 1;
                    i7 = iB - (size + size);
                } else {
                    i7 = 0;
                }
                if (iB2 > 2) {
                    int size2 = giVar.f12149n.size() + 1;
                    i8 = iB2 - (size2 + size2);
                } else {
                    i8 = 0;
                }
                int[] iArr5 = yVar.f3781g;
                int length = iArr5 == null ? 0 : iArr5.length;
                int[] iArr6 = new int[((i7 + i8) * 3) + length];
                if (iArr5 == null) {
                    com.google.android.libraries.navigation.internal.adh.bq bqVar = giVar.f12142g;
                    for (int i22 = 0; i22 < bqVar.size(); i22++) {
                        iArr6[i22] = ((Integer) bqVar.get(i22)).intValue();
                    }
                } else {
                    System.arraycopy(iArr5, 0, iArr6, 0, length);
                }
                com.google.android.libraries.navigation.internal.adh.bq bqVar2 = giVar.f12147l;
                com.google.android.libraries.navigation.internal.adh.bq bqVar3 = giVar.f12149n;
                int i23 = yVar.f3778d;
                if (iB != 0 || iB2 != 0) {
                    int i24 = 0;
                    int i25 = 0;
                    while (i24 <= bqVar2.size()) {
                        int iIntValue = i24 < bqVar2.size() ? ((Integer) bqVar2.get(i24)).intValue() : iB;
                        for (int i26 = i25; i26 < iIntValue - 2; i26++) {
                            iArr6[length] = i23 + i25;
                            int i27 = length + 2;
                            int i28 = i23 + i26;
                            iArr6[length + 1] = i28 + 1;
                            length += 3;
                            iArr6[i27] = i28 + 2;
                        }
                        i24++;
                        i25 = iIntValue;
                    }
                    int i29 = i23 + iB;
                    int i30 = 0;
                    int i31 = 0;
                    while (i30 <= bqVar3.size()) {
                        int iIntValue2 = i30 < bqVar3.size() ? ((Integer) bqVar3.get(i30)).intValue() : iB2;
                        boolean z11 = false;
                        while (i31 < iIntValue2 - 2) {
                            int i32 = length + 1;
                            int i33 = i29 + i31;
                            if (z11) {
                                i9 = length + 2;
                                iArr6[length] = i33 + 1;
                                iArr6[i32] = i33;
                            } else {
                                i9 = length + 2;
                                iArr6[length] = i33;
                                iArr6[i32] = i33 + 1;
                            }
                            length = i9 + 1;
                            iArr6[i9] = i33 + 2;
                            z11 = !z11;
                            i31++;
                        }
                        i30++;
                        i31 = iIntValue2;
                    }
                }
                yVar.f3781g = iArr6;
            }
            int[] iArr7 = yVar.f3779e;
            com.google.android.libraries.navigation.internal.ya.ar.q(iArr7);
            float[] fArr5 = yVar.f3780f;
            com.google.android.libraries.navigation.internal.ya.ar.q(fArr5);
            float[] fArr6 = yVar.f3782h;
            int[] iArr8 = yVar.f3781g;
            int i34 = yVar.f3778d;
            beVar = new com.google.android.libraries.geo.mapcore.api.model.be(iArr7, fArr5, fArr6, iArr8, i34 + i34, i13, i14, iMin2);
        }
        if (aoVar.f11489e) {
            if (giVar.f12144i.size() > 0) {
                iArrF2 = com.google.android.libraries.navigation.internal.za.i.f(giVar.f12144i);
                i10 = 0;
            } else {
                i10 = 0;
                iArrF2 = new int[0];
            }
            iArrF = giVar.f12139d.size() > 0 ? com.google.android.libraries.navigation.internal.za.i.f(giVar.f12139d) : new int[i10];
            iArr = iArrF2;
        } else {
            i10 = 0;
            iArr = null;
            iArrF = null;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVar3 = com.google.android.libraries.navigation.internal.ace.bh.f11587e;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS5 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
        aoVar.h(bhVarS5);
        if (aoVar.A.n(bhVarS5.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS6 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar3);
            aoVar.h(bhVarS6);
            Object objK3 = aoVar.A.k(bhVarS6.f15126d);
            if (((Boolean) (objK3 == null ? bhVarS6.f15124b : bhVarS6.c(objK3))).booleanValue()) {
                i11 = 4;
            } else {
                i11 = i10;
            }
        } else {
            i11 = i10;
        }
        bx bxVar2 = byVar.f32595a;
        ba baVarE = new az().a(aoVar).e();
        bn bnVar2 = bn.f32553a;
        if (!z9 || bcVar == null) {
            bnVar = bnVar2;
        } else {
            com.google.android.libraries.navigation.internal.adh.bh bhVar4 = er.f11940b;
            com.google.android.libraries.navigation.internal.adh.bh bhVarS7 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
            aoVar.h(bhVarS7);
            if (aoVar.A.n(bhVarS7.f15126d)) {
                com.google.android.libraries.navigation.internal.adh.bh bhVarS8 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar4);
                aoVar.h(bhVarS8);
                Object objK4 = aoVar.A.k(bhVarS8.f15126d);
                bnVarJ = bcVar.l(((eq) (objK4 == null ? bhVarS8.f15124b : bhVarS8.c(objK4))).f11938c);
            } else {
                bnVarJ = (aoVar.f11486b & 256) != 0 ? bcVar.j(aoVar.f11494j) : bcVar.k(aoVar.f11493i);
            }
            bnVar = bnVarJ;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVar5 = com.google.android.libraries.navigation.internal.ace.bh.f11584b;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS9 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar5);
        aoVar.h(bhVarS9);
        if (aoVar.A.n(bhVarS9.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS10 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar5);
            aoVar.h(bhVarS10);
            Object objK5 = aoVar.A.k(bhVarS10.f15126d);
            com.google.android.libraries.navigation.internal.abv.b bVar = (com.google.android.libraries.navigation.internal.abv.b) (objK5 == null ? bhVarS10.f15124b : bhVarS10.c(objK5));
            com.google.android.libraries.geo.mapcore.api.model.i iVarA = com.google.android.libraries.geo.mapcore.api.model.i.a(bVar.f11127c);
            if (iVarA == null) {
                aVar2 = null;
            } else {
                int size3 = bVar.f11128d.size();
                em emVarJ = com.google.android.libraries.navigation.internal.yc.er.j(size3);
                for (int i35 = i10; i35 < size3; i35++) {
                    com.google.android.libraries.navigation.internal.abv.f fVar = (com.google.android.libraries.navigation.internal.abv.f) bVar.f11128d.get(i35);
                    com.google.android.libraries.geo.mapcore.api.model.i iVarA2 = com.google.android.libraries.geo.mapcore.api.model.i.a(fVar.f11138c);
                    if (iVarA2 == null) {
                        cVar = null;
                    } else {
                        int size4 = fVar.f11139d.size();
                        em emVarJ2 = com.google.android.libraries.navigation.internal.yc.er.j(size4);
                        for (int i36 = i10; i36 < size4; i36++) {
                            com.google.android.libraries.geo.mapcore.api.model.i iVarA3 = com.google.android.libraries.geo.mapcore.api.model.i.a((String) fVar.f11139d.get(i36));
                            if (iVarA3 != null) {
                                emVarJ2.h(iVarA3);
                            }
                        }
                        com.google.android.libraries.navigation.internal.yc.er erVarG = emVarJ2.g();
                        int i37 = fVar.f11137b;
                        String str = (i37 & 2) != 0 ? fVar.f11140e : fVar.f11141f;
                        String str2 = (i37 & 4) != 0 ? fVar.f11141f : fVar.f11140e;
                        int i38 = fVar.f11142g;
                        int i39 = (i37 & 16) != 0 ? fVar.f11143h : Integer.MIN_VALUE;
                        if ((i37 & 32) != 0) {
                            com.google.android.libraries.navigation.internal.zw.f fVar2 = fVar.f11144i;
                            if (fVar2 == null) {
                                fVar2 = com.google.android.libraries.navigation.internal.zw.f.f42732a;
                            }
                            com.google.android.libraries.navigation.internal.zw.d dVar = fVar2.f42734b;
                            int i40 = (dVar == null ? com.google.android.libraries.navigation.internal.zw.d.f42726a : dVar).f42729c;
                            if (dVar == null) {
                                dVar = com.google.android.libraries.navigation.internal.zw.d.f42726a;
                            }
                            com.google.android.libraries.geo.mapcore.api.model.z zVarX = com.google.android.libraries.geo.mapcore.api.model.z.x(i40, dVar.f42730d);
                            com.google.android.libraries.navigation.internal.zw.d dVar2 = fVar2.f42735c;
                            int i41 = (dVar2 == null ? com.google.android.libraries.navigation.internal.zw.d.f42726a : dVar2).f42729c;
                            if (dVar2 == null) {
                                dVar2 = com.google.android.libraries.navigation.internal.zw.d.f42726a;
                            }
                            com.google.android.libraries.geo.mapcore.api.model.z zVarX2 = com.google.android.libraries.geo.mapcore.api.model.z.x(i41, dVar2.f42730d);
                            int i42 = zVarX.f3783a;
                            int i43 = zVarX2.f3783a;
                            if (i42 > i43) {
                                zVarX2.f3783a = i43 + 1073741824;
                            }
                            blVar = new com.google.android.libraries.geo.mapcore.api.model.bl(new com.google.android.libraries.geo.mapcore.api.model.ap(zVarX, zVarX2));
                        } else {
                            blVar = null;
                        }
                        cVar = new com.google.android.libraries.navigation.internal.pb.c(iVarA2, erVarG, str, str2, i38, i39, blVar);
                    }
                    if (cVar != null) {
                        emVarJ.h(cVar);
                        cVar.f31044b.contains(iVarA);
                    }
                }
                com.google.android.libraries.navigation.internal.yc.er erVarG2 = emVarJ.g();
                boolean z12 = bVar.f11130f;
                int i44 = bVar.f11129e;
                int i45 = (i44 < 0 || i44 >= size3) ? size3 == 0 ? -1 : i10 : i44;
                if ((bVar.f11126b & 8) != 0) {
                    com.google.android.libraries.navigation.internal.zw.d dVar3 = bVar.f11131g;
                    int i46 = (dVar3 == null ? com.google.android.libraries.navigation.internal.zw.d.f42726a : dVar3).f42729c;
                    if (dVar3 == null) {
                        dVar3 = com.google.android.libraries.navigation.internal.zw.d.f42726a;
                    }
                    qVar = new com.google.android.libraries.geo.mapcore.api.model.q(com.google.android.libraries.geo.mapcore.api.model.z.x(i46, dVar3.f42730d));
                } else {
                    qVar = null;
                }
                aVar2 = new com.google.android.libraries.navigation.internal.pb.a(iVarA, erVarG2, i45, z12, qVar, null);
                if (z12) {
                    em emVarJ3 = com.google.android.libraries.navigation.internal.yc.er.j(((lr) erVarG2).f40144c + 1);
                    emVarJ3.h(new com.google.android.libraries.navigation.internal.pb.c(com.google.android.libraries.navigation.internal.pb.c.f31043a, com.google.android.libraries.navigation.internal.yc.er.q(iVarA), "—", "—", 0, 0, null));
                    emVarJ3.j(erVarG2);
                    aVar2 = new com.google.android.libraries.navigation.internal.pb.a(iVarA, emVarJ3.g(), 0, true, qVar, aVar2);
                }
            }
            i12 = i11 | 8;
            aVar = aVar2;
        } else {
            i12 = i11;
            aVar = null;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVar6 = com.google.android.libraries.navigation.internal.ace.bh.f11585c;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS11 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar6);
        aoVar.h(bhVarS11);
        if (aoVar.A.n(bhVarS11.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS12 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar6);
            aoVar.h(bhVarS12);
            Object objK6 = aoVar.A.k(bhVarS12.f15126d);
            fVarA = com.google.android.libraries.navigation.internal.pb.f.a((com.google.android.libraries.navigation.internal.abv.j) (objK6 == null ? bhVarS12.f15124b : bhVarS12.c(objK6)));
        } else {
            fVarA = null;
        }
        com.google.android.libraries.navigation.internal.acj.ac acVar = (com.google.android.libraries.navigation.internal.acj.ac) com.google.android.libraries.navigation.internal.acj.ad.f12937a.q();
        com.google.android.libraries.navigation.internal.acj.i iVar = (com.google.android.libraries.navigation.internal.acj.i) com.google.android.libraries.navigation.internal.acj.j.f12997a.q();
        com.google.android.libraries.navigation.internal.adh.bh bhVar7 = com.google.android.libraries.navigation.internal.ace.bh.f11583a;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS13 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar7);
        aoVar.h(bhVarS13);
        if (aoVar.A.n(bhVarS13.f15126d)) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS14 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar7);
            aoVar.h(bhVarS14);
            Object objK7 = aoVar.A.k(bhVarS14.f15126d);
            cx cxVar = (cx) (objK7 == null ? bhVarS14.f15124b : bhVarS14.c(objK7));
            if (cxVar.f11738e.isEmpty()) {
                z7 = true;
            } else {
                String str3 = cxVar.f11736c;
                if (!acVar.f15117b.G()) {
                    acVar.x();
                }
                com.google.android.libraries.navigation.internal.acj.ad adVar2 = (com.google.android.libraries.navigation.internal.acj.ad) acVar.f15117b;
                str3.getClass();
                z7 = true;
                adVar2.f12939b |= 1;
                adVar2.f12940c = str3;
                String str4 = cxVar.f11737d;
                if (!acVar.f15117b.G()) {
                    acVar.x();
                }
                com.google.android.libraries.navigation.internal.acj.ad adVar3 = (com.google.android.libraries.navigation.internal.acj.ad) acVar.f15117b;
                str4.getClass();
                adVar3.f12939b |= 2;
                adVar3.f12941d = str4;
                String str5 = cxVar.f11738e;
                if (!acVar.f15117b.G()) {
                    acVar.x();
                }
                com.google.android.libraries.navigation.internal.acj.ad adVar4 = (com.google.android.libraries.navigation.internal.acj.ad) acVar.f15117b;
                str5.getClass();
                adVar4.f12939b |= 4;
                adVar4.f12942e = str5;
            }
            long j7 = cxVar.f11740g;
            com.google.android.libraries.geo.mapcore.api.model.j jVar = j7 != 0 ? new com.google.android.libraries.geo.mapcore.api.model.j(cxVar.f11739f, j7) : null;
            adVar = (com.google.android.libraries.navigation.internal.acj.ad) acVar.v();
            com.google.android.libraries.navigation.internal.acj.j jVar2 = (com.google.android.libraries.navigation.internal.acj.j) iVar.v();
            atVar = at.DEFAULT;
            bhVar = aw.f32475b;
            bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            aoVar.h(bhVarS);
            if (aoVar.A.n(bhVarS.f15126d)) {
                bhVarS4 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                aoVar.h(bhVarS4);
                objK2 = aoVar.A.k(bhVarS4.f15126d);
                if (objK2 == null) {
                    objC2 = bhVarS4.f15124b;
                } else {
                    objC2 = bhVarS4.c(objK2);
                }
                atVar = (at) objC2;
            }
            at atVar2 = atVar;
            bhVar2 = com.google.android.libraries.navigation.internal.ace.bh.f11595m;
            bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
            aoVar.h(bhVarS2);
            if (aoVar.A.n(bhVarS2.f15126d)) {
                bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
                aoVar.h(bhVarS3);
                objK = aoVar.A.k(bhVarS3.f15126d);
                if (objK == null) {
                    objC = bhVarS3.f15124b;
                } else {
                    objC = bhVarS3.c(objK);
                }
                baVar = (com.google.android.libraries.navigation.internal.ace.ba) objC;
            } else {
                baVar = null;
            }
            int i47 = bxVar2.f32585a;
            int i48 = aoVar.f11496l ^ Integer.MIN_VALUE;
            float fE = ay.e(i47, aoVar.f11491g);
            float fC = ay.c(i47, aoVar.f11492h);
            if (i(adVar)) {
                z8 = z7;
            } else {
                j().booleanValue();
                z8 = i10;
            }
            return new g(fE, fC, aoVar.f11495k, i48, atVar2, jVar, beVar, iArr, iArrF, baVarE, i47, bnVar, i12, aVar, fVarA, adVar, null, baVar, jVar2, z8, z9);
        }
        z7 = true;
        adVar = (com.google.android.libraries.navigation.internal.acj.ad) acVar.v();
        com.google.android.libraries.navigation.internal.acj.j jVar3 = (com.google.android.libraries.navigation.internal.acj.j) iVar.v();
        atVar = at.DEFAULT;
        bhVar = aw.f32475b;
        bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
        aoVar.h(bhVarS);
        if (aoVar.A.n(bhVarS.f15126d)) {
            bhVarS4 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
            aoVar.h(bhVarS4);
            objK2 = aoVar.A.k(bhVarS4.f15126d);
            if (objK2 == null) {
                objC2 = bhVarS4.f15124b;
            } else {
                objC2 = bhVarS4.c(objK2);
            }
            atVar = (at) objC2;
        }
        at atVar3 = atVar;
        bhVar2 = com.google.android.libraries.navigation.internal.ace.bh.f11595m;
        bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
        aoVar.h(bhVarS2);
        if (aoVar.A.n(bhVarS2.f15126d)) {
            bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar2);
            aoVar.h(bhVarS3);
            objK = aoVar.A.k(bhVarS3.f15126d);
            if (objK == null) {
                objC = bhVarS3.f15124b;
            } else {
                objC = bhVarS3.c(objK);
            }
            baVar = (com.google.android.libraries.navigation.internal.ace.ba) objC;
        } else {
            baVar = null;
        }
        int i49 = bxVar2.f32585a;
        int i410 = aoVar.f11496l ^ Integer.MIN_VALUE;
        float fE2 = ay.e(i49, aoVar.f11491g);
        float fC2 = ay.c(i49, aoVar.f11492h);
        if (i(adVar)) {
            j().booleanValue();
            z8 = i10;
        } else {
            z8 = z7;
        }
        return new g(fE2, fC2, aoVar.f11495k, i410, atVar3, jVar, beVar, iArr, iArrF, baVarE, i49, bnVar, i12, aVar, fVarA, adVar, null, baVar, jVar3, z8, z9);
    }

    public static boolean i(com.google.android.libraries.navigation.internal.acj.ad adVar) {
        return !adVar.f12942e.isEmpty();
    }

    public static Boolean j() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bl
    public final int a() {
        return 3;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bl
    public final int b() {
        return this.f32676c;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.bl
    public final int c() {
        return this.f32677d;
    }

    public final Boolean e() {
        return Boolean.valueOf(this.f32692u);
    }

    public final List f() {
        int[] iArr;
        int[] iArr2;
        int i7;
        ArrayList arrayList = new ArrayList();
        com.google.android.libraries.geo.mapcore.api.model.be beVar = this.f32680g;
        int i8 = beVar.f3706f / 2;
        if (i8 >= 2 && (iArr = this.f32691t) != null && (iArr2 = this.f32690s) != null) {
            int i9 = 0;
            com.google.android.libraries.geo.mapcore.api.model.z zVarE = beVar.e(0);
            int i10 = iArr.length <= 0 ? -1 : iArr[0];
            com.google.android.libraries.geo.mapcore.api.model.ai aiVar = new com.google.android.libraries.geo.mapcore.api.model.ai(beVar.f3709i, beVar.f3707g, beVar.f3708h);
            int length = iArr2.length;
            int i11 = length <= 0 ? -1 : iArr2[0];
            int i12 = 1;
            if (i11 == 0) {
                i11 = length <= 1 ? -1 : iArr2[1];
                i7 = 1;
            } else {
                aiVar.c(zVarE);
                i7 = 0;
            }
            int i13 = 1;
            while (i13 < i8) {
                com.google.android.libraries.geo.mapcore.api.model.z zVarE2 = beVar.e(i13);
                if (zVarE == null) {
                    zVarE = zVarE2;
                }
                int i14 = i13 + 1;
                if (i10 == i14) {
                    i9++;
                    i10 = i9 >= iArr.length ? -1 : iArr[i9];
                    aiVar.c(zVarE2);
                    if (i11 == i13) {
                        i7++;
                        i11 = i7 >= iArr2.length ? -1 : iArr2[i7];
                    } else {
                        aiVar.c(zVarE);
                    }
                    if (aiVar.f3628a > i12) {
                        arrayList.add(aiVar.a());
                    }
                    zVarE = null;
                    aiVar = new com.google.android.libraries.geo.mapcore.api.model.ai(beVar.f3709i, beVar.f3707g, beVar.f3708h);
                } else if (i11 == i13) {
                    i7++;
                    aiVar.c(zVarE2);
                    i11 = i7 >= iArr2.length ? -1 : iArr2[i7];
                    if (aiVar.f3628a > i12) {
                        arrayList.add(aiVar.a());
                    }
                    aiVar = new com.google.android.libraries.geo.mapcore.api.model.ai(beVar.f3709i, beVar.f3707g, beVar.f3708h);
                } else {
                    aiVar.c(zVarE2);
                }
                i13 = i14;
                i12 = 1;
            }
            if (i11 == -1 && zVarE != null) {
                aiVar.c(zVarE);
            }
            if (aiVar.f3628a > 1) {
                arrayList.add(aiVar.a());
            }
        }
        return arrayList;
    }

    public final boolean g() {
        return this.f32691t != null;
    }

    public final boolean h() {
        return ay.f(this.f32682i, 4);
    }
}
