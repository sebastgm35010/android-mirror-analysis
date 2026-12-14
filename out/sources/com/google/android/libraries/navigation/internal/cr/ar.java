package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.yc.lc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ar implements cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21665a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.cr.ar");

    protected double a(com.google.android.libraries.navigation.internal.yn.e eVar, com.google.android.libraries.navigation.internal.yn.e eVar2) {
        return eVar2.c(eVar).f40493a * 6367000.0d;
    }

    protected final List b(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add(0);
        com.google.android.libraries.navigation.internal.yn.e eVarE = com.google.android.libraries.navigation.internal.yn.e.e(((com.google.android.libraries.geo.mapcore.api.model.z) list.get(0)).p(), ((com.google.android.libraries.geo.mapcore.api.model.z) list.get(0)).r());
        int i7 = 1;
        double dA = 0.0d;
        while (i7 < list.size()) {
            com.google.android.libraries.navigation.internal.yn.e eVarE2 = com.google.android.libraries.navigation.internal.yn.e.e(((com.google.android.libraries.geo.mapcore.api.model.z) list.get(i7)).p(), ((com.google.android.libraries.geo.mapcore.api.model.z) list.get(i7)).r());
            dA += a(eVarE, eVarE2);
            arrayList.add(Integer.valueOf(Math.round((float) dA)));
            i7++;
            eVarE = eVarE2;
        }
        return arrayList;
    }

    protected abstract List c(ax axVar, boolean z6, boolean z7);

    protected final void d(ax axVar, boolean z6, List list, List list2, List list3, List list4) {
        List list5 = list3;
        List list6 = list4;
        List list7 = axVar.f21681m;
        List listB = b(list7);
        int i7 = 0;
        int i8 = 1;
        com.google.android.libraries.navigation.internal.ya.ar.k(list7.size() == listB.size());
        lc lcVar = lc.f40119a;
        Iterator it = listB.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                if (lcVar.compare(next, next2) > 0) {
                    ((com.google.android.libraries.navigation.internal.ye.h) f21665a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('{')).p("The polyline point offsets are not ordered.");
                    break;
                }
                next = next2;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c(axVar, axVar.f21674f, z6));
        lc lcVar2 = lc.f40119a;
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Object next3 = it2.next();
            while (it2.hasNext()) {
                Object next4 = it2.next();
                if (lcVar2.compare(next3, next4) >= 0) {
                    ((com.google.android.libraries.navigation.internal.ye.h) f21665a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('z')).p("The polyline style offsets are not strictly ordered.");
                    break;
                }
                next3 = next4;
            }
        }
        List list8 = axVar.f21681m;
        list.addAll(list8);
        LinkedList linkedList = new LinkedList(arrayList);
        aq aqVar = (aq) linkedList.poll();
        if (aqVar == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f21665a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('y')).p("There should be at least one offset/style pair for a road stretch polyline.");
        } else {
            list5.add(aqVar.f21662a);
            list6.add(aqVar.f21663b);
        }
        while (i8 < listB.size()) {
            int iIntValue = ((Integer) listB.get(i8)).intValue();
            aq aqVar2 = (aq) linkedList.peek();
            while (aqVar2 != null && aqVar2.f21664c <= iIntValue) {
                linkedList.poll();
                if (i8 != listB.size() - 1 || aqVar2.f21664c != iIntValue) {
                    list5.add(aqVar2.f21662a);
                    list6.add(aqVar2.f21663b);
                    list2.add(Integer.valueOf(i8 + i7));
                }
                if (aqVar2.f21664c != iIntValue) {
                    int i9 = i8 + i7;
                    int i10 = i8 - 1;
                    com.google.android.libraries.geo.mapcore.api.model.z zVar = (com.google.android.libraries.geo.mapcore.api.model.z) list8.get(i10);
                    com.google.android.libraries.geo.mapcore.api.model.z zVar2 = (com.google.android.libraries.geo.mapcore.api.model.z) list8.get(i8);
                    int i11 = aqVar2.f21664c;
                    double dIntValue = ((Integer) listB.get(i10)).intValue();
                    double dIntValue2 = ((Integer) listB.get(i8)).intValue();
                    double d7 = dIntValue2 - dIntValue;
                    Double dValueOf = Double.valueOf(dIntValue);
                    Double dValueOf2 = Double.valueOf(dIntValue2);
                    if (d7 <= 0.0d) {
                        throw new IllegalStateException(com.google.android.libraries.navigation.internal.ya.bq.a("Polyline point offsets are invalid: (A: %s, B: %s)", dValueOf, dValueOf2));
                    }
                    list.add(i9, zVar.B(zVar2, (float) ((((double) i11) - dIntValue) / d7)));
                    i7++;
                }
                aqVar2 = (aq) linkedList.peek();
                list8 = list8;
                iIntValue = iIntValue;
                list5 = list3;
                list6 = list4;
            }
            i8++;
            list8 = list8;
            list5 = list3;
            list6 = list4;
        }
    }
}
