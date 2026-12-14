package com.google.android.libraries.navigation.internal.oo;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.ps.bx;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static Set a(d dVar, Set set, z zVar) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            bx bxVarC = dVar.c((bx) it.next(), zVar);
            if (bxVarC != null) {
                linkedHashSet.add(bxVarC);
            }
        }
        return linkedHashSet;
    }
}
