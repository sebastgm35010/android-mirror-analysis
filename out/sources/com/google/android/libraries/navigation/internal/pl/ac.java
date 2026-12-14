package com.google.android.libraries.navigation.internal.pl;

import com.google.android.libraries.geo.mapcore.api.model.ai;
import com.google.android.libraries.geo.mapcore.api.model.ak;
import com.google.android.libraries.geo.mapcore.api.model.ap;
import com.google.android.libraries.navigation.internal.ps.ar;
import com.google.android.libraries.navigation.internal.ps.be;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ac implements ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f31958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a[] f31959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ar[] f31960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f31961d;

    public ac(o oVar, ar[] arVarArr) {
        int length;
        this.f31958a = oVar;
        this.f31960c = arVarArr;
        int i7 = 0;
        int length2 = 0;
        while (true) {
            length = arVarArr.length;
            if (i7 >= length) {
                break;
            }
            length2 += arVarArr[i7].f32445d.length;
            i7++;
        }
        this.f31959b = new a[length2];
        this.f31961d = new ArrayList(length);
        int i8 = 0;
        for (ar arVar : arVarArr) {
            this.f31961d.add(new ArrayList());
            for (ak akVar : arVar.f32445d) {
                this.f31959b[i8] = new a(akVar);
                i8++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0259  */
    /* JADX WARN: Code duplicated, block: B:122:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:51:0x017c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0195  */
    /* JADX WARN: Code duplicated, block: B:54:0x019a  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:75:0x0205  */
    /* JADX WARN: Code duplicated, block: B:76:0x020a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0210  */
    /* JADX WARN: Code duplicated, block: B:81:0x021c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0220  */
    /* JADX WARN: Code duplicated, block: B:88:0x022c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x022e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0231  */
    /* JADX WARN: Code duplicated, block: B:93:0x0240  */
    /* JADX WARN: Code duplicated, block: B:95:0x0244  */
    @Override // com.google.android.libraries.navigation.internal.pl.ab
    public final void a(com.google.android.libraries.navigation.internal.oj.t tVar, j jVar) {
        List listA;
        boolean z6;
        int iE;
        ap apVar;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        ak akVar;
        be[] beVarArr;
        int iE2;
        boolean[] zArr;
        com.google.android.libraries.geo.mapcore.api.model.z zVarJ;
        com.google.android.libraries.geo.mapcore.api.model.z zVar;
        int i11;
        int i12;
        be[] beVarArr2;
        ai aiVar;
        int i13;
        int i14;
        int i15;
        int i16;
        be[] beVarArr3;
        ap apVar2;
        Iterator it = this.f31961d.iterator();
        while (it.hasNext()) {
            ((List) it.next()).clear();
        }
        float fM = tVar.m();
        ap apVar3 = tVar.t().f3725d;
        float fG = tVar.g();
        int i17 = 0;
        int length = 0;
        while (true) {
            ar[] arVarArr = this.f31960c;
            if (i17 >= arVarArr.length) {
                return;
            }
            ar arVar = arVarArr[i17];
            o oVar = this.f31958a;
            oVar.f32008c = arVar;
            oVar.f32009d.put(arVar, new ArrayList());
            this.f31958a.c();
            List list = (List) this.f31961d.get(i17);
            int length2 = arVar.f32445d.length + length;
            int i18 = length;
            while (i18 < length2) {
                a aVar2 = this.f31959b[i18];
                if (jVar.f31978a == null) {
                    jVar.f31978a = new ap(new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z());
                }
                com.google.android.libraries.geo.mapcore.api.model.z zVar2 = apVar3.f3650a;
                com.google.android.libraries.geo.mapcore.api.model.z zVar3 = apVar3.f3651b;
                int i19 = length2;
                if (zVar3.f3783a >= 536870912) {
                    listA = aVar2.b(true);
                } else {
                    if (zVar2.f3783a < -536870912) {
                        listA = aVar2.b(false);
                    } else {
                        listA = aVar2.a(aVar2.f31955a.q(-536870912));
                        z6 = false;
                    }
                    iE = apVar3.e();
                    int iD = apVar3.d();
                    int i20 = i17;
                    if (iE <= 119304647 || iD > 119304647) {
                        apVar = apVar3;
                        list.addAll(listA);
                        jVar.f31978a.n(zVar2, zVar3);
                    } else {
                        com.google.android.libraries.geo.mapcore.api.model.z zVar4 = new com.google.android.libraries.geo.mapcore.api.model.z(iE * 4, iD * 4);
                        com.google.android.libraries.geo.mapcore.api.model.z zVarC = apVar3.f3650a.C(zVar4);
                        com.google.android.libraries.geo.mapcore.api.model.z zVarU = apVar3.f3651b.u(zVar4);
                        if (!z6) {
                            zVarC.G(zVarC);
                            zVarU.G(zVarU);
                        }
                        jVar.f31978a.n(zVarC, zVarU);
                        com.google.android.libraries.geo.mapcore.api.model.d dVar = new com.google.android.libraries.geo.mapcore.api.model.d(jVar.f31978a);
                        dVar.f3743a = jVar.f31980c;
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (Iterator it2 = listA.iterator(); it2.hasNext(); it2 = it2) {
                            a aVar3 = (a) it2.next();
                            be[] beVarArr4 = aVar3.f31956b;
                            if (beVarArr4 == null) {
                                dVar.a(aVar3.f31955a, arrayList);
                                int size = arrayList.size();
                                int i21 = 0;
                                while (i21 < size) {
                                    list.add(new a((ak) arrayList.get(i21)));
                                    i21++;
                                    apVar3 = apVar3;
                                }
                                apVar2 = apVar3;
                            } else {
                                apVar2 = apVar3;
                                ak akVar2 = aVar3.f31955a;
                                int length3 = beVarArr4.length;
                                long[] jArr = new long[length3];
                                int i22 = 0;
                                while (i22 < length3) {
                                    jArr[i22] = aVar3.f31956b[i22].a();
                                    i22++;
                                    length3 = length3;
                                }
                                dVar.b(akVar2, jArr, arrayList, arrayList2);
                                for (int i23 = 0; i23 < arrayList.size(); i23++) {
                                    list.add(new a((ak) arrayList.get(i23), (long[]) arrayList2.get(i23)));
                                }
                            }
                            arrayList.clear();
                            arrayList2.clear();
                            apVar3 = apVar2;
                        }
                        apVar = apVar3;
                    }
                    i7 = 1;
                    i8 = ((int) fM) + 1;
                    i9 = 0;
                    while (i9 < list.size()) {
                        i10 = i7 << (30 - i8);
                        aVar = (a) list.get(i9);
                        akVar = aVar.f31955a;
                        beVarArr = aVar.f31956b;
                        iE2 = akVar.e();
                        zArr = new boolean[iE2];
                        float f7 = fM;
                        if (iE2 <= 2) {
                            Arrays.fill(zArr, true);
                        } else {
                            zArr[0] = true;
                            int i24 = iE2 - 1;
                            zArr[i24] = true;
                            float f8 = i10 / 256;
                            akVar.h(f8 * f8, 0, i24, new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z(), zArr);
                        }
                        if (beVarArr != null) {
                            i16 = 0;
                            while (i16 < iE2) {
                                beVarArr3 = aVar.f31956b;
                                int i25 = i8;
                                if (beVarArr3 == null && i16 < beVarArr3.length && (beVarArr3[i16].f32509a & 256) != 0) {
                                    zArr[i16] = true;
                                }
                                i16++;
                                i8 = i25;
                            }
                        }
                        int i26 = i8;
                        zVarJ = akVar.j(0);
                        zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
                        if (iE2 > 2) {
                            for (i15 = 1; i15 < iE2; i15++) {
                                if (zArr[i15]) {
                                    akVar.t(i15, zVar);
                                    if (zVar.equals(zVarJ)) {
                                        zArr[i15] = false;
                                    } else {
                                        zVarJ.U(zVar);
                                    }
                                }
                            }
                        }
                        i12 = 0;
                        for (i11 = 0; i11 < iE2; i11++) {
                            if (zArr[i11]) {
                                i12++;
                            }
                        }
                        if (i12 != akVar.e()) {
                            if (beVarArr != null) {
                                beVarArr2 = new be[i12];
                            } else {
                                beVarArr2 = null;
                            }
                            aiVar = new ai(i12);
                            aiVar.f3629b = akVar.f3641f;
                            i13 = 0;
                            i14 = 0;
                            while (i13 < iE2) {
                                if (zArr[i13]) {
                                    aiVar.c(akVar.j(i13));
                                    if (beVarArr2 != null && i13 < beVarArr.length) {
                                        beVarArr2[i14] = beVarArr[i13];
                                    }
                                    i14++;
                                }
                                i13++;
                                zArr = zArr;
                            }
                            aVar = new a(aiVar.a(), beVarArr2);
                        }
                        list.set(i9, aVar);
                        i9++;
                        i8 = i26;
                        fM = f7;
                        i7 = 1;
                    }
                    jVar.f31979b = fG;
                    i18++;
                    length2 = i19;
                    i17 = i20;
                    apVar3 = apVar;
                }
                z6 = true;
                iE = apVar3.e();
                int iD2 = apVar3.d();
                int i27 = i17;
                if (iE <= 119304647) {
                    apVar = apVar3;
                    list.addAll(listA);
                    jVar.f31978a.n(zVar2, zVar3);
                } else {
                    apVar = apVar3;
                    list.addAll(listA);
                    jVar.f31978a.n(zVar2, zVar3);
                }
                i7 = 1;
                i8 = ((int) fM) + 1;
                i9 = 0;
                while (i9 < list.size()) {
                    i10 = i7 << (30 - i8);
                    aVar = (a) list.get(i9);
                    akVar = aVar.f31955a;
                    beVarArr = aVar.f31956b;
                    iE2 = akVar.e();
                    zArr = new boolean[iE2];
                    float f9 = fM;
                    if (iE2 <= 2) {
                        Arrays.fill(zArr, true);
                    } else {
                        zArr[0] = true;
                        int i28 = iE2 - 1;
                        zArr[i28] = true;
                        float f10 = i10 / 256;
                        akVar.h(f10 * f10, 0, i28, new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z(), zArr);
                    }
                    if (beVarArr != null) {
                        i16 = 0;
                        while (i16 < iE2) {
                            beVarArr3 = aVar.f31956b;
                            int i29 = i8;
                            if (beVarArr3 == null) {
                            }
                            i16++;
                            i8 = i29;
                        }
                    }
                    int i210 = i8;
                    zVarJ = akVar.j(0);
                    zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
                    if (iE2 > 2) {
                        while (i15 < iE2) {
                            if (zArr[i15]) {
                                akVar.t(i15, zVar);
                                if (zVar.equals(zVarJ)) {
                                    zArr[i15] = false;
                                } else {
                                    zVarJ.U(zVar);
                                }
                            }
                        }
                    }
                    i12 = 0;
                    while (i11 < iE2) {
                        if (zArr[i11]) {
                            i12++;
                        }
                    }
                    if (i12 != akVar.e()) {
                        if (beVarArr != null) {
                            beVarArr2 = new be[i12];
                        } else {
                            beVarArr2 = null;
                        }
                        aiVar = new ai(i12);
                        aiVar.f3629b = akVar.f3641f;
                        i13 = 0;
                        i14 = 0;
                        while (i13 < iE2) {
                            if (zArr[i13]) {
                                aiVar.c(akVar.j(i13));
                                if (beVarArr2 != null) {
                                    beVarArr2[i14] = beVarArr[i13];
                                }
                                i14++;
                            }
                            i13++;
                            zArr = zArr;
                        }
                        aVar = new a(aiVar.a(), beVarArr2);
                    }
                    list.set(i9, aVar);
                    i9++;
                    i8 = i210;
                    fM = f9;
                    i7 = 1;
                }
                jVar.f31979b = fG;
                i18++;
                length2 = i19;
                i17 = i27;
                apVar3 = apVar;
            }
            float f11 = fM;
            ap apVar4 = apVar3;
            int i30 = i17;
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                this.f31958a.b((a) it3.next());
            }
            length += arVar.f32445d.length;
            i17 = i30 + 1;
            apVar3 = apVar4;
            fM = f11;
        }
    }
}
