package com.google.android.libraries.navigation.internal.uv;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f37796a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f37797b = new Handler(Looper.getMainLooper());

    private c() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f37797b.post(runnable);
    }
}
