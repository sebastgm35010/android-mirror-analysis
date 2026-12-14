package com.google.android.libraries.navigation.internal.xt;

import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
final class u extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final u f39393a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final UUID f39394b = UUID.randomUUID();

    public u() {
        super("<skip trace>", f39394b, y.f39401a);
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final z g() {
        return y.f39401a;
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final af h(String str, z zVar) {
        throw new IllegalStateException("Can't create child trace for no trace!");
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final void i() {
    }

    @Override // com.google.android.libraries.navigation.internal.xt.af
    public final void j() {
    }
}
