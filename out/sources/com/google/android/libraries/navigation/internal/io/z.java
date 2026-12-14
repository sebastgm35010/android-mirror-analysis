package com.google.android.libraries.navigation.internal.io;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes4.dex */
final class z extends HandlerThread implements ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ap f26658a;

    public z(ap apVar) {
        super(apVar.M, apVar.b());
        this.f26658a = apVar;
    }

    @Override // com.google.android.libraries.navigation.internal.io.ao
    public final ap a() {
        return this.f26658a;
    }
}
