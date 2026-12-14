package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import android.graphics.Color;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.libraries.geo.mapcore.api.model.be;
import com.google.android.libraries.geo.mapcore.renderer.DefaultShaderState;
import com.google.android.libraries.geo.mapcore.renderer.cd;
import com.google.android.libraries.geo.mapcore.renderer.cp;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.geo.mapcore.renderer.ev;
import com.google.android.libraries.geo.mapcore.renderer.fb;
import com.google.android.libraries.navigation.internal.ace.ba;
import com.google.android.libraries.navigation.internal.ace.cz;
import com.google.android.libraries.navigation.internal.ace.fd;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.afa.ex;
import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.afa.ez;
import com.google.android.libraries.navigation.internal.afa.fc;
import com.google.android.libraries.navigation.internal.ps.bb;
import com.google.android.libraries.navigation.internal.ps.bl;
import com.google.android.libraries.navigation.internal.ps.bm;
import com.google.android.libraries.navigation.internal.ps.bn;
import com.google.android.libraries.navigation.internal.ps.bp;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.by;
import com.google.android.libraries.navigation.internal.ps.ci;
import com.google.android.libraries.navigation.internal.yc.go;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4152a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f4153b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.d");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ArrayDeque f4154c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f4156e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f4157f = new ArrayList();

    private d() {
    }

    public static com.google.android.libraries.navigation.internal.hp.k c() {
        ArrayDeque arrayDeque = f4154c;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new com.google.android.libraries.navigation.internal.hp.k(1024);
                }
                return (com.google.android.libraries.navigation.internal.hp.k) arrayDeque.pop();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(com.google.android.libraries.navigation.internal.hp.k kVar) {
        kVar.f26047a = 0;
        ArrayDeque arrayDeque = f4154c;
        synchronized (arrayDeque) {
            arrayDeque.push(kVar);
        }
    }

    public static boolean e(com.google.android.libraries.navigation.internal.ps.ai aiVar, int i7) {
        bm[] bmVarArr;
        int length;
        if (!aiVar.f32377e && (length = (bmVarArr = aiVar.f32386n).length) != 0) {
            for (int i8 = 0; i8 < length; i8++) {
                if (bmVarArr[i8].d()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean f(com.google.android.libraries.navigation.internal.ps.ai aiVar, int i7) {
        bm[] bmVarArr = aiVar.f32386n;
        int length = bmVarArr.length;
        if (length == 0) {
            return false;
        }
        if (length > 1) {
            return true;
        }
        for (int i8 = 0; i8 <= 0; i8++) {
            bm bmVar = bmVarArr[i8];
            if (bmVar.f32543d * n.f4176a > 1.0f || Color.alpha(bmVar.f32541b) < 255 || bmVar.c()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:145:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:146:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:149:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:152:0x0305  */
    /* JADX WARN: Code duplicated, block: B:155:0x030e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0317  */
    /* JADX WARN: Code duplicated, block: B:157:0x0319  */
    /* JADX WARN: Code duplicated, block: B:159:0x0322  */
    /* JADX WARN: Code duplicated, block: B:162:0x0338  */
    /* JADX WARN: Code duplicated, block: B:163:0x033c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0341 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x0343  */
    /* JADX WARN: Code duplicated, block: B:167:0x0354  */
    /* JADX WARN: Code duplicated, block: B:170:0x0368  */
    /* JADX WARN: Code duplicated, block: B:172:0x0374  */
    /* JADX WARN: Code duplicated, block: B:173:0x037d  */
    /* JADX WARN: Code duplicated, block: B:174:0x037f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0386  */
    /* JADX WARN: Code duplicated, block: B:178:0x0391  */
    /* JADX WARN: Code duplicated, block: B:179:0x0397  */
    /* JADX WARN: Code duplicated, block: B:180:0x039d  */
    /* JADX WARN: Code duplicated, block: B:181:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:184:0x03af  */
    /* JADX WARN: Code duplicated, block: B:193:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:195:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:199:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:201:0x040e  */
    /* JADX WARN: Code duplicated, block: B:202:0x043a  */
    /* JADX WARN: Code duplicated, block: B:207:0x0467  */
    /* JADX WARN: Code duplicated, block: B:208:0x046d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:310:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:319:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x0473 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d A[LOOP:8: B:37:0x0093->B:40:0x009d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0 A[LOOP:2: B:42:0x00a4->B:46:0x00b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:66:0x0106  */
    /* JADX WARN: Code duplicated, block: B:72:0x0116  */
    /* JADX WARN: Code duplicated, block: B:74:0x011a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:77:0x013d  */
    /* JADX WARN: Code duplicated, block: B:80:0x014b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0159  */
    /* JADX WARN: Code duplicated, block: B:85:0x0164  */
    /* JADX WARN: Code duplicated, block: B:90:0x0179  */
    /* JADX WARN: Code duplicated, block: B:92:0x017c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0183  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v33 */
    public static d g(by byVar, az azVar, com.google.android.libraries.geo.mapcore.renderer.bm bmVar, ci ciVar, h hVar, com.google.android.libraries.navigation.internal.pa.q qVar, com.google.android.libraries.geo.mapcore.renderer.ag agVar, ec ecVar, GmmConfigurableTextureStyleIdShaderState gmmConfigurableTextureStyleIdShaderState, ai aiVar, List list, boolean z6, Map map, com.google.android.libraries.navigation.internal.oh.f fVar, boolean z7, List list2) {
        bx bxVar;
        ae aeVar;
        ev evVar;
        az azVar2;
        bx bxVar2;
        List list3;
        com.google.android.libraries.navigation.internal.hp.k kVar;
        com.google.android.libraries.navigation.internal.hp.k kVar2;
        boolean z8;
        com.google.android.libraries.navigation.internal.pz.an anVar;
        int i7;
        ?? r6;
        ArrayList arrayList;
        ey eyVar;
        bx bxVar3;
        bl blVar;
        com.google.android.libraries.navigation.internal.hp.k kVar3;
        com.google.android.libraries.navigation.internal.hp.k kVar4;
        int i8;
        boolean z9;
        boolean z10;
        ad adVar;
        bn bnVarC;
        int iA;
        boolean z11;
        byte b7;
        byte b8;
        boolean z12;
        com.google.android.libraries.navigation.internal.hp.k kVar5;
        int iH;
        int iA2;
        int[] iArr;
        int[] iArr2;
        int i9;
        Iterator it;
        int[] iArr3;
        int iE;
        com.google.android.libraries.navigation.internal.hp.k kVar6;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        bn bnVarB;
        ad adVar2;
        int iH2;
        com.google.android.libraries.navigation.internal.pp.a aVar;
        com.google.android.libraries.navigation.internal.pp.a aVar2;
        com.google.android.libraries.navigation.internal.pp.a aVar3;
        com.google.android.libraries.geo.mapcore.api.model.j jVar;
        boolean z13;
        boolean z14;
        bn bnVarD;
        com.google.android.libraries.navigation.internal.ps.ai[] aiVarArr;
        int length;
        boolean z15;
        int i18;
        int i19;
        com.google.android.libraries.navigation.internal.ps.ai aiVar2;
        com.google.android.libraries.navigation.internal.ps.ai[] aiVarArr2;
        bm[] bmVarArr;
        int length2;
        int i20;
        com.google.android.libraries.navigation.internal.ps.ai[] aiVarArr3;
        int length3;
        int i21;
        boolean z16;
        boolean z17;
        com.google.android.libraries.navigation.internal.pb.d dVar;
        ae aeVar2;
        boolean z18;
        boolean z19;
        com.google.android.libraries.navigation.internal.ps.ai aiVarF;
        com.google.android.libraries.navigation.internal.pb.d dVar2;
        com.google.android.libraries.navigation.internal.ps.ai aiVarF2;
        com.google.android.libraries.geo.mapcore.api.model.j jVar2;
        byVar = byVar;
        fVar = fVar;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ae aeVar3 = z7 ? new ae() : null;
        bl blVar2 = null;
        boolean z20 = false;
        boolean z21 = false;
        while (true) {
            bxVar = byVar.f32595a;
            ae aeVar4 = aeVar3;
            if (ciVar.hasNext()) {
                bl blVarB = ciVar.b();
                if (blVarB instanceof com.google.android.libraries.navigation.internal.ps.g) {
                    com.google.android.libraries.navigation.internal.ps.g gVar = (com.google.android.libraries.navigation.internal.ps.g) blVarB;
                    ey exVar = new ex();
                    if (z6 && fVar != null && (jVar2 = gVar.f32679f) != null) {
                        exVar = fVar.a(jVar2.f3756c);
                    }
                    ey eyVar2 = exVar;
                    if (blVar2 == null) {
                        blVar2 = blVarB;
                    } else {
                        if (!ab.E(blVar2, blVarB, aiVar.f4070a)) {
                            if (!z20) {
                                z13 = false;
                            }
                        }
                        z14 = z13;
                        bnVarD = aiVar.f4070a.d(blVarB.l(), eyVar2);
                        aiVarArr = bnVarD.f32559c;
                        length = aiVarArr.length;
                        z15 = z20;
                        i18 = 0;
                        while (true) {
                            if (i18 < length) {
                                i19 = length;
                                aiVar2 = aiVarArr[i18];
                                aiVarArr2 = aiVarArr;
                                if (aiVar2.f32376d || (Color.alpha(aiVar2.f32382j) <= 0 && !aiVar2.h())) {
                                    if (!aiVar2.f32377e) {
                                        bmVarArr = aiVar2.f32386n;
                                        length2 = bmVarArr.length;
                                        i20 = 0;
                                        while (true) {
                                            if (i20 >= length2) {
                                                continue;
                                            } else if (!bmVarArr[i20].d()) {
                                                i20++;
                                            }
                                        }
                                    }
                                    i18++;
                                    aeVar4 = aeVar4;
                                    length = i19;
                                    aiVarArr = aiVarArr2;
                                    arrayList2 = arrayList2;
                                    arrayList3 = arrayList3;
                                }
                                aiVarArr3 = bnVarD.f32559c;
                                length3 = aiVarArr3.length;
                                i21 = 0;
                                while (true) {
                                    if (i21 < length3) {
                                        z16 = false;
                                        break;
                                    }
                                    if (aiVarArr3[i21].h()) {
                                        z16 = true;
                                        break;
                                    }
                                    i21++;
                                }
                                if (z7 || blVar2 == blVarB || z21 == z16) {
                                    arrayList2.add(gVar);
                                    arrayList3.add(eyVar2);
                                    if (aeVar4 != null || z16) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    dVar = bxVar.f32588d;
                                    if (z17) {
                                        arrayList2 = arrayList2;
                                        arrayList3 = arrayList3;
                                        aeVar2 = aeVar4;
                                        z18 = z16;
                                    } else {
                                        com.google.android.libraries.navigation.internal.ya.ar.q(aeVar4);
                                        aeVar2 = aeVar4;
                                        aeVar2.c(new com.google.android.libraries.navigation.internal.pp.a(bnVarD, true));
                                        if (gVar.g()) {
                                            aiVarF2 = bnVarD.f(gVar.f32538r);
                                            z18 = z16;
                                            if (e(aiVarF2, 2) && !f(aiVarF2, 2)) {
                                                aeVar2.c(new com.google.android.libraries.navigation.internal.pp.a(bnVarD, false));
                                            }
                                        } else {
                                            z18 = z16;
                                        }
                                        if (dVar == null || gVar.h()) {
                                            if (dVar != null) {
                                                dVar2 = dVar;
                                            } else {
                                                dVar2 = new com.google.android.libraries.navigation.internal.pb.d(new com.google.android.libraries.geo.mapcore.api.model.i(0L, 0L), 0);
                                            }
                                            aeVar2.c(new com.google.android.libraries.navigation.internal.pp.a(ai.b(dVar2), true));
                                        } else {
                                            arrayList2 = arrayList2;
                                            arrayList3 = arrayList3;
                                        }
                                    }
                                    if (gVar.g()) {
                                        aiVarF = aiVar.f4070a.f(blVarB, eyVar2);
                                        if (!gVar.h()) {
                                            if (dVar != null) {
                                                h(hVar, gVar, aiVarF, dVar.f31051b, gVar.f32538r);
                                                z19 = true;
                                                z14 = true;
                                            } else {
                                                z19 = true;
                                            }
                                        } else if (e(aiVarF, 2) || !f(aiVarF, 2)) {
                                            z19 = true;
                                        } else {
                                            h(hVar, gVar, aiVarF, gVar.f32679f, bxVar.f32585a);
                                            z19 = true;
                                            z14 = true;
                                        }
                                    } else {
                                        z19 = true;
                                    }
                                    if (z19 != z21) {
                                        z21 = z18;
                                    }
                                    ciVar.next();
                                    if (aeVar2 != null) {
                                        if (ae.f4061a - aeVar2.f4063c.size() <= 3) {
                                            aeVar = aeVar2;
                                            break;
                                        }
                                    }
                                    aeVar3 = aeVar2;
                                    z20 = z14;
                                    arrayList2 = arrayList2;
                                    arrayList3 = arrayList3;
                                }
                            } else {
                                ciVar.next();
                                aeVar3 = aeVar4;
                                z20 = z15;
                            }
                        }
                    }
                    z13 = z20;
                    z14 = z13;
                    bnVarD = aiVar.f4070a.d(blVarB.l(), eyVar2);
                    aiVarArr = bnVarD.f32559c;
                    length = aiVarArr.length;
                    z15 = z20;
                    i18 = 0;
                    while (true) {
                        if (i18 < length) {
                            i19 = length;
                            aiVar2 = aiVarArr[i18];
                            aiVarArr2 = aiVarArr;
                            if (aiVar2.f32376d) {
                                if (!aiVar2.f32377e) {
                                    bmVarArr = aiVar2.f32386n;
                                    length2 = bmVarArr.length;
                                    i20 = 0;
                                    while (true) {
                                        if (i20 >= length2) {
                                            continue;
                                        } else if (!bmVarArr[i20].d()) {
                                            i20++;
                                        }
                                    }
                                }
                                i18++;
                                aeVar4 = aeVar4;
                                length = i19;
                                aiVarArr = aiVarArr2;
                                arrayList2 = arrayList2;
                                arrayList3 = arrayList3;
                            } else {
                                if (!aiVar2.f32377e) {
                                    bmVarArr = aiVar2.f32386n;
                                    length2 = bmVarArr.length;
                                    i20 = 0;
                                    while (true) {
                                        if (i20 >= length2) {
                                            continue;
                                        } else if (!bmVarArr[i20].d()) {
                                            i20++;
                                        }
                                    }
                                }
                                i18++;
                                aeVar4 = aeVar4;
                                length = i19;
                                aiVarArr = aiVarArr2;
                                arrayList2 = arrayList2;
                                arrayList3 = arrayList3;
                            }
                            aiVarArr3 = bnVarD.f32559c;
                            length3 = aiVarArr3.length;
                            i21 = 0;
                            while (true) {
                                if (i21 < length3) {
                                    z16 = false;
                                    break;
                                }
                                if (aiVarArr3[i21].h()) {
                                    z16 = true;
                                    break;
                                }
                                i21++;
                            }
                            if (z7) {
                            }
                            arrayList2.add(gVar);
                            arrayList3.add(eyVar2);
                            if (aeVar4 != null) {
                                z17 = true;
                            } else {
                                z17 = true;
                            }
                            dVar = bxVar.f32588d;
                            if (z17) {
                                com.google.android.libraries.navigation.internal.ya.ar.q(aeVar4);
                                aeVar2 = aeVar4;
                                aeVar2.c(new com.google.android.libraries.navigation.internal.pp.a(bnVarD, true));
                                if (gVar.g()) {
                                    aiVarF2 = bnVarD.f(gVar.f32538r);
                                    z18 = z16;
                                    if (e(aiVarF2, 2)) {
                                        aeVar2.c(new com.google.android.libraries.navigation.internal.pp.a(bnVarD, false));
                                    }
                                } else {
                                    z18 = z16;
                                }
                                if (dVar == null) {
                                    if (dVar != null) {
                                        dVar2 = dVar;
                                    } else {
                                        dVar2 = new com.google.android.libraries.navigation.internal.pb.d(new com.google.android.libraries.geo.mapcore.api.model.i(0L, 0L), 0);
                                    }
                                    aeVar2.c(new com.google.android.libraries.navigation.internal.pp.a(ai.b(dVar2), true));
                                } else {
                                    if (dVar != null) {
                                        dVar2 = dVar;
                                    } else {
                                        dVar2 = new com.google.android.libraries.navigation.internal.pb.d(new com.google.android.libraries.geo.mapcore.api.model.i(0L, 0L), 0);
                                    }
                                    aeVar2.c(new com.google.android.libraries.navigation.internal.pp.a(ai.b(dVar2), true));
                                }
                            } else {
                                arrayList2 = arrayList2;
                                arrayList3 = arrayList3;
                                aeVar2 = aeVar4;
                                z18 = z16;
                            }
                            if (gVar.g()) {
                                aiVarF = aiVar.f4070a.f(blVarB, eyVar2);
                                if (!gVar.h()) {
                                    if (e(aiVarF, 2)) {
                                    }
                                    z19 = true;
                                } else if (dVar != null) {
                                    h(hVar, gVar, aiVarF, dVar.f31051b, gVar.f32538r);
                                    z19 = true;
                                    z14 = true;
                                } else {
                                    z19 = true;
                                }
                            } else {
                                z19 = true;
                            }
                            if (z19 != z21) {
                                z21 = z18;
                            }
                            ciVar.next();
                            if (aeVar2 != null) {
                                if (ae.f4061a - aeVar2.f4063c.size() <= 3) {
                                    aeVar = aeVar2;
                                    break;
                                }
                            }
                            aeVar3 = aeVar2;
                            z20 = z14;
                            arrayList2 = arrayList2;
                            arrayList3 = arrayList3;
                        } else {
                            ciVar.next();
                            aeVar3 = aeVar4;
                            z20 = z15;
                        }
                    }
                }
            }
            arrayList2 = arrayList2;
            arrayList3 = arrayList3;
            aeVar = aeVar4;
            break;
        }
        com.google.android.libraries.navigation.internal.hp.k kVarC = c();
        com.google.android.libraries.navigation.internal.hp.k kVarC2 = c();
        com.google.android.libraries.navigation.internal.hp.k kVarC3 = c();
        d dVar3 = new d();
        int i22 = 0;
        boolean zBooleanValue = false;
        while (i22 < arrayList2.size()) {
            arrayList2 = arrayList2;
            com.google.android.libraries.navigation.internal.ps.g gVar2 = (com.google.android.libraries.navigation.internal.ps.g) arrayList2.get(i22);
            boolean zH = gVar2.h();
            ez ezVar = fc.f19260a;
            if (arrayList2.size() != arrayList3.size()) {
                ((com.google.android.libraries.navigation.internal.ye.h) f4153b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1000)).p("areas and areaTransformTag sets should be the same size.");
                eyVar = ezVar;
                arrayList = arrayList3;
            } else {
                arrayList = arrayList3;
                eyVar = (ey) arrayList.get(i22);
            }
            ae aeVar5 = true != z21 ? aeVar : null;
            if (gVar2.e().booleanValue()) {
                dVar3.f4157f.add(gVar2);
            }
            ba baVar = gVar2.f32689p;
            arrayList3 = arrayList;
            if (baVar != null) {
                list2.add(baVar);
            }
            be beVar = gVar2.f32680g;
            if (beVar.d() == 0) {
                kVar5 = kVarC2;
                i8 = i22;
                z12 = zBooleanValue;
                blVar = blVar2;
                z9 = z21;
                bxVar3 = bxVar;
            } else {
                float f7 = gVar2.f32674a * 4.0f;
                bxVar3 = bxVar;
                blVar = blVar2;
                int i23 = (int) (gVar2.f32675b * 4.0f);
                int i24 = (int) f7;
                com.google.android.libraries.navigation.internal.pb.d dVar4 = gVar2.h() ? byVar.f32595a.f32588d : null;
                com.google.android.libraries.navigation.internal.ps.ba baVar2 = gVar2.f32537q;
                if (z6) {
                    z9 = z21;
                    com.google.android.libraries.navigation.internal.pp.c cVar = aiVar.f4070a;
                    i8 = i22;
                    bp bpVar = cVar.f32297b;
                    bb bbVar = cVar.f32298c;
                    kVar3 = kVarC2;
                    kVar4 = kVarC3;
                    long j7 = baVar2.f32494c;
                    if (j7 != -1 && bpVar != null && bbVar != null) {
                        long jA = bbVar.f32497a.a(j7, eyVar);
                        z10 = zBooleanValue;
                        if (jA != baVar2.f32494c) {
                            baVar2 = new com.google.android.libraries.navigation.internal.ps.ba(jA, -1, 0);
                        }
                    }
                    adVar = new ad(baVar2, gVar2.f32538r, null);
                    bnVarC = aiVar.f4070a.c(baVar2);
                    if (!z6 && (jVar = gVar2.f32679f) != null) {
                        map.put(Long.valueOf(jVar.f3756c), eyVar);
                    }
                    iA = byVar.a();
                    if (iA > 6) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    b7 = (byte) i23;
                    b8 = (byte) i24;
                    if (aeVar5 != null) {
                        aVar2 = new com.google.android.libraries.navigation.internal.pp.a(bnVarC, true);
                        z12 = z10;
                        aVar3 = new com.google.android.libraries.navigation.internal.pp.a(bnVarC, false);
                        if (aeVar5.b(aVar2)) {
                            iA2 = com.google.android.libraries.navigation.internal.pp.a.a(aeVar5.a(aVar2), b8, b7);
                        } else {
                            long j8 = bnVarC.f32558b;
                            iA2 = 0;
                        }
                        if (aeVar5.b(aVar3)) {
                            iH = com.google.android.libraries.navigation.internal.pp.a.a(aeVar5.a(aVar3), b8, b7);
                        } else {
                            iH = 0;
                        }
                    } else {
                        z12 = z10;
                        if (aiVar.f(adVar) != 3) {
                            byte bA = aiVar.a(adVar);
                            int iH3 = com.google.android.libraries.navigation.internal.hp.l.h(bA, 0, b8, b7);
                            iH = com.google.android.libraries.navigation.internal.hp.l.h(bA, 1, b8, b7);
                            iA2 = iH3;
                        } else {
                            kVar5 = kVar3;
                            kVarC3 = kVar4;
                        }
                        zBooleanValue = z12 | gVar2.e().booleanValue();
                        i22 = i8 + 1;
                        blVar2 = blVar;
                        kVarC2 = kVar5;
                        z21 = z9;
                        aeVar = aeVar;
                        bxVar = bxVar3;
                    }
                    iArr = beVar.f3702b;
                    iArr2 = beVar.f3705e;
                    if (iArr2 != null) {
                        i(iArr, iArr2, iA2, z11, kVarC);
                    } else {
                        j(iArr, iA2, z11, kVarC);
                    }
                    if (zH) {
                        if (dVar4 == null) {
                            dVar4 = new com.google.android.libraries.navigation.internal.pb.d(new com.google.android.libraries.geo.mapcore.api.model.i(0L, 0L), 0);
                        }
                        com.google.android.libraries.navigation.internal.ps.ba baVar3 = gVar2.f32537q;
                        int i25 = gVar2.f32538r;
                        bnVarB = ai.b(dVar4);
                        i9 = iA;
                        adVar2 = new ad(baVar3, i25, dVar4);
                        if (aeVar5 != null) {
                            aVar = new com.google.android.libraries.navigation.internal.pp.a(bnVarB, true);
                            if (aeVar5.b(aVar)) {
                                iH2 = com.google.android.libraries.navigation.internal.pp.a.a(aeVar5.a(aVar), b8, b7);
                            } else {
                                iH2 = 0;
                            }
                        } else if (aiVar.f(adVar2) != 3) {
                            iH2 = com.google.android.libraries.navigation.internal.hp.l.h(aiVar.a(adVar2), 0, b8, b7);
                        } else {
                            kVarC3 = kVar4;
                            kVar5 = kVar3;
                        }
                        if (iArr2 != null) {
                            kVarC3 = kVar4;
                            i(iArr, iArr2, iH2, z11, kVarC3);
                        } else {
                            kVarC3 = kVar4;
                            j(iArr, iH2, z11, kVarC3);
                        }
                    } else {
                        iH = iH;
                        i9 = iA;
                        kVarC3 = kVar4;
                    }
                    if (gVar2.g()) {
                        com.google.android.libraries.navigation.internal.ps.ai aiVarF3 = aiVar.f4070a.f(gVar2, eyVar);
                        if (!gVar2.h() && e(aiVarF3, 2) && !f(aiVarF3, 2)) {
                            it = gVar2.f().iterator();
                            while (it.hasNext()) {
                                com.google.android.libraries.geo.mapcore.api.model.ak akVar = (com.google.android.libraries.geo.mapcore.api.model.ak) it.next();
                                iArr3 = akVar.f3637b;
                                iE = akVar.e() - 1;
                                kVar6 = kVar3;
                                int i26 = kVar6.f26047a;
                                i10 = i9;
                                if (i10 > 6) {
                                    i11 = 3;
                                } else {
                                    i11 = 2;
                                }
                                kVar6.b(i26 + ((iE + iE) * i11));
                                i12 = 0;
                                while (i12 < iE) {
                                    int i27 = i12 + i12;
                                    i13 = iArr3[i27];
                                    i14 = iArr3[i27 + 1];
                                    i15 = iArr3[i27 + 2];
                                    i16 = iArr3[i27 + 3];
                                    if (z11) {
                                        kVar6.a(Float.floatToIntBits(i13));
                                        kVar6.a(Float.floatToIntBits(i14));
                                        int i28 = iH;
                                        kVar6.a(i28);
                                        kVar6.a(Float.floatToIntBits(i15));
                                        kVar6.a(Float.floatToIntBits(i16));
                                        kVar6.a(i28);
                                        i17 = i28;
                                    } else {
                                        i17 = iH;
                                        kVar6.a(((char) i13) | (i14 << 16));
                                        kVar6.a(i17);
                                        kVar6.a((i16 << 16) | ((char) i15));
                                        kVar6.a(i17);
                                    }
                                    i12++;
                                    iH = i17;
                                    it = it;
                                }
                                kVar3 = kVar6;
                                i9 = i10;
                            }
                        }
                    }
                    kVar5 = kVar3;
                    if (zH) {
                        dVar3.f4156e.add(gVar2);
                    }
                    zBooleanValue = z12 | gVar2.e().booleanValue();
                    i22 = i8 + 1;
                    blVar2 = blVar;
                    kVarC2 = kVar5;
                    z21 = z9;
                    aeVar = aeVar;
                    bxVar = bxVar3;
                } else {
                    kVar3 = kVarC2;
                    kVar4 = kVarC3;
                    i8 = i22;
                    z9 = z21;
                }
                z10 = zBooleanValue;
                adVar = new ad(baVar2, gVar2.f32538r, null);
                bnVarC = aiVar.f4070a.c(baVar2);
                if (!z6) {
                }
                iA = byVar.a();
                if (iA > 6) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                b7 = (byte) i23;
                b8 = (byte) i24;
                if (aeVar5 != null) {
                    aVar2 = new com.google.android.libraries.navigation.internal.pp.a(bnVarC, true);
                    z12 = z10;
                    aVar3 = new com.google.android.libraries.navigation.internal.pp.a(bnVarC, false);
                    if (aeVar5.b(aVar2)) {
                        iA2 = com.google.android.libraries.navigation.internal.pp.a.a(aeVar5.a(aVar2), b8, b7);
                    } else {
                        long j9 = bnVarC.f32558b;
                        iA2 = 0;
                    }
                    if (aeVar5.b(aVar3)) {
                        iH = com.google.android.libraries.navigation.internal.pp.a.a(aeVar5.a(aVar3), b8, b7);
                    } else {
                        iH = 0;
                    }
                } else {
                    z12 = z10;
                    if (aiVar.f(adVar) != 3) {
                        byte bA2 = aiVar.a(adVar);
                        int iH4 = com.google.android.libraries.navigation.internal.hp.l.h(bA2, 0, b8, b7);
                        iH = com.google.android.libraries.navigation.internal.hp.l.h(bA2, 1, b8, b7);
                        iA2 = iH4;
                    } else {
                        kVar5 = kVar3;
                        kVarC3 = kVar4;
                    }
                    zBooleanValue = z12 | gVar2.e().booleanValue();
                    i22 = i8 + 1;
                    blVar2 = blVar;
                    kVarC2 = kVar5;
                    z21 = z9;
                    aeVar = aeVar;
                    bxVar = bxVar3;
                }
                iArr = beVar.f3702b;
                iArr2 = beVar.f3705e;
                if (iArr2 != null) {
                    i(iArr, iArr2, iA2, z11, kVarC);
                } else {
                    j(iArr, iA2, z11, kVarC);
                }
                if (zH) {
                    if (dVar4 == null) {
                        dVar4 = new com.google.android.libraries.navigation.internal.pb.d(new com.google.android.libraries.geo.mapcore.api.model.i(0L, 0L), 0);
                    }
                    com.google.android.libraries.navigation.internal.ps.ba baVar4 = gVar2.f32537q;
                    int i29 = gVar2.f32538r;
                    bnVarB = ai.b(dVar4);
                    i9 = iA;
                    adVar2 = new ad(baVar4, i29, dVar4);
                    if (aeVar5 != null) {
                        aVar = new com.google.android.libraries.navigation.internal.pp.a(bnVarB, true);
                        if (aeVar5.b(aVar)) {
                            iH2 = com.google.android.libraries.navigation.internal.pp.a.a(aeVar5.a(aVar), b8, b7);
                        } else {
                            iH2 = 0;
                        }
                    } else if (aiVar.f(adVar2) != 3) {
                        iH2 = com.google.android.libraries.navigation.internal.hp.l.h(aiVar.a(adVar2), 0, b8, b7);
                    } else {
                        kVarC3 = kVar4;
                        kVar5 = kVar3;
                    }
                    if (iArr2 != null) {
                        kVarC3 = kVar4;
                        i(iArr, iArr2, iH2, z11, kVarC3);
                    } else {
                        kVarC3 = kVar4;
                        j(iArr, iH2, z11, kVarC3);
                    }
                } else {
                    iH = iH;
                    i9 = iA;
                    kVarC3 = kVar4;
                }
                if (gVar2.g()) {
                    com.google.android.libraries.navigation.internal.ps.ai aiVarF4 = aiVar.f4070a.f(gVar2, eyVar);
                    if (!gVar2.h()) {
                        it = gVar2.f().iterator();
                        while (it.hasNext()) {
                            com.google.android.libraries.geo.mapcore.api.model.ak akVar2 = (com.google.android.libraries.geo.mapcore.api.model.ak) it.next();
                            iArr3 = akVar2.f3637b;
                            iE = akVar2.e() - 1;
                            kVar6 = kVar3;
                            int i210 = kVar6.f26047a;
                            i10 = i9;
                            if (i10 > 6) {
                                i11 = 3;
                            } else {
                                i11 = 2;
                            }
                            kVar6.b(i210 + ((iE + iE) * i11));
                            i12 = 0;
                            while (i12 < iE) {
                                int i211 = i12 + i12;
                                i13 = iArr3[i211];
                                i14 = iArr3[i211 + 1];
                                i15 = iArr3[i211 + 2];
                                i16 = iArr3[i211 + 3];
                                if (z11) {
                                    kVar6.a(Float.floatToIntBits(i13));
                                    kVar6.a(Float.floatToIntBits(i14));
                                    int i212 = iH;
                                    kVar6.a(i212);
                                    kVar6.a(Float.floatToIntBits(i15));
                                    kVar6.a(Float.floatToIntBits(i16));
                                    kVar6.a(i212);
                                    i17 = i212;
                                } else {
                                    i17 = iH;
                                    kVar6.a(((char) i13) | (i14 << 16));
                                    kVar6.a(i17);
                                    kVar6.a((i16 << 16) | ((char) i15));
                                    kVar6.a(i17);
                                }
                                i12++;
                                iH = i17;
                                it = it;
                            }
                            kVar3 = kVar6;
                            i9 = i10;
                        }
                    }
                }
                kVar5 = kVar3;
                if (zH) {
                    dVar3.f4156e.add(gVar2);
                }
                zBooleanValue = z12 | gVar2.e().booleanValue();
                i22 = i8 + 1;
                blVar2 = blVar;
                kVarC2 = kVar5;
                z21 = z9;
                aeVar = aeVar;
                bxVar = bxVar3;
            }
            zBooleanValue = z12 | gVar2.e().booleanValue();
            i22 = i8 + 1;
            blVar2 = blVar;
            kVarC2 = kVar5;
            z21 = z9;
            aeVar = aeVar;
            bxVar = bxVar3;
        }
        com.google.android.libraries.navigation.internal.hp.k kVar7 = kVarC2;
        boolean z22 = zBooleanValue;
        ae aeVar6 = aeVar;
        bl blVar3 = blVar2;
        boolean z23 = z21;
        bx bxVar4 = bxVar;
        ec ecVar2 = (!z23 || gmmConfigurableTextureStyleIdShaderState == null) ? ecVar : gmmConfigurableTextureStyleIdShaderState;
        com.google.android.libraries.geo.mapcore.renderer.fc fcVar = blVar3 == null ? new com.google.android.libraries.geo.mapcore.renderer.fc(0, 0, 0) : com.google.android.libraries.navigation.internal.pz.an.k(blVar3, aiVar.f4070a.e(blVar3));
        int iA3 = byVar.a();
        ae aeVar7 = true == z23 ? null : aeVar6;
        if (aeVar7 == null || aeVar7.f4063c.size() == 0) {
            evVar = null;
        } else {
            List list4 = aeVar7.f4062b;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(list4.size() * 116);
            for (int i30 = 0; i30 < list4.size(); i30++) {
                int[] iArr4 = ((com.google.android.libraries.navigation.internal.pp.a) list4.get(i30)).f32279a;
                for (int i31 = 0; i31 < 29; i31++) {
                    byteBufferAllocate.put((byte) Color.red(iArr4[i31]));
                    byteBufferAllocate.put((byte) Color.green(iArr4[i31]));
                    byteBufferAllocate.put((byte) Color.blue(iArr4[i31]));
                    byteBufferAllocate.put((byte) Color.alpha(iArr4[i31]));
                }
            }
            evVar = new ev("area_group", new cp(byteBufferAllocate.array(), 4, 29, list4.size(), false), 2, 1);
        }
        int i32 = iA3 <= 6 ? 2 : 3;
        int i33 = iA3 <= 6 ? 2 : 1;
        boolean z24 = qVar == 0;
        if (kVarC.c()) {
            azVar2 = azVar;
            kVarC = kVarC;
            kVarC3 = kVarC3;
            bxVar2 = bxVar4;
            list3 = list;
        } else {
            fb fbVar = new fb("area_fill", kVarC.d(), kVarC.f26047a / i32, i33 | PsExtractor.AUDIO_STREAM, 4, i32 * 4, bmVar);
            fbVar.e(true);
            dVar3.f4155d = fbVar.f5055d;
            azVar2 = azVar;
            bxVar2 = bxVar4;
            com.google.android.libraries.navigation.internal.pz.an anVar2 = new com.google.android.libraries.navigation.internal.pz.an(agVar, bxVar2, azVar2.f4148b, fcVar, z24);
            if (!z22 || dVar3.f4157f.isEmpty()) {
                r6 = 0;
            } else {
                r6 = 0;
                anVar2.f4530n = new com.google.android.libraries.navigation.internal.pz.u(true, false, new com.google.android.libraries.navigation.internal.pz.o(dVar3.f4157f));
            }
            anVar2.v(fbVar);
            anVar2.u(ecVar2);
            anVar2.s(770, 771);
            if (evVar != null) {
                anVar2.A(r6, evVar);
            }
            list3 = list;
            list3.add(anVar2);
            anVar2.B(r6);
            if (qVar != 0) {
                qVar.a(anVar2);
                anVar2.f(qVar.f30999a);
            }
        }
        if (kVar7.c()) {
            kVar = kVar7;
        } else {
            kVar = kVar7;
            fb fbVar2 = new fb("area_stroke", kVar7.d(), kVar7.f26047a / i32, i33 | PsExtractor.AUDIO_STREAM, 1, i32 * 4, bmVar);
            fbVar2.e(true);
            dVar3.f4155d += fbVar2.f5055d;
            com.google.android.libraries.navigation.internal.pz.an anVar3 = new com.google.android.libraries.navigation.internal.pz.an(agVar, bxVar2, azVar2.f4148b, fcVar.a(1), z24);
            anVar3.v(fbVar2);
            anVar3.u(ecVar2);
            if (evVar != null) {
                anVar3.A(0, evVar);
            }
            list3.add(anVar3);
            anVar3.B(false);
            if (qVar != 0) {
                qVar.a(anVar3);
                anVar3.f(qVar.f30999a);
            }
        }
        if (kVarC3.c()) {
            kVar2 = kVarC3;
        } else {
            kVar2 = kVarC3;
            fb fbVar3 = new fb("area_level", kVarC3.d(), kVar2.f26047a / i32, i33 | PsExtractor.AUDIO_STREAM, 4, i32 * 4, bmVar);
            fbVar3.e(true);
            dVar3.f4155d = fbVar3.f5055d;
            com.google.android.libraries.navigation.internal.pz.an anVar4 = new com.google.android.libraries.navigation.internal.pz.an(cd.INDOOR_GROUND, bxVar2, azVar2.f4148b, (com.google.android.libraries.geo.mapcore.renderer.fc) null, z24);
            anVar4.v(fbVar3);
            anVar4.u(ecVar2);
            anVar4.s(770, 771);
            if (evVar != null) {
                z8 = false;
                anVar4.A(0, evVar);
            } else {
                z8 = false;
                evVar = null;
            }
            list3.add(anVar4);
            anVar4.B(z8);
            bx bxVar5 = bxVar2;
            com.google.android.libraries.navigation.internal.pb.d dVar5 = bxVar5.f32588d;
            if (dVar5 != null) {
                com.google.android.libraries.navigation.internal.aeg.ac acVar = (com.google.android.libraries.navigation.internal.aeg.ac) com.google.android.libraries.navigation.internal.aeg.ad.f17692a.q();
                String strF = dVar5.f31051b.f();
                if (!acVar.f15117b.G()) {
                    acVar.x();
                }
                bi biVar = acVar.f15117b;
                com.google.android.libraries.navigation.internal.aeg.ad adVar3 = (com.google.android.libraries.navigation.internal.aeg.ad) biVar;
                adVar3.f17694b |= 1;
                adVar3.f17695c = strF;
                int i34 = dVar5.f31052c;
                if (i34 != Integer.MIN_VALUE) {
                    if (!biVar.G()) {
                        acVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aeg.ad adVar4 = (com.google.android.libraries.navigation.internal.aeg.ad) acVar.f15117b;
                    i7 = 2;
                    adVar4.f17694b |= 2;
                    adVar4.f17696d = i34;
                } else {
                    i7 = 2;
                }
                final com.google.android.libraries.navigation.internal.aeg.ad adVar5 = (com.google.android.libraries.navigation.internal.aeg.ad) acVar.v();
                anVar = new com.google.android.libraries.navigation.internal.pz.v(agVar, bxVar5, azVar2.f4148b, fcVar.a(i7), false, new com.google.android.libraries.navigation.internal.nu.ar() { // from class: com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.c
                    @Override // com.google.android.libraries.navigation.internal.nu.ar
                    public final cy r() {
                        int i35 = d.f4152a;
                        return adVar5;
                    }
                });
                anVar.f4530n = new com.google.android.libraries.navigation.internal.pz.u(false, true, new com.google.android.libraries.navigation.internal.pz.o(dVar3.f4156e));
            } else {
                anVar = new com.google.android.libraries.navigation.internal.pz.an(agVar, bxVar5, azVar2.f4148b, fcVar.a(2), false);
            }
            anVar.v(fbVar3);
            anVar.u(new DefaultShaderState(-1));
            anVar.f4536t = 513;
            anVar.s(0, 1);
            if (evVar != null) {
                anVar.A(0, evVar);
            }
            list3.add(anVar);
            anVar.B(false);
            if (qVar != 0) {
                qVar.a(anVar);
                anVar.f(qVar.f30999a);
                qVar.f31000b.add(anVar4);
                qVar.f31003e.d(qVar);
                qVar.f31003e.b();
            }
        }
        com.google.android.libraries.navigation.internal.hp.k kVar8 = kVarC;
        if (kVar8.f26047a < 16384) {
            d(kVar8);
        }
        com.google.android.libraries.navigation.internal.hp.k kVar9 = kVar;
        if (kVar9.f26047a < 16384) {
            d(kVar9);
        }
        if (kVar2.f26047a < 16384) {
            d(kVar2);
        }
        return dVar3;
    }

    private static void h(h hVar, com.google.android.libraries.navigation.internal.ps.g gVar, com.google.android.libraries.navigation.internal.ps.ai aiVar, com.google.android.libraries.geo.mapcore.api.model.j jVar, int i7) {
        if (gVar.f32680g.d() == 0 || !gVar.g()) {
            return;
        }
        List listF = gVar.f();
        float f7 = gVar.f32674a;
        int i8 = gVar.f32676c;
        int i9 = gVar.f32677d;
        com.google.android.libraries.geo.mapcore.api.model.ak[] akVarArr = (com.google.android.libraries.geo.mapcore.api.model.ak[]) listF.toArray(new com.google.android.libraries.geo.mapcore.api.model.ak[listF.size()]);
        bn bnVar = gVar.f32681h;
        com.google.android.libraries.navigation.internal.ps.ba baVar = gVar.f32537q;
        bn bnVar2 = bn.f32553a;
        int i10 = fd.f12008a;
        int i11 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        int i12 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        int i13 = cz.f11752a;
        int i14 = i13 - 1;
        if (i13 == 0) {
            throw null;
        }
        com.google.android.libraries.navigation.internal.ps.ar arVar = new com.google.android.libraries.navigation.internal.ps.ar(f7, i8, i9, akVarArr, bnVar, bnVar2, baVar, i11, i12, i14, 1, null, null, null, gVar.f32688o, null, gVar.f32689p, false, i7);
        if (arVar.f32445d.length > 0) {
            ((ArrayList) go.d(hVar.f4161a)).add(new j(arVar, aiVar, com.google.android.libraries.navigation.internal.pz.an.k(arVar, aiVar), 2));
        }
    }

    private static void i(int[] iArr, int[] iArr2, int i7, boolean z6, com.google.android.libraries.navigation.internal.hp.k kVar) {
        int i8 = kVar.f26047a;
        int i9 = true != z6 ? 2 : 3;
        kVar.b(i8 + (i9 * iArr2.length));
        for (int i10 : iArr2) {
            int i11 = i10 + i10;
            int i12 = iArr[i11];
            int i13 = iArr[i11 + 1];
            if (z6) {
                kVar.a(Float.floatToIntBits(i12));
                kVar.a(Float.floatToIntBits(i13));
            } else {
                kVar.a((i13 << 16) | ((char) i12));
            }
            kVar.a(i7);
        }
    }

    private static void j(int[] iArr, int i7, boolean z6, com.google.android.libraries.navigation.internal.hp.k kVar) {
        int i8 = kVar.f26047a;
        int i9 = true != z6 ? 2 : 3;
        int length = iArr.length >> 1;
        kVar.b(i8 + (i9 * length));
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 + i10;
            int i12 = iArr[i11];
            int i13 = iArr[i11 + 1];
            if (z6) {
                kVar.a(Float.floatToIntBits(i12));
                kVar.a(Float.floatToIntBits(i13));
            } else {
                kVar.a((i13 << 16) | ((char) i12));
            }
            kVar.a(i7);
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.g
    public final int a() {
        return this.f4155d;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.g
    public final int b() {
        return 156;
    }
}
