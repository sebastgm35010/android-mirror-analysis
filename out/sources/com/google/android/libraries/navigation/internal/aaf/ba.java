package com.google.android.libraries.navigation.internal.aaf;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
public final class ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f6299a = new ay(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f6300b = new az(Looper.getMainLooper());

    public final void a(com.google.android.libraries.navigation.internal.aae.n nVar) {
        Message.obtain(this.f6299a, 0, nVar).sendToTarget();
    }

    public final void b(com.google.android.libraries.navigation.internal.aae.n nVar) {
        Message.obtain(this.f6300b, 0, nVar).sendToTarget();
    }
}
