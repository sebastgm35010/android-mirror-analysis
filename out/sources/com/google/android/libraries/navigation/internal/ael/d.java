package com.google.android.libraries.navigation.internal.ael;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f18178a;

    public static void b(d dVar, k kVar) {
        j.b(kVar);
        if (dVar.f18178a != null) {
            throw new IllegalStateException();
        }
        dVar.f18178a = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final Object a() {
        k kVar = this.f18178a;
        if (kVar != null) {
            return kVar.a();
        }
        throw new IllegalStateException();
    }
}
