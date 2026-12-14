package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.acg.bd;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ai implements x {
    @Override // com.google.android.libraries.navigation.internal.py.x
    public final void a(com.google.android.libraries.navigation.internal.pb.d dVar, com.google.android.libraries.navigation.internal.acg.ag agVar) {
        if (((com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b).f12583c.size() > 0) {
            int i7 = 0;
            com.google.android.libraries.navigation.internal.adc.d dVar2 = ((bd) ((com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b).f12583c.get(0)).f12690c;
            if (dVar2 == null) {
                dVar2 = com.google.android.libraries.navigation.internal.adc.d.f14936a;
            }
            if (dVar2.f14939c >= 14) {
                while (true) {
                    if (i7 >= ((com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b).f12584d.size()) {
                        i7 = -1;
                        break;
                    }
                    int iA = com.google.android.libraries.navigation.internal.acg.w.a(agVar.c(i7).f12886c);
                    if (iA == 0) {
                        iA = com.google.android.libraries.navigation.internal.acg.w.f12873a;
                    }
                    if (iA == com.google.android.libraries.navigation.internal.acg.w.f12879g && agVar.c(i7).f12887d.equals("transit")) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (i7 == -1) {
                    return;
                }
                com.google.android.libraries.navigation.internal.acg.x xVarC = agVar.c(i7);
                bb bbVar = (bb) xVarC.H(5);
                bbVar.z(xVarC);
                com.google.android.libraries.navigation.internal.acg.u uVar = (com.google.android.libraries.navigation.internal.acg.u) bbVar;
                com.google.android.libraries.navigation.internal.acg.s sVar = (com.google.android.libraries.navigation.internal.acg.s) com.google.android.libraries.navigation.internal.acg.t.f12866a.q();
                if (!sVar.f15117b.G()) {
                    sVar.x();
                }
                bi biVar = sVar.f15117b;
                com.google.android.libraries.navigation.internal.acg.t tVar = (com.google.android.libraries.navigation.internal.acg.t) biVar;
                tVar.f12868b |= 1;
                tVar.f12869c = "sp";
                if (!biVar.G()) {
                    sVar.x();
                }
                com.google.android.libraries.navigation.internal.acg.t tVar2 = (com.google.android.libraries.navigation.internal.acg.t) sVar.f15117b;
                tVar2.f12868b |= 2;
                tVar2.f12870d = "2";
                uVar.c(sVar);
                agVar.g(i7, (com.google.android.libraries.navigation.internal.acg.x) uVar.v());
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final boolean b(List list, z zVar) {
        if (list.isEmpty()) {
            return true;
        }
        int i7 = ((z) list.get(0)).b().f32585a;
        int i8 = ((c) zVar).f32977a.f32585a;
        if (i7 >= 14 || i8 >= 14) {
            return i7 >= 14 && i8 >= 14;
        }
        return true;
    }
}
