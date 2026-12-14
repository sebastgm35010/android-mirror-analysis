package com.mapbox.bindgen;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ExpectedFactory {
    private ExpectedFactory() {
    }

    @NonNull
    public static <E, V> Expected<E, V> createError(@NonNull E e7) {
        return new Expected<>(e7, null);
    }

    @NonNull
    public static <E> Expected<E, None> createNone() {
        return new Expected<>(null, None.getInstance());
    }

    @NonNull
    public static <E, V> Expected<E, V> createValue(@NonNull V v6) {
        return new Expected<>(null, v6);
    }
}
