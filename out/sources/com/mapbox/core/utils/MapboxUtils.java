package com.mapbox.core.utils;

/* JADX INFO: loaded from: classes5.dex */
public final class MapboxUtils {
    private MapboxUtils() {
    }

    public static boolean isAccessTokenValid(String str) {
        return !TextUtils.isEmpty(str) && (str.startsWith("pk.") || str.startsWith("sk.") || str.startsWith("tk."));
    }
}
