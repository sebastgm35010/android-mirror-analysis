package com.google.android.datatransport;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class Event<T> {
    public static <T> Event<T> ofData(int i7, T t6, @Nullable ProductData productData) {
        return new AutoValue_Event(Integer.valueOf(i7), t6, Priority.DEFAULT, productData);
    }

    public static <T> Event<T> ofTelemetry(int i7, T t6, @Nullable ProductData productData) {
        return new AutoValue_Event(Integer.valueOf(i7), t6, Priority.VERY_LOW, productData);
    }

    public static <T> Event<T> ofUrgent(int i7, T t6, @Nullable ProductData productData) {
        return new AutoValue_Event(Integer.valueOf(i7), t6, Priority.HIGHEST, productData);
    }

    @Nullable
    public abstract Integer getCode();

    public abstract T getPayload();

    public abstract Priority getPriority();

    @Nullable
    public abstract ProductData getProductData();

    public static <T> Event<T> ofData(int i7, T t6) {
        return new AutoValue_Event(Integer.valueOf(i7), t6, Priority.DEFAULT, null);
    }

    public static <T> Event<T> ofTelemetry(int i7, T t6) {
        return new AutoValue_Event(Integer.valueOf(i7), t6, Priority.VERY_LOW, null);
    }

    public static <T> Event<T> ofUrgent(int i7, T t6) {
        return new AutoValue_Event(Integer.valueOf(i7), t6, Priority.HIGHEST, null);
    }

    public static <T> Event<T> ofData(T t6, @Nullable ProductData productData) {
        return new AutoValue_Event(null, t6, Priority.DEFAULT, productData);
    }

    public static <T> Event<T> ofTelemetry(T t6, @Nullable ProductData productData) {
        return new AutoValue_Event(null, t6, Priority.VERY_LOW, productData);
    }

    public static <T> Event<T> ofUrgent(T t6, @Nullable ProductData productData) {
        return new AutoValue_Event(null, t6, Priority.HIGHEST, productData);
    }

    public static <T> Event<T> ofData(T t6) {
        return new AutoValue_Event(null, t6, Priority.DEFAULT, null);
    }

    public static <T> Event<T> ofTelemetry(T t6) {
        return new AutoValue_Event(null, t6, Priority.VERY_LOW, null);
    }

    public static <T> Event<T> ofUrgent(T t6) {
        return new AutoValue_Event(null, t6, Priority.HIGHEST, null);
    }
}
