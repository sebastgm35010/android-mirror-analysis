package com.mapbox.bindgen;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public final class CleanerService {
    private static final Cleaner cleaner = Cleaner.create();

    public static void register(@NonNull Object obj, @NonNull Runnable runnable) {
        cleaner.register(obj, runnable);
    }
}
