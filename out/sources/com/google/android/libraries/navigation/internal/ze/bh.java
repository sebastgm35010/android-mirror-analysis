package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public interface bh<V> extends Future<V> {
    void l(Runnable runnable, Executor executor);
}
