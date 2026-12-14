package com.google.android.libraries.navigation.internal.ro;

/* JADX INFO: loaded from: classes4.dex */
final class bf implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bo f34316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f34317b;

    public bf(bo boVar, int i7) {
        this.f34317b = i7;
        this.f34316a = boVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        int i7 = bo.f34328t;
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1356)).p("VoiceGuidance-error");
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            this.f34316a.j(this.f34317b, 1);
        }
    }
}
