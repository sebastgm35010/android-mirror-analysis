package com.google.android.libraries.navigation.internal.yg;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f40326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f40327b;

    static {
        Set setSingleton = Collections.singleton(com.google.android.libraries.navigation.internal.ye.o.f40275a);
        f40327b = setSingleton;
        f40326a = new ai(setSingleton);
    }

    public static String a(f fVar) {
        return l.b(fVar.k());
    }

    public static boolean b(f fVar, ae aeVar, Set set) {
        return (fVar.j() == null && aeVar.a() <= set.size() && set.containsAll(aeVar.c())) ? false : true;
    }

    public static void c(ae aeVar, u uVar, StringBuilder sb) {
        e eVar = new e(sb);
        aeVar.d(uVar, eVar);
        if (eVar.f40361c) {
            eVar.f40360b.append(eVar.f40359a);
        }
    }
}
