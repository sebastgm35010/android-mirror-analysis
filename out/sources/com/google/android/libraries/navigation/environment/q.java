package com.google.android.libraries.navigation.environment;

import android.app.Service;
import com.google.android.libraries.geo.navcore.service.base.NavigationService;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements com.google.android.libraries.geo.navcore.service.base.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f5977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5989m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5990n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5991o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5992p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5993q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5994r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5995s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5996t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5997u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5998v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ael.k f5999w;

    public q(l lVar, Service service) {
        this.f5977a = lVar;
        this.f5978b = com.google.android.libraries.navigation.internal.ael.g.b(service);
        this.f5979c = new com.google.android.libraries.navigation.internal.sf.p(lVar.f5947c);
        this.f5980d = new com.google.android.libraries.navigation.internal.st.e(lVar.an, lVar.ao);
        this.f5981e = new com.google.android.libraries.navigation.internal.vd.d(lVar.Y);
        com.google.android.libraries.navigation.internal.ael.k kVarD = com.google.android.libraries.navigation.internal.ael.e.d(new com.google.android.libraries.navigation.internal.vd.h(this.f5978b, lVar.ac, lVar.ab));
        this.f5982f = kVarD;
        com.google.android.libraries.navigation.internal.ael.k kVar = this.f5979c;
        com.google.android.libraries.navigation.internal.ael.k kVar2 = this.f5980d;
        com.google.android.libraries.navigation.internal.ael.k kVar3 = this.f5978b;
        com.google.android.libraries.navigation.internal.sr.h hVar = new com.google.android.libraries.navigation.internal.sr.h(kVar, kVar2, kVar3, this.f5981e, com.google.android.libraries.navigation.internal.sr.j.f36122a, kVarD, lVar.ap);
        this.f5983g = hVar;
        this.f5984h = new com.google.android.libraries.navigation.internal.sr.f(kVar3, lVar.am, hVar, lVar.f5950f, lVar.Q);
        this.f5985i = com.google.android.libraries.navigation.internal.ael.e.d(new com.google.android.libraries.navigation.internal.sq.h(lVar.f5947c, lVar.ab));
        com.google.android.libraries.navigation.internal.ael.k kVar4 = this.f5978b;
        com.google.android.libraries.navigation.internal.ael.k kVar5 = lVar.Y;
        com.google.android.libraries.navigation.internal.vd.b bVar = new com.google.android.libraries.navigation.internal.vd.b(kVar4, kVar5);
        this.f5986j = bVar;
        com.google.android.libraries.navigation.internal.ael.k kVar6 = this.f5979c;
        com.google.android.libraries.navigation.internal.ael.k kVar7 = this.f5985i;
        com.google.android.libraries.navigation.internal.ael.k kVar8 = this.f5980d;
        com.google.android.libraries.navigation.internal.ael.k kVar9 = this.f5982f;
        com.google.android.libraries.navigation.internal.ael.k kVar10 = lVar.V;
        com.google.android.libraries.navigation.internal.sq.f fVar = new com.google.android.libraries.navigation.internal.sq.f(kVar6, kVar7, bVar, kVar8, kVar9, kVar10, kVar4);
        this.f5987k = fVar;
        com.google.android.libraries.navigation.internal.ael.k kVar11 = lVar.f5972z;
        this.f5988l = new com.google.android.libraries.navigation.internal.sq.d(fVar, kVar11);
        com.google.android.libraries.navigation.internal.vd.f fVar2 = new com.google.android.libraries.navigation.internal.vd.f(kVar5);
        this.f5989m = fVar2;
        com.google.android.libraries.navigation.internal.ss.d dVar = new com.google.android.libraries.navigation.internal.ss.d(fVar2, kVar8, kVar9, kVar4);
        this.f5990n = dVar;
        com.google.android.libraries.navigation.internal.ss.c cVar = new com.google.android.libraries.navigation.internal.ss.c(kVar11, dVar);
        this.f5991o = cVar;
        this.f5992p = com.google.android.libraries.navigation.internal.ael.e.d(new com.google.android.libraries.navigation.internal.so.d(kVar4, lVar.f5949e, kVar10, this.f5984h, this.f5988l, cVar, kVar9, lVar.f5953h, kVar5));
        com.google.android.libraries.navigation.internal.ael.k kVarD2 = com.google.android.libraries.navigation.internal.ael.e.d(new com.google.android.libraries.navigation.internal.sf.q(lVar.f5947c));
        this.f5993q = kVarD2;
        com.google.android.libraries.navigation.internal.ael.k kVar12 = lVar.f5957k;
        com.google.android.libraries.navigation.internal.ael.k kVar13 = lVar.f5962p;
        com.google.android.libraries.navigation.internal.ael.k kVar14 = lVar.T;
        com.google.android.libraries.navigation.internal.ael.k kVar15 = lVar.S;
        com.google.android.libraries.navigation.internal.ael.k kVar16 = lVar.f5949e;
        com.google.android.libraries.navigation.internal.ael.k kVar17 = lVar.f5966t;
        com.google.android.libraries.navigation.internal.ael.k kVar18 = lVar.f5969w;
        com.google.android.libraries.navigation.internal.ael.k kVar19 = lVar.O;
        com.google.android.libraries.navigation.internal.ael.k kVar20 = lVar.f5963q;
        com.google.android.libraries.navigation.internal.ael.k kVar21 = lVar.f5950f;
        com.google.android.libraries.navigation.internal.ael.k kVar22 = lVar.R;
        com.google.android.libraries.navigation.internal.cq.c cVar2 = com.google.android.libraries.navigation.internal.cq.b.f21604a;
        this.f5994r = new com.google.android.libraries.navigation.internal.tz.an(kVar12, kVar13, kVar14, kVar15, kVar16, kVar17, kVar18, kVar19, kVar20, kVar21, kVarD2, kVar22, cVar2);
        this.f5995s = new com.google.android.libraries.navigation.internal.tz.ae(kVar12, kVar13, kVar14, kVar15, kVar16, kVar17, kVar18, kVar20, kVar21, kVarD2, cVar2);
        com.google.android.libraries.navigation.internal.ael.k kVar23 = lVar.V;
        com.google.android.libraries.navigation.internal.tz.d dVar2 = new com.google.android.libraries.navigation.internal.tz.d(kVar12, kVar14, kVar15, kVar16, kVar13, kVar17, kVar18, kVar23, kVar20, kVar21, kVarD2, kVar19, cVar2, lVar.f5952g);
        this.f5996t = dVar2;
        com.google.android.libraries.navigation.internal.tx.b bVar2 = new com.google.android.libraries.navigation.internal.tx.b(kVar13, this.f5994r, this.f5995s, dVar2, com.google.android.libraries.navigation.internal.sf.r.f35392a);
        this.f5997u = bVar2;
        com.google.android.libraries.navigation.internal.ael.k kVarD3 = com.google.android.libraries.navigation.internal.ael.e.d(new com.google.android.libraries.navigation.internal.so.q(lVar.ap, bVar2, kVar23, this.f5978b, lVar.an, lVar.ao, lVar.Y));
        this.f5998v = kVarD3;
        this.f5999w = com.google.android.libraries.navigation.internal.ael.e.d(new com.google.android.libraries.navigation.internal.so.m(com.google.android.libraries.navigation.internal.az.b.f20363a, lVar.f5957k, lVar.P, lVar.W, lVar.f5963q, this.f5992p, kVarD3, lVar.Y));
    }

    @Override // com.google.android.libraries.geo.navcore.service.base.q
    public final void a(NavigationService navigationService) {
        navigationService.f5337a = (com.google.android.libraries.navigation.internal.so.k) this.f5999w.a();
        navigationService.f5338b = (com.google.android.libraries.navigation.internal.rt.b) this.f5977a.U.a();
        navigationService.f5339c = (com.google.android.libraries.navigation.internal.kc.b) this.f5977a.f5953h.a();
        navigationService.f5340d = (com.google.android.libraries.navigation.internal.sp.a) this.f5999w.a();
        navigationService.f5341e = com.google.android.libraries.navigation.internal.ael.e.b(this.f5977a.V);
        navigationService.f5343g = (com.google.android.libraries.geo.navcore.service.base.m) this.f5977a.ae.a();
        navigationService.f5342f = (com.google.android.libraries.navigation.internal.rt.f) this.f5977a.X.a();
    }
}
