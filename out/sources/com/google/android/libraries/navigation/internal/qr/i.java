package com.google.android.libraries.navigation.internal.qr;

import com.google.android.libraries.navigation.internal.ace.bd;
import com.google.android.libraries.navigation.internal.ace.be;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.ee;
import com.google.android.libraries.navigation.internal.ace.ef;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.oc.k;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.oa.b f33837a;

    public i(ed edVar, com.google.android.libraries.navigation.internal.oc.f fVar, com.google.android.libraries.navigation.internal.qs.d dVar, com.google.android.libraries.navigation.internal.qp.c cVar) {
        bd bdVar = (bd) be.f11554a.q();
        ee eeVar = (ee) ef.f11890a.q();
        eeVar.d(edVar);
        if (!bdVar.f15117b.G()) {
            bdVar.x();
        }
        be beVar = (be) bdVar.f15117b;
        ef efVar = (ef) eeVar.v();
        efVar.getClass();
        beVar.f11560f = efVar;
        beVar.f11556b |= 32;
        jn jnVar = ((com.google.android.libraries.navigation.internal.oc.b) fVar).f29711a;
        if (!bdVar.f15117b.G()) {
            bdVar.x();
        }
        be beVar2 = (be) bdVar.f15117b;
        beVar2.f11557c = jnVar.f12442f;
        beVar2.f11556b |= 1;
        com.google.android.libraries.navigation.internal.oa.b bVarA = cVar.a((be) bdVar.v(), dVar);
        this.f33837a = bVarA;
        com.google.android.libraries.navigation.internal.oa.c cVar2 = ((com.google.android.libraries.navigation.internal.qp.b) bVarA).f33805a;
    }

    @Override // com.google.android.libraries.navigation.internal.oc.k
    public final synchronized void a() {
        com.google.android.libraries.navigation.internal.oa.b bVar = this.f33837a;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oc.k
    public final synchronized void b() {
        com.google.android.libraries.navigation.internal.oa.b bVar = this.f33837a;
        if (bVar != null) {
            bVar.b();
            this.f33837a = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oc.k
    public final synchronized void c() {
        com.google.android.libraries.navigation.internal.oa.b bVar = this.f33837a;
        if (bVar != null) {
            bVar.c();
        }
    }
}
