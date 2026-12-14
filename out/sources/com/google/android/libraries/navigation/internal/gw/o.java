package com.google.android.libraries.navigation.internal.gw;

import com.google.android.libraries.navigation.internal.adh.cy;

/* JADX INFO: loaded from: classes4.dex */
final class o implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cy f25363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gs.n f25364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gy.aj f25365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.yr.q f25366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gs.e f25367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ q f25368f;

    public o(q qVar, cy cyVar, com.google.android.libraries.navigation.internal.gs.n nVar, com.google.android.libraries.navigation.internal.gy.aj ajVar, com.google.android.libraries.navigation.internal.yr.q qVar2, com.google.android.libraries.navigation.internal.gs.e eVar) {
        this.f25363a = cyVar;
        this.f25364b = nVar;
        this.f25365c = ajVar;
        this.f25366d = qVar2;
        this.f25367e = eVar;
        this.f25368f = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        com.google.android.libraries.navigation.internal.xv.a aVarB = com.google.android.libraries.navigation.internal.xv.d.b("GmmNetworkImpl.onFailure ", com.google.android.libraries.navigation.internal.ho.a.a(this.f25363a.getClass()));
        try {
            this.f25368f.d(th, this.f25363a, this.f25365c, this.f25366d.f40646h, this.f25367e, this.f25364b);
            aVarB.close();
        } catch (Throwable th2) {
            try {
                aVarB.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        cy cyVar = (cy) obj;
        com.google.android.libraries.navigation.internal.xv.a aVarB = com.google.android.libraries.navigation.internal.xv.d.b("GmmNetworkImpl.onSuccess ", com.google.android.libraries.navigation.internal.ho.a.a(this.f25363a.getClass()));
        try {
            this.f25364b.a(this.f25368f.f25377c);
            this.f25365c.a();
            q qVar = this.f25368f;
            cy cyVar2 = this.f25363a;
            com.google.android.libraries.navigation.internal.gs.n nVar = this.f25364b;
            qVar.e(cyVar2, nVar.f25211c - nVar.f25210b, com.google.android.libraries.navigation.internal.kd.ao.SUCCESS, this.f25366d.f40646h);
            com.google.android.libraries.navigation.internal.gs.e eVar = this.f25367e;
            if (eVar != null) {
                com.google.android.libraries.navigation.internal.gs.h hVar = new com.google.android.libraries.navigation.internal.gs.h();
                hVar.f25150a = this.f25363a;
                hVar.a(this.f25366d.f40646h);
                com.google.android.libraries.navigation.internal.gy.aj ajVar = this.f25365c;
                hVar.f25151b = ajVar.f25464p;
                hVar.f25152c = ajVar.f25463o;
                hVar.f25153d = ajVar.f25465q;
                hVar.f25154e = this.f25364b;
                eVar.b(new com.google.android.libraries.navigation.internal.gs.i(hVar), cyVar);
            }
            aVarB.close();
        } catch (Throwable th) {
            try {
                aVarB.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
