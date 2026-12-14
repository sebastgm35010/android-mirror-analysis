package com.google.android.libraries.navigation.internal.gh;

import android.app.Application;
import com.google.android.libraries.navigation.internal.ya.bw;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24947b;

    public u(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f24946a = aVar;
        this.f24947b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Application application = (Application) ((com.google.android.libraries.navigation.internal.ael.g) this.f24946a).f18183a;
        return new ae(com.google.android.libraries.navigation.internal.hp.b.b(), ((com.google.android.libraries.navigation.internal.hy.b) this.f24947b.a()).d(), bw.a(new s(application)));
    }
}
