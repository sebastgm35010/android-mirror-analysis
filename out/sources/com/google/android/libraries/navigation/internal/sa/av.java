package com.google.android.libraries.navigation.internal.sa;

import com.google.android.libraries.navigation.internal.aef.ko;
import com.google.android.libraries.navigation.internal.aef.kp;
import com.google.android.libraries.navigation.internal.aef.kq;
import com.google.android.libraries.navigation.internal.aef.ks;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class av extends a implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.sn.x f34973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f34974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.he.b f34975d;

    public av(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.he.b bVar, com.google.android.libraries.navigation.internal.rt.a aVar, Executor executor, as asVar, com.google.android.libraries.navigation.internal.sx.d dVar) {
        super(asVar, eVar);
        this.f34975d = bVar;
        this.f34974c = executor;
        boolean z6 = false;
        if (aVar != null && aVar.f(dVar)) {
            z6 = true;
        }
        this.f34973b = new com.google.android.libraries.navigation.internal.sn.x(dVar, z6);
    }

    private final void g(ks ksVar, com.google.android.libraries.navigation.internal.gh.j jVar) {
        if (ksVar == null || jVar != null) {
            c().f35918a = 2;
            this.f34882a.a(new com.google.android.libraries.navigation.internal.rw.m(c()));
        } else if (ksVar.f17465b.isEmpty()) {
            this.f34973b.f35924c = true;
            e();
        } else {
            com.google.android.libraries.navigation.internal.sx.a aVar = new com.google.android.libraries.navigation.internal.sx.a(com.google.android.libraries.navigation.internal.sx.d.F((ko) ksVar.f17465b.get(0)));
            aVar.p(false);
            this.f34973b.f35923b = aVar.m();
            e();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        g(null, oVar.f25229p);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        g((ks) obj, null);
    }

    @Override // com.google.android.libraries.navigation.internal.sa.a
    protected final /* synthetic */ com.google.android.libraries.navigation.internal.sn.u c() {
        return this.f34973b;
    }

    @Override // com.google.android.libraries.navigation.internal.sa.a
    protected final void d() {
        kp kpVar = (kp) kq.f17457a.q();
        kpVar.c(this.f34973b.f35923b.b());
        if (!kpVar.f15117b.G()) {
            kpVar.x();
        }
        kq.e((kq) kpVar.f15117b);
        this.f34975d.a((kq) kpVar.v(), this, this.f34974c);
    }
}
