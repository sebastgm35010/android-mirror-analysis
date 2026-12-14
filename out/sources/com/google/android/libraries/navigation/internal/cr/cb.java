package com.google.android.libraries.navigation.internal.cr;

/* JADX INFO: loaded from: classes4.dex */
public final class cb implements bz {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21742d = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.cr.cb");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f21743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f21744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f21745c;

    public cb(com.google.android.libraries.navigation.internal.nu.an anVar, com.google.android.libraries.navigation.internal.nu.an anVar2, com.google.android.libraries.navigation.internal.nu.an anVar3) {
        this.f21743a = anVar;
        this.f21744b = anVar2;
        this.f21745c = anVar3;
    }

    public static com.google.android.libraries.navigation.internal.ze.bh c(com.google.android.libraries.navigation.internal.nu.an anVar, com.google.android.libraries.navigation.internal.nu.an anVar2, com.google.android.libraries.navigation.internal.nu.an anVar3) {
        com.google.android.libraries.navigation.internal.ze.bh bhVarB = ap.b(anVar);
        com.google.android.libraries.navigation.internal.ze.bh bhVarB2 = ap.b(anVar2);
        com.google.android.libraries.navigation.internal.ze.bh bhVarB3 = ap.b(anVar3);
        com.google.android.libraries.navigation.internal.ze.by byVar = new com.google.android.libraries.navigation.internal.ze.by();
        com.google.android.libraries.navigation.internal.xw.c.c(com.google.android.libraries.navigation.internal.ze.ax.d(bhVarB, bhVarB2, bhVarB3), new ca(byVar), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
        return byVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.am
    public final void a(com.google.android.libraries.navigation.internal.nu.au auVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.am
    public final cc b(ak akVar) {
        return new by(this, akVar.f21639b);
    }
}
