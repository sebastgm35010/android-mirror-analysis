package com.google.android.libraries.navigation.internal.gw;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
final class b implements com.google.android.libraries.navigation.internal.gs.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Future f25314a;

    public b(Future future) {
        this.f25314a = future;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.b
    public final boolean a() {
        return this.f25314a.cancel(true);
    }
}
