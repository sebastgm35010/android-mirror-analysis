package com.google.android.libraries.navigation.internal.ip;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26687a;

    public u(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f26687a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Looper a() {
        Looper looper = ((com.google.android.libraries.navigation.internal.io.aa) ((t) this.f26687a).a()).f26559f;
        com.google.android.libraries.navigation.internal.ael.j.d(looper);
        return looper;
    }
}
