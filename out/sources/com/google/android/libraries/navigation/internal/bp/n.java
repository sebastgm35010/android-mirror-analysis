package com.google.android.libraries.navigation.internal.bp;

import android.content.res.Resources;
import com.google.android.libraries.navigation.environment.cp;
import com.google.android.libraries.navigation.internal.acg.bo;
import com.google.android.libraries.navigation.internal.cs.bc;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class n implements com.google.android.libraries.navigation.internal.bc.e, com.google.android.libraries.navigation.internal.oy.a, com.google.android.libraries.navigation.internal.nu.at {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f20687r = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bp.n");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f20688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.no.i f20689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.t.b f20690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f20691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ap f20692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.em.b f20693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rh.b f20694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f20695h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public au f20697j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f20699l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.as f20700m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f20701n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final cp f20703p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final b f20705s;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f20696i = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f20698k = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nh.t f20702o = new k(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final l f20704q = new l(this);

    public n(Resources resources, com.google.android.libraries.navigation.internal.no.i iVar, com.google.android.libraries.navigation.internal.t.b bVar, ap apVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.em.b bVar2, cp cpVar, com.google.android.libraries.navigation.internal.rh.b bVar3, b bVar4, Executor executor) {
        this.f20689b = iVar;
        this.f20690c = bVar;
        this.f20692e = apVar;
        this.f20705s = bVar4;
        this.f20691d = eVar;
        this.f20688a = resources;
        this.f20693f = bVar2;
        this.f20703p = cpVar;
        this.f20694g = bVar3;
        this.f20695h = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.bc.e
    public final void a() {
        final an anVar;
        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.UI_THREAD;
        apVar.f();
        apVar.f();
        if (this.f20689b.f29377n.isDone()) {
            ap apVar2 = this.f20692e;
            com.google.android.libraries.navigation.internal.mz.i.b();
            synchronized (apVar2.Q) {
                aq aqVar = apVar2.R;
                aqVar.f20637a = null;
                aqVar.f20638b = null;
                aqVar.f20639c = true;
                apVar2.f();
                synchronized (apVar2.T) {
                    anVar = apVar2.U;
                    apVar2.g();
                }
            }
            if (anVar != null) {
                apVar2.f20618h.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.bp.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i7 = ap.aj;
                        anVar.a();
                    }
                });
            }
            if (this.f20701n) {
                this.f20689b.y(false);
                this.f20689b.x(false);
                this.f20701n = false;
            }
            this.f20690c.d(this.f20698k);
            this.f20698k.clear();
            this.f20690c.b();
            this.f20700m = null;
            org.joda.time.k.f();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.bc.e
    public final void b(bc bcVar) {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        this.f20692e.o(bcVar);
    }

    @Override // com.google.android.libraries.navigation.internal.bc.e
    public final void c(com.google.android.libraries.navigation.internal.bw.h hVar) {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        this.f20699l = false;
        com.google.android.libraries.navigation.internal.mz.i.b();
        this.f20692e.p(hVar, false, this.f20704q);
        org.joda.time.k.f();
    }

    @Override // com.google.android.libraries.navigation.internal.bc.e
    public final void d() {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        synchronized (this.f20696i) {
            try {
                au auVar = this.f20697j;
                if (auVar != null) {
                    auVar.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(com.google.android.libraries.geo.mapcore.api.model.as asVar, boolean z6) {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        this.f20705s.b(asVar, z6);
        this.f20699l = false;
    }

    @Override // com.google.android.libraries.navigation.internal.oy.a
    public final void f() {
        this.f20695h.execute(new j(this));
    }

    @Override // com.google.android.libraries.navigation.internal.oy.a
    public final void g(com.google.android.libraries.navigation.internal.pb.a aVar) {
        this.f20695h.execute(new j(this));
    }

    @Override // com.google.android.libraries.navigation.internal.oy.a
    public final void h() {
    }

    @Override // com.google.android.libraries.navigation.internal.oy.a
    public final void i() {
        this.f20695h.execute(new j(this));
    }

    @Override // com.google.android.libraries.navigation.internal.nu.at
    public final void j(bo boVar) {
        this.f20695h.execute(new j(this));
    }
}
