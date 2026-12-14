package com.google.android.libraries.navigation.internal.ael;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f18185a;

    private l(k kVar) {
        this.f18185a = kVar;
    }

    public static k b(k kVar) {
        j.b(kVar);
        return new l(kVar);
    }

    @Deprecated
    public static k c(com.google.android.libraries.navigation.internal.aff.a aVar) {
        return b(n.a(aVar));
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        return e.b(this.f18185a);
    }
}
