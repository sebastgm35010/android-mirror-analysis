package com.google.android.libraries.navigation.internal.tw;

import com.google.android.libraries.navigation.internal.ye.j;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f36943a = j.e("com.google.android.libraries.navigation.internal.tw.b");

    public static int a(com.google.android.libraries.navigation.internal.sn.h hVar) {
        if (hVar.f()) {
            return (hVar.f35855c || !hVar.f35869e) ? com.google.android.libraries.navigation.internal.ef.h.f23857l : com.google.android.libraries.navigation.internal.ef.h.f23847b;
        }
        if (c(hVar)) {
            return com.google.android.libraries.navigation.internal.ed.d.f23736b;
        }
        if (hVar.f35871g) {
            return com.google.android.libraries.navigation.internal.ef.h.f23857l;
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f36943a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1856)).p("Calling getMessageId() when there is no message to display");
        return -1;
    }

    public static boolean b(com.google.android.libraries.navigation.internal.sn.h hVar) {
        return hVar.f35871g || hVar.f() || c(hVar);
    }

    private static boolean c(com.google.android.libraries.navigation.internal.sn.h hVar) {
        if (hVar.f35856d || !hVar.c().f34054b.f20981i) {
            return (hVar.f35872h || hVar.c().f34055c != null || hVar.f35870f) ? false : true;
        }
        return true;
    }
}
