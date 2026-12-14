package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.ace.gm;
import com.google.android.libraries.navigation.internal.afc.ia;
import com.google.android.libraries.navigation.internal.afc.iq;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class ci implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ia f31622a;

    public ci(List list, com.google.android.libraries.navigation.internal.ya.as asVar) {
        this.f31622a = new iq(list.size());
        com.google.android.libraries.navigation.internal.afb.bu buVar = new com.google.android.libraries.navigation.internal.afb.bu();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ej ejVar = (ej) it.next();
            if (asVar.a(ejVar)) {
                long jE = ejVar.e();
                if (!buVar.d(jE) || buVar.s(jE) < ejVar.n().f11875i) {
                    buVar.a(jE, ejVar.n().f11875i);
                }
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ej ejVar2 = (ej) it2.next();
            int iS = ejVar2.n().f11875i;
            if (ejVar2.z() && buVar.d(ejVar2.e())) {
                iS = buVar.s(ejVar2.e());
            }
            this.f31622a.a(ejVar2, iS);
        }
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int iN;
        int iN2;
        int iN3;
        int iN4;
        ej ejVar = (ej) obj;
        ej ejVar2 = (ej) obj2;
        com.google.android.libraries.navigation.internal.yc.cg cgVarE = com.google.android.libraries.navigation.internal.yc.cg.f39791b.g(ejVar.am(), ejVar2.am()).g(ejVar.ak(), ejVar2.ak()).g(ejVar.al(), ejVar2.al()).c(this.f31622a.o(ejVar), this.f31622a.o(ejVar2)).g(ejVar.z(), ejVar2.z()).c(ejVar.n().f11881o, ejVar2.n().f11881o).e(ejVar.f(), ejVar2.f());
        com.google.android.libraries.navigation.internal.ace.d dVar = ejVar.n().f11871e;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.ace.d.f11756a;
        }
        if (dVar.G()) {
            iN = dVar.n();
        } else {
            int iN5 = dVar.ak;
            if (iN5 == 0) {
                iN5 = dVar.n();
                dVar.ak = iN5;
            }
            iN = iN5;
        }
        com.google.android.libraries.navigation.internal.ace.d dVar2 = ejVar2.n().f11871e;
        if (dVar2 == null) {
            dVar2 = com.google.android.libraries.navigation.internal.ace.d.f11756a;
        }
        if (dVar2.G()) {
            iN2 = dVar2.n();
        } else {
            int iN6 = dVar2.ak;
            if (iN6 == 0) {
                iN6 = dVar2.n();
                dVar2.ak = iN6;
            }
            iN2 = iN6;
        }
        com.google.android.libraries.navigation.internal.yc.cg cgVarC = cgVarE.c(iN, iN2);
        gm gmVar = ejVar.n().f11872f;
        if (gmVar == null) {
            gmVar = gm.f12156a;
        }
        if (gmVar.G()) {
            iN3 = gmVar.n();
        } else {
            int iN7 = gmVar.ak;
            if (iN7 == 0) {
                iN7 = gmVar.n();
                gmVar.ak = iN7;
            }
            iN3 = iN7;
        }
        gm gmVar2 = ejVar2.n().f11872f;
        if (gmVar2 == null) {
            gmVar2 = gm.f12156a;
        }
        if (gmVar2.G()) {
            iN4 = gmVar2.n();
        } else {
            int iN8 = gmVar2.ak;
            if (iN8 == 0) {
                iN8 = gmVar2.n();
                gmVar2.ak = iN8;
            }
            iN4 = iN8;
        }
        return cgVarC.c(iN3, iN4).g(ejVar.A(), ejVar2.A()).c(ejVar.hashCode(), ejVar2.hashCode()).a();
    }
}
