package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.libraries.geo.mapcore.internal.vector.gl.GeometryUtil;
import com.google.android.libraries.geo.mapcore.renderer.bm;
import com.google.android.libraries.geo.mapcore.renderer.cd;
import com.google.android.libraries.geo.mapcore.renderer.cm;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.geo.mapcore.renderer.fb;
import com.google.android.libraries.geo.mapcore.renderer.fc;
import com.google.android.libraries.navigation.internal.ace.ba;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.by;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static float f4176a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f4177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4178c = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f4179d;

    private n(List list, k kVar) {
        this.f4179d = list;
        this.f4177b = kVar;
    }

    public static n c(GeometryUtil geometryUtil, by byVar, az azVar, bm bmVar, List list, k kVar, com.google.android.libraries.geo.mapcore.renderer.ag agVar, com.google.android.libraries.navigation.internal.pa.q qVar, ec ecVar, fc fcVar, List list2, List list3) {
        List list4 = list;
        n nVar = new n(list4, kVar);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ba baVar = ((j) it.next()).f4172e;
            if (baVar != null) {
                list3.add(baVar);
            }
        }
        int iMax = Math.max(byVar.a(), 4);
        float fCeil = (float) Math.ceil(j.a(list) * f4176a);
        Iterator it2 = list.iterator();
        float f7 = fCeil * (1 << iMax);
        int maxVerticesForExtrudedPolyline = 0;
        while (it2.hasNext()) {
            for (com.google.android.libraries.geo.mapcore.api.model.ak akVar : ((j) it2.next()).f4168a) {
                maxVerticesForExtrudedPolyline += GeometryUtil.getMaxVerticesForExtrudedPolyline(akVar);
            }
        }
        char c7 = 2;
        ArrayList arrayList = new ArrayList(2);
        int i7 = (byVar.a() > 6 ? 1 : 2) | 80;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.v builder = geometryUtil.getBuilder("line_group", i7, true, 0, maxVerticesForExtrudedPolyline, bmVar);
        arrayList.add(builder);
        int i8 = 0;
        int i9 = 0;
        while (i9 < list.size()) {
            j jVar = (j) list4.get(i9);
            com.google.android.libraries.geo.mapcore.api.model.ak[] akVarArr = jVar.f4168a;
            int i10 = 0;
            while (i10 < akVarArr.length) {
                int iE = (akVarArr[i10].e() - 1) * 5;
                if (iE + i8 >= 65536) {
                    builder = geometryUtil.getBuilder("line_group", i7, true, 0, maxVerticesForExtrudedPolyline, bmVar);
                    arrayList.add(builder);
                    i8 = 0;
                }
                i8 += iE;
                com.google.android.libraries.geo.mapcore.api.model.ak akVar2 = akVarArr[i10];
                m mVar = jVar.f4169b;
                if (akVar2.e() >= 2) {
                    com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z(0, 0);
                    k kVar2 = nVar.f4177b;
                    geometryUtil.addExtrudedPolyline(akVar2, f7 * 0.5f, zVar, kVar2.c(), kVar2.d(mVar), mVar.d(), builder);
                }
                i10++;
                i9 = i9;
                jVar = jVar;
                c7 = 2;
            }
            i9++;
            list4 = list;
        }
        int size = arrayList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            com.google.android.libraries.geo.mapcore.internal.vector.gl.v vVar = (com.google.android.libraries.geo.mapcore.internal.vector.gl.v) arrayList.get(i12);
            int i13 = vVar.f4419f;
            if (i13 > 0) {
                i11 += i13;
                fb fbVarC = vVar.c(4);
                fbVarC.e(true);
                nVar.f4178c.add(fbVarC);
            }
        }
        if (i11 != 0) {
            boolean z6 = (agVar == cm.TRANSIT || agVar == cd.INDOOR_LINES) ? false : true;
            ArrayList arrayList2 = nVar.f4178c;
            int size2 = arrayList2.size();
            int i14 = 0;
            while (i14 < size2) {
                bx bxVar = byVar.f32595a;
                fb fbVar = (fb) arrayList2.get(i14);
                ArrayList arrayList3 = arrayList2;
                ArrayList arrayList4 = arrayList;
                com.google.android.libraries.navigation.internal.pz.an anVar = new com.google.android.libraries.navigation.internal.pz.an(agVar, bxVar, azVar.f4148b, fcVar, z6);
                int i15 = fbVar.f5053b;
                String.valueOf(bxVar);
                anVar.v(fbVar);
                anVar.A(0, nVar.f4177b.f4173a);
                anVar.B(false);
                if (qVar == null) {
                    anVar.s(1, 771);
                } else {
                    anVar.s(770, 771);
                    qVar.a(anVar);
                    anVar.f(qVar.f30999a);
                    qVar.f31001c.add(ecVar);
                    qVar.f31003e.d(qVar);
                    qVar.f31003e.b();
                }
                anVar.u(ecVar);
                list2.add(anVar);
                i14++;
                arrayList = arrayList4;
                arrayList2 = arrayList3;
            }
        }
        ArrayList arrayList5 = arrayList;
        int size3 = arrayList5.size();
        for (int i16 = 0; i16 < size3; i16++) {
            ((com.google.android.libraries.geo.mapcore.internal.vector.gl.v) arrayList5.get(i16)).l();
        }
        return nVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.g
    public final int a() {
        ArrayList arrayList = this.f4178c;
        int size = arrayList.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            i7 += ((fb) arrayList.get(i8)).f5055d;
        }
        return i7;
    }

    @Override // com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.g
    public final int b() {
        int length = TypedValues.MotionType.TYPE_DRAW_PATH;
        for (j jVar : this.f4179d) {
            int length2 = 208;
            for (com.google.android.libraries.geo.mapcore.api.model.ak akVar : jVar.f4168a) {
                length2 += (akVar.f3637b.length * 4) + 160;
            }
            length += length2 + (jVar.f4169b.e().length * 24);
        }
        return length;
    }
}
