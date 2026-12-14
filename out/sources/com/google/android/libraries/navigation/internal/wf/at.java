package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.internal.aaf.hw;

/* JADX INFO: loaded from: classes4.dex */
public final class at extends com.google.android.libraries.navigation.internal.aaf.fh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.environment.ak f38281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f38282b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f38283j;

    public at(com.google.android.libraries.navigation.internal.aaf.be beVar, com.google.android.libraries.navigation.internal.aaf.ac acVar, com.google.android.libraries.navigation.internal.aaf.ff ffVar, com.google.android.libraries.navigation.internal.aaf.fj fjVar, com.google.android.libraries.navigation.internal.lq.o oVar, hw hwVar, com.google.android.libraries.navigation.internal.ya.br brVar, com.google.android.libraries.navigation.internal.aaf.bq bqVar, com.google.android.libraries.navigation.environment.ak akVar) {
        super(beVar, acVar, ffVar, fjVar, oVar, hwVar, brVar, bqVar);
        this.f38283j = true;
        this.f38282b = false;
        this.f38281a = akVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fh
    public final void b() {
        if (this.f6692f) {
            this.f38281a.B().e(this);
        }
        super.b();
        this.f38283j = false;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fh
    public final void c() {
        if (!this.f6692f) {
            com.google.android.libraries.navigation.internal.ir.e eVarB = this.f38281a.B();
            com.google.android.libraries.navigation.internal.yc.fv fvVar = new com.google.android.libraries.navigation.internal.yc.fv();
            fvVar.b(com.google.android.libraries.navigation.internal.di.p.class, new au(0, com.google.android.libraries.navigation.internal.di.p.class, this, com.google.android.libraries.navigation.internal.io.ap.DANGEROUS_PUBLISHER_THREAD));
            fvVar.b(com.google.android.libraries.navigation.internal.dd.f.class, new au(1, com.google.android.libraries.navigation.internal.dd.f.class, this, com.google.android.libraries.navigation.internal.io.ap.UI_THREAD));
            eVarB.c(this, fvVar.a());
        }
        super.c();
        this.f38283j = true;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fh
    public final void d(boolean z6) {
        this.f6690d.c(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fh
    public final void e(boolean z6) {
        this.f6690d.f(z6);
        if (this.f6690d.i() || !z6) {
            return;
        }
        if (this.f38283j) {
            c();
        } else {
            this.f6690d.b();
        }
    }
}
