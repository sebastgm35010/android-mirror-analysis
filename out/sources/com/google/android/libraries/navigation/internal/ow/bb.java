package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.ace.Cdo;

/* JADX INFO: loaded from: classes4.dex */
public final class bb implements com.google.android.libraries.navigation.internal.ox.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.eq f30392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final hc f30393c;

    public bb(int i7, hc hcVar) {
        this.f30391a = i7;
        this.f30393c = hcVar;
        com.google.android.libraries.navigation.internal.ace.ep epVar = (com.google.android.libraries.navigation.internal.ace.ep) com.google.android.libraries.navigation.internal.ace.eq.f11935a.q();
        if (!epVar.f15117b.G()) {
            epVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.eq eqVar = (com.google.android.libraries.navigation.internal.ace.eq) epVar.f15117b;
        eqVar.f11937b |= 1;
        eqVar.f11938c = i7;
        this.f30392b = (com.google.android.libraries.navigation.internal.ace.eq) epVar.v();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public final int a() {
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public final Cdo b() {
        Cdo cdo = (Cdo) com.google.android.libraries.navigation.internal.ace.dp.f11800a.q();
        cdo.E(com.google.android.libraries.navigation.internal.ace.er.f11943e, this.f30392b);
        return cdo;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public final com.google.android.libraries.navigation.internal.ace.dq c() {
        com.google.android.libraries.navigation.internal.ace.dq dqVar = (com.google.android.libraries.navigation.internal.ace.dq) com.google.android.libraries.navigation.internal.ace.dt.f11815a.q();
        dqVar.E(com.google.android.libraries.navigation.internal.ace.er.f11942d, this.f30392b);
        return dqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public final com.google.android.libraries.navigation.internal.ace.dw d() {
        com.google.android.libraries.navigation.internal.ace.dw dwVar = (com.google.android.libraries.navigation.internal.ace.dw) com.google.android.libraries.navigation.internal.ace.ed.f11866a.q();
        dwVar.E(com.google.android.libraries.navigation.internal.ace.er.f11941c, this.f30392b);
        return dwVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public final com.google.android.libraries.navigation.internal.ace.eq e() {
        return this.f30392b;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.an
    public final void f(Runnable runnable) {
        this.f30393c.f30853a.a(runnable);
    }

    @Override // com.google.android.libraries.navigation.internal.ox.g
    public final boolean o(com.google.android.libraries.navigation.internal.nu.an anVar, boolean z6) {
        return anVar instanceof bb;
    }
}
