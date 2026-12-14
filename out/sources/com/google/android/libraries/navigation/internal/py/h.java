package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.acg.bw;
import com.google.android.libraries.navigation.internal.acg.bx;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.ya.br;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final br f32989a;

    public h(br brVar) {
        this.f32989a = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final void a(com.google.android.libraries.navigation.internal.pb.d dVar, com.google.android.libraries.navigation.internal.acg.ag agVar) {
        if (((Boolean) this.f32989a.a()).booleanValue()) {
            bx bxVar = ((com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b).f12588h;
            if (bxVar == null) {
                bxVar = bx.f12789a;
            }
            bb bbVar = (bb) bxVar.H(5);
            bbVar.z(bxVar);
            bw bwVar = (bw) bbVar;
            if (!bwVar.f15117b.G()) {
                bwVar.x();
            }
            bx bxVar2 = (bx) bwVar.f15117b;
            bxVar2.f12791b |= 1073741824;
            bxVar2.f12792c = true;
            if (!agVar.f15117b.G()) {
                agVar.x();
            }
            com.google.android.libraries.navigation.internal.acg.aj ajVar = (com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b;
            bx bxVar3 = (bx) bwVar.v();
            bxVar3.getClass();
            ajVar.f12588h = bxVar3;
            ajVar.f12582b |= 64;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final boolean b(List list, z zVar) {
        return true;
    }
}
