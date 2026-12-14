package com.google.android.libraries.navigation.internal.bp;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.ys.cf;

/* JADX INFO: loaded from: classes4.dex */
final class ah extends com.google.android.libraries.navigation.internal.nu.ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bd f20597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f20598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ap f20599c;

    public ah(ap apVar, bd bdVar, boolean z6) {
        this.f20597a = bdVar;
        this.f20598b = z6;
        this.f20599c = apVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void D(Object obj) {
        final com.google.android.libraries.navigation.internal.nu.p pVar = (com.google.android.libraries.navigation.internal.nu.p) obj;
        this.f20599c.f20616f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.bp.ag
            @Override // java.lang.Runnable
            public final void run() {
                this.f20595a.b(pVar);
            }
        });
        com.google.android.libraries.geo.mapcore.api.model.z zVar = (com.google.android.libraries.geo.mapcore.api.model.z) go.c(this.f20597a.L(), null);
        com.google.android.libraries.navigation.internal.ya.ar.q(zVar);
        this.f20599c.f20613c.f(com.google.android.libraries.navigation.internal.oq.y.a(1, zVar, this.f20597a));
    }

    final /* synthetic */ void b(com.google.android.libraries.navigation.internal.nu.p pVar) {
        int iN;
        int iN2;
        bi biVar = (bi) pVar.r();
        if (biVar.G()) {
            iN = biVar.n();
        } else {
            int iN3 = biVar.ak;
            if (iN3 == 0) {
                iN3 = biVar.n();
                biVar.ak = iN3;
            }
            iN = iN3;
        }
        com.google.android.libraries.navigation.internal.jp.d dVar = (com.google.android.libraries.navigation.internal.jp.d) this.f20599c.O.get(Integer.valueOf(iN));
        if (dVar != null) {
            ap apVar = this.f20599c;
            com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
            yVar.d(this.f20597a.K());
            cf cfVar = this.f20598b ? com.google.android.libraries.navigation.internal.adz.o.f16007v : com.google.android.libraries.navigation.internal.adz.o.f16008w;
            com.google.android.libraries.navigation.internal.jp.n nVar = apVar.B;
            yVar.f27003c = cfVar;
            nVar.c(dVar, yVar.a());
            ap apVar2 = this.f20599c;
            bi biVar2 = (bi) pVar.r();
            if (biVar2.G()) {
                iN2 = biVar2.n();
            } else {
                int iN4 = biVar2.ak;
                if (iN4 == 0) {
                    iN4 = biVar2.n();
                    biVar2.ak = iN4;
                }
                iN2 = iN4;
            }
            apVar2.O.remove(Integer.valueOf(iN2));
        }
    }
}
