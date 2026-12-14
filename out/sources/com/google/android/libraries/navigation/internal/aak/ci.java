package com.google.android.libraries.navigation.internal.aak;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class ci implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7374b;

    public ci(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f7373a = aVar;
        this.f7374b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) this.f7373a.a();
        return new com.google.android.libraries.navigation.internal.gh.ae(com.google.android.libraries.navigation.internal.hp.b.b(), ((com.google.android.libraries.navigation.internal.hy.b) this.f7374b.a()).d(), com.google.android.libraries.navigation.internal.ya.bw.a(new bf(context)));
    }
}
