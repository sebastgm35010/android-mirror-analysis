package com.google.android.libraries.navigation.internal.aeu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class cn extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.aer.ao f18646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.aer.aj f18647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final o f18648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final p f18649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List f18650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    bo f18651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f18652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f18653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.aer.co f18654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ co f18655j;

    public cn(co coVar, com.google.android.libraries.navigation.internal.aer.ao aoVar) {
        this.f18655j = coVar;
        this.f18650e = aoVar.f18340a;
        this.f18646a = aoVar;
        com.google.android.libraries.navigation.internal.aer.aj ajVarB = com.google.android.libraries.navigation.internal.aer.aj.b("Subchannel", coVar.a());
        this.f18647b = ajVarB;
        p pVar = new p(ajVarB, coVar.f18664i.a(), "Subchannel for ".concat(String.valueOf(aoVar.f18340a)));
        this.f18649d = pVar;
        this.f18648c = new o(pVar, coVar.f18664i);
    }

    @Override // com.google.android.libraries.navigation.internal.aer.aw
    public final List a() {
        this.f18655j.f18665j.d();
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f18652g, "not started");
        return this.f18650e;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.aw
    public final void b() {
        this.f18655j.f18665j.d();
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f18652g, "not started");
        this.f18651f.a();
    }

    @Override // com.google.android.libraries.navigation.internal.aer.aw
    public final void c() {
        com.google.android.libraries.navigation.internal.aer.co coVar;
        this.f18655j.f18665j.d();
        if (this.f18651f == null) {
            this.f18653h = true;
            return;
        }
        if (!this.f18653h) {
            this.f18653h = true;
        } else {
            if (!this.f18655j.f18677v || (coVar = this.f18654i) == null) {
                return;
            }
            coVar.a();
            this.f18654i = null;
        }
        co coVar2 = this.f18655j;
        if (coVar2.f18677v) {
            this.f18651f.g(co.f18657b);
        } else {
            this.f18654i = coVar2.f18665j.a(new bs(new cm(this)), 5L, TimeUnit.SECONDS, this.f18655j.f18662g.c());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aer.aw
    public final void d(com.google.android.libraries.navigation.internal.aer.ay ayVar) {
        this.f18655j.f18665j.d();
        com.google.android.libraries.navigation.internal.ya.ar.l(!this.f18652g, "already started");
        com.google.android.libraries.navigation.internal.ya.ar.l(!this.f18653h, "already shutdown");
        com.google.android.libraries.navigation.internal.ya.ar.l(!this.f18655j.f18677v, "Channel is being terminated");
        this.f18652g = true;
        String strA = this.f18655j.a();
        co coVar = this.f18655j;
        s sVar = coVar.f18662g;
        ScheduledExecutorService scheduledExecutorServiceC = sVar.c();
        cl clVar = new cl(this, ayVar);
        co coVar2 = this.f18655j;
        com.google.android.libraries.navigation.internal.aer.ag agVar = coVar2.f18681z;
        n nVarA = coVar2.f18678w.a();
        com.google.android.libraries.navigation.internal.aer.aj ajVar = this.f18647b;
        co coVar3 = this.f18655j;
        bo boVar = new bo(this.f18646a.f18340a, strA, coVar.I, sVar, scheduledExecutorServiceC, coVar3.f18666k, coVar3.f18665j, clVar, agVar, nVarA, ajVar, this.f18648c, coVar3.f18668m);
        com.google.android.libraries.navigation.internal.aer.ad adVar = new com.google.android.libraries.navigation.internal.aer.ad();
        adVar.f18313a = "Child Subchannel started";
        adVar.f18314b = com.google.android.libraries.navigation.internal.aer.ae.CT_INFO;
        adVar.b(this.f18655j.f18664i.a());
        adVar.f18315c = boVar;
        this.f18655j.f18679x.b(adVar.a());
        this.f18651f = boVar;
        com.google.android.libraries.navigation.internal.aer.ag.a(this.f18655j.f18681z.f18329c, boVar);
        this.f18655j.f18673r.add(boVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aer.aw
    public final void e(List list) {
        this.f18655j.f18665j.d();
        this.f18650e = list;
        bo boVar = this.f18651f;
        com.google.android.libraries.navigation.internal.ya.ar.r(list, "newAddressGroups");
        bo.c(list, "newAddressGroups contains null entry");
        com.google.android.libraries.navigation.internal.ya.ar.b(!list.isEmpty(), "newAddressGroups is empty");
        boVar.f18588f.execute(new bc(boVar, Collections.unmodifiableList(new ArrayList(list))));
    }

    public final String toString() {
        return this.f18647b.toString();
    }
}
