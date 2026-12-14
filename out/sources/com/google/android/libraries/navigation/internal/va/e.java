package com.google.android.libraries.navigation.internal.va;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.ze.bx;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.dd.c f37832a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f37834c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedDeque f37833b = new ConcurrentLinkedDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f37835d = new AtomicBoolean(false);

    @VisibleForTesting
    public e(Executor executor) {
        this.f37834c = new bx(executor);
    }
}
