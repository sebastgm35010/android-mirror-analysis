package com.google.android.libraries.navigation.internal.oc;

import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.acj.al;
import com.google.android.libraries.navigation.internal.acj.am;
import com.google.android.libraries.navigation.internal.acj.o;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.ya.as;
import com.google.android.libraries.navigation.internal.yc.fu;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j {
    public static j c(am amVar) {
        as asVar;
        int iA = al.a(amVar.f12960b);
        int i7 = iA - 1;
        if (iA == 0) {
            throw null;
        }
        if (i7 != 4) {
            asVar = new as() { // from class: com.google.android.libraries.navigation.internal.oc.i
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    return false;
                }
            };
        } else {
            final fu fuVarN = fu.n((amVar.f12960b == 5 ? (o) amVar.f12961c : o.f13010a).f13012b);
            asVar = new as() { // from class: com.google.android.libraries.navigation.internal.oc.h
                @Override // com.google.android.libraries.navigation.internal.ya.as
                public final boolean a(Object obj) {
                    return j.d(fuVarN, (ed) obj);
                }
            };
        }
        return new c(asVar, amVar);
    }

    static /* synthetic */ boolean d(fu fuVar, ed edVar) {
        bh bhVarS = bi.s(com.google.android.libraries.navigation.internal.ace.bh.J);
        edVar.h(bhVarS);
        Object objK = edVar.A.k(bhVarS.f15126d);
        long j7 = ((com.google.android.libraries.navigation.internal.aea.b) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f16019c;
        return j7 != 0 && fuVar.contains(Long.valueOf(j7));
    }

    public abstract as a();

    public abstract am b();
}
