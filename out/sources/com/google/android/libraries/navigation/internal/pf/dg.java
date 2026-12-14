package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.yc.fu;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class dg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yb.b f31713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fu f31714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fu f31715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yb.b f31716d;

    public dg(fu fuVar, fu fuVar2) {
        this.f31714b = fuVar;
        this.f31715c = fuVar2;
        com.google.android.libraries.navigation.internal.yb.h hVar = new com.google.android.libraries.navigation.internal.yb.h();
        hVar.f(5000L);
        hVar.b().c(new dd(this));
        com.google.android.libraries.navigation.internal.yb.h hVar2 = new com.google.android.libraries.navigation.internal.yb.h();
        hVar2.f(5000L);
        hVar2.b().c(new de(this));
        com.google.android.libraries.navigation.internal.yb.h hVar3 = new com.google.android.libraries.navigation.internal.yb.h();
        hVar3.f(250L);
        this.f31716d = hVar3.b().a();
        com.google.android.libraries.navigation.internal.yb.h hVar4 = new com.google.android.libraries.navigation.internal.yb.h();
        hVar4.f(250L);
        this.f31713a = hVar4.b().a();
    }

    public final df a(final com.google.android.libraries.navigation.internal.ace.ed edVar) throws ExecutionException {
        com.google.android.libraries.navigation.internal.ace.dt dtVar = edVar.f11869c;
        if (dtVar == null) {
            dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        }
        final com.google.android.libraries.navigation.internal.ya.an anVarA = di.a(dtVar.f11818c, this.f31715c);
        if (!anVarA.g()) {
            com.google.android.libraries.navigation.internal.ace.dt dtVar2 = edVar.f11870d;
            if (dtVar2 == null) {
                dtVar2 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
            }
            anVarA = di.a(dtVar2.f11818c, this.f31715c);
        }
        String str = (String) this.f31716d.b(edVar, new Callable() { // from class: com.google.android.libraries.navigation.internal.pf.dc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return di.c(edVar, anVarA);
            }
        });
        if (di.d(com.google.android.libraries.navigation.internal.qk.a.a(edVar), this.f31715c)) {
            return new df();
        }
        if (anVarA.g()) {
            return df.a(anVarA, str);
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.ac);
        edVar.h(bhVarS);
        Object objK = edVar.A.k(bhVarS.f15126d);
        Iterator it = ((com.google.android.libraries.navigation.internal.ace.s) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f12474b.iterator();
        while (it.hasNext()) {
            if (this.f31714b.contains(Integer.valueOf(((com.google.android.libraries.navigation.internal.ace.am) it.next()).f11483c))) {
                return new df();
            }
        }
        return null;
    }
}
