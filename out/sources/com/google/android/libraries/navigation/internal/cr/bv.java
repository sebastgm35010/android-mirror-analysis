package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.fe;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aco.im;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bv {
    public static er a(com.google.android.libraries.navigation.internal.bs.bd bdVar) {
        ig igVar = bdVar.f20991s;
        if (igVar == null) {
            int i7 = er.f39868d;
            return lr.f40142a;
        }
        im imVar = igVar.f14160i;
        if (imVar == null) {
            imVar = im.f14181a;
        }
        return er.o(imVar.f14183b);
    }

    public static er b(List list) {
        em emVar = new em();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ej ejVar = (ej) it.next();
            int i7 = ejVar.f13731c;
            fe feVar = (i7 == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13833k;
            if (feVar == null) {
                feVar = fe.f13816a;
            }
            if (feVar.f13819c == 4) {
                fe feVar2 = (i7 == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13833k;
                if (feVar2 == null) {
                    feVar2 = fe.f13816a;
                }
                emVar.h(feVar2);
            }
        }
        return emVar.g();
    }
}
