package com.google.android.libraries.navigation.environment;

import android.app.Application;

/* JADX INFO: loaded from: classes4.dex */
public final class bu implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5819b;

    public bu(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f5818a = aVar;
        this.f5819b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Application application = (Application) ((com.google.android.libraries.navigation.internal.ael.g) this.f5818a).f18183a;
        return new com.google.android.libraries.navigation.internal.wg.m(application, com.google.android.libraries.navigation.internal.ys.bb.f40703c, ((com.google.android.libraries.navigation.internal.we.g) this.f5819b).a(), NavApiEnvironmentManager.getOrCreate(application).bn());
    }
}
