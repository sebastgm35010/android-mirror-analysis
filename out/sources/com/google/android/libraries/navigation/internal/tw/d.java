package com.google.android.libraries.navigation.internal.tw;

import com.google.android.libraries.navigation.internal.bs.bo;
import com.google.android.libraries.navigation.internal.yc.em;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class d {
    public static Collection a(Collection collection, Set set) {
        if (collection.isEmpty()) {
            return collection;
        }
        HashSet hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            bo boVar = (bo) it.next();
            String strD = boVar.d();
            if (strD != null && boVar.c() != null) {
                hashSet.add(strD);
            }
        }
        em emVar = new em();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            bo boVar2 = (bo) it2.next();
            String strD2 = boVar2.d();
            if (strD2 != null) {
                String strC = boVar2.c();
                if (strC != null || !hashSet.contains(strD2)) {
                    if (strC != null) {
                        strD2 = strD2.concat(strC);
                    }
                    if (set.add(strD2)) {
                    }
                }
            }
            String strE = boVar2.e();
            if (strE != null && set.add(strE)) {
                emVar.h(boVar2);
            }
        }
        return emVar.g();
    }
}
