package com.google.android.libraries.navigation.internal.to;

/* JADX INFO: loaded from: classes4.dex */
final class u implements com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aa f36733a;

    public u(aa aaVar) {
        this.f36733a = aaVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        Boolean bool = (Boolean) mVar.c();
        if (bool != null) {
            ((com.google.android.libraries.navigation.internal.tp.a.C0115a) this.f36733a.f36655b).f36749j = bool.booleanValue();
            com.google.android.libraries.navigation.internal.ej.e eVar = this.f36733a.f36656c;
            if (eVar == null || !((com.google.android.libraries.navigation.internal.tp.a) eVar).c()) {
                return;
            }
            this.f36733a.q();
        }
    }
}
