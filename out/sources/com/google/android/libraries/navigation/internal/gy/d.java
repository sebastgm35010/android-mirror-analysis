package com.google.android.libraries.navigation.internal.gy;

import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.google.android.libraries.navigation.internal.gt.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.an f25517c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gh.a f25516b = new c(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final by f25515a = new by();

    public d(com.google.android.libraries.navigation.internal.ya.an anVar) {
        this.f25517c = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gt.f
    public final bh a() {
        bh bhVarH;
        if (!this.f25517c.g()) {
            return ax.f(new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25214b));
        }
        if (!this.f25517c.g()) {
            return ax.g(null);
        }
        com.google.android.libraries.navigation.internal.gt.b bVarB = b();
        if (bVarB != null) {
            return ax.g(bVarB);
        }
        synchronized (this) {
            bhVarH = ax.h(this.f25515a);
        }
        return bhVarH;
    }

    public final com.google.android.libraries.navigation.internal.gt.b b() {
        if (!this.f25517c.g()) {
            return null;
        }
        String strA = ((com.google.android.libraries.navigation.internal.gh.b) this.f25517c.c()).a();
        if (strA == null) {
            ((com.google.android.libraries.navigation.internal.gh.b) this.f25517c.c()).b(this.f25516b);
            strA = ((com.google.android.libraries.navigation.internal.gh.b) this.f25517c.c()).a();
        }
        if (strA != null) {
            return new com.google.android.libraries.navigation.internal.gt.a("apiToken", strA);
        }
        return null;
    }
}
