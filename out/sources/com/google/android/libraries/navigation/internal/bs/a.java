package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f20878a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bs.a");

    public static void b(em emVar, com.google.android.libraries.navigation.internal.aco.i iVar, int i7, int i8) {
        g gVar = new g();
        gVar.d(iVar.f14130c);
        gVar.e(iVar.f14131d);
        gVar.b(i7 - iVar.f14130c);
        gVar.c(i8 - iVar.f14131d);
        emVar.h(gVar.a());
    }

    public abstract er a();
}
