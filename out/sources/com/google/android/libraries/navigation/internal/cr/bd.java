package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.cz;
import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.ace.fd;
import com.google.android.libraries.navigation.internal.aco.fc;
import com.google.android.libraries.navigation.internal.aco.fe;
import com.google.android.libraries.navigation.internal.aco.ik;
import com.google.android.libraries.navigation.internal.aco.il;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.ge;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.jq;
import com.google.android.libraries.navigation.internal.yc.jr;
import com.google.android.libraries.navigation.internal.yc.ln;
import com.google.android.libraries.navigation.internal.yc.ly;
import com.google.android.libraries.navigation.internal.yc.ng;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class bd extends ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cd f21701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f21702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nw.h f21703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final bh f21704d;

    public bd(cd cdVar, j jVar, com.google.android.libraries.navigation.internal.nw.h hVar, bh bhVar) {
        this.f21701a = cdVar;
        this.f21702b = jVar;
        this.f21703c = hVar;
        this.f21704d = bhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.ar
    protected final List c(ax axVar, boolean z6, boolean z7) {
        int i7;
        ge geVarA;
        ng ngVar = new ng();
        e eVar = new e();
        eVar.b(com.google.android.libraries.navigation.internal.ya.an.i(ik.UNKNOWN_STYLE));
        ev evVar = ev.LEGEND_STYLE_UNDEFINED;
        eVar.f21807a = evVar;
        eVar.f21808b = evVar;
        bg bgVarA = eVar.a();
        int i8 = 0;
        ngVar.c(ln.c(0, Integer.MAX_VALUE), new com.google.android.libraries.navigation.internal.ya.ao(this.f21704d.b(bgVarA, z6, z7), this.f21704d.a(bgVarA)));
        HashMap map = new HashMap();
        for (il ilVar : axVar.f21676h) {
            int i9 = ilVar.f14179d;
            e eVar2 = new e();
            ik ikVarB = ik.b(ilVar.f14178c);
            if (ikVarB == null) {
                ikVarB = ik.UNKNOWN_STYLE;
            }
            eVar2.b(com.google.android.libraries.navigation.internal.ya.an.i(ikVarB));
            be.a(map, i9, eVar2.a());
            int i10 = ilVar.f14179d + ilVar.f14180e;
            e eVar3 = new e();
            eVar3.b(com.google.android.libraries.navigation.internal.ya.an.i(ik.UNKNOWN_STYLE));
            be.a(map, i10, eVar3.a());
        }
        Iterator it = axVar.f21675g.iterator();
        while (true) {
            i7 = 1;
            if (!it.hasNext()) {
                break;
            }
            fe feVar = (fe) it.next();
            int i11 = feVar.f13819c;
            if (i11 == 4) {
                fc fcVar = feVar.f13821e;
                if (fcVar == null) {
                    fcVar = fc.f13810a;
                }
                if ((1 & fcVar.f13812b) != 0) {
                    com.google.android.libraries.navigation.internal.aco.ev evVar2 = i11 == 4 ? (com.google.android.libraries.navigation.internal.aco.ev) feVar.f13820d : com.google.android.libraries.navigation.internal.aco.ev.f13791a;
                    ev evVarG = ((cg) this.f21704d).f21776a.g(feVar);
                    int i12 = evVar2.f13794c;
                    e eVar4 = new e();
                    eVar4.f21807a = evVarG;
                    be.a(map, i12, eVar4.a());
                    int i13 = evVar2.f13794c + evVar2.f13795d;
                    e eVar5 = new e();
                    eVar5.f21807a = ev.LEGEND_STYLE_UNDEFINED;
                    be.a(map, i13, eVar5.a());
                }
            }
        }
        final Comparator comparator = ge.f39928b;
        Map.Entry[] entryArr = (Map.Entry[]) go.j(map.entrySet(), ez.f39878a);
        int length = entryArr.length;
        if (length == 0) {
            geVarA = ge.a(comparator);
        } else if (length != 1) {
            Object[] objArr = new Object[length];
            Object[] objArr2 = new Object[length];
            Arrays.sort(entryArr, 0, length, new Comparator() { // from class: com.google.android.libraries.navigation.internal.yc.fz
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Map.Entry entry = (Map.Entry) obj;
                    Map.Entry entry2 = (Map.Entry) obj2;
                    Objects.requireNonNull(entry);
                    Objects.requireNonNull(entry2);
                    return comparator.compare(entry.getKey(), entry2.getKey());
                }
            });
            Map.Entry entry = entryArr[0];
            Objects.requireNonNull(entry);
            Map.Entry entry2 = entry;
            Object key = entry2.getKey();
            objArr[0] = key;
            Object value = entry2.getValue();
            objArr2[0] = value;
            com.google.android.libraries.navigation.internal.yc.bo.a(objArr[0], value);
            while (i7 < length) {
                Map.Entry entry3 = entryArr[i7 - 1];
                Objects.requireNonNull(entry3);
                Map.Entry entry4 = entry3;
                Map.Entry entry5 = entryArr[i7];
                Objects.requireNonNull(entry5);
                Map.Entry entry6 = entry5;
                Object key2 = entry6.getKey();
                Object value2 = entry6.getValue();
                com.google.android.libraries.navigation.internal.yc.bo.a(key2, value2);
                objArr[i7] = key2;
                objArr2[i7] = value2;
                if (comparator.compare(key, key2) == 0) {
                    throw new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(entry4) + " and " + String.valueOf(entry6));
                }
                i7++;
                key = key2;
            }
            geVarA = new ge(new ly(er.k(objArr), comparator), er.k(objArr2));
            i8 = 0;
        } else {
            Map.Entry entry7 = entryArr[0];
            Objects.requireNonNull(entry7);
            Map.Entry entry8 = entry7;
            geVarA = ge.r(comparator, entry8.getKey(), entry8.getValue());
        }
        nj njVarListIterator = geVarA.entrySet().listIterator();
        ik ikVar = ik.UNKNOWN_STYLE;
        ev evVar3 = ev.LEGEND_STYLE_UNDEFINED;
        ev evVar4 = evVar3;
        while (njVarListIterator.hasNext()) {
            Map.Entry entry9 = (Map.Entry) njVarListIterator.next();
            Integer num = (Integer) entry9.getKey();
            int iIntValue = num.intValue();
            bg bgVar = (bg) entry9.getValue();
            e eVar6 = new e();
            eVar6.b(com.google.android.libraries.navigation.internal.ya.an.i(ikVar));
            eVar6.f21807a = evVar3;
            eVar6.f21808b = evVar4;
            bg bgVarA2 = eVar6.a();
            ngVar.c(ln.c(Integer.valueOf(i8), num), new com.google.android.libraries.navigation.internal.ya.ao(this.f21704d.b(bgVarA2, z6, z7), this.f21704d.a(bgVarA2)));
            if (bgVar.a().g()) {
                ikVar = (ik) bgVar.a().c();
            }
            ev evVarC = bgVar.c();
            if (evVarC != null) {
                evVar3 = evVarC;
            }
            ev evVarB = bgVar.b();
            if (evVarB != null) {
                evVar4 = evVarB;
            }
            i8 = iIntValue;
        }
        e eVar7 = new e();
        eVar7.b(com.google.android.libraries.navigation.internal.ya.an.i(ikVar));
        eVar7.f21807a = evVar3;
        eVar7.f21808b = evVar4;
        bg bgVarA3 = eVar7.a();
        ngVar.c(ln.c(Integer.valueOf(i8), Integer.MAX_VALUE), new com.google.android.libraries.navigation.internal.ya.ao(this.f21704d.b(bgVarA3, z6, z7), this.f21704d.a(bgVarA3)));
        return da.c(new jq((jr) ngVar.a())).d(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.cr.bc
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                Map.Entry entry10 = (Map.Entry) obj;
                return new aq((com.google.android.libraries.navigation.internal.nu.an) ((com.google.android.libraries.navigation.internal.ya.ao) entry10.getValue()).f39444a, (com.google.android.libraries.navigation.internal.nu.an) ((com.google.android.libraries.navigation.internal.ya.ao) entry10.getValue()).f39445b, ((Integer) ((ln) entry10.getKey()).e()).intValue());
            }
        }).e();
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cc
    public final void e(com.google.android.libraries.navigation.internal.nu.au auVar) {
        this.f21701a.a(auVar);
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cc
    public final List f(ax axVar, boolean z6, int i7) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        d(axVar, z6, arrayList, arrayList2, arrayList3, arrayList4);
        com.google.android.libraries.navigation.internal.ya.ar.l(!arrayList.isEmpty(), "At least one merged point must be provided.");
        arrayList.size();
        arrayList2.size();
        arrayList3.size();
        int i8 = axVar.f21678j;
        int[] iArrF = com.google.android.libraries.navigation.internal.za.i.f(arrayList2);
        int i9 = axVar.f21678j;
        int i10 = fd.f12009b;
        List listI = this.f21703c.i(arrayList, iArrF, arrayList3, arrayList4, 0, i9, i10, i10, cz.f11752a, axVar.f21679k, i7, ap.d(i7));
        Set setC = ap.c(listI);
        if (setC.isEmpty()) {
            return listI;
        }
        com.google.android.libraries.navigation.internal.ye.j.a aVar = com.google.android.libraries.navigation.internal.ye.j.f40274b;
        new ao(String.format("[b/110101804] ClientLines are transparent. Falling back on hardcoded route polyline styles. styleIds=%s", setC));
        ((com.google.android.libraries.navigation.internal.ye.h) aVar.F(128)).o();
        Collections.fill(arrayList3, this.f21702b.a(z6));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            this.f21703c.f29670c.c((com.google.android.libraries.navigation.internal.nu.p) it.next());
        }
        com.google.android.libraries.navigation.internal.nw.h hVar = this.f21703c;
        int[] iArrF2 = com.google.android.libraries.navigation.internal.za.i.f(arrayList2);
        int i11 = axVar.f21678j;
        float f7 = axVar.f21679k;
        int i12 = fd.f12009b;
        return hVar.i(arrayList, iArrF2, arrayList3, arrayList4, 0, i11, i12, i12, cz.f11752a, f7, i7, ap.d(i7));
    }
}
