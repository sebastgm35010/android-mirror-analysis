package com.google.android.libraries.navigation.internal.le;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.ll.c;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f28273a;

    public a(Looper looper) {
        this.f28273a = new c(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f28273a.post(runnable);
    }
}
