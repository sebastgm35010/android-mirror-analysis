package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public interface bk extends ExecutorService {
    bh c(Runnable runnable);

    bh d(Callable callable);
}
