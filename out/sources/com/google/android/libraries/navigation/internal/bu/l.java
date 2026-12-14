package com.google.android.libraries.navigation.internal.bu;

import com.google.android.libraries.navigation.internal.aco.ah;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.aco.fl;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.yc.ba;
import com.google.android.libraries.navigation.internal.yc.cw;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.hl;
import com.google.android.libraries.navigation.internal.yc.lc;
import com.google.android.libraries.navigation.internal.yc.lk;
import com.google.android.libraries.navigation.internal.yc.ma;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lk f21253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21254b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bu.l");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final lk f21255c = new ba(new aa() { // from class: com.google.android.libraries.navigation.internal.bu.h
        @Override // com.google.android.libraries.navigation.internal.ya.aa
        public final Object a(Object obj) {
            ej ejVarC = ((com.google.android.libraries.navigation.internal.bc.h) obj).c();
            return Double.valueOf((ejVarC.f13731c == 25 ? (fl) ejVarC.f13732d : fl.f13847a).f13852e);
        }
    }, lc.f40119a);

    static {
        hl hlVar = new hl(ej.a.INFORMATION, new ej.a[]{ej.a.WARNING, ej.a.ALERT, ej.a.CRITICAL});
        ev evVar = new ev(hlVar.size());
        Iterator<E> it = hlVar.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            evVar.e(it.next(), Integer.valueOf(i7));
            i7++;
        }
        f21253a = new cw(evVar.d());
        ev evVar2 = new ev();
        evVar2.e(com.google.android.libraries.navigation.internal.bc.i.DESCENDING_IMPORTANCE, new ma(f21255c));
        evVar2.e(com.google.android.libraries.navigation.internal.bc.i.DESCENDING_SEVERITY, new Comparator() { // from class: com.google.android.libraries.navigation.internal.bu.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                com.google.android.libraries.navigation.internal.bc.h hVar = (com.google.android.libraries.navigation.internal.bc.h) obj2;
                ma maVar = new ma(l.f21253a);
                ej.a aVarB = ej.a.b(((com.google.android.libraries.navigation.internal.bc.h) obj).c().f13734f);
                if (aVarB == null) {
                    aVarB = ej.a.INFORMATION;
                }
                ej.a aVarB2 = ej.a.b(hVar.c().f13734f);
                if (aVarB2 == null) {
                    aVarB2 = ej.a.INFORMATION;
                }
                return maVar.compare(aVarB, aVarB2);
            }
        });
        evVar2.d();
    }

    public static k a(ah ahVar) {
        c cVar = new c();
        fu fuVar = g.f21250a;
        cVar.f21240a = g.c(ahVar, fuVar, com.google.android.libraries.navigation.internal.acv.u.f14858a);
        cVar.f21241b = g.c(ahVar, fuVar, com.google.android.libraries.navigation.internal.acv.u.f14861d);
        return cVar.a();
    }

    public static k b(ah ahVar) {
        c cVar = new c();
        fu fuVar = g.f21251b;
        cVar.f21240a = g.c(ahVar, fuVar, com.google.android.libraries.navigation.internal.acv.u.f14862e);
        cVar.f21241b = g.c(ahVar, fuVar, com.google.android.libraries.navigation.internal.acv.u.f14863f);
        return cVar.a();
    }

    public static fu c(ej ejVar) {
        fs fsVar = new fs();
        for (String str : (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13832j) {
            try {
                fsVar.c(Long.valueOf(com.google.android.libraries.navigation.internal.za.p.b(str)));
            } catch (NumberFormatException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) f21254b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(92)).s("Non-numeric incident id %s", str);
            }
        }
        return fsVar.i();
    }

    public static String d(ej ejVar, boolean z6) {
        String strC;
        ah ahVar = ejVar.f13751w;
        if (ahVar == null) {
            ahVar = ah.f13348a;
        }
        return (!z6 || (strC = g.c(ahVar, g.f21250a, com.google.android.libraries.navigation.internal.acv.u.f14861d)) == null) ? g.c(ahVar, g.f21250a, com.google.android.libraries.navigation.internal.acv.u.f14858a) : strC;
    }

    public static String e(ej ejVar) {
        return s.b(ejVar.f13742n);
    }

    public static String f(ej ejVar) {
        return s.b(ejVar.f13744p);
    }

    public static List g(ej ejVar) {
        ArrayList arrayList = new ArrayList();
        if ((ejVar.f13730b & 65536) != 0) {
            ah ahVar = ejVar.f13750v;
            if (ahVar == null) {
                ahVar = ah.f13348a;
            }
            g.b(arrayList, ahVar);
        }
        if ((ejVar.f13730b & 131072) != 0) {
            ah ahVar2 = ejVar.f13751w;
            if (ahVar2 == null) {
                ahVar2 = ah.f13348a;
            }
            g.b(arrayList, ahVar2);
        }
        return arrayList;
    }
}
