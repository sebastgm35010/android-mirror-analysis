package com.google.android.libraries.navigation.internal.qw;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f33917a = new ThreadLocal();

    public static e a() {
        e eVar = (e) f33917a.get();
        if (eVar == null) {
            return new e();
        }
        eVar.b(0);
        return eVar;
    }

    public static void b(e eVar) {
        eVar.c();
        f33917a.set(eVar);
    }
}
