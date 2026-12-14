package com.google.android.libraries.navigation.internal.ow;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
final class gh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f30787a;

    public gh(com.google.android.libraries.navigation.internal.ze.bl blVar) {
        this.f30787a = new AtomicReference(blVar);
    }

    public final com.google.android.libraries.navigation.internal.ze.bl a() {
        com.google.android.libraries.navigation.internal.ze.bl blVar = (com.google.android.libraries.navigation.internal.ze.bl) this.f30787a.getAndSet(null);
        com.google.android.libraries.navigation.internal.ya.ar.q(blVar);
        return blVar;
    }
}
