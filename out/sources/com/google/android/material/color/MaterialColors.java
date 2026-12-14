package com.google.android.material.color;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.google.android.material.R;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: loaded from: classes5.dex */
public class MaterialColors {
    public static final float ALPHA_DISABLED = 0.38f;
    public static final float ALPHA_DISABLED_LOW = 0.12f;
    public static final float ALPHA_FULL = 1.0f;
    public static final float ALPHA_LOW = 0.32f;
    public static final float ALPHA_MEDIUM = 0.54f;
    private static final int TONE_ACCENT_CONTAINER_DARK = 20;
    private static final int TONE_ACCENT_CONTAINER_LIGHT = 90;
    private static final int TONE_ACCENT_DARK = 70;
    private static final int TONE_ACCENT_LIGHT = 40;
    private static final int TONE_ON_ACCENT_CONTAINER_DARK = 80;
    private static final int TONE_ON_ACCENT_CONTAINER_LIGHT = 10;
    private static final int TONE_ON_ACCENT_DARK = 10;
    private static final int TONE_ON_ACCENT_LIGHT = 100;

    private MaterialColors() {
    }

    @ColorInt
    public static int compositeARGBWithAlpha(@ColorInt int i7, @IntRange(from = 0, to = 255) int i8) {
        return androidx.core.graphics.ColorUtils.setAlphaComponent(i7, (Color.alpha(i7) * i8) / 255);
    }

    @ColorInt
    public static int getColor(@NonNull View view, @AttrRes int i7) {
        return MaterialAttributes.resolveOrThrow(view, i7);
    }

    @ColorInt
    private static int getColorRole(@ColorInt int i7, @IntRange(from = 0, to = 100) int i8) {
        Hct hctFromInt = Hct.fromInt(i7);
        hctFromInt.setTone(i8);
        return hctFromInt.toInt();
    }

    @NonNull
    public static ColorRoles getColorRoles(@NonNull Context context, @ColorInt int i7) {
        return getColorRoles(i7, MaterialAttributes.resolveBoolean(context, R.attr.isLightTheme, true));
    }

    @ColorInt
    public static int harmonize(@ColorInt int i7, @ColorInt int i8) {
        return Blend.harmonize(i7, i8);
    }

    @ColorInt
    public static int harmonizeWithPrimary(@NonNull Context context, @ColorInt int i7) {
        return harmonize(i7, getColor(context, R.attr.colorPrimary, MaterialColors.class.getCanonicalName()));
    }

    public static boolean isColorLight(@ColorInt int i7) {
        return i7 != 0 && androidx.core.graphics.ColorUtils.calculateLuminance(i7) > 0.5d;
    }

    @ColorInt
    public static int layer(@NonNull View view, @AttrRes int i7, @AttrRes int i8) {
        return layer(view, i7, i8, 1.0f);
    }

    @ColorInt
    public static int getColor(Context context, @AttrRes int i7, String str) {
        return MaterialAttributes.resolveOrThrow(context, i7, str);
    }

    @ColorInt
    public static int layer(@NonNull View view, @AttrRes int i7, @AttrRes int i8, @FloatRange(from = 0.0d, to = 1.0d) float f7) {
        return layer(getColor(view, i7), getColor(view, i8), f7);
    }

    @ColorInt
    public static int getColor(@NonNull View view, @AttrRes int i7, @ColorInt int i8) {
        return getColor(view.getContext(), i7, i8);
    }

    @ColorInt
    public static int getColor(@NonNull Context context, @AttrRes int i7, @ColorInt int i8) {
        TypedValue typedValueResolve = MaterialAttributes.resolve(context, i7);
        return typedValueResolve != null ? typedValueResolve.data : i8;
    }

    @NonNull
    public static ColorRoles getColorRoles(@ColorInt int i7, boolean z6) {
        if (z6) {
            return new ColorRoles(getColorRole(i7, 40), getColorRole(i7, 100), getColorRole(i7, 90), getColorRole(i7, 10));
        }
        return new ColorRoles(getColorRole(i7, 70), getColorRole(i7, 10), getColorRole(i7, 20), getColorRole(i7, 80));
    }

    @ColorInt
    public static int layer(@ColorInt int i7, @ColorInt int i8, @FloatRange(from = 0.0d, to = 1.0d) float f7) {
        return layer(i7, androidx.core.graphics.ColorUtils.setAlphaComponent(i8, Math.round(Color.alpha(i8) * f7)));
    }

    @ColorInt
    public static int layer(@ColorInt int i7, @ColorInt int i8) {
        return androidx.core.graphics.ColorUtils.compositeColors(i8, i7);
    }
}
