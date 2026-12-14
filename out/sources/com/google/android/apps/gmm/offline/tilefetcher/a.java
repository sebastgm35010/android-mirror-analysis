package com.google.android.apps.gmm.offline.tilefetcher;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f2746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f2747b;

    public a(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f2746a = aVar;
        this.f2747b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        return new NativeOfflineTileController(((d) this.f2746a).a(), com.google.android.libraries.navigation.internal.ex.h.b());
    }
}
