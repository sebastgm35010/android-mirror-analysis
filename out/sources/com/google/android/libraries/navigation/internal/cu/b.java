package com.google.android.libraries.navigation.internal.cu;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.c;
import com.google.android.libraries.navigation.internal.ace.d;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.ep;
import com.google.android.libraries.navigation.internal.ace.eq;
import com.google.android.libraries.navigation.internal.ace.er;
import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.ace.f;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.eg;
import com.google.android.libraries.navigation.internal.aco.eh;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.nw.k;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final synchronized ed a(eh ehVar, bd bdVar) {
        try {
            int i7 = ehVar.f13724b;
            if ((i7 & 1) == 0 || (i7 & 2) == 0) {
                return ed.f11866a;
            }
            bm bmVar = ehVar.f13725c;
            if (bmVar == null) {
                bmVar = bm.f13465a;
            }
            z zVarA = bdVar.A(bmVar.f13468c);
            if (zVarA == null) {
                return ed.f11866a;
            }
            Cdo cdo = (Cdo) dp.f11800a.q();
            bh bhVar = er.f11943e;
            ep epVar = (ep) eq.f11935a.q();
            eg egVar = ehVar.f13726d;
            if (egVar == null) {
                egVar = eg.f13718a;
            }
            ev evVarB = ev.b(egVar.f13720b);
            if (evVarB == null) {
                evVarB = ev.LEGEND_STYLE_UNDEFINED;
            }
            if (!epVar.f15117b.G()) {
                epVar.x();
            }
            int i8 = evVarB.BP;
            eq eqVar = (eq) epVar.f15117b;
            eqVar.f11937b |= 1;
            eqVar.f11938c = i8;
            cdo.E(bhVar, (eq) epVar.v());
            dp dpVar = (dp) cdo.v();
            dw dwVar = (dw) ed.f11866a.q();
            dq dqVar = (dq) dt.f11815a.q();
            dqVar.e(dpVar);
            dt dtVar = (dt) dqVar.v();
            if (!dwVar.f15117b.G()) {
                dwVar.x();
            }
            ed edVar = (ed) dwVar.f15117b;
            dtVar.getClass();
            edVar.f11869c = dtVar;
            edVar.f11868b |= 1;
            c cVar = (c) d.f11756a.q();
            f fVarA = k.a(zVarA);
            if (!cVar.f15117b.G()) {
                cVar.x();
            }
            d dVar = (d) cVar.f15117b;
            fVarA.getClass();
            dVar.f11759c = fVarA;
            dVar.f11758b |= 1;
            com.google.android.libraries.navigation.internal.ace.b bVar = com.google.android.libraries.navigation.internal.ace.b.CENTER;
            if (!cVar.f15117b.G()) {
                cVar.x();
            }
            d dVar2 = (d) cVar.f15117b;
            dVar2.f11760d = bVar.f11546j;
            dVar2.f11758b |= 2;
            if (!dwVar.f15117b.G()) {
                dwVar.x();
            }
            ed edVar2 = (ed) dwVar.f15117b;
            d dVar3 = (d) cVar.v();
            dVar3.getClass();
            edVar2.f11871e = dVar3;
            edVar2.f11868b |= 8;
            if (!dwVar.f15117b.G()) {
                dwVar.x();
            }
            ed edVar3 = (ed) dwVar.f15117b;
            edVar3.f11868b |= 128;
            edVar3.f11874h = 1;
            return (ed) dwVar.v();
        } catch (Throwable th) {
            throw th;
        }
    }
}
