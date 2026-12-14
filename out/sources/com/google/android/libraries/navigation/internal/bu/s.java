package com.google.android.libraries.navigation.internal.bu;

import com.google.android.libraries.navigation.internal.aco.ae;
import com.google.android.libraries.navigation.internal.aco.ai;
import com.google.android.libraries.navigation.internal.aco.aj;
import com.google.android.libraries.navigation.internal.aco.gi;
import com.google.android.libraries.navigation.internal.aco.gk;
import com.google.android.libraries.navigation.internal.aco.gl;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ya.af;
import com.google.android.libraries.navigation.internal.ya.ah;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.da;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class s {
    public static gl a(String str) {
        r rVar = new r();
        ai aiVar = rVar.f21276b;
        if (!aiVar.f15117b.G()) {
            aiVar.x();
        }
        aj ajVar = (aj) aiVar.f15117b;
        aj ajVar2 = aj.f13356a;
        ajVar.f13358b |= 1;
        ajVar.f13359c = str;
        gi giVar = rVar.f21275a;
        ai aiVar2 = rVar.f21276b;
        if (!giVar.f15117b.G()) {
            giVar.x();
        }
        gl glVar = (gl) giVar.f15117b;
        aj ajVar3 = (aj) aiVar2.v();
        gl glVar2 = gl.f13977a;
        ajVar3.getClass();
        glVar.f13981d = ajVar3;
        glVar.f13979b |= 2;
        return (gl) giVar.v();
    }

    public static String b(Iterable iterable) {
        ah ahVarE = ah.e(' ');
        return new af(ahVarE, ahVarE).f(da.c(iterable).d(new aa() { // from class: com.google.android.libraries.navigation.internal.bu.q
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                gl glVar = (gl) obj;
                ar.q(glVar);
                aj ajVar = glVar.f13981d;
                if (ajVar == null) {
                    ajVar = aj.f13356a;
                }
                return aq.a(ajVar.f13359c.trim());
            }
        }));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002f  */
    public static String c(Iterable iterable) {
        com.google.android.libraries.navigation.internal.aco.ah ahVar;
        Iterator it = iterable.iterator();
        String str = null;
        while (it.hasNext()) {
            gl glVar = (gl) it.next();
            if ((glVar.f13979b & 1) == 0) {
                ahVar = null;
            } else {
                int iA = gk.a(glVar.f13980c);
                if (iA == 0) {
                    iA = gk.f13951a;
                }
                if ((iA == gk.f13952b || iA == gk.f13956f || iA == gk.f13957g) && (glVar.f13979b & 4) != 0) {
                    ahVar = glVar.f13982e;
                    if (ahVar == null) {
                        ahVar = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
                    }
                    int iA2 = ae.a(ahVar.f13351c);
                    if (iA2 == 0) {
                        iA2 = ae.f13336a;
                    }
                    if (iA2 != ae.f13338c) {
                        ahVar = null;
                    }
                } else {
                    ahVar = null;
                }
            }
            String str2 = (ahVar == null || (ahVar.f13350b & 2) == 0) ? null : ahVar.f13352d;
            if (str2 != null) {
                str = str2;
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    public static String d(Iterable iterable) {
        String str;
        Iterator it = iterable.iterator();
        String str2 = null;
        while (it.hasNext()) {
            gl glVar = (gl) it.next();
            int iA = gk.a(glVar.f13980c);
            if (iA == 0) {
                iA = gk.f13951a;
            }
            if (iA != gk.f13957g) {
                str = null;
            } else {
                com.google.android.libraries.navigation.internal.aco.ah ahVar = glVar.f13982e;
                if (ahVar == null) {
                    ahVar = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
                }
                int iA2 = ae.a(ahVar.f13351c);
                if (iA2 == 0) {
                    iA2 = ae.f13336a;
                }
                if (iA2 != ae.f13338c) {
                    str = null;
                } else {
                    com.google.android.libraries.navigation.internal.aco.ah ahVar2 = glVar.f13982e;
                    if (((ahVar2 == null ? com.google.android.libraries.navigation.internal.aco.ah.f13348a : ahVar2).f13350b & 4) != 0) {
                        if (ahVar2 == null) {
                            ahVar2 = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
                        }
                        str = ahVar2.f13354f;
                    } else {
                        str = null;
                    }
                }
            }
            if (str != null) {
                str2 = str;
            }
        }
        return str2;
    }
}
