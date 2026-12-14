package com.google.android.libraries.navigation.internal.lw;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class s implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f28593a = new com.google.android.libraries.navigation.internal.ll.c(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f28593a.post(runnable);
    }
}
