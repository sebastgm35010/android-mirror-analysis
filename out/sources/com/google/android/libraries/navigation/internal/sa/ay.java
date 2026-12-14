package com.google.android.libraries.navigation.internal.sa;

import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.ev;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.yc.ez;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public final class ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f34984a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.as f34985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ez f34986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.bs.bd f34987d;

    public ay(com.google.android.libraries.navigation.internal.ya.as asVar, ez ezVar) {
        this.f34985b = asVar;
        this.f34986c = ezVar;
    }

    public final ej a(com.google.android.libraries.navigation.internal.re.e eVar) {
        com.google.android.libraries.navigation.internal.bs.bd bdVar = this.f34987d;
        if (bdVar == null || !bdVar.equals(eVar.f34025d)) {
            b(eVar);
        }
        if (!this.f34984a.isEmpty()) {
            int iT = eVar.f34025d.t(eVar.a());
            ListIterator listIterator = this.f34984a.listIterator();
            while (listIterator.hasNext()) {
                ej ejVar = (ej) listIterator.next();
                dm dmVarB = dm.b(ejVar.f13749u);
                if (dmVarB == null) {
                    dmVarB = dm.INCIDENT_OTHER;
                }
                com.google.android.libraries.navigation.internal.bs.bd bdVar2 = eVar.f34025d;
                ev evVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13831i;
                if (evVar == null) {
                    evVar = ev.f13791a;
                }
                int iT2 = iT - bdVar2.t(evVar.f13794c);
                if (this.f34986c.containsKey(dmVarB) && iT2 <= ((Integer) this.f34986c.get(dmVarB)).intValue()) {
                    listIterator.remove();
                    if (iT2 > 0) {
                        return ejVar;
                    }
                }
            }
        }
        return null;
    }

    public final void b(com.google.android.libraries.navigation.internal.re.e eVar) {
        this.f34984a.clear();
        com.google.android.libraries.navigation.internal.bs.bd bdVar = eVar.f34025d;
        this.f34987d = bdVar;
        ig igVar = bdVar.f20991s;
        if (igVar == null) {
            return;
        }
        double dA = eVar.a();
        for (ej ejVar : igVar.f14157f) {
            ev evVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13831i;
            if (evVar == null) {
                evVar = ev.f13791a;
            }
            if (evVar.f13794c > dA && this.f34985b.a(ejVar)) {
                this.f34984a.add(ejVar);
            }
        }
    }
}
