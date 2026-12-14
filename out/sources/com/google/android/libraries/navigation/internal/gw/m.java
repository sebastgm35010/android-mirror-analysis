package com.google.android.libraries.navigation.internal.gw;

import com.google.android.libraries.navigation.internal.adh.cy;

/* JADX INFO: loaded from: classes4.dex */
final class m implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ cy f25352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gt.e f25353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gs.e f25354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gs.n f25355d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ q f25356e;

    public m(q qVar, cy cyVar, com.google.android.libraries.navigation.internal.gt.e eVar, com.google.android.libraries.navigation.internal.gs.e eVar2, com.google.android.libraries.navigation.internal.gs.n nVar) {
        this.f25352a = cyVar;
        this.f25353b = eVar;
        this.f25354c = eVar2;
        this.f25355d = nVar;
        this.f25356e = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        if (this.f25356e.f25382h.isDone() || this.f25356e.f(this.f25352a)) {
            return;
        }
        q qVar = this.f25356e;
        qVar.d(th, this.f25352a, ((com.google.android.libraries.navigation.internal.gy.ak) qVar.f25378d.a()).a(this.f25353b), 1, this.f25354c, this.f25355d);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
    }
}
