package com.google.android.libraries.navigation.internal.wf;

import android.content.res.Configuration;
import android.os.Bundle;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class ds implements com.google.android.libraries.navigation.internal.mk.cs, com.google.android.libraries.navigation.internal.to.s, com.google.android.libraries.navigation.internal.to.z, com.google.android.libraries.navigation.internal.rc.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f38411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.tq.d f38412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ug.d f38413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.to.aa f38414e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.rc.f f38417h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f38410a = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f38415f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f38416g = false;

    private final void k() {
        if (this.f38416g) {
            if (this.f38415f && this.f38410a) {
                return;
            }
            this.f38414e.aB();
            this.f38414e.o(null);
            this.f38416g = false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.z
    public void a(com.google.android.libraries.navigation.internal.tp.a aVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public void aA() {
        this.f38415f = true;
        j();
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public void aB() {
        this.f38415f = false;
        k();
    }

    @Override // com.google.android.libraries.navigation.internal.to.s
    public void aE(com.google.android.libraries.navigation.internal.tp.a aVar, com.google.android.libraries.navigation.internal.tp.a aVar2) {
        if (aVar.c()) {
            this.f38412c.l(aVar);
            this.f38413d.e(aVar.f36738h, aVar.f36739i, this.f38412c.g(), this);
        } else {
            this.f38410a = false;
            k();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public void ax(Configuration configuration) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public void az(Bundle bundle) {
        com.google.android.libraries.navigation.internal.to.aa aaVar = this.f38414e;
        if (aaVar != null) {
            aaVar.az(bundle);
        }
    }

    public void b(Executor executor, com.google.android.libraries.navigation.internal.tq.d dVar, com.google.android.libraries.navigation.internal.to.aa aaVar, com.google.android.libraries.navigation.internal.ug.d dVar2, com.google.android.libraries.navigation.internal.rc.f fVar) {
        this.f38411b = executor;
        this.f38412c = dVar;
        this.f38413d = dVar2;
        this.f38414e = aaVar;
        this.f38417h = fVar;
        dVar.k(com.google.android.libraries.navigation.internal.ze.bu.f42336a);
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public void d(Bundle bundle) {
        this.f38417h.c(this, this.f38411b);
        if (com.google.android.libraries.navigation.internal.rc.m.GUIDING.equals(this.f38417h.b())) {
            this.f38410a = true;
            j();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public void e() {
        this.f38417h.d(this);
    }

    @Override // com.google.android.libraries.navigation.internal.rc.c
    public void i(com.google.android.libraries.navigation.internal.rc.m mVar, com.google.android.libraries.navigation.internal.rc.m mVar2) {
        if (com.google.android.libraries.navigation.internal.rc.m.GUIDING.equals(mVar2)) {
            this.f38411b.execute(new dr(this));
        }
    }

    public final void j() {
        if (this.f38415f && this.f38410a && !this.f38416g) {
            this.f38414e.aA();
            this.f38414e.n();
            this.f38416g = true;
        }
    }
}
