package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class cd extends com.google.android.libraries.navigation.internal.gb.o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.renderer.ag f31604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f31605d;

    public cd(com.google.android.libraries.geo.mapcore.renderer.ag agVar, boolean z6) {
        super(256, "SingleLabelPickEntityPool");
        this.f31604c = agVar;
        this.f31605d = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.gb.o
    protected final /* bridge */ /* synthetic */ Object d() {
        com.google.android.libraries.navigation.internal.pz.ap apVar = new com.google.android.libraries.navigation.internal.pz.ap(this.f31604c, this.f31605d);
        apVar.f4530n = new com.google.android.libraries.navigation.internal.pz.u(true, true, apVar);
        return apVar;
    }
}
