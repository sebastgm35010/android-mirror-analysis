package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.cz;
import com.google.android.libraries.navigation.internal.ace.fd;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes4.dex */
public final class bk extends ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.cy.ac f21705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nw.h f21706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bl f21707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f21708d;

    static {
        com.google.android.libraries.navigation.internal.cy.g gVar = new com.google.android.libraries.navigation.internal.cy.g();
        gVar.c("");
        gVar.e(0);
        gVar.d(0);
        gVar.b(com.google.android.libraries.navigation.internal.cy.m.UNKNOWN);
        f21705a = gVar.a();
    }

    public bk(bl blVar, j jVar, com.google.android.libraries.navigation.internal.nw.h hVar) {
        this.f21706b = hVar;
        this.f21707c = blVar;
        this.f21708d = jVar;
    }

    private final aq g(boolean z6, com.google.android.libraries.navigation.internal.cy.ac acVar, int i7) {
        return new aq(z6 ? this.f21707c.d(acVar) : this.f21707c.f(acVar), z6 ? this.f21707c.c(acVar) : this.f21707c.f(f21705a), i7);
    }

    @Override // com.google.android.libraries.navigation.internal.cr.ar
    protected final double a(com.google.android.libraries.navigation.internal.yn.e eVar, com.google.android.libraries.navigation.internal.yn.e eVar2) {
        return eVar.c(eVar2).f40493a * 6371010.0d;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.ar
    protected final List c(ax axVar, boolean z6, boolean z7) {
        ArrayList arrayList = new ArrayList();
        if (z7 && !z6) {
            bl blVar = this.f21707c;
            com.google.android.libraries.navigation.internal.cy.ac acVar = f21705a;
            arrayList.add(new aq(blVar.e(acVar), this.f21707c.e(acVar), 0));
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(axVar.f21677i);
        Collections.sort(arrayList2, Comparator.comparingInt(new ToIntFunction() { // from class: com.google.android.libraries.navigation.internal.cr.bj
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((com.google.android.libraries.navigation.internal.cy.ac) obj).b();
            }
        }));
        int size = arrayList2.size();
        int iB = 0;
        for (int i7 = 0; i7 < size; i7++) {
            com.google.android.libraries.navigation.internal.cy.ac acVar2 = (com.google.android.libraries.navigation.internal.cy.ac) arrayList2.get(i7);
            if (acVar2.b() >= iB) {
                if (acVar2.b() > iB) {
                    arrayList.add(g(z7, f21705a, iB));
                }
                arrayList.add(g(z7, acVar2, acVar2.b()));
                iB = acVar2.b() + acVar2.a();
            }
        }
        arrayList.add(g(z7, f21705a, iB));
        return arrayList;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cc
    public final void e(com.google.android.libraries.navigation.internal.nu.au auVar) {
        er erVarB = ((bp) this.f21707c).f21713a.b();
        int i7 = ((lr) erVarB).f40144c;
        for (int i8 = 0; i8 < i7; i8++) {
            auVar.k((com.google.android.libraries.navigation.internal.nu.an) erVarB.get(i8));
        }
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
        int i11 = cz.f11752a;
        List listI = this.f21706b.i(arrayList, iArrF, arrayList3, arrayList4, z6 ? 1 : 0, i9, i10, i10, i11, axVar.f21679k, i7, ap.d(i7));
        Set setC = ap.c(listI);
        if (setC.isEmpty()) {
            return listI;
        }
        com.google.android.libraries.navigation.internal.ye.j.a aVar = com.google.android.libraries.navigation.internal.ye.j.f40274b;
        new ao(String.format("[b/110101804] ClientLines are transparent. Falling back on hardcoded route polyline styles. styleIds=%s", setC));
        ((com.google.android.libraries.navigation.internal.ye.h) aVar.F(130)).o();
        Collections.fill(arrayList3, this.f21708d.a(z6));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            this.f21706b.f29670c.c((com.google.android.libraries.navigation.internal.nu.p) it.next());
        }
        com.google.android.libraries.navigation.internal.nw.h hVar = this.f21706b;
        int[] iArrF2 = com.google.android.libraries.navigation.internal.za.i.f(arrayList2);
        int i12 = axVar.f21678j;
        float f7 = axVar.f21679k;
        int i13 = fd.f12009b;
        return hVar.i(arrayList, iArrF2, arrayList3, arrayList4, z6 ? 1 : 0, i12, i13, i13, cz.f11752a, f7, i7, ap.d(i7));
    }
}
