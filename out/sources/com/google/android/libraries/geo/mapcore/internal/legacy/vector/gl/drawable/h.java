package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.geo.mapcore.internal.vector.gl.GeometryUtil;
import com.google.android.libraries.geo.mapcore.renderer.bm;
import com.google.android.libraries.geo.mapcore.renderer.bp;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.navigation.internal.afc.cj;
import com.google.android.libraries.navigation.internal.afc.fo;
import com.google.android.libraries.navigation.internal.ps.by;
import com.google.android.libraries.navigation.internal.yc.go;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final by f4162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final az f4163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final GeometryUtil f4164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final bm f4165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4166f;

    public h(by byVar, az azVar, GeometryUtil geometryUtil, bm bmVar, boolean z6) {
        ArrayList arrayList = new ArrayList();
        this.f4161a = arrayList;
        this.f4162b = byVar;
        this.f4163c = azVar;
        this.f4164d = geometryUtil;
        this.f4165e = bmVar;
        this.f4166f = z6;
        arrayList.add(new ArrayList());
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r9v22, types: [com.google.android.libraries.navigation.internal.ps.ai] */
    public final void a(com.google.android.libraries.geo.mapcore.renderer.ag agVar, com.google.android.libraries.navigation.internal.pa.q qVar, ec ecVar, List list, List list2, List list3) {
        l lVarG;
        i iVarE;
        HashSet hashSet;
        ArrayList arrayList;
        HashSet hashSet2;
        i iVarE2;
        int i7;
        if (c()) {
            int i8 = bp.a().f4644b;
            int iHighestOneBit = i8 > 1 ? Integer.highestOneBit(i8) : 256;
            if (this.f4166f) {
                cj cjVar = new cj();
                ArrayList arrayList2 = this.f4161a;
                int size = arrayList2.size();
                float fMax = 1.0f;
                int i9 = 0;
                while (i9 < size) {
                    ArrayList arrayList3 = (ArrayList) arrayList2.get(i9);
                    int size2 = arrayList3.size();
                    int i10 = 0;
                    while (true) {
                        i7 = i9 + 1;
                        if (i10 < size2) {
                            j jVar = (j) arrayList3.get(i10);
                            if (!jVar.f4169b.d()) {
                                fMax = Math.max(fMax, jVar.f4171d);
                                if (!cjVar.containsKey(jVar.f4169b)) {
                                    cjVar.a(jVar.f4169b, cjVar.f19705h);
                                }
                            }
                            i10++;
                        }
                    }
                    i9 = i7;
                }
                int i11 = cjVar.f19705h;
                if (i11 + i11 <= iHighestOneBit) {
                    lVarG = l.g(cjVar, fMax);
                } else {
                    lVarG = null;
                }
            } else {
                lVarG = null;
            }
            fo foVar = new fo();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            HashSet hashSet3 = new HashSet();
            ArrayList arrayList6 = this.f4161a;
            int size3 = arrayList6.size();
            int i12 = 0;
            while (i12 < size3) {
                ArrayList arrayList7 = (ArrayList) arrayList6.get(i12);
                int size4 = arrayList7.size();
                int i13 = 0;
                ?? r6 = 0;
                while (i13 < size4) {
                    j jVar2 = (j) arrayList7.get(i13);
                    int i14 = size4;
                    int i15 = ((a) jVar2.f4169b).f4030b;
                    ArrayList arrayList8 = arrayList7;
                    com.google.android.libraries.navigation.internal.ps.ai aiVarB = jVar2.b();
                    int i16 = i13;
                    if (i15 == 1 || (d.e(aiVarB, 2) && d.f(aiVarB, 2))) {
                        if (jVar2.f4169b.d()) {
                            ?? B = jVar2.b();
                            if (r6 != 0 && !B.equals(r6)) {
                                j jVar3 = (j) arrayList5.get(0);
                                if (!this.f4166f) {
                                    iVarE2 = i.e(jVar3, this.f4162b);
                                } else if (foVar.containsKey(jVar3.f4169b)) {
                                    iVarE2 = (i) foVar.get(jVar3.f4169b);
                                } else {
                                    iVarE2 = i.e(jVar3, this.f4162b);
                                    foVar.put(jVar3.f4169b, iVarE2);
                                }
                                list2.add(n.c(this.f4164d, this.f4162b, this.f4163c, this.f4165e, arrayList5, iVarE2, agVar, qVar, ecVar, jVar3.f4170c, list, list3));
                                arrayList5 = new ArrayList();
                            }
                            arrayList5.add(jVar2);
                            i14 = i14;
                            arrayList8 = arrayList8;
                            r6 = B;
                            i12 = i12;
                            iHighestOneBit = iHighestOneBit;
                            size3 = size3;
                            arrayList6 = arrayList6;
                            arrayList = arrayList4;
                            hashSet2 = hashSet3;
                        } else {
                            int size5 = hashSet3.size();
                            if (size5 + size5 >= iHighestOneBit) {
                                hashSet = hashSet3;
                                ArrayList arrayList9 = arrayList4;
                                list2.add(n.c(this.f4164d, this.f4162b, this.f4163c, this.f4165e, arrayList4, lVarG != null ? lVarG : l.e(arrayList4), agVar, qVar, ecVar, ((j) arrayList4.get(0)).f4170c, list, list3));
                                arrayList9.clear();
                                hashSet.clear();
                                arrayList = arrayList9;
                            } else {
                                iHighestOneBit = iHighestOneBit;
                                hashSet = hashSet3;
                                arrayList = arrayList4;
                            }
                            arrayList.add(jVar2);
                            hashSet2 = hashSet;
                            hashSet2.add(jVar2.f4169b);
                        }
                        size4 = i14;
                        hashSet3 = hashSet2;
                        arrayList7 = arrayList8;
                        i12 = i12;
                        size3 = size3;
                        arrayList6 = arrayList6;
                        arrayList4 = arrayList;
                        i13 = i16 + 1;
                        iHighestOneBit = iHighestOneBit;
                        r6 = r6;
                    } else {
                        iHighestOneBit = iHighestOneBit;
                        arrayList5 = arrayList5;
                        arrayList6 = arrayList6;
                        arrayList = arrayList4;
                        i14 = i14;
                        arrayList8 = arrayList8;
                        size3 = size3;
                        hashSet2 = hashSet3;
                    }
                    arrayList5 = arrayList5;
                    size4 = i14;
                    hashSet3 = hashSet2;
                    arrayList7 = arrayList8;
                    i12 = i12;
                    size3 = size3;
                    arrayList6 = arrayList6;
                    arrayList4 = arrayList;
                    i13 = i16 + 1;
                    iHighestOneBit = iHighestOneBit;
                    r6 = r6;
                }
                int i17 = iHighestOneBit;
                ArrayList arrayList10 = arrayList5;
                int i18 = i12;
                int i19 = size3;
                ArrayList arrayList11 = arrayList6;
                ArrayList arrayList12 = arrayList4;
                HashSet hashSet4 = hashSet3;
                hashSet4.clear();
                if (!arrayList12.isEmpty()) {
                    list2.add(n.c(this.f4164d, this.f4162b, this.f4163c, this.f4165e, arrayList12, lVarG != null ? lVarG : l.e(arrayList12), agVar, qVar, ecVar, ((j) arrayList12.get(0)).f4170c, list, list3));
                    arrayList12.clear();
                }
                arrayList5 = arrayList10;
                if (!arrayList10.isEmpty()) {
                    j jVar4 = (j) arrayList5.get(0);
                    if (!this.f4166f) {
                        iVarE = i.e(jVar4, this.f4162b);
                    } else if (foVar.containsKey(jVar4.f4169b)) {
                        iVarE = (i) foVar.get(jVar4.f4169b);
                    } else {
                        iVarE = i.e(jVar4, this.f4162b);
                        foVar.put(jVar4.f4169b, iVarE);
                    }
                    list2.add(n.c(this.f4164d, this.f4162b, this.f4163c, this.f4165e, arrayList5, iVarE, agVar, qVar, ecVar, jVar4.f4170c, list, list3));
                    arrayList5.clear();
                }
                i12 = i18 + 1;
                arrayList4 = arrayList12;
                hashSet3 = hashSet4;
                size3 = i19;
                iHighestOneBit = i17;
                arrayList6 = arrayList11;
            }
            ArrayList arrayList13 = this.f4161a;
            int size6 = arrayList13.size();
            for (int i20 = 0; i20 < size6; i20++) {
                ((ArrayList) arrayList13.get(i20)).clear();
            }
            this.f4161a.clear();
            this.f4161a.add(new ArrayList());
            this.f4161a.trimToSize();
        }
    }

    public final void b() {
        if (((ArrayList) go.d(this.f4161a)).isEmpty()) {
            return;
        }
        this.f4161a.add(new ArrayList());
    }

    public final boolean c() {
        ArrayList arrayList = this.f4161a;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            boolean zIsEmpty = ((ArrayList) arrayList.get(i7)).isEmpty();
            i7++;
            if (!zIsEmpty) {
                return true;
            }
        }
        return false;
    }
}
