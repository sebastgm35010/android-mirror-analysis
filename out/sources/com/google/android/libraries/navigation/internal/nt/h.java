package com.google.android.libraries.navigation.internal.nt;

import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.nu.an;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h {
    public static h e(com.google.android.libraries.navigation.internal.oc.g gVar, com.google.android.libraries.navigation.internal.nx.d dVar, com.google.android.libraries.navigation.internal.oc.f fVar) {
        return new g(dVar == null ? gVar.b(fVar) : gVar.c(dVar, fVar));
    }

    public static h f(an anVar) {
        return new e(anVar == null ? (dw) ed.f11866a.q() : anVar.d());
    }

    public abstract Cdo a(Object obj);

    public abstract dw b();

    public abstract Object d();
}
