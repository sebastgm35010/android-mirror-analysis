package com.google.android.libraries.navigation.internal.cs;

import android.content.res.Configuration;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.aco.cf;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class bg implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final br f21987a;

    public bg(br brVar) {
        this.f21987a = brVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.cs.bf
    public final er a(com.google.android.libraries.navigation.internal.nt.c cVar, Configuration configuration, com.google.android.libraries.navigation.internal.nx.d dVar, er erVar, er erVar2, boolean z6, boolean z7, boolean z8) {
        Cdo cdoA = cVar.a(((h) this.f21987a).a().f22005d.b());
        if (!cdoA.f15117b.G()) {
            cdoA.x();
        }
        dp dpVar = (dp) cdoA.f15117b;
        dp dpVar2 = dp.f11800a;
        dpVar.f11802b |= 1;
        dpVar.f11803c = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        dp dpVar3 = (dp) cdoA.v();
        em emVar = new em();
        if (!z6) {
            Cdo cdoA2 = cVar.a(dVar);
            if (!cdoA2.f15117b.G()) {
                cdoA2.x();
            }
            dp dpVar4 = (dp) cdoA2.f15117b;
            dpVar4.f11802b |= 32;
            dpVar4.f11808h = true;
            emVar.h((dp) cdoA2.v());
        }
        int size = erVar2.size();
        boolean z9 = false;
        for (int i7 = 0; i7 < size; i7++) {
            be beVar = (be) erVar2.get(i7);
            if ((beVar.c() == cf.POSITION_START && !com.google.android.libraries.navigation.internal.hp.s.b(configuration)) || (beVar.c() == cf.POSITION_END && com.google.android.libraries.navigation.internal.hp.s.b(configuration))) {
                com.google.android.libraries.navigation.internal.nx.d dVarB = beVar.b();
                com.google.android.libraries.navigation.internal.ya.ar.q(dVarB);
                emVar.i((dp) cVar.a(dVarB).v(), dpVar3);
                z9 = true;
            }
        }
        if (z9 && !z7 && z8) {
            emVar.h(dpVar3);
        }
        em emVar2 = new em();
        int i8 = 0;
        while (i8 < erVar.size()) {
            Cdo cdoA3 = cVar.a(dVar);
            boolean z10 = i8 != 0;
            if (!cdoA3.f15117b.G()) {
                cdoA3.x();
            }
            dp dpVar5 = (dp) cdoA3.f15117b;
            dpVar5.f11802b |= 32;
            dpVar5.f11808h = z10;
            String str = (String) erVar.get(i8);
            if (!cdoA3.f15117b.G()) {
                cdoA3.x();
            }
            dp dpVar6 = (dp) cdoA3.f15117b;
            str.getClass();
            dpVar6.f11802b |= 1;
            dpVar6.f11803c = str;
            emVar2.h((dp) cdoA3.v());
            i8++;
        }
        emVar.j(emVar2.g());
        int size2 = erVar2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            be beVar2 = (be) erVar2.get(i9);
            if ((beVar2.c() == cf.POSITION_START && com.google.android.libraries.navigation.internal.hp.s.b(configuration)) || (beVar2.c() == cf.POSITION_END && !com.google.android.libraries.navigation.internal.hp.s.b(configuration))) {
                com.google.android.libraries.navigation.internal.nx.d dVarB2 = beVar2.b();
                com.google.android.libraries.navigation.internal.ya.ar.q(dVarB2);
                emVar.i(dpVar3, (dp) cVar.a(dVarB2).v());
            }
        }
        return emVar.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.cs.bf
    public final er b(Configuration configuration, com.google.android.libraries.navigation.internal.nu.an anVar, er erVar, er erVar2, boolean z6, boolean z7, boolean z8) {
        Cdo cdo = (Cdo) dp.f11800a.q();
        if (!cdo.f15117b.G()) {
            cdo.x();
        }
        dp dpVar = (dp) cdo.f15117b;
        dpVar.f11802b |= 1;
        dpVar.f11803c = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        int iA = ((h) this.f21987a).a().f22005d.a().a();
        if (!cdo.f15117b.G()) {
            cdo.x();
        }
        dp dpVar2 = (dp) cdo.f15117b;
        dpVar2.f11802b |= 2;
        dpVar2.f11804d = iA;
        dp dpVar3 = (dp) cdo.v();
        em emVar = new em();
        if (!z6) {
            Cdo cdoB = anVar.b();
            if (!cdoB.f15117b.G()) {
                cdoB.x();
            }
            dp dpVar4 = (dp) cdoB.f15117b;
            dpVar4.f11802b |= 32;
            dpVar4.f11808h = true;
            emVar.h((dp) cdoB.v());
        }
        int size = erVar2.size();
        boolean z9 = false;
        for (int i7 = 0; i7 < size; i7++) {
            be beVar = (be) erVar2.get(i7);
            if ((beVar.c() == cf.POSITION_START && !com.google.android.libraries.navigation.internal.hp.s.b(configuration)) || (beVar.c() == cf.POSITION_END && com.google.android.libraries.navigation.internal.hp.s.b(configuration))) {
                Cdo cdo2 = (Cdo) dp.f11800a.q();
                com.google.android.libraries.navigation.internal.nu.an anVarA = beVar.a();
                com.google.android.libraries.navigation.internal.ya.ar.q(anVarA);
                int iA2 = anVarA.a();
                if (!cdo2.f15117b.G()) {
                    cdo2.x();
                }
                dp dpVar5 = (dp) cdo2.f15117b;
                dpVar5.f11802b |= 2;
                dpVar5.f11804d = iA2;
                emVar.i((dp) cdo2.v(), dpVar3);
                z9 = true;
            }
        }
        if (z9 && !z7 && z8) {
            emVar.h(dpVar3);
        }
        em emVar2 = new em();
        int i8 = 0;
        while (i8 < erVar.size()) {
            Cdo cdoB2 = anVar.b();
            boolean z10 = i8 != 0;
            if (!cdoB2.f15117b.G()) {
                cdoB2.x();
            }
            dp dpVar6 = (dp) cdoB2.f15117b;
            dpVar6.f11802b |= 32;
            dpVar6.f11808h = z10;
            String str = (String) erVar.get(i8);
            if (!cdoB2.f15117b.G()) {
                cdoB2.x();
            }
            dp dpVar7 = (dp) cdoB2.f15117b;
            str.getClass();
            dpVar7.f11802b |= 1;
            dpVar7.f11803c = str;
            emVar2.h((dp) cdoB2.v());
            i8++;
        }
        emVar.j(emVar2.g());
        int size2 = erVar2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            be beVar2 = (be) erVar2.get(i9);
            if ((beVar2.c() == cf.POSITION_START && com.google.android.libraries.navigation.internal.hp.s.b(configuration)) || (beVar2.c() == cf.POSITION_END && !com.google.android.libraries.navigation.internal.hp.s.b(configuration))) {
                Cdo cdo3 = (Cdo) dp.f11800a.q();
                com.google.android.libraries.navigation.internal.nu.an anVarA2 = beVar2.a();
                com.google.android.libraries.navigation.internal.ya.ar.q(anVarA2);
                int iA3 = anVarA2.a();
                if (!cdo3.f15117b.G()) {
                    cdo3.x();
                }
                dp dpVar8 = (dp) cdo3.f15117b;
                dpVar8.f11802b |= 2;
                dpVar8.f11804d = iA3;
                emVar.i(dpVar3, (dp) cdo3.v());
            }
        }
        return emVar.g();
    }
}
