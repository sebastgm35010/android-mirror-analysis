package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
public final class ck implements com.google.android.libraries.navigation.internal.nu.af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ya.as f30503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final cm f30504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final cl f30505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.hc f30506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ cn f30507e;

    public ck(cn cnVar, com.google.android.libraries.navigation.internal.ya.as asVar, cm cmVar, com.google.android.libraries.navigation.internal.ace.hc hcVar) {
        this.f30507e = cnVar;
        this.f30505c = new cl(cnVar);
        this.f30503a = asVar;
        this.f30504b = cmVar;
        this.f30506d = hcVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.af
    public final com.google.android.libraries.navigation.internal.nu.ae a(com.google.android.libraries.navigation.internal.pf.ej ejVar, float f7) {
        com.google.android.libraries.navigation.internal.acg.bo boVar;
        int iFloor = (int) Math.floor(f7);
        cl clVar = this.f30505c;
        clVar.f30508a = ejVar;
        clVar.f30509b = iFloor;
        synchronized (this.f30507e) {
            boVar = this.f30507e.f30519f;
        }
        return this.f30504b.a(ejVar, this.f30505c, boVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.af
    public final boolean b(com.google.android.libraries.navigation.internal.pf.ej ejVar) {
        return this.f30503a.a(ejVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.af
    public final com.google.android.libraries.navigation.internal.nu.ae c() {
        return cn.f30516c;
    }
}
