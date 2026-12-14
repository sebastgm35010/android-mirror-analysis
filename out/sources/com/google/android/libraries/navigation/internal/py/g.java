package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.acg.ao;
import com.google.android.libraries.navigation.internal.acg.ap;
import com.google.android.libraries.navigation.internal.acg.bq;
import com.google.android.libraries.navigation.internal.acg.br;
import com.google.android.libraries.navigation.internal.acg.bs;
import com.google.android.libraries.navigation.internal.acg.bu;
import com.google.android.libraries.navigation.internal.acg.bv;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.ps.ca;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32988a;

    public g(ca caVar) {
        this.f32988a = ((com.google.android.libraries.navigation.internal.ps.b) caVar).f32488c;
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final void a(com.google.android.libraries.navigation.internal.pb.d dVar, com.google.android.libraries.navigation.internal.acg.ag agVar) {
        if (this.f32988a != null) {
            ap apVar = ((com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b).f12585e;
            if (apVar == null) {
                apVar = ap.f12633a;
            }
            bb bbVar = (bb) apVar.H(5);
            bbVar.z(apVar);
            ao aoVar = (ao) bbVar;
            bq bqVar = (bq) bv.f12783a.q();
            int i7 = bu.f12760d;
            if (!bqVar.f15117b.G()) {
                bqVar.x();
            }
            bv bvVar = (bv) bqVar.f15117b;
            if (i7 == 0) {
                throw null;
            }
            bvVar.f12786c = i7;
            bvVar.f12785b |= 1;
            br brVar = (br) bs.f12750a.q();
            if (!brVar.f15117b.G()) {
                brVar.x();
            }
            bi biVar = brVar.f15117b;
            bs bsVar = (bs) biVar;
            bsVar.f12752b |= 1;
            bsVar.f12753c = "styles";
            String str = this.f32988a;
            if (!biVar.G()) {
                brVar.x();
            }
            bs bsVar2 = (bs) brVar.f15117b;
            str.getClass();
            bsVar2.f12752b |= 2;
            bsVar2.f12754d = str;
            bqVar.c(brVar);
            aoVar.c(bqVar);
            ap apVar2 = (ap) aoVar.v();
            if (!agVar.f15117b.G()) {
                agVar.x();
            }
            com.google.android.libraries.navigation.internal.acg.aj ajVar = (com.google.android.libraries.navigation.internal.acg.aj) agVar.f15117b;
            apVar2.getClass();
            ajVar.f12585e = apVar2;
            ajVar.f12582b |= 2;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.py.x
    public final boolean b(List list, z zVar) {
        return true;
    }
}
