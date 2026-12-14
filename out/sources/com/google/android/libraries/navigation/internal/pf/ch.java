package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ch {
    public static ch c(com.google.android.libraries.geo.mapcore.api.model.ak akVar) {
        return new m(null, akVar);
    }

    public static ch d(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        return e(com.google.android.libraries.navigation.internal.ps.c.a(zVar));
    }

    public static ch e(com.google.android.libraries.navigation.internal.ps.c cVar) {
        return new m(cVar, null);
    }

    public static ch f() {
        return new m(null, null);
    }

    public abstract com.google.android.libraries.geo.mapcore.api.model.ak a();

    public abstract com.google.android.libraries.navigation.internal.ps.c b();

    public final boolean g() {
        return a() != null;
    }

    public final boolean h() {
        return b() != null;
    }
}
