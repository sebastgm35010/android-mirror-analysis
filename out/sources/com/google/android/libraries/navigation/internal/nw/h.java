package com.google.android.libraries.navigation.internal.nw;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.geo.mapcore.renderer.cc;
import com.google.android.libraries.geo.mapcore.renderer.ch;
import com.google.android.libraries.navigation.internal.ace.ao;
import com.google.android.libraries.navigation.internal.ace.eq;
import com.google.android.libraries.navigation.internal.ace.fb;
import com.google.android.libraries.navigation.internal.ace.fe;
import com.google.android.libraries.navigation.internal.ace.gh;
import com.google.android.libraries.navigation.internal.ace.gi;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.bt;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.nu.ag;
import com.google.android.libraries.navigation.internal.nu.ai;
import com.google.android.libraries.navigation.internal.nu.an;
import com.google.android.libraries.navigation.internal.nu.au;
import com.google.android.libraries.navigation.internal.nu.y;
import com.google.android.libraries.navigation.internal.ow.dp;
import com.google.android.libraries.navigation.internal.ow.dr;
import com.google.android.libraries.navigation.internal.ps.at;
import com.google.android.libraries.navigation.internal.ps.aw;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.as;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.a f29668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ag f29669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ai f29670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final au f29671d;

    public h(y yVar) {
        this.f29668a = yVar.a();
        this.f29669b = yVar.b();
        this.f29670c = yVar.d();
        this.f29671d = yVar.e();
    }

    public static double[] a(List list) {
        int size = list.size();
        double[] dArr = new double[size + size];
        for (int i7 = 0; i7 < list.size(); i7++) {
            z zVar = (z) list.get(i7);
            int i8 = i7 + i7;
            dArr[i8] = zVar.b();
            dArr[i8 + 1] = zVar.d();
        }
        return dArr;
    }

    public static at b(int i7) {
        int i8 = i7 - 1;
        if (i8 != 1) {
            return i8 != 2 ? at.DEFAULT : at.DRAW_OVER_LABELS_AND_CALLOUTS;
        }
        return at.DRAW_OVER_LABELS;
    }

    static float[] e(int i7) {
        int i8 = i7 + 2;
        float[] fArr = new float[i8 + i8];
        int i9 = 0;
        float f7 = 0.0f;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        int i10 = 2;
        while (true) {
            int i11 = i10 + 1;
            if (i9 >= i7) {
                fArr[i10] = (float) Math.cos(0.0d);
                fArr[i11] = (float) Math.sin(0.0d);
                return fArr;
            }
            double d7 = f7;
            fArr[i10] = (float) Math.cos(d7);
            i10 += 2;
            fArr[i11] = (float) Math.sin(d7);
            f7 += (float) (6.283185307179586d / ((double) i7));
            i9++;
        }
    }

    public static er f(z zVar, int i7, float f7) {
        float[] fArrE = e(i7);
        em emVar = new em();
        double dE = ((double) f7) * zVar.e();
        for (int i8 = 0; i8 < (fArrE.length >> 1); i8++) {
            int i9 = i8 + i8;
            z zVar2 = new z((int) Math.round(((double) fArrE[i9]) * dE), (int) Math.round(((double) fArrE[i9 + 1]) * dE));
            zVar2.Q(zVar);
            emVar.h(zVar2);
        }
        return emVar.g();
    }

    public static fe g(double[] dArr, an anVar, int i7, int i8, int i9, int i10, int i11) {
        fb fbVarM = m(dArr, i7, i8, i9, i10, i11);
        eq eqVarE = anVar.e();
        if (eqVarE != null) {
            fbVarM.E(com.google.android.libraries.navigation.internal.ace.er.f11944f, eqVarE);
        } else if (anVar.a() != -1) {
            int iA = anVar.a();
            if (!fbVarM.f15117b.G()) {
                fbVarM.x();
            }
            fe feVar = (fe) fbVarM.f15117b;
            fe feVar2 = fe.f12014a;
            feVar.f12016b |= 256;
            feVar.f12027m = iA;
        }
        return (fe) fbVarM.v();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0108  */
    public static List h(double[] dArr, int[] iArr, Collection collection, Collection collection2, int i7, int i8, int i9, int i10, int i11, float f7) {
        int i12 = 2;
        ar.l(!collection.isEmpty(), "At least one style must be provided.");
        ar.l(iArr.length == collection.size() + (-1), "The number of linebreaks must equal numberOfStyles-1");
        if (!collection2.isEmpty()) {
            ar.l(collection2.size() == collection.size(), "The number of consumed styles must equal number of segment styles");
        }
        ArrayList arrayList = new ArrayList(collection);
        List arrayList2 = new ArrayList(collection2);
        ArrayList arrayList3 = new ArrayList();
        HashSet hashSet = new HashSet();
        com.google.android.libraries.navigation.internal.ox.g gVar = (com.google.android.libraries.navigation.internal.ox.g) arrayList.get(0);
        hashSet.add(gVar);
        for (int i13 = 1; i13 < arrayList.size(); i13++) {
            com.google.android.libraries.navigation.internal.ox.g gVar2 = (com.google.android.libraries.navigation.internal.ox.g) arrayList.get(i13);
            if (!gVar.o(gVar2, false) || (!hashSet.contains(gVar2) && hashSet.size() == 8)) {
                arrayList3.add(Integer.valueOf(i13));
                hashSet.clear();
                gVar = gVar2;
            }
            hashSet.add(gVar2);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList3.iterator();
        int i14 = 0;
        int i15 = 0;
        double[] dArr2 = null;
        float f8 = f7;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            int i16 = iIntValue - 1;
            int i17 = iArr[i16];
            int i18 = i17 + i17;
            int i19 = i14 / 2;
            int i20 = i18 + 2;
            double[] dArrCopyOfRange = Arrays.copyOfRange(dArr, i14, i20);
            List listSubList = !collection2.isEmpty() ? arrayList2.subList(i15, iIntValue) : arrayList2;
            int[] iArrL = l(Arrays.copyOfRange(iArr, i15, i16), -i19);
            List listSubList2 = arrayList.subList(i15, iIntValue);
            double d7 = dArr[i20];
            double d8 = dArr[i18 + 3];
            double[] dArr3 = new double[i12];
            dArr3[0] = d7;
            dArr3[1] = d8;
            arrayList4.add(n(dArrCopyOfRange, iArrL, listSubList2, listSubList, i7, i8, i9, i10, i11, f8, dArr2, dArr3));
            int length = dArrCopyOfRange.length;
            float fSqrt = 0.0f;
            if (length >= 4) {
                char c7 = 1;
                if ((length & 1) == 0) {
                    int[] iArrP = z.P(dArrCopyOfRange[0], dArrCopyOfRange[1]);
                    int i21 = 1;
                    while (i21 < (dArrCopyOfRange.length >> 1)) {
                        int i22 = i21 + i21;
                        Iterator it2 = it;
                        int[] iArrP2 = z.P(dArrCopyOfRange[i22], dArrCopyOfRange[i22 + 1]);
                        int i23 = iArrP[0] - iArrP2[0];
                        float f9 = iArrP[c7] - iArrP2[c7];
                        float f10 = i23;
                        fSqrt = (float) (((double) fSqrt) + Math.sqrt((f10 * f10) + (f9 * f9)));
                        i21++;
                        c7 = 1;
                        iArrP = iArrP2;
                        it = it2;
                    }
                }
            }
            Iterator it3 = it;
            f8 += fSqrt;
            int length2 = dArrCopyOfRange.length;
            i12 = 2;
            i15 = iIntValue;
            dArr2 = new double[]{dArrCopyOfRange[length2 - 4], dArrCopyOfRange[length2 - 3]};
            it = it3;
            i14 = i18;
        }
        int i24 = i14 / 2;
        if (!collection2.isEmpty()) {
            arrayList2 = arrayList2.subList(i15, collection.size());
        }
        arrayList4.add(n(Arrays.copyOfRange(dArr, i14, dArr.length), l(Arrays.copyOfRange(iArr, i15, iArr.length), -i24), arrayList.subList(i15, collection.size()), arrayList2, i7, i8, i9, i10, i11, f8, dArr2, null));
        return arrayList4;
    }

    private static int[] l(int[] iArr, int i7) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i8 = 0; i8 < length; i8++) {
            iArr2[i8] = iArr[i8] + i7;
        }
        return iArr2;
    }

    private static fb m(double[] dArr, int i7, int i8, int i9, int i10, int i11) {
        x xVarB = k.b(dArr);
        fb fbVar = (fb) fe.f12014a.q();
        if (!fbVar.f15117b.G()) {
            fbVar.x();
        }
        bi biVar = fbVar.f15117b;
        fe feVar = (fe) biVar;
        feVar.f12016b |= 1;
        feVar.f12017c = xVarB;
        int length = dArr.length >> 1;
        if (!biVar.G()) {
            fbVar.x();
        }
        bi biVar2 = fbVar.f15117b;
        fe feVar2 = (fe) biVar2;
        feVar2.f12016b |= 2;
        feVar2.f12018d = length;
        if (!biVar2.G()) {
            fbVar.x();
        }
        bi biVar3 = fbVar.f15117b;
        fe feVar3 = (fe) biVar3;
        int i12 = i9 - 1;
        if (i9 == 0) {
            throw null;
        }
        feVar3.f12021g = i12;
        feVar3.f12016b |= 4;
        if (!biVar3.G()) {
            fbVar.x();
        }
        bi biVar4 = fbVar.f15117b;
        fe feVar4 = (fe) biVar4;
        int i13 = i10 - 1;
        if (i10 == 0) {
            throw null;
        }
        feVar4.f12022h = i13;
        feVar4.f12016b |= 8;
        if (!biVar4.G()) {
            fbVar.x();
        }
        bi biVar5 = fbVar.f15117b;
        fe feVar5 = (fe) biVar5;
        int i14 = i11 - 1;
        if (i11 == 0) {
            throw null;
        }
        feVar5.f12023i = i14;
        feVar5.f12016b |= 16;
        if (!biVar5.G()) {
            fbVar.x();
        }
        bi biVar6 = fbVar.f15117b;
        fe feVar6 = (fe) biVar6;
        feVar6.f12016b |= 1024;
        feVar6.f12029o = i7;
        if (!biVar6.G()) {
            fbVar.x();
        }
        fe feVar7 = (fe) fbVar.f15117b;
        feVar7.f12016b |= 2048;
        feVar7.f12030p = i8;
        return fbVar;
    }

    private static fe n(double[] dArr, int[] iArr, Collection collection, Collection collection2, int i7, int i8, int i9, int i10, int i11, float f7, double[] dArr2, double[] dArr3) {
        int length;
        double[] dArr4;
        int i12 = 0;
        while (true) {
            length = iArr.length;
            boolean z6 = true;
            if (i12 >= length) {
                break;
            }
            if (iArr[i12] == 0) {
                z6 = false;
            }
            ar.l(z6, "A lineBreak of 0 is implied and should not be present in the list.");
            i12++;
        }
        ar.l(true, "previousVertex should either be null or only contain one latitude, longitude pair");
        ar.l(true, "nextVertex should either be null or only contain one latitude, longitude pair");
        if (length != 0) {
            double[] dArr5 = new double[dArr.length + length + length];
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < dArr.length; i15 += 2) {
                int i16 = i15 + i13;
                dArr5[i16] = dArr[i15];
                int i17 = i15 + 1;
                dArr5[i16 + 1] = dArr[i17];
                if (i14 < iArr.length) {
                    int i18 = i15 / 2;
                    int i19 = iArr[i14];
                    if (i18 == i19) {
                        dArr5[i16 + 2] = dArr[i15];
                        dArr5[i16 + 3] = dArr[i17];
                        iArr[i14] = i19 + (i13 / 2) + 1;
                        i13 += 2;
                        i14++;
                    }
                }
            }
            dArr4 = dArr5;
        } else {
            dArr4 = dArr;
        }
        fb fbVarM = m(dArr4, i7, i8, i9, i10, i11);
        for (int i20 : iArr) {
            if (!fbVarM.f15117b.G()) {
                fbVarM.x();
            }
            fe feVar = (fe) fbVarM.f15117b;
            fe feVar2 = fe.f12014a;
            bq bqVar = feVar.f12019e;
            if (!bqVar.c()) {
                feVar.f12019e = bi.w(bqVar);
            }
            feVar.f12019e.h(i20);
        }
        if (go.g(collection, new as() { // from class: com.google.android.libraries.navigation.internal.nw.g
            @Override // com.google.android.libraries.navigation.internal.ya.as
            public final boolean a(Object obj) {
                return ((an) obj).e() != null;
            }
        })) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                eq eqVarE = ((an) it.next()).e();
                if (eqVarE != null) {
                    fbVarM.C(com.google.android.libraries.navigation.internal.ace.er.f11945g, eqVarE);
                }
            }
            Iterator it2 = collection2.iterator();
            while (it2.hasNext()) {
                eq eqVarE2 = ((an) it2.next()).e();
                if (eqVarE2 != null) {
                    fbVarM.C(com.google.android.libraries.navigation.internal.ace.er.f11946h, eqVarE2);
                }
            }
        } else {
            Iterator it3 = collection.iterator();
            while (it3.hasNext()) {
                long jA = ((an) it3.next()).a();
                if (!fbVarM.f15117b.G()) {
                    fbVarM.x();
                }
                fe feVar3 = (fe) fbVarM.f15117b;
                fe feVar4 = fe.f12014a;
                bt btVar = feVar3.f12020f;
                if (!btVar.c()) {
                    feVar3.f12020f = bi.x(btVar);
                }
                feVar3.f12020f.f(jA);
            }
        }
        fbVarM.E(com.google.android.libraries.navigation.internal.acj.k.f13005g, Float.valueOf(f7));
        if (!fbVarM.f15117b.G()) {
            fbVarM.x();
        }
        fe feVar5 = (fe) fbVarM.f15117b;
        fe feVar6 = fe.f12014a;
        feVar5.f12016b |= 32;
        feVar5.f12024j = 4;
        if (dArr2 != null) {
            fbVarM.E(aw.f32476c, k.b(dArr2));
        }
        if (dArr3 != null) {
            fbVarM.E(aw.f32477d, k.b(dArr3));
        }
        return (fe) fbVarM.v();
    }

    public final com.google.android.libraries.navigation.internal.nu.j c(double d7, double d8, int i7, float f7, boolean z6, an anVar, boolean z7, boolean z8, int i8) {
        return d(d7, d8, i7, f7, z6, anVar, z7, z8, i8, 0, 0);
    }

    public final com.google.android.libraries.navigation.internal.nu.j d(double d7, double d8, int i7, float f7, boolean z6, an anVar, boolean z7, boolean z8, int i8, int i9, int i10) {
        float[] fArrE;
        int length;
        com.google.android.libraries.navigation.internal.ace.an anVar2 = (com.google.android.libraries.navigation.internal.ace.an) ao.f11484a.q();
        gh ghVar = (gh) gi.f12135a.q();
        if (i7 == 4) {
            fArrE = new float[]{0.0f, 0.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f};
            float fCos = (float) Math.cos(0.0d);
            float fSin = (float) Math.sin(0.0d);
            for (int i11 = 0; i11 < 11; i11 += 2) {
                float f8 = fArrE[i11];
                int i12 = i11 + 1;
                float f9 = fArrE[i12];
                fArrE[i11] = (f8 * fCos) - (f9 * fSin);
                fArrE[i12] = (f9 * fCos) + (f8 * fSin);
            }
        } else {
            fArrE = e(i7);
        }
        if (z6) {
            int length2 = fArrE.length;
            float[] fArr = new float[length2];
            float fCos2 = (float) Math.cos(0.0d);
            float fSin2 = (float) Math.sin(0.0d);
            for (int i13 = 0; i13 < fArrE.length - 1; i13 += 2) {
                float f10 = fArrE[i13];
                int i14 = i13 + 1;
                float f11 = fArrE[i14];
                fArr[i13] = (((f10 * fCos2) - (f11 * fSin2)) + 1.0f) * 0.5f;
                fArr[i14] = 1.0f - ((((f11 * fCos2) + (f10 * fSin2)) + 1.0f) * 0.5f);
            }
            for (int i15 = 0; i15 < length2; i15++) {
                ghVar.d(fArr[i15]);
            }
        }
        float f12 = f7 * 0.5f;
        int i16 = 0;
        while (true) {
            length = fArrE.length;
            if (i16 >= length) {
                break;
            }
            fArrE[i16] = fArrE[i16] * f12;
            i16++;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length * 4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.asFloatBuffer().put(fArrE);
        x xVarS = x.s(byteBufferAllocate);
        int i17 = length >> 1;
        if (!ghVar.f15117b.G()) {
            ghVar.x();
        }
        bi biVar = ghVar.f15117b;
        gi giVar = (gi) biVar;
        giVar.f12137b |= 2;
        giVar.f12141f = i17;
        if (!biVar.G()) {
            ghVar.x();
        }
        bi biVar2 = ghVar.f15117b;
        gi giVar2 = (gi) biVar2;
        giVar2.f12137b |= 1;
        giVar2.f12138c = xVarS;
        if (!biVar2.G()) {
            ghVar.x();
        }
        gi.d((gi) ghVar.f15117b);
        if (z8) {
            ghVar.e(0);
            ghVar.e(i7 + 1);
        }
        if (!anVar2.f15117b.G()) {
            anVar2.x();
        }
        ao aoVar = (ao) anVar2.f15117b;
        gi giVar3 = (gi) ghVar.v();
        giVar3.getClass();
        aoVar.f11487c = giVar3;
        aoVar.f11486b |= 1;
        if (!anVar2.f15117b.G()) {
            anVar2.x();
        }
        ao aoVar2 = (ao) anVar2.f15117b;
        aoVar2.f11486b |= 4;
        aoVar2.f11489e = z8;
        eq eqVarE = anVar.e();
        if (eqVarE != null) {
            anVar2.E(com.google.android.libraries.navigation.internal.ace.er.f11940b, eqVarE);
        } else if (anVar.a() != -1) {
            int iA = anVar.a();
            if (!anVar2.f15117b.G()) {
                anVar2.x();
            }
            ao aoVar3 = (ao) anVar2.f15117b;
            aoVar3.f11486b |= 128;
            aoVar3.f11493i = iA;
        }
        if (!anVar2.f15117b.G()) {
            anVar2.x();
        }
        bi biVar3 = anVar2.f15117b;
        ao aoVar4 = (ao) biVar3;
        aoVar4.f11486b |= 512;
        aoVar4.f11495k = i9;
        if (!biVar3.G()) {
            anVar2.x();
        }
        ao aoVar5 = (ao) anVar2.f15117b;
        aoVar5.f11486b |= 1024;
        aoVar5.f11496l = i10;
        anVar2.E(aw.f32475b, b(i8));
        com.google.android.libraries.navigation.internal.nu.a aVar = this.f29668a;
        ao aoVar6 = (ao) anVar2.v();
        com.google.android.libraries.navigation.internal.ox.h hVar = anVar.e() != null ? ((com.google.android.libraries.navigation.internal.ow.e) aVar).f30671a.f30864g : anVar instanceof dr ? ((dr) anVar).f30631d : ((com.google.android.libraries.navigation.internal.ow.e) aVar).f30671a.f30863f;
        com.google.android.libraries.navigation.internal.ow.e eVar = (com.google.android.libraries.navigation.internal.ow.e) aVar;
        com.google.android.libraries.geo.mapcore.api.model.o oVar = (com.google.android.libraries.geo.mapcore.api.model.o) eVar.f30672b.get(jn.SCREEN_SPACE_FLOAT);
        ar.q(oVar);
        com.google.android.libraries.navigation.internal.ow.z zVar = new com.google.android.libraries.navigation.internal.ow.z(aoVar6, (com.google.android.libraries.geo.mapcore.api.model.k) oVar, hVar, eVar.f30676f, anVar, eVar.f30671a, eVar.f30677g, eVar.f30673c, eVar.f30675e, eVar.f30679i, eVar.f30674d, aVar, ((Boolean) eVar.f30678h.a()).booleanValue());
        com.google.android.libraries.navigation.internal.nu.i iVarC = zVar.c();
        iVarC.b(z.A(d7, d8));
        zVar.d(iVarC);
        if (z7) {
            this.f29668a.e(zVar);
        }
        return zVar;
    }

    public final List i(List list, int[] iArr, Collection collection, Collection collection2, int i7, int i8, int i9, int i10, int i11, float f7, int i12, ey eyVar) {
        return j(a(list), iArr, collection, collection2, i7, i8, i9, i10, i11, f7, i12, eyVar);
    }

    public final List j(double[] dArr, int[] iArr, Collection collection, Collection collection2, int i7, int i8, int i9, int i10, int i11, float f7, int i12, ey eyVar) {
        List<fe> listH = h(dArr, iArr, collection, collection2, i7, i8, i9, i10, i11, f7);
        ArrayList arrayList = new ArrayList(listH.size());
        for (fe feVar : listH) {
            com.google.android.libraries.geo.mapcore.renderer.ag agVar = i12 == 2 ? ch.NAV_POLYLINE : cc.CLIENT_INJECTED_DRAW_ORDER;
            dp dpVar = (dp) this.f29670c;
            arrayList.add(dpVar.h(feVar, jn.WORLD_ENCODING_LAT_LNG_DOUBLE, dpVar.k(feVar), agVar, eyVar));
        }
        return arrayList;
    }

    public final com.google.android.libraries.navigation.internal.nu.p k(List list, an anVar, int i7, int i8, int i9) {
        return this.f29670c.a(g(a(list), anVar, 0, 0, i7, i8, i9), jn.WORLD_ENCODING_LAT_LNG_DOUBLE);
    }
}
