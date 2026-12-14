package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class bb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bc f18562a;

    public bb(bc bcVar) {
        this.f18562a = bcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bo boVar = this.f18562a.f18564b;
        db dbVar = boVar.f18594l;
        boVar.f18593k = null;
        boVar.f18594l = null;
        dbVar.c(com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("InternalSubchannel closed transport due to address change"));
    }
}
