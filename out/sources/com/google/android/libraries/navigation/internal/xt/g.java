package com.google.android.libraries.navigation.internal.xt;

import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
abstract class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f39374a;

    public g(String str, af afVar, z zVar) {
        super(str, afVar);
        com.google.android.libraries.navigation.internal.ya.ar.a(zVar.f39406e);
        this.f39374a = zVar;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final z f() {
        return z.a(this.f39374a, g());
    }

    public g(String str, UUID uuid, z zVar) {
        super(str, uuid);
        com.google.android.libraries.navigation.internal.ya.ar.a(zVar.f39406e);
        this.f39374a = zVar;
    }
}
