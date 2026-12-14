package com.google.android.libraries.navigation.internal.yg;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t f40379a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s f40380b = new w();

    public static u a(Set set) {
        q qVar = new q(f40379a);
        qVar.f40374f = f40380b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.ye.ac acVar = (com.google.android.libraries.navigation.internal.ye.ac) it.next();
            com.google.android.libraries.navigation.internal.ym.b.c(acVar, "key");
            if (acVar.f40245b) {
                s sVar = q.f40370b;
                com.google.android.libraries.navigation.internal.ym.b.c(acVar, "key");
                com.google.android.libraries.navigation.internal.ym.b.a(acVar.f40245b, "key must be repeating");
                qVar.f40371c.remove(acVar);
                qVar.f40372d.put(acVar, sVar);
            } else {
                t tVar = q.f40369a;
                com.google.android.libraries.navigation.internal.ym.b.c(acVar, "key");
                qVar.f40372d.remove(acVar);
                qVar.f40371c.put(acVar, tVar);
            }
        }
        return new r(qVar);
    }
}
