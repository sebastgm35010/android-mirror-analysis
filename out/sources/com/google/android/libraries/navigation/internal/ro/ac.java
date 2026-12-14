package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
final class ac implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f34207a;

    public ac(ae aeVar) {
        this.f34207a = aeVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        int i7 = ae.f34209q;
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1351)).p("VoiceGuidance-error");
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ae aeVar = this.f34207a;
            dv dvVar = aeVar.f34226o;
            if (dvVar != null) {
                aeVar.f34226o = null;
                aeVar.n(dvVar);
            } else {
                aeVar.f34225n = null;
                ao aoVar = aeVar.f34220i;
                com.google.android.libraries.navigation.internal.ya.ar.q(aoVar);
                aoVar.c(1);
            }
        }
    }
}
