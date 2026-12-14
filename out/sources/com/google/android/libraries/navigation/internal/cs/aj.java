package com.google.android.libraries.navigation.internal.cs;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;

/* JADX INFO: loaded from: classes4.dex */
public class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bs.bn f21914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ny.h f21915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f21916c;

    protected aj(com.google.android.libraries.navigation.internal.bs.bd bdVar, com.google.android.libraries.navigation.internal.bs.bn bnVar, String str, com.google.android.libraries.navigation.internal.ny.h hVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(bdVar);
        com.google.android.libraries.navigation.internal.ya.ar.q(bnVar);
        this.f21914a = bnVar;
        this.f21916c = str;
        this.f21915b = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(com.google.android.libraries.navigation.internal.nt.c cVar, Object obj, Object obj2, Object obj3, Object obj4) {
        Cdo cdoA = cVar.a(obj4);
        if (!cdoA.f15117b.G()) {
            cdoA.x();
        }
        dp dpVar = (dp) cdoA.f15117b;
        dp dpVar2 = dp.f11800a;
        dpVar.f11802b |= 1;
        dpVar.f11803c = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        dp dpVar3 = (dp) cdoA.v();
        dq dqVarB = cVar.b(obj);
        boolean z6 = !com.google.android.libraries.navigation.internal.ya.aq.c(this.f21916c);
        if (obj3 != null) {
            if (!z6) {
                dqVarB.e(dpVar3);
            }
            dqVarB.e((dp) cVar.a(obj3).v());
            dqVarB.e(dpVar3);
        }
        if (z6) {
            com.google.android.libraries.navigation.internal.ya.ar.q(this.f21916c);
            Cdo cdoA2 = cVar.a(obj2);
            String str = this.f21916c;
            if (!cdoA2.f15117b.G()) {
                cdoA2.x();
            }
            dp dpVar4 = (dp) cdoA2.f15117b;
            str.getClass();
            dpVar4.f11802b |= 1;
            dpVar4.f11803c = str;
            dqVarB.d(cdoA2);
        }
        dw dwVarC = cVar.c();
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        ed edVar = (ed) dwVarC.f15117b;
        dt dtVar = (dt) dqVarB.v();
        ed edVar2 = ed.f11866a;
        dtVar.getClass();
        edVar.f11869c = dtVar;
        edVar.f11868b |= 1;
        com.google.android.libraries.navigation.internal.ace.c cVar2 = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
        com.google.android.libraries.navigation.internal.ace.f fVarA = com.google.android.libraries.navigation.internal.nw.k.a(this.f21914a.f21035c);
        if (!cVar2.f15117b.G()) {
            cVar2.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar2.f15117b;
        fVarA.getClass();
        dVar.f11759c = fVarA;
        dVar.f11758b |= 1;
        com.google.android.libraries.navigation.internal.ace.b bVar = (com.google.android.libraries.navigation.internal.ace.b) at.f21954e.get(0);
        if (!cVar2.f15117b.G()) {
            cVar2.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar2.f15117b;
        dVar2.f11760d = bVar.f11546j;
        dVar2.f11758b |= 2;
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        ed edVar3 = (ed) dwVarC.f15117b;
        com.google.android.libraries.navigation.internal.ace.d dVar3 = (com.google.android.libraries.navigation.internal.ace.d) cVar2.v();
        dVar3.getClass();
        edVar3.f11871e = dVar3;
        edVar3.f11868b |= 8;
        return true;
    }
}
