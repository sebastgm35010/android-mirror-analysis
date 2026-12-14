package com.google.android.libraries.navigation.internal.xt;

import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UUID f39392a = UUID.randomUUID();

    private s(s sVar, String str, z zVar) {
        super(str, sVar, zVar);
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final z g() {
        return y.f39401a;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final af h(String str, z zVar) {
        return new s(this, str, zVar);
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final void i() {
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final void j() {
    }

    public s(UUID uuid, z zVar) {
        super("Missing Trace", uuid, zVar);
    }
}
