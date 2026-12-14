package com.mapbox.bindgen;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class RecordUtils {
    private RecordUtils() {
    }

    public static String fieldToString(@Nullable Object obj) {
        if (obj == null) {
            return "";
        }
        return obj instanceof byte[] ? new String((byte[]) obj) : obj.toString();
    }
}
