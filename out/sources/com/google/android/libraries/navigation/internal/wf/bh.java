package com.google.android.libraries.navigation.internal.wf;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class bh implements com.google.android.libraries.navigation.internal.to.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f38308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f38309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ub.q f38310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakReference f38311d;

    public bh(com.google.android.libraries.navigation.internal.nh.m mVar, WeakReference weakReference, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.ub.q qVar) {
        mVar.e(new com.google.android.libraries.navigation.internal.nh.t() { // from class: com.google.android.libraries.navigation.internal.wf.bg
            @Override // com.google.android.libraries.navigation.internal.nh.t
            public final void a(com.google.android.libraries.navigation.internal.nh.m mVar2) {
                this.f38307a.f38308a = ((Boolean) mVar2.c()).booleanValue();
            }
        }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
        this.f38311d = weakReference;
        this.f38309b = eVar;
        this.f38310c = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.to.b
    public final /* synthetic */ void a() {
    }

    @Override // com.google.android.libraries.navigation.internal.to.b
    public final void b() {
        bp bpVar = (bp) this.f38311d.get();
        if (bpVar == null) {
            return;
        }
        com.google.android.libraries.navigation.internal.ua.d dVar = bpVar.f38336m;
        if (dVar != null) {
            dVar.c();
            bpVar.f38336m = null;
        }
        com.google.android.libraries.navigation.internal.mk.cq cqVar = bpVar.f38339p;
        if (cqVar != null) {
            cqVar.e();
            bpVar.f38339p = null;
            bpVar.f38331h.removeAllViews();
        }
        if (bpVar.f38335l.aa()) {
            com.google.android.libraries.navigation.internal.ua.d dVarA = bpVar.f38335l.h().a();
            bpVar.f38336m = dVarA;
            if (dVarA != null) {
                dVarA.L(bpVar.f38335l.x().intValue(), bpVar.f38335l.w().intValue(), bpVar.f38335l.v().intValue());
                if (bpVar.f38336m.f() == com.google.android.libraries.navigation.internal.ua.d.c.VOTABLE_INCIDENT) {
                    if (bpVar.f38335l.A().booleanValue() && !bpVar.f38335l.z()) {
                        bpVar.f38339p = bpVar.f38325b.l().c(new com.google.android.libraries.navigation.internal.um.an(), bpVar.f38331h);
                    }
                } else if (bpVar.f38336m.f() != com.google.android.libraries.navigation.internal.ua.d.c.REPORT_INCIDENT) {
                    bpVar.f38339p = bpVar.f38325b.l().c(new com.google.android.libraries.navigation.internal.ty.by(), bpVar.f38331h);
                } else if (bpVar.f38335l.A().booleanValue() && !bpVar.f38335l.z()) {
                    bpVar.f38339p = bpVar.f38325b.l().c(new com.google.android.libraries.navigation.internal.ei.bb(), bpVar.f38331h);
                }
                com.google.android.libraries.navigation.internal.mk.cq cqVar2 = bpVar.f38339p;
                if (cqVar2 != null) {
                    cqVar2.c(bpVar.f38336m);
                    bpVar.f38336m.b();
                    bpVar.f38336m.O(true);
                    com.google.android.libraries.navigation.internal.ua.d dVar2 = bpVar.f38336m;
                    int iC = -1;
                    if (bpVar.f38335l.A().booleanValue() && com.google.android.libraries.navigation.internal.mk.aq.b(bpVar.f38324a)) {
                        iC = di.c(bpVar.f38324a);
                    }
                    dVar2.P(iC);
                    com.google.android.libraries.navigation.internal.mk.cq cqVar3 = bpVar.f38339p;
                    if (cqVar3 != null) {
                        cqVar3.b();
                    }
                } else {
                    bpVar.f38336m = null;
                }
            }
        }
        com.google.android.libraries.navigation.internal.mk.cy.a(bpVar.f38335l);
    }

    @Override // com.google.android.libraries.navigation.internal.to.b
    public final boolean c() {
        return this.f38308a;
    }

    @Override // com.google.android.libraries.navigation.internal.to.b
    public final /* synthetic */ void d() {
    }

    @Override // com.google.android.libraries.navigation.internal.to.r
    public final /* synthetic */ void e() {
    }
}
