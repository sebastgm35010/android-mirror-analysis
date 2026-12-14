package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.ce;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ag implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32974a;

    public ag(com.google.android.libraries.navigation.internal.abd.m mVar, ce ceVar) {
        boolean z6 = mVar.f10374n;
        this.f32974a = (true != z6 ? "!1b0" : "!1b1").concat(true != ceVar.f16571b ? "!2b0" : "!2b1");
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final void a(com.google.android.libraries.navigation.internal.pb.d dVar, com.google.android.libraries.navigation.internal.acg.ag agVar) {
        int i7 = 0;
        while (true) {
            if (i7 >= ((com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b).f12584d.size()) {
                i7 = -1;
                break;
            }
            int iA = com.google.android.libraries.navigation.internal.acg.w.a(agVar.c(i7).f12886c);
            if (iA == 0) {
                iA = com.google.android.libraries.navigation.internal.acg.w.f12873a;
            }
            if (iA == com.google.android.libraries.navigation.internal.acg.w.f12879g && agVar.c(i7).f12887d.equals("svv")) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 == -1) {
            return;
        }
        com.google.android.libraries.navigation.internal.acg.x xVarC = agVar.c(i7);
        Iterator it = xVarC.f12889f.iterator();
        while (it.hasNext()) {
            if (((com.google.android.libraries.navigation.internal.acg.t) it.next()).f12869c.equals("svl")) {
                return;
            }
        }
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
        tVar.f12869c = "svl";
        String str = this.f32974a;
        if (!biVar.G()) {
            sVar.x();
        }
        com.google.android.libraries.navigation.internal.acg.t tVar2 = (com.google.android.libraries.navigation.internal.acg.t) sVar.f15117b;
        tVar2.f12868b |= 2;
        tVar2.f12870d = str;
        uVar.c(sVar);
        agVar.g(i7, (com.google.android.libraries.navigation.internal.acg.x) uVar.v());
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final boolean b(List list, z zVar) {
        return true;
    }
}
