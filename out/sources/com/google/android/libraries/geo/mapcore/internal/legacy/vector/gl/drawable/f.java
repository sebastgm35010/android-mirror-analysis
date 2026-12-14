package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import androidx.core.view.MotionEventCompat;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.libraries.geo.mapcore.renderer.dn;
import com.google.android.libraries.navigation.internal.ace.ce;
import com.google.android.libraries.navigation.internal.ace.gi;
import com.google.android.libraries.navigation.internal.ace.hw;
import com.google.android.libraries.navigation.internal.ace.jh;
import com.google.android.libraries.navigation.internal.ace.jj;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.afa.de;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.by;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f {
    /* JADX WARN: Code duplicated, block: B:21:0x00a0  */
    public static void a(jj jjVar, by byVar, boolean z6, boolean z7, com.google.android.libraries.geo.mapcore.renderer.r rVar, ai aiVar, List list, dn dnVar) {
        boolean z8;
        int i7;
        int i8;
        int i9;
        boolean z9;
        float f7;
        ArrayList arrayList;
        List list2;
        int i10;
        boolean z10;
        Iterator it;
        boolean z11;
        bx bxVar;
        int iC;
        int i11;
        int i12;
        ArrayList arrayList2;
        com.google.android.libraries.navigation.internal.afd.o oVar;
        int i13;
        int iD;
        boolean z12;
        int i14;
        ArrayList arrayList3;
        by byVar2 = byVar;
        ai aiVar2 = aiVar;
        if (jjVar != null) {
            int i15 = 1;
            if (z6) {
                z8 = z7;
            } else if (!z7) {
                return;
            } else {
                z8 = true;
            }
            bx bxVar2 = byVar2.f32595a;
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            e eVar = new e();
            arrayList4.add(new de(6144));
            arrayList5.add(new com.google.android.libraries.navigation.internal.afd.o(2048));
            arrayList6.add(new de(6144));
            arrayList7.add(new com.google.android.libraries.navigation.internal.afd.o(2048));
            Iterator it2 = jjVar.f12420b.iterator();
            while (true) {
                i7 = bxVar2.f32585a;
                arrayList6 = arrayList6;
                if (!it2.hasNext()) {
                    break;
                }
                jh jhVar = (jh) it2.next();
                int i16 = jhVar.f12409b & i15;
                bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.ah;
                bh bhVarS = bi.s(bhVar);
                jhVar.h(bhVarS);
                if (jhVar.A.n(bhVarS.f15126d)) {
                    bh bhVarS2 = bi.s(bhVar);
                    jhVar.h(bhVarS2);
                    Object objK = jhVar.A.k(bhVarS2.f15126d);
                    if (((Boolean) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK))).booleanValue()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                if (i16 == 0 ? z6 : z8) {
                    af afVar = new af(new com.google.android.libraries.navigation.internal.ps.az().d(jhVar).e(), i7);
                    if (z10) {
                        iC = aiVar2.f4074e.c(afVar);
                        it = it2;
                        if (iC == 1) {
                            z11 = z8;
                            aiVar2.f4079j.add(new com.google.android.libraries.geo.mapcore.renderer.s());
                        } else {
                            z11 = z8;
                            if (iC == 3) {
                                com.google.android.libraries.navigation.internal.ye.j.a aVar = com.google.android.libraries.navigation.internal.ye.j.f40274b;
                                bxVar = bxVar2;
                                i11 = iC;
                                new ag(aiVar2, "indoor building", 16);
                                ((com.google.android.libraries.navigation.internal.ye.h) aVar.F(1020)).o();
                            }
                        }
                        bxVar = bxVar2;
                        i11 = iC;
                    } else {
                        it = it2;
                        z11 = z8;
                        bxVar = bxVar2;
                        iC = aiVar2.f4073d.c(afVar);
                        if (iC == 1) {
                            aiVar2.f4078i.add(new com.google.android.libraries.geo.mapcore.renderer.s());
                        } else if (iC == 3) {
                            com.google.android.libraries.navigation.internal.ye.j.a aVar2 = com.google.android.libraries.navigation.internal.ye.j.f40274b;
                            i11 = iC;
                            new ag(aiVar2, MapExtensionsKt.BUILDING_LAYER, 16);
                            ((com.google.android.libraries.navigation.internal.ye.h) aVar2.F(1019)).o();
                        }
                        i11 = iC;
                    }
                    if (i11 != 3) {
                        ArrayList arrayList8 = true != z10 ? arrayList5 : arrayList7;
                        ArrayList arrayList9 = true != z10 ? arrayList4 : arrayList6;
                        int iH = com.google.android.libraries.navigation.internal.hp.l.h(z10 ? aiVar2.f4074e.a(afVar) : aiVar2.f4073d.a(afVar), 0, (byte) (com.google.android.libraries.navigation.internal.ps.ay.e(i7, jhVar.f12412e) * 4.0f), (byte) (com.google.android.libraries.navigation.internal.ps.ay.c(i7, jhVar.f12413f) * 4.0f));
                        if (i16 != 0) {
                            hw hwVar = jhVar.f12411d;
                            if (hwVar == null) {
                                hwVar = hw.f12250a;
                            }
                            int i17 = byVar2.f32599e;
                            int iA = byVar.a();
                            int i18 = com.google.android.libraries.geo.mapcore.renderer.n.f5122m;
                            if (hwVar == null) {
                                arrayList3 = arrayList7;
                            } else {
                                try {
                                    arrayList3 = arrayList7;
                                    try {
                                        int[] iArrC = com.google.android.libraries.geo.mapcore.api.model.n.c(hwVar.f12252b, i17, 3, hwVar.f12253c * 3);
                                        int i19 = 256 << iA;
                                        boolean z13 = iA > 6;
                                        int i20 = iA > 6 ? 4 : 3;
                                        for (int i21 = 0; i21 < iArrC.length; i21 += 3) {
                                            int i22 = i21 + 1;
                                            iArrC[i22] = i19 - iArrC[i22];
                                        }
                                        de deVar = (de) arrayList9.get(arrayList9.size() - 1);
                                        com.google.android.libraries.navigation.internal.afd.o oVar2 = (com.google.android.libraries.navigation.internal.afd.o) arrayList8.get(arrayList8.size() - 1);
                                        int iD2 = hwVar.f12254d.d(0);
                                        com.google.android.libraries.navigation.internal.afd.o oVar3 = oVar2;
                                        int iD3 = hwVar.f12254d.d(1);
                                        de deVar2 = deVar;
                                        int iD4 = iD2;
                                        int i23 = 2;
                                        int i24 = 0;
                                        boolean z14 = true;
                                        int iD5 = hwVar.f12255e.size() == 0 ? -123456 : hwVar.f12255e.d(0);
                                        int iD6 = iD3;
                                        while (i23 < hwVar.f12254d.size()) {
                                            de deVar3 = deVar2;
                                            if (deVar2.f19180b / i20 >= 65533) {
                                                de deVar4 = new de(i20 * 2048);
                                                arrayList9.add(deVar4);
                                                com.google.android.libraries.navigation.internal.afd.o oVar4 = new com.google.android.libraries.navigation.internal.afd.o(2048);
                                                arrayList8.add(oVar4);
                                                deVar2 = deVar4;
                                                oVar3 = oVar4;
                                            } else {
                                                deVar2 = deVar3;
                                            }
                                            int i25 = i23 + 1;
                                            i20 = i20;
                                            int iD7 = hwVar.f12254d.d(i23);
                                            if (z14) {
                                                com.google.android.libraries.geo.mapcore.renderer.n.b(iArrC, iD4, iD7, iD6, iH, z13, deVar2, oVar3);
                                            } else {
                                                com.google.android.libraries.geo.mapcore.renderer.n.b(iArrC, iD4, iD6, iD7, iH, z13, deVar2, oVar3);
                                            }
                                            z14 = !z14;
                                            if (i25 == iD5) {
                                                int i26 = i23 + 2;
                                                iD4 = hwVar.f12254d.d(i25);
                                                i23 += 3;
                                                iD6 = hwVar.f12254d.d(i26);
                                                int i27 = i24 + 1;
                                                iD5 = i27 < hwVar.f12255e.size() ? hwVar.f12255e.d(i27) : -123456;
                                                z14 = true;
                                                i24 = i27;
                                            } else {
                                                iD4 = iD6;
                                                i23 = i25;
                                                iD6 = iD7;
                                            }
                                        }
                                    } catch (IOException unused) {
                                    }
                                } catch (IOException unused2) {
                                    arrayList3 = arrayList7;
                                }
                            }
                            if (!z10) {
                                int i28 = eVar.f4158a;
                                hw hwVar2 = jhVar.f12411d;
                                if (hwVar2 == null) {
                                    hwVar2 = hw.f12250a;
                                }
                                eVar.f4158a = i28 + hwVar2.f12253c;
                            }
                            aiVar2 = aiVar;
                            it2 = it;
                            z8 = z11;
                            bxVar2 = bxVar;
                            arrayList7 = arrayList3;
                            arrayList5 = arrayList5;
                        } else {
                            ArrayList arrayList10 = arrayList5;
                            ArrayList arrayList11 = arrayList7;
                            bz bzVar = jhVar.f12410c;
                            int i29 = byVar2.f32599e;
                            int iA2 = byVar.a();
                            de deVar5 = (de) arrayList9.get(arrayList9.size() - 1);
                            com.google.android.libraries.navigation.internal.afd.o oVar5 = (com.google.android.libraries.navigation.internal.afd.o) arrayList8.get(arrayList8.size() - 1);
                            int i30 = 256 << iA2;
                            Iterator it3 = bzVar.iterator();
                            while (it3.hasNext()) {
                                ce ceVar = (ce) it3.next();
                                gi giVar = ceVar.f11660b;
                                if (giVar == null) {
                                    giVar = gi.f12135a;
                                }
                                it3 = it3;
                                int i31 = 1 << iA2;
                                int i32 = (ceVar.f11661c * i31) / 16;
                                int i33 = (ceVar.f11662d * i31) / 16;
                                com.google.android.libraries.navigation.internal.afd.o oVar6 = oVar5;
                                try {
                                    com.google.android.libraries.navigation.internal.adh.x xVar = giVar.f12138c;
                                    int i34 = giVar.f12141f;
                                    arrayList2 = arrayList4;
                                    try {
                                        int[] iArrC2 = com.google.android.libraries.geo.mapcore.api.model.n.c(xVar, i29, 2, i34 + i34);
                                        try {
                                            int length = iArrC2.length >> 1;
                                            i12 = i29;
                                            for (int i35 = 0; i35 < iArrC2.length; i35 += 2) {
                                                try {
                                                    int i36 = i35 + 1;
                                                    iArrC2[i36] = i30 - iArrC2[i36];
                                                } catch (IOException unused3) {
                                                }
                                            }
                                            if (length != 0) {
                                                int i37 = iA2 > 6 ? 4 : 3;
                                                i30 = i30;
                                                if ((deVar5.f19180b / i37) + (length * 5) >= 65536) {
                                                    deVar5 = new de(i37 * 2048);
                                                    arrayList9.add(deVar5);
                                                    oVar = new com.google.android.libraries.navigation.internal.afd.o(2048);
                                                    arrayList8.add(oVar);
                                                } else {
                                                    oVar = oVar6;
                                                }
                                                int i38 = deVar5.f19180b / i37;
                                                arrayList9 = arrayList9;
                                                int i39 = iH | MotionEventCompat.ACTION_POINTER_INDEX_MASK;
                                                arrayList8 = arrayList8;
                                                int i40 = 0;
                                                while (i40 < length) {
                                                    int i41 = i40 + i40;
                                                    e eVar2 = eVar;
                                                    int i42 = iArrC2[i41];
                                                    jh jhVar2 = jhVar;
                                                    int i43 = iArrC2[i41 + 1];
                                                    boolean z15 = z10;
                                                    if (iA2 > 6) {
                                                        deVar5.c(Float.floatToIntBits(i42));
                                                        deVar5.c(Float.floatToIntBits(i43));
                                                        deVar5.c(Float.floatToIntBits(i33));
                                                    } else {
                                                        deVar5.c((i43 << 16) | ((char) i42));
                                                        deVar5.c(i33);
                                                    }
                                                    deVar5.c(i39);
                                                    i40++;
                                                    eVar = eVar2;
                                                    jhVar = jhVar2;
                                                    z10 = z15;
                                                }
                                                z10 = z10;
                                                eVar = eVar;
                                                jhVar = jhVar;
                                                if (giVar.f12142g.size() > 0) {
                                                    bq bqVar = giVar.f12142g;
                                                    int size = bqVar.size();
                                                    for (int i44 = 0; i44 < size; i44++) {
                                                        oVar.i((short) (((Integer) bqVar.get(i44)).intValue() + i38));
                                                    }
                                                } else if ((giVar.f12137b & 4) != 0) {
                                                    int i45 = giVar.f12143h;
                                                    int i46 = length - 2;
                                                    for (int i47 = 0; i47 < i46; i47++) {
                                                        int i48 = i45 + i47;
                                                        oVar.i((short) (((i48 + 2) % length) + i38));
                                                        oVar.i((short) (i38 + ((i48 + 1) % length)));
                                                        oVar.i((short) (i38 + i45));
                                                    }
                                                }
                                                if (giVar.f12139d.size() == 0) {
                                                    iD = -123456;
                                                    i13 = 0;
                                                } else {
                                                    i13 = 0;
                                                    iD = giVar.f12139d.d(0);
                                                }
                                                int iD8 = giVar.f12144i.size() == 0 ? -123456 : giVar.f12144i.d(i13);
                                                float f8 = (float) (-Math.sqrt(0.5d));
                                                int i49 = 0;
                                                int i50 = 0;
                                                int i51 = 0;
                                                int i52 = 0;
                                                while (i49 < length) {
                                                    com.google.android.libraries.navigation.internal.afd.o oVar7 = oVar;
                                                    int i53 = i49 + 1;
                                                    if (iD8 == i49) {
                                                        i50++;
                                                        iD8 = i50 < giVar.f12144i.size() ? giVar.f12144i.d(i50) : -123456;
                                                        z12 = false;
                                                    } else {
                                                        z12 = true;
                                                    }
                                                    if (i53 == length || i53 == iD) {
                                                        i51++;
                                                        iD = i51 < giVar.f12139d.size() ? giVar.f12139d.d(i51) : -123456;
                                                        i14 = i53;
                                                    } else {
                                                        i14 = i52;
                                                        i52 = i53;
                                                    }
                                                    if (z12) {
                                                        int i54 = deVar5.f19180b / i37;
                                                        int i55 = i49 + i49;
                                                        int i56 = iArrC2[i55];
                                                        int i57 = iArrC2[i55 + 1];
                                                        int i58 = i52 + i52;
                                                        int i59 = iArrC2[i58];
                                                        int i60 = iArrC2[i58 + 1];
                                                        float f9 = i60 - i57;
                                                        float f10 = i59 - i56;
                                                        float fSqrt = (float) Math.sqrt((f10 * f10) + (f9 * f9));
                                                        float fMin = Math.min((Math.abs(((f9 / fSqrt) * f8) + (((-f10) / fSqrt) * (-f8))) * 0.3f) + 0.7f, 1.0f);
                                                        int i61 = (((int) ((0.9f * fMin) * 255.0f)) << 8) | iH;
                                                        int i62 = (((int) (fMin * 255.0f)) << 8) | iH;
                                                        if (iA2 > 6) {
                                                            float f11 = i33;
                                                            float f12 = i59;
                                                            deVar5.c(Float.floatToIntBits(f12));
                                                            float f13 = i60;
                                                            deVar5.c(Float.floatToIntBits(f13));
                                                            float f14 = i32;
                                                            deVar5.c(Float.floatToIntBits(f14));
                                                            deVar5.c(i61);
                                                            deVar5.c(Float.floatToIntBits(f12));
                                                            deVar5.c(Float.floatToIntBits(f13));
                                                            deVar5.c(Float.floatToIntBits(f11));
                                                            deVar5.c(i62);
                                                            float f15 = i56;
                                                            deVar5.c(Float.floatToIntBits(f15));
                                                            float f16 = i57;
                                                            deVar5.c(Float.floatToIntBits(f16));
                                                            deVar5.c(Float.floatToIntBits(f14));
                                                            deVar5.c(i61);
                                                            deVar5.c(Float.floatToIntBits(f15));
                                                            deVar5.c(Float.floatToIntBits(f16));
                                                            deVar5.c(Float.floatToIntBits(f11));
                                                            deVar5.c(i62);
                                                        } else {
                                                            int i63 = ((char) i59) | (i60 << 16);
                                                            deVar5.c(i63);
                                                            deVar5.c(i32);
                                                            deVar5.c(i61);
                                                            deVar5.c(i63);
                                                            deVar5.c(i33);
                                                            deVar5.c(i62);
                                                            int i64 = ((char) i56) | (i57 << 16);
                                                            deVar5.c(i64);
                                                            deVar5.c(i32);
                                                            deVar5.c(i61);
                                                            deVar5.c(i64);
                                                            deVar5.c(i33);
                                                            deVar5.c(i62);
                                                        }
                                                        oVar = oVar7;
                                                        oVar.i((short) (i54 + 1));
                                                        short s6 = (short) i54;
                                                        oVar.i(s6);
                                                        short s7 = (short) (i54 + 3);
                                                        oVar.i(s7);
                                                        oVar.i(s7);
                                                        oVar.i(s6);
                                                        oVar.i((short) (i54 + 2));
                                                    } else {
                                                        oVar = oVar7;
                                                    }
                                                    i49 = i53;
                                                    iD = iD;
                                                    i52 = i14;
                                                    iD8 = iD8;
                                                    i37 = i37;
                                                    i50 = i50;
                                                    length = length;
                                                    iArrC2 = iArrC2;
                                                    giVar = giVar;
                                                    i51 = i51;
                                                }
                                                oVar5 = oVar;
                                            } else {
                                                oVar5 = oVar6;
                                            }
                                        } catch (IOException unused4) {
                                            i12 = i29;
                                        }
                                    } catch (IOException unused5) {
                                        arrayList9 = arrayList9;
                                        i12 = i29;
                                        z10 = z10;
                                        arrayList8 = arrayList8;
                                        eVar = eVar;
                                        jhVar = jhVar;
                                    }
                                } catch (IOException unused6) {
                                    arrayList9 = arrayList9;
                                    i12 = i29;
                                    arrayList2 = arrayList4;
                                }
                                arrayList4 = arrayList2;
                                i29 = i12;
                                i30 = i30;
                                arrayList9 = arrayList9;
                                arrayList8 = arrayList8;
                                eVar = eVar;
                                jhVar = jhVar;
                                z10 = z10;
                            }
                            e eVar3 = eVar;
                            jh jhVar3 = jhVar;
                            ArrayList arrayList12 = arrayList4;
                            if (!z10) {
                                for (ce ceVar2 : jhVar3.f12410c) {
                                    e eVar4 = eVar3;
                                    int i65 = eVar4.f4158a;
                                    gi giVar2 = ceVar2.f11660b;
                                    if (giVar2 == null) {
                                        giVar2 = gi.f12135a;
                                    }
                                    eVar4.f4158a = i65 + giVar2.f12141f;
                                    eVar3 = eVar4;
                                }
                            }
                            byVar2 = byVar;
                            aiVar2 = aiVar;
                            it2 = it;
                            z8 = z11;
                            bxVar2 = bxVar;
                            arrayList4 = arrayList12;
                            arrayList7 = arrayList11;
                            arrayList5 = arrayList10;
                            eVar = eVar3;
                        }
                    } else {
                        byVar2 = byVar;
                        aiVar2 = aiVar;
                        it2 = it;
                        z8 = z11;
                        bxVar2 = bxVar;
                    }
                }
                i15 = 1;
            }
            e eVar5 = eVar;
            ArrayList arrayList13 = arrayList4;
            ArrayList arrayList14 = arrayList5;
            ArrayList arrayList15 = arrayList7;
            int size2 = arrayList13.size();
            for (int i66 = 0; i66 < size2; i66++) {
                eVar5.f4159b += ((de) arrayList13.get(i66)).f19180b;
            }
            int size3 = arrayList14.size();
            for (int i67 = 0; i67 < size3; i67++) {
                eVar5.f4160c += ((com.google.android.libraries.navigation.internal.afd.o) arrayList14.get(i67)).f20154b;
            }
            bx bxVar3 = byVar.f32595a;
            int iA3 = byVar.a();
            int i68 = 1 << iA3;
            int i69 = com.google.android.libraries.geo.mapcore.renderer.n.f5122m;
            int size4 = arrayList13.size();
            int i70 = 0;
            while (true) {
                i8 = bxVar3.f32587c;
                i9 = bxVar3.f32586b;
                float f17 = i68;
                z9 = iA3 > 6;
                f7 = 16.0f / f17;
                if (i70 >= size4) {
                    arrayList = arrayList6;
                    list2 = list;
                    i10 = 0;
                    break;
                }
                boolean zIsEmpty = ((de) arrayList13.get(i70)).isEmpty();
                i70++;
                if (!zIsEmpty) {
                    i10 = 0;
                    list2 = list;
                    list2.add(new com.google.android.libraries.geo.mapcore.renderer.m(i9, i8, i7, f7, arrayList13, arrayList14, rVar, false, z9, dnVar));
                    arrayList = arrayList6;
                    break;
                }
            }
            int size5 = arrayList.size();
            int i71 = i10;
            while (i71 < size5) {
                boolean zIsEmpty2 = ((de) arrayList.get(i71)).isEmpty();
                i71++;
                if (!zIsEmpty2) {
                    list2.add(new com.google.android.libraries.geo.mapcore.renderer.m(i9, i8, i7, f7, arrayList, arrayList15, rVar, true, z9, dnVar));
                    return;
                }
            }
        }
    }
}
