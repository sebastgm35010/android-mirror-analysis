package com.blankj.utilcode.util;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public final class ColorUtils {
    private ColorUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static int getColor(@ColorRes int i7) {
        return ContextCompat.getColor(Utils.getApp(), i7);
    }

    public static int getRandomColor() {
        return getRandomColor(true);
    }

    public static String int2ArgbString(@ColorInt int i7) {
        String hexString = Integer.toHexString(i7);
        while (hexString.length() < 6) {
            hexString = "0" + hexString;
        }
        while (hexString.length() < 8) {
            hexString = "f" + hexString;
        }
        return "#" + hexString;
    }

    public static String int2RgbString(@ColorInt int i7) {
        String hexString = Integer.toHexString(i7 & ViewCompat.MEASURED_SIZE_MASK);
        while (hexString.length() < 6) {
            hexString = "0" + hexString;
        }
        return "#" + hexString;
    }

    public static boolean isLightColor(@ColorInt int i7) {
        return ((((double) Color.red(i7)) * 0.299d) + (((double) Color.green(i7)) * 0.587d)) + (((double) Color.blue(i7)) * 0.114d) >= 127.5d;
    }

    public static int setAlphaComponent(@ColorInt int i7, @FloatRange(from = 0.0d, to = 1.0d) float f7) {
        return (i7 & ViewCompat.MEASURED_SIZE_MASK) | (((int) ((f7 * 255.0f) + 0.5f)) << 24);
    }

    public static int setBlueComponent(@ColorInt int i7, @FloatRange(from = 0.0d, to = 1.0d) float f7) {
        return (i7 & InputDeviceCompat.SOURCE_ANY) | ((int) ((f7 * 255.0f) + 0.5f));
    }

    public static int setGreenComponent(@ColorInt int i7, @FloatRange(from = 0.0d, to = 1.0d) float f7) {
        return (i7 & (-65281)) | (((int) ((f7 * 255.0f) + 0.5f)) << 8);
    }

    public static int setRedComponent(@ColorInt int i7, @FloatRange(from = 0.0d, to = 1.0d) float f7) {
        return (i7 & (-16711681)) | (((int) ((f7 * 255.0f) + 0.5f)) << 16);
    }

    public static int string2Int(@NonNull String str) {
        return Color.parseColor(str);
    }

    public static int getRandomColor(boolean z6) {
        return (z6 ? ((int) (Math.random() * 256.0d)) << 24 : ViewCompat.MEASURED_STATE_MASK) | ((int) (Math.random() * 1.6777216E7d));
    }

    public static int setAlphaComponent(@ColorInt int i7, @IntRange(from = 0, to = 255) int i8) {
        return (i7 & ViewCompat.MEASURED_SIZE_MASK) | (i8 << 24);
    }

    public static int setBlueComponent(@ColorInt int i7, @IntRange(from = 0, to = 255) int i8) {
        return (i7 & InputDeviceCompat.SOURCE_ANY) | i8;
    }

    public static int setGreenComponent(@ColorInt int i7, @IntRange(from = 0, to = 255) int i8) {
        return (i7 & (-65281)) | (i8 << 8);
    }

    public static int setRedComponent(@ColorInt int i7, @IntRange(from = 0, to = 255) int i8) {
        return (i7 & (-16711681)) | (i8 << 16);
    }
}
