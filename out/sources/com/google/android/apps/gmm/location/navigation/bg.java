package com.google.android.apps.gmm.location.navigation;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes3.dex */
public final class bg {
    /* JADX WARN: Code duplicated, block: B:107:0x0273 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[SYNTHETIC] */
    public static void a(com.google.android.libraries.navigation.internal.di.n nVar, boolean z6, com.google.android.libraries.navigation.internal.acv.al alVar, com.google.android.libraries.navigation.internal.abt.ax axVar) {
        com.google.android.libraries.navigation.internal.nk.d dVar;
        Throwable th;
        double d7;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LocationPipeline.addObservations()");
        try {
            long jA = nVar.a();
            if (z6 && nVar.n() && nVar.j()) {
                if (nVar.o()) {
                    try {
                        d7 = nVar.f22687j;
                    } catch (Throwable th2) {
                        th = th2;
                        dVar = dVarB;
                        if (dVar != null) {
                            throw th;
                        }
                        try {
                            Trace.endSection();
                            throw th;
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                            throw th;
                        }
                    }
                } else {
                    d7 = (((double) nVar.f22681d) * 0.125d) + 1.9d;
                }
                double dMin = nVar.k() ? nVar.f22685h : Math.min(Math.abs(Math.toDegrees(d7 / ((double) nVar.f22686i))), 2000.0d);
                com.google.android.libraries.navigation.internal.abt.av avVar = (com.google.android.libraries.navigation.internal.abt.av) com.google.android.libraries.navigation.internal.abt.aw.f10946a.q();
                if (!avVar.f15117b.G()) {
                    avVar.x();
                }
                com.google.android.libraries.navigation.internal.abt.aw awVar = (com.google.android.libraries.navigation.internal.abt.aw) avVar.f15117b;
                awVar.f10948b |= 1;
                awVar.f10951e = jA;
                com.google.android.libraries.navigation.internal.abt.by byVar = (com.google.android.libraries.navigation.internal.abt.by) com.google.android.libraries.navigation.internal.abt.bz.f11045a.q();
                double d8 = nVar.f22686i;
                if (!byVar.f15117b.G()) {
                    byVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar = byVar.f15117b;
                com.google.android.libraries.navigation.internal.abt.bz bzVar = (com.google.android.libraries.navigation.internal.abt.bz) biVar;
                dVar = dVarB;
                try {
                    bzVar.f11047b |= 1;
                    bzVar.f11048c = d8;
                    if (!biVar.G()) {
                        byVar.x();
                    }
                    com.google.android.libraries.navigation.internal.adh.bi biVar2 = byVar.f15117b;
                    com.google.android.libraries.navigation.internal.abt.bz bzVar2 = (com.google.android.libraries.navigation.internal.abt.bz) biVar2;
                    bzVar2.f11047b |= 2;
                    bzVar2.f11049d = d7;
                    double d9 = nVar.f22684g;
                    if (!biVar2.G()) {
                        byVar.x();
                    }
                    com.google.android.libraries.navigation.internal.adh.bi biVar3 = byVar.f15117b;
                    com.google.android.libraries.navigation.internal.abt.bz bzVar3 = (com.google.android.libraries.navigation.internal.abt.bz) biVar3;
                    bzVar3.f11047b |= 4;
                    bzVar3.f11050e = d9;
                    if (!biVar3.G()) {
                        byVar.x();
                    }
                    com.google.android.libraries.navigation.internal.abt.bz bzVar4 = (com.google.android.libraries.navigation.internal.abt.bz) byVar.f15117b;
                    bzVar4.f11047b |= 8;
                    bzVar4.f11051f = dMin;
                    if (!avVar.f15117b.G()) {
                        avVar.x();
                    }
                    com.google.android.libraries.navigation.internal.abt.aw awVar2 = (com.google.android.libraries.navigation.internal.abt.aw) avVar.f15117b;
                    com.google.android.libraries.navigation.internal.abt.bz bzVar5 = (com.google.android.libraries.navigation.internal.abt.bz) byVar.v();
                    bzVar5.getClass();
                    awVar2.f10950d = bzVar5;
                    awVar2.f10949c = 3;
                    axVar.c(avVar);
                } catch (Throwable th4) {
                    th = th4;
                    th = th;
                    if (dVar != null) {
                        throw th;
                    }
                    Trace.endSection();
                    throw th;
                }
            } else {
                dVar = dVarB;
            }
            com.google.android.libraries.navigation.internal.pb.d dVar2 = nVar.f22695r;
            if (dVar2 != null && com.google.android.libraries.navigation.internal.pb.e.a(alVar)) {
                com.google.android.libraries.navigation.internal.abt.av avVar2 = (com.google.android.libraries.navigation.internal.abt.av) com.google.android.libraries.navigation.internal.abt.aw.f10946a.q();
                if (!avVar2.f15117b.G()) {
                    avVar2.x();
                }
                com.google.android.libraries.navigation.internal.abt.aw awVar3 = (com.google.android.libraries.navigation.internal.abt.aw) avVar2.f15117b;
                awVar3.f10948b |= 1;
                awVar3.f10951e = jA;
                com.google.android.libraries.navigation.internal.abt.aa aaVar = (com.google.android.libraries.navigation.internal.abt.aa) com.google.android.libraries.navigation.internal.abt.ab.f10837a.q();
                long j7 = dVar2.f31051b.f3756c;
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.abt.ab abVar = (com.google.android.libraries.navigation.internal.abt.ab) aaVar.f15117b;
                abVar.f10839b |= 1;
                abVar.f10840c = j7;
                double d10 = true != com.google.android.libraries.navigation.internal.ya.am.a(nVar.f22678a, "geoa") ? 0.9900000095367432d : 0.9998999834060669d;
                if (!aaVar.f15117b.G()) {
                    aaVar.x();
                }
                com.google.android.libraries.navigation.internal.abt.ab abVar2 = (com.google.android.libraries.navigation.internal.abt.ab) aaVar.f15117b;
                abVar2.f10839b |= 2;
                abVar2.f10841d = d10;
                if (!avVar2.f15117b.G()) {
                    avVar2.x();
                }
                com.google.android.libraries.navigation.internal.abt.aw awVar4 = (com.google.android.libraries.navigation.internal.abt.aw) avVar2.f15117b;
                com.google.android.libraries.navigation.internal.abt.ab abVar3 = (com.google.android.libraries.navigation.internal.abt.ab) aaVar.v();
                abVar3.getClass();
                awVar4.f10950d = abVar3;
                awVar4.f10949c = 11;
                axVar.c(avVar2);
            }
            com.google.android.libraries.navigation.internal.abt.av avVar3 = (com.google.android.libraries.navigation.internal.abt.av) com.google.android.libraries.navigation.internal.abt.aw.f10946a.q();
            if (!avVar3.f15117b.G()) {
                avVar3.x();
            }
            com.google.android.libraries.navigation.internal.abt.aw awVar5 = (com.google.android.libraries.navigation.internal.abt.aw) avVar3.f15117b;
            awVar5.f10948b |= 1;
            awVar5.f10951e = jA;
            com.google.android.libraries.navigation.internal.abt.bh bhVar = (com.google.android.libraries.navigation.internal.abt.bh) com.google.android.libraries.navigation.internal.abt.bi.f10978a.q();
            double d11 = nVar.f22679b;
            if (!bhVar.f15117b.G()) {
                bhVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar4 = bhVar.f15117b;
            com.google.android.libraries.navigation.internal.abt.bi biVar5 = (com.google.android.libraries.navigation.internal.abt.bi) biVar4;
            biVar5.f10980b = 1 | biVar5.f10980b;
            biVar5.f10981c = d11;
            double d12 = nVar.f22680c;
            if (!biVar4.G()) {
                bhVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar6 = bhVar.f15117b;
            com.google.android.libraries.navigation.internal.abt.bi biVar7 = (com.google.android.libraries.navigation.internal.abt.bi) biVar6;
            biVar7.f10980b |= 2;
            biVar7.f10982d = d12;
            double d13 = nVar.f22681d;
            if (!biVar6.G()) {
                bhVar.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar8 = bhVar.f15117b;
            com.google.android.libraries.navigation.internal.abt.bi biVar9 = (com.google.android.libraries.navigation.internal.abt.bi) biVar8;
            biVar9.f10980b |= 4;
            biVar9.f10983e = d13;
            double d14 = z6 ? com.google.android.libraries.navigation.internal.dj.a.f22761e : com.google.android.libraries.navigation.internal.dj.a.f22762f;
            if (!biVar8.G()) {
                bhVar.x();
            }
            com.google.android.libraries.navigation.internal.abt.bi biVar10 = (com.google.android.libraries.navigation.internal.abt.bi) bhVar.f15117b;
            biVar10.f10980b |= 8;
            biVar10.f10984f = d14;
            boolean z7 = nVar.e().f22730d;
            if (!bhVar.f15117b.G()) {
                bhVar.x();
            }
            com.google.android.libraries.navigation.internal.abt.bi biVar11 = (com.google.android.libraries.navigation.internal.abt.bi) bhVar.f15117b;
            biVar11.f10980b |= 16;
            biVar11.f10985g = z7;
            if (!avVar3.f15117b.G()) {
                avVar3.x();
            }
            com.google.android.libraries.navigation.internal.abt.aw awVar6 = (com.google.android.libraries.navigation.internal.abt.aw) avVar3.f15117b;
            com.google.android.libraries.navigation.internal.abt.bi biVar12 = (com.google.android.libraries.navigation.internal.abt.bi) bhVar.v();
            biVar12.getClass();
            awVar6.f10950d = biVar12;
            awVar6.f10949c = 2;
            axVar.c(avVar3);
            if (dVar != null) {
                Trace.endSection();
            }
        } catch (Throwable th5) {
            th = th5;
            dVar = dVarB;
        }
    }
}
