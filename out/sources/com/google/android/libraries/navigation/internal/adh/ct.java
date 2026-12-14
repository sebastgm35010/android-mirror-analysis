package com.google.android.libraries.navigation.internal.adh;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ct {
    public static final Map a(Object obj) {
        return (cs) obj;
    }

    public static final cq b(Object obj) {
        return ((cr) obj).f15183a;
    }

    public static final Map c(Object obj) {
        return (cs) obj;
    }

    public static final int d(int i7, Object obj, Object obj2) {
        cs csVar = (cs) obj;
        cr crVar = (cr) obj2;
        int iU = 0;
        if (!csVar.isEmpty()) {
            for (Map.Entry entry : csVar.entrySet()) {
                iU += ai.U(i7) + ai.K(cr.a(crVar.f15183a, entry.getKey(), entry.getValue()));
            }
        }
        return iU;
    }

    public static final boolean e(Object obj) {
        return !((cs) obj).f15185b;
    }

    public static final Object f(Object obj, Object obj2) {
        cs csVarA = (cs) obj;
        cs csVar = (cs) obj2;
        if (!csVar.isEmpty()) {
            if (!csVarA.f15185b) {
                csVarA = csVarA.a();
            }
            csVarA.b();
            if (!csVar.isEmpty()) {
                csVarA.putAll(csVar);
            }
        }
        return csVarA;
    }

    public static final Object g() {
        return cs.f15184a.a();
    }

    public static final void h(Object obj) {
        ((cs) obj).c();
    }
}
