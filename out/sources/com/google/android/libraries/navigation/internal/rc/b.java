package com.google.android.libraries.navigation.internal.rc;

import com.google.android.libraries.navigation.internal.acb.ad;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static a a() {
        g gVar = new g();
        gVar.c(ad.f11229a);
        gVar.f33970a = new i(null, null);
        gVar.b(m.OFF);
        return gVar;
    }

    public static b b(m mVar, com.google.android.libraries.navigation.internal.sn.h hVar, com.google.android.libraries.navigation.internal.sn.f fVar) {
        a aVarA = a();
        aVarA.b(mVar);
        g gVar = (g) aVarA;
        gVar.f33971b = hVar;
        gVar.f33972c = fVar;
        return aVarA.a();
    }

    public abstract m c();

    public abstract q d();

    public abstract com.google.android.libraries.navigation.internal.sn.f e();

    public abstract com.google.android.libraries.navigation.internal.sn.h f();

    public abstract ad g();
}
