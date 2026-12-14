package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.geo.mapcore.internal.vector.gl.GeometryUtil;
import com.google.android.libraries.geo.mapcore.renderer.dn;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.geo.mapcore.renderer.eh;
import com.google.android.libraries.geo.mapcore.renderer.ev;
import com.google.android.libraries.geo.mapcore.renderer.fb;
import com.google.android.libraries.geo.mapcore.renderer.fc;
import com.google.android.libraries.navigation.internal.ace.fe;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.ps.bm;
import com.google.android.libraries.navigation.internal.ps.bn;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.by;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f4202a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.u");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f4203b = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float[] f4204c = new float[0];

    public static r a(com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.p pVar, bn bnVar, float f7, int i7, int i8) {
        com.google.android.libraries.navigation.internal.ps.ai aiVarE = bnVar.e(f7);
        r rVar = new r(i7, i8);
        if (pVar.d(aiVarE) > 0) {
            bm bmVarF = pVar.f(aiVarE, 0);
            if (rVar.f4184a == 4 && bmVarF.f32549j.c()) {
                rVar.f4184a = 0;
            }
            if (rVar.f4185b == 4 && bmVarF.f32550k.c()) {
                rVar.f4185b = 0;
            }
        }
        return rVar;
    }

    public static fb b(List list, int i7, int i8, float f7, boolean z6, boolean z7, float[] fArr, float[] fArr2, float[] fArr3, float f8, com.google.android.libraries.geo.mapcore.internal.vector.gl.v vVar, GeometryUtil geometryUtil, com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.p pVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            r rVarA = a(pVar, ((t) sVar.f4187b.get(0)).f4201j[0], f7, sVar.f4188c, sVar.f4189d);
            fe feVar = sVar.f4186a;
            bh bhVarS = bi.s(com.google.android.libraries.navigation.internal.acj.k.f13005g);
            feVar.h(bhVarS);
            Object objK = feVar.A.k(bhVarS.f15126d);
            float fFloatValue = ((Float) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).floatValue();
            for (t tVar : sVar.f4187b) {
                int[] iArr = tVar.f4193b;
                int[] iArr2 = tVar.f4192a;
                int[] iArr3 = tVar.f4200i;
                bn[] bnVarArr = tVar.f4201j;
                int i9 = rVarA.f4184a;
                int i10 = rVarA.f4185b;
                int i11 = sVar.f4190e;
                int[] iArr4 = tVar.f4195d;
                int[] iArr5 = tVar.f4196e;
                Iterator it2 = it;
                if (iArr.length != 0 && bnVarArr[0] != null) {
                    geometryUtil.addExtrudedMultiSegmentRoadsWithNormals(iArr, iArr2, new com.google.android.libraries.geo.mapcore.api.model.z(i7, i8), g(iArr3, bnVarArr, f7, z6), vVar, i9, i10, i11, 0.0f, iArr3, z7, fArr, fArr2, fArr3, true, f8, fFloatValue, iArr4, iArr5);
                }
                it = it2;
                sVar = sVar;
                rVarA = rVarA;
            }
            it = it;
        }
        return e(vVar, z7);
    }

    public static fb c(List list, float f7, float f8, float f9, boolean z6, boolean z7, float[] fArr, float[] fArr2, float[] fArr3, float f10, com.google.android.libraries.geo.mapcore.internal.vector.gl.v vVar, GeometryUtil geometryUtil, com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.p pVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            s sVar = (s) it.next();
            r rVarA = a(pVar, ((t) sVar.f4187b.get(0)).f4201j[0], f9, sVar.f4188c, sVar.f4189d);
            fe feVar = sVar.f4186a;
            bh bhVarS = bi.s(com.google.android.libraries.navigation.internal.acj.k.f13005g);
            feVar.h(bhVarS);
            Object objK = feVar.A.k(bhVarS.f15126d);
            float fFloatValue = ((Float) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).floatValue();
            for (t tVar : sVar.f4187b) {
                float[] fArr4 = tVar.f4194c;
                int[] iArr = tVar.f4192a;
                int[] iArr2 = tVar.f4200i;
                bn[] bnVarArr = tVar.f4201j;
                int i7 = rVarA.f4184a;
                int i8 = rVarA.f4185b;
                int i9 = sVar.f4190e;
                if (fArr4.length != 0 && bnVarArr[0] != null) {
                    geometryUtil.addExtrudedMultiSegmentRoadsWithNormals(fArr4, iArr, f7, f8, g(iArr2, bnVarArr, f9, z6), vVar, i7, i8, i9, 0.0f, iArr2, z7, fArr, fArr2, fArr3, f10, 0, fFloatValue);
                }
            }
        }
        return e(vVar, z7);
    }

    public static void d(by byVar, az azVar, com.google.android.libraries.geo.mapcore.renderer.bm bmVar, List list, ec ecVar, ev evVar, com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.p pVar, eh ehVar, com.google.android.libraries.geo.mapcore.renderer.ag agVar, GeometryUtil geometryUtil, List list2, com.google.android.libraries.navigation.internal.pp.c cVar, dn dnVar) {
        by byVar2;
        List list3;
        dn dnVar2;
        fc fcVar;
        int i7;
        Iterator it;
        com.google.android.libraries.geo.mapcore.api.model.ak akVar;
        int i8;
        int i9;
        com.google.android.libraries.geo.mapcore.api.model.ak[] akVarArr;
        final com.google.android.libraries.navigation.internal.ps.ar arVar;
        com.google.android.libraries.navigation.internal.pz.aq aqVar;
        com.google.android.libraries.navigation.internal.pz.v vVar;
        int i10;
        int i11;
        int i12;
        com.google.android.libraries.navigation.internal.pp.c cVar2 = cVar;
        Iterator it2 = list.iterator();
        com.google.android.libraries.navigation.internal.ps.ar arVar2 = null;
        while (it2.hasNext()) {
            for (com.google.android.libraries.navigation.internal.ps.ar arVar3 : (List) it2.next()) {
                if (cVar2.c(arVar3.f32537q).k()) {
                    arVar2 = arVar3;
                    break;
                }
            }
            if (arVar2 != null) {
                break;
            }
        }
        if (arVar2 == null) {
            return;
        }
        fc fcVarK = com.google.android.libraries.navigation.internal.pz.an.k(arVar2, cVar2.e(arVar2));
        com.google.android.libraries.navigation.internal.pz.aq aqVar2 = azVar.f4148b;
        com.google.android.libraries.navigation.internal.ya.ar.q(ecVar);
        com.google.android.libraries.navigation.internal.ya.ar.q(evVar);
        int iA = byVar.a();
        boolean zSupportsVertexTextureFetching = geometryUtil.supportsVertexTextureFetching();
        int i13 = 1;
        int i14 = iA > 6 ? 1 : 2;
        int i15 = i14 | 448;
        if (!zSupportsVertexTextureFetching) {
            i15 = i14 | 1984;
        }
        int i16 = i15;
        Iterator it3 = list.iterator();
        int i17 = 0;
        int maxGeneratedVerticesForLine = 0;
        while (it3.hasNext()) {
            for (com.google.android.libraries.navigation.internal.ps.ar arVar4 : (List) it3.next()) {
                int iMax = Math.max(i13, cVar2.e(arVar4).f32387o.length);
                com.google.android.libraries.geo.mapcore.api.model.ak[] akVarArr2 = arVar4.f32445d;
                int i18 = 0;
                for (int length = akVarArr2.length; i18 < length; length = length) {
                    maxGeneratedVerticesForLine += GeometryUtil.getMaxGeneratedVerticesForLine(akVarArr2[i18].e(), arVar4.f32450i, 0) * iMax;
                    i18++;
                    it3 = it3;
                }
                i13 = 1;
            }
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z(0, 0);
        com.google.android.libraries.geo.mapcore.internal.vector.gl.v builder = geometryUtil.getBuilder("road", i16, false, 0, maxGeneratedVerticesForLine, bmVar);
        float[] fArr = new float[4];
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            List list4 = (List) it4.next();
            int[] iArr = new int[list4.size() + 1];
            int i19 = i17;
            while (i19 < list4.size()) {
                com.google.android.libraries.navigation.internal.ps.ar arVar5 = (com.google.android.libraries.navigation.internal.ps.ar) list4.get(i19);
                iArr[i19] = builder.a();
                Iterator it5 = it4;
                bn bnVarC = cVar2.c(arVar5.f32537q);
                if (bnVarC.k()) {
                    int iC = pVar.c(bnVarC, bn.f32553a);
                    if (!geometryUtil.supportsVertexTextureFetching()) {
                        f(bnVarC, pVar.f3938f, 0, fArr);
                    }
                    if (geometryUtil.supportsVertexTextureFetching()) {
                        com.google.android.libraries.geo.mapcore.api.model.ak[] akVarArr3 = arVar5.f32445d;
                        int i20 = 0;
                        for (int length2 = akVarArr3.length; i20 < length2; length2 = length2) {
                            geometryUtil.addExtrudedRoadsWithNormals(akVarArr3[i20].f3637b, null, zVar, 0.0f, builder, arVar5.f32448g, arVar5.f32449h, arVar5.f32450i, arVar5.f32442a, iC, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f);
                            i20++;
                        }
                    } else {
                        com.google.android.libraries.geo.mapcore.api.model.ak[] akVarArr4 = arVar5.f32445d;
                        int length3 = akVarArr4.length;
                        int i21 = 0;
                        while (i21 < length3) {
                            geometryUtil.addExtrudedRoadsWithNormalsAndWidths(akVarArr4[i21].f3637b, null, zVar, 0.0f, builder, arVar5.f32448g, arVar5.f32449h, arVar5.f32450i, arVar5.f32442a, iC, 0, fArr);
                            i21++;
                            length3 = length3;
                            akVarArr4 = akVarArr4;
                            aqVar2 = aqVar2;
                            fcVarK = fcVarK;
                        }
                    }
                }
                i19++;
                it4 = it5;
                aqVar2 = aqVar2;
                fcVarK = fcVarK;
            }
            fc fcVar2 = fcVarK;
            Iterator it6 = it4;
            com.google.android.libraries.navigation.internal.pz.aq aqVar3 = aqVar2;
            iArr[list4.size()] = builder.a();
            for (int i22 = 1; i22 < 4; i22++) {
                int i23 = 0;
                while (i23 < list4.size()) {
                    int i24 = i23 + 1;
                    com.google.android.libraries.navigation.internal.ps.ar arVar6 = (com.google.android.libraries.navigation.internal.ps.ar) list4.get(i23);
                    bn bnVarC2 = cVar2.c(arVar6.f32537q);
                    bm[] bmVarArr = bnVarC2.f(arVar6.f32538r).f32387o;
                    if (bnVarC2.k() && i22 < bmVarArr.length && (i11 = iArr[i23]) < (i12 = iArr[i24])) {
                        if (!geometryUtil.supportsVertexTextureFetching()) {
                            f(bnVarC2, pVar.f3938f, i22, fArr);
                        }
                        int i25 = i12 - i11;
                        if (geometryUtil.supportsVertexTextureFetching()) {
                            geometryUtil.copyExtrudedRoadsWithNormals(builder, i11, i25, i22);
                        } else {
                            geometryUtil.copyExtrudedRoadsWithNormalsAndWidths(builder, i11, i25, i22, fArr);
                        }
                    }
                    i23 = i24;
                }
            }
            it4 = it6;
            aqVar2 = aqVar3;
            fcVarK = fcVar2;
            i17 = 0;
        }
        fc fcVar3 = fcVarK;
        com.google.android.libraries.navigation.internal.pz.aq aqVar4 = aqVar2;
        if (builder.f4419f > 0) {
            fb fbVarC = builder.c(5);
            fbVarC.e(true);
            byVar2 = byVar;
            fcVar = fcVar3;
            i7 = 0;
            com.google.android.libraries.navigation.internal.pz.an anVar = new com.google.android.libraries.navigation.internal.pz.an(agVar, byVar2.f32595a, aqVar4, fcVar.a(0), true);
            anVar.v(fbVarC);
            anVar.A(0, evVar);
            anVar.A(1, ehVar);
            anVar.u(ecVar);
            anVar.f4536t = 519;
            anVar.s(770, 771);
            anVar.B(false);
            list3 = list2;
            list3.add(anVar);
            dnVar2 = dnVar;
            dnVar2.f4900c++;
            dnVar2.f4898a += fbVarC.f5055d;
            dnVar2.f4899b += 464;
        } else {
            byVar2 = byVar;
            list3 = list2;
            dnVar2 = dnVar;
            fcVar = fcVar3;
            i7 = 0;
        }
        builder.l();
        Iterator it7 = list.iterator();
        while (it7.hasNext()) {
            List<com.google.android.libraries.navigation.internal.ps.ar> list5 = (List) it7.next();
            if (!list5.isEmpty()) {
                bx bxVar = byVar2.f32595a;
                com.google.android.libraries.navigation.internal.pz.aq aqVar5 = azVar.f4148b;
                int i26 = ab.f4032g;
                for (final com.google.android.libraries.navigation.internal.ps.ar arVar7 : list5) {
                    if (cVar2.c(arVar7.f32537q).k() && arVar7.f32457p) {
                        com.google.android.libraries.geo.mapcore.api.model.ak[] akVarArr5 = arVar7.f32445d;
                        int length4 = akVarArr5.length;
                        int i27 = i7;
                        while (i27 < length4) {
                            com.google.android.libraries.geo.mapcore.api.model.ak akVar2 = akVarArr5[i27];
                            if (arVar7.f32452k != null) {
                                it = it7;
                                akVar = akVar2;
                                i8 = i27;
                                i9 = length4;
                                akVarArr = akVarArr5;
                                arVar = arVar7;
                                aqVar = aqVar5;
                                vVar = new com.google.android.libraries.navigation.internal.pz.v(agVar, bxVar, aqVar5, fcVar.a(0), true, new com.google.android.libraries.navigation.internal.nu.ar() { // from class: com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.x
                                    @Override // com.google.android.libraries.navigation.internal.nu.ar
                                    public final cy r() {
                                        com.google.android.libraries.navigation.internal.acj.ao aoVar = arVar7.f32452k;
                                        com.google.android.libraries.navigation.internal.ya.ar.q(aoVar);
                                        return aoVar;
                                    }
                                });
                            } else {
                                it = it7;
                                akVar = akVar2;
                                i8 = i27;
                                i9 = length4;
                                akVarArr = akVarArr5;
                                arVar = arVar7;
                                aqVar = aqVar5;
                                vVar = arVar.f32453l != null ? new com.google.android.libraries.navigation.internal.pz.v(agVar, bxVar, aqVar, fcVar.a(0), true, new com.google.android.libraries.navigation.internal.nu.ar() { // from class: com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.y
                                    @Override // com.google.android.libraries.navigation.internal.nu.ar
                                    public final cy r() {
                                        com.google.android.libraries.navigation.internal.acj.au auVar = arVar.f32453l;
                                        com.google.android.libraries.navigation.internal.ya.ar.q(auVar);
                                        return auVar;
                                    }
                                }) : arVar.f32451j != null ? new com.google.android.libraries.navigation.internal.pz.v(agVar, bxVar, aqVar, fcVar.a(0), true, new com.google.android.libraries.navigation.internal.nu.ar() { // from class: com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.z
                                    @Override // com.google.android.libraries.navigation.internal.nu.ar
                                    public final cy r() {
                                        com.google.android.libraries.navigation.internal.acj.ad adVar = arVar.f32451j;
                                        com.google.android.libraries.navigation.internal.ya.ar.q(adVar);
                                        return adVar;
                                    }
                                }) : null;
                            }
                            if (vVar != null) {
                                i10 = 0;
                                vVar.f4530n = new com.google.android.libraries.navigation.internal.pz.u(true, false, new com.google.android.libraries.navigation.internal.pz.p(1.0f, akVar));
                                list3.add(vVar);
                                dnVar2.f4900c++;
                            } else {
                                i10 = 0;
                            }
                            arVar7 = arVar;
                            i7 = i10;
                            aqVar5 = aqVar;
                            length4 = i9;
                            akVarArr5 = akVarArr;
                            i27 = i8 + 1;
                            it7 = it;
                        }
                    }
                    cVar2 = cVar;
                }
            }
            byVar2 = byVar;
            cVar2 = cVar;
        }
    }

    private static fb e(com.google.android.libraries.geo.mapcore.internal.vector.gl.v vVar, boolean z6) {
        if (vVar.f4419f <= 0) {
            return null;
        }
        fb fbVarC = vVar.c(true != z6 ? 5 : 4);
        fbVarC.e(false);
        return fbVarC;
    }

    private static void f(bn bnVar, int i7, int i8, float[] fArr) {
        int iMin = Math.min(4, bnVar.c(i7));
        for (int i9 = 0; i9 < iMin; i9++) {
            bm[] bmVarArr = bnVar.f(i9 + i7).f32387o;
            if (bmVarArr.length > i8) {
                fArr[i9] = bmVarArr[i8].f32543d;
            }
        }
    }

    private static float[] g(int[] iArr, bn[] bnVarArr, float f7, boolean z6) {
        float[] fArr = new float[iArr.length];
        for (int i7 = 0; i7 < iArr.length; i7++) {
            com.google.android.libraries.navigation.internal.ps.ai aiVarF = bnVarArr[i7].f((int) f7);
            bm[] bmVarArr = z6 ? aiVarF.f32386n : aiVarF.f32387o;
            if (bmVarArr.length > 0) {
                fArr[i7] = bmVarArr[0].f32547h;
            }
        }
        return fArr;
    }
}
