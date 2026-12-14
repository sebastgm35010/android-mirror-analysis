package com.google.android.libraries.navigation.internal.xs;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.s;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f39312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Executor f39313b;

    public e(s sVar, Executor executor) {
        this.f39312a = sVar;
        ar.q(executor);
        this.f39313b = executor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f39312a = null;
        this.f39313b = null;
    }
}
