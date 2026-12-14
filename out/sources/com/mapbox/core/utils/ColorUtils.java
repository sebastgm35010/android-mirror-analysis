package com.mapbox.core.utils;

/* JADX INFO: loaded from: classes5.dex */
public final class ColorUtils {
    private ColorUtils() {
    }

    public static String toHexString(int i7, int i8, int i9) {
        String str = String.format("%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
        if (str.length() >= 6) {
            return str;
        }
        return "000000".substring(0, 6 - str.length()) + str;
    }
}
