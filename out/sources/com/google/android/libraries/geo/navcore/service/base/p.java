package com.google.android.libraries.geo.navcore.service.base;

import android.app.Application;
import com.google.android.libraries.navigation.internal.ip.x;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5411b;

    public p(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f5410a = aVar;
        this.f5411b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        return new o((Application) ((com.google.android.libraries.navigation.internal.ael.g) this.f5410a).f18183a, ((x) this.f5411b).a());
    }
}
