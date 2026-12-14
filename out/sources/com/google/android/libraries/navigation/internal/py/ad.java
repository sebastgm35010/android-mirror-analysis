package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.acg.bi;
import com.google.android.libraries.navigation.internal.acg.bj;
import com.google.android.libraries.navigation.internal.adh.bb;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ad implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f32969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f32971c = false;

    public ad(boolean z6, int i7, boolean z7) {
        this.f32969a = z6;
        this.f32970b = i7;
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
            if (iA == com.google.android.libraries.navigation.internal.acg.w.f12880h) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 == -1) {
            return;
        }
        if (this.f32969a) {
            bj bjVar = ((com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b).f12589i;
            if (bjVar == null) {
                bjVar = bj.f12709a;
            }
            bb bbVar = (bb) bjVar.H(5);
            bbVar.z(bjVar);
            bi biVar = (bi) bbVar;
            if (!biVar.f15117b.G()) {
                biVar.x();
            }
            bj bjVar2 = (bj) biVar.f15117b;
            bjVar2.f12711b |= 1;
            bjVar2.f12712c = true;
            if (!agVar.f15117b.G()) {
                agVar.x();
            }
            com.google.android.libraries.navigation.internal.acg.aj ajVar = (com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b;
            bj bjVar3 = (bj) biVar.v();
            bjVar3.getClass();
            ajVar.f12589i = bjVar3;
            ajVar.f12582b |= 4096;
        }
        com.google.android.libraries.navigation.internal.acg.x xVarC = agVar.c(i7);
        bb bbVar2 = (bb) xVarC.H(5);
        bbVar2.z(xVarC);
        int i8 = this.f32970b;
        com.google.android.libraries.navigation.internal.acg.u uVar = (com.google.android.libraries.navigation.internal.acg.u) bbVar2;
        if (!uVar.f15117b.G()) {
            uVar.x();
        }
        com.google.android.libraries.navigation.internal.acg.x xVar = (com.google.android.libraries.navigation.internal.acg.x) uVar.f15117b;
        com.google.android.libraries.navigation.internal.acg.x xVar2 = com.google.android.libraries.navigation.internal.acg.x.f12883a;
        xVar.f12885b |= 4;
        xVar.f12888e = i8;
        agVar.g(i7, (com.google.android.libraries.navigation.internal.acg.x) uVar.v());
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final boolean b(List list, z zVar) {
        return true;
    }

    public final synchronized void c(boolean z6) {
        this.f32969a = z6;
    }
}
