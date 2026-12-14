package com.google.android.libraries.navigation.internal.pc;

import android.graphics.Point;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
final class c implements com.google.android.libraries.navigation.internal.nx.a, com.google.android.libraries.navigation.internal.nx.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f31126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f31127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f31128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f31129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f31130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f31131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f31132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f31133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f31134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f31135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f31136k;

    public c(com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.aei.a aVar4, com.google.android.libraries.navigation.internal.aei.a aVar5, com.google.android.libraries.navigation.internal.aei.a aVar6, com.google.android.libraries.navigation.internal.aei.a aVar7, com.google.android.libraries.navigation.internal.aei.a aVar8, com.google.android.libraries.navigation.internal.aei.a aVar9, com.google.android.libraries.navigation.internal.aei.a aVar10, com.google.android.libraries.navigation.internal.aei.a aVar11) {
        this.f31126a = aVar;
        this.f31127b = aVar2;
        this.f31128c = aVar3;
        this.f31129d = aVar4;
        this.f31130e = aVar5;
        this.f31131f = aVar6;
        this.f31132g = aVar7;
        this.f31133h = aVar8;
        this.f31134i = aVar9;
        this.f31135j = aVar10;
        this.f31136k = aVar11;
    }

    @Override // com.google.android.libraries.navigation.internal.nx.a
    public final com.google.android.libraries.navigation.internal.v.c a() {
        return (com.google.android.libraries.navigation.internal.v.c) this.f31132g.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.a
    public final com.google.android.libraries.navigation.internal.no.i b() {
        return (com.google.android.libraries.navigation.internal.no.i) this.f31126a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.a
    public final com.google.android.libraries.navigation.internal.np.f c() {
        return (com.google.android.libraries.navigation.internal.np.f) this.f31128c.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.a
    public final com.google.android.libraries.navigation.internal.oj.t d() {
        return (com.google.android.libraries.navigation.internal.oj.t) this.f31131f.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.a
    public final com.google.android.libraries.navigation.internal.oq.s e() {
        return (com.google.android.libraries.navigation.internal.oq.s) this.f31133h.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.b
    public final View f() {
        return ((com.google.android.libraries.navigation.internal.no.i) this.f31126a.a()).a();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.b
    public final com.google.android.libraries.navigation.internal.ny.h g() {
        return (com.google.android.libraries.navigation.internal.ny.h) this.f31130e.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.b
    public final com.google.android.libraries.navigation.internal.oc.g h() {
        return (com.google.android.libraries.navigation.internal.oc.g) this.f31129d.a();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.b
    public final void i(com.google.android.libraries.navigation.internal.oc.j jVar) {
        com.google.android.libraries.navigation.internal.ya.an anVar = (com.google.android.libraries.navigation.internal.ya.an) this.f31135j.a();
        if (!anVar.g()) {
            ((com.google.android.libraries.navigation.internal.nu.ag) this.f31127b.a()).e(jVar.a());
        } else {
            com.google.android.libraries.navigation.internal.ou.e.b();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nx.b
    public final void j() {
        com.google.android.libraries.navigation.internal.no.i iVar = (com.google.android.libraries.navigation.internal.no.i) this.f31126a.a();
        com.google.android.libraries.navigation.internal.aei.a aVar = ((com.google.android.libraries.navigation.internal.np.u) this.f31136k.a()).f29455a;
        iVar.i(aVar == null ? new Point() : ((com.google.android.libraries.navigation.internal.np.t) aVar).f29454a);
        ((com.google.android.libraries.navigation.internal.no.i) this.f31126a.a()).h();
        ((com.google.android.libraries.navigation.internal.v.c) this.f31132g.a()).a();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.b
    public final void k() {
        ((com.google.android.libraries.navigation.internal.v.c) this.f31132g.a()).b();
        ((com.google.android.libraries.navigation.internal.no.i) this.f31126a.a()).j();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.b
    public final void l() {
        ((com.google.android.libraries.navigation.internal.no.i) this.f31126a.a()).m();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.b
    public final void m() {
        ((com.google.android.libraries.navigation.internal.no.i) this.f31126a.a()).n();
    }

    @Override // com.google.android.libraries.navigation.internal.nx.b
    public final void n(com.google.android.libraries.navigation.internal.oc.j jVar) {
        com.google.android.libraries.navigation.internal.ya.an anVar = (com.google.android.libraries.navigation.internal.ya.an) this.f31135j.a();
        if (!anVar.g()) {
            ((com.google.android.libraries.navigation.internal.nu.ag) this.f31127b.a()).i(jVar.a());
        } else {
            com.google.android.libraries.navigation.internal.ou.e.c();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nx.b
    public final com.google.android.libraries.navigation.internal.qo.a o() {
        return (com.google.android.libraries.navigation.internal.qo.a) this.f31134i.a();
    }
}
