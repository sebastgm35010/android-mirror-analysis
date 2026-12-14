package com.google.android.libraries.navigation.internal.xt;

/* JADX INFO: loaded from: classes4.dex */
public final class at {
    /* JADX WARN: Multi-variable type inference failed */
    public static t a(t tVar, au auVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(auVar);
        return j.d(tVar);
    }

    public static w b(String str, au auVar) {
        return c(str, auVar, y.f39401a, true);
    }

    public static w c(String str, au auVar, z zVar, boolean z6) {
        boolean z7;
        af afVarD;
        com.google.android.libraries.navigation.internal.ya.ar.q(auVar);
        ae aeVarA = j.a();
        af afVar = aeVarA.f39344b;
        if (afVar == u.f39393a) {
            afVar = null;
            j.e(aeVarA, null);
            z7 = true;
        } else {
            z7 = false;
        }
        if (afVar == null) {
            r rVar = new r(str, zVar, z6);
            boolean zG = j.g(rVar.f39390a);
            afVarD = rVar;
            if (zG) {
                afVarD = new s(s.f39392a, y.f39401a);
            } else if (z6) {
                j.i();
                afVarD = rVar;
            }
        } else {
            afVarD = afVar instanceof d ? ((d) afVar).d(str, zVar, z6) : afVar.h(str, zVar);
        }
        j.e(aeVarA, afVarD);
        return new w(afVarD, z7);
    }

    public static boolean d(au auVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(auVar);
        return j.h();
    }
}
