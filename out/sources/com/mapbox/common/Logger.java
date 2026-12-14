package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class Logger {
    public static void addCategoryFilter(@NonNull String str) {
    }

    public static void d(@Nullable String str, @NonNull String str2) {
        Log.debug(str2, str);
    }

    public static void e(@Nullable String str, @NonNull String str2) {
        Log.error(str2, str);
    }

    public static void i(@Nullable String str, @NonNull String str2) {
        Log.info(str2, str);
    }

    public static void removeCategoryFilter(@NonNull String str) {
    }

    public static void w(@Nullable String str, @NonNull String str2) {
        Log.warning(str2, str);
    }
}
