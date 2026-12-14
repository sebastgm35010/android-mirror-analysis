package com.google.android.libraries.navigation.internal.od;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.bw;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29794b;

    public m(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f29793a = aVar;
        this.f29794b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context context = (Context) ((com.google.android.libraries.navigation.internal.ael.g) this.f29793a).f18183a;
        return new com.google.android.libraries.navigation.internal.gh.ae(com.google.android.libraries.navigation.internal.hp.b.b(), ((com.google.android.libraries.navigation.internal.hy.b) this.f29794b.a()).d(), bw.a(new j(context)));
    }
}
