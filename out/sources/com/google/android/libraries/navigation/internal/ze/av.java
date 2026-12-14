package com.google.android.libraries.navigation.internal.ze;

import com.google.android.libraries.navigation.internal.yc.er;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f42316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final er f42317b;

    public av(boolean z6, er erVar) {
        this.f42316a = z6;
        this.f42317b = erVar;
    }

    public final bh a(Callable callable, Executor executor) {
        return new ab(this.f42317b, this.f42316a, executor, callable);
    }
}
