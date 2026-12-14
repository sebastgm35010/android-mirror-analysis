package com.google.android.libraries.navigation.internal.aad;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f6127a = new z(Looper.getMainLooper().getThread());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f6128b;

    @VisibleForTesting
    public z(@NonNull Thread thread) {
        s.k(thread, "expectedThread");
        this.f6128b = thread;
    }

    public final void a() {
        t.b(Thread.currentThread() == this.f6128b, "Not on the main thread");
    }

    public final void b() {
        t.b(Thread.currentThread() != this.f6128b, "Should not be on the main thread");
    }
}
