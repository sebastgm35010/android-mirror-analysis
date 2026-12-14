package com.google.android.libraries.navigation.internal.xt;

import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: classes4.dex */
final class y extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final z f39401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final z f39402b;

    static {
        z zVarB = new y(null, new SimpleArrayMap(0)).b();
        f39401a = zVarB;
        y yVar = new y(zVarB, new SimpleArrayMap());
        x xVar = z.f39403c;
        Boolean bool = Boolean.TRUE;
        com.google.android.libraries.navigation.internal.ya.ar.l(!yVar.f39406e, "Can't mutate after handing to trace");
        com.google.android.libraries.navigation.internal.ya.ar.l(!yVar.c(xVar), "Key already present");
        yVar.f39405d.put(xVar, bool);
        f39402b = yVar.b();
    }

    public y(z zVar, SimpleArrayMap simpleArrayMap) {
        super(zVar, simpleArrayMap);
    }
}
