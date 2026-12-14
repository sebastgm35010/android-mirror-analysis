package com.google.android.libraries.navigation.internal.to;

/* JADX INFO: loaded from: classes4.dex */
final class v implements com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aa f36734a;

    public v(aa aaVar) {
        this.f36734a = aaVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        Boolean bool = (Boolean) mVar.c();
        if (bool != null) {
            this.f36734a.f36655b.f23961a = bool.booleanValue();
            com.google.android.libraries.navigation.internal.ej.e eVar = this.f36734a.f36656c;
            if (eVar == null || !((com.google.android.libraries.navigation.internal.tp.a) eVar).c()) {
                return;
            }
            this.f36734a.q();
        }
    }
}
