package com.google.android.material.elevation;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialAttributes;

/* JADX INFO: loaded from: classes5.dex */
public class ElevationOverlayProvider {
    private static final float FORMULA_MULTIPLIER = 4.5f;
    private static final float FORMULA_OFFSET = 2.0f;
    private static final int OVERLAY_ACCENT_COLOR_ALPHA = (int) Math.round(5.1000000000000005d);
    private final int colorSurface;
    private final float displayDensity;
    private final int elevationOverlayAccentColor;
    private final int elevationOverlayColor;
    private final boolean elevationOverlayEnabled;

    public ElevationOverlayProvider(@NonNull Context context) {
        this(MaterialAttributes.resolveBoolean(context, R.attr.elevationOverlayEnabled, false), MaterialColors.getColor(context, R.attr.elevationOverlayColor, 0), MaterialColors.getColor(context, R.attr.elevationOverlayAccentColor, 0), MaterialColors.getColor(context, R.attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean isThemeSurfaceColor(@ColorInt int i7) {
        return ColorUtils.setAlphaComponent(i7, 255) == this.colorSurface;
    }

    public int calculateOverlayAlpha(float f7) {
        return Math.round(calculateOverlayAlphaFraction(f7) * 255.0f);
    }

    public float calculateOverlayAlphaFraction(float f7) {
        float f8 = this.displayDensity;
        if (f8 <= 0.0f || f7 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f7 / f8)) * FORMULA_MULTIPLIER) + 2.0f) / 100.0f, 1.0f);
    }

    @ColorInt
    public int compositeOverlay(@ColorInt int i7, float f7, @NonNull View view) {
        return compositeOverlay(i7, f7 + getParentAbsoluteElevation(view));
    }

    @ColorInt
    public int compositeOverlayIfNeeded(@ColorInt int i7, float f7, @NonNull View view) {
        return compositeOverlayIfNeeded(i7, f7 + getParentAbsoluteElevation(view));
    }

    @ColorInt
    public int compositeOverlayWithThemeSurfaceColorIfNeeded(float f7, @NonNull View view) {
        return compositeOverlayWithThemeSurfaceColorIfNeeded(f7 + getParentAbsoluteElevation(view));
    }

    public float getParentAbsoluteElevation(@NonNull View view) {
        return ViewUtils.getParentAbsoluteElevation(view);
    }

    @ColorInt
    public int getThemeElevationOverlayColor() {
        return this.elevationOverlayColor;
    }

    @ColorInt
    public int getThemeSurfaceColor() {
        return this.colorSurface;
    }

    public boolean isThemeElevationOverlayEnabled() {
        return this.elevationOverlayEnabled;
    }

    @ColorInt
    public int compositeOverlay(@ColorInt int i7, float f7) {
        int i8;
        float fCalculateOverlayAlphaFraction = calculateOverlayAlphaFraction(f7);
        int iAlpha = Color.alpha(i7);
        int iLayer = MaterialColors.layer(ColorUtils.setAlphaComponent(i7, 255), this.elevationOverlayColor, fCalculateOverlayAlphaFraction);
        if (fCalculateOverlayAlphaFraction > 0.0f && (i8 = this.elevationOverlayAccentColor) != 0) {
            iLayer = MaterialColors.layer(iLayer, ColorUtils.setAlphaComponent(i8, OVERLAY_ACCENT_COLOR_ALPHA));
        }
        return ColorUtils.setAlphaComponent(iLayer, iAlpha);
    }

    @ColorInt
    public int compositeOverlayIfNeeded(@ColorInt int i7, float f7) {
        return (this.elevationOverlayEnabled && isThemeSurfaceColor(i7)) ? compositeOverlay(i7, f7) : i7;
    }

    @ColorInt
    public int compositeOverlayWithThemeSurfaceColorIfNeeded(float f7) {
        return compositeOverlayIfNeeded(this.colorSurface, f7);
    }

    public ElevationOverlayProvider(boolean z6, @ColorInt int i7, @ColorInt int i8, @ColorInt int i9, float f7) {
        this.elevationOverlayEnabled = z6;
        this.elevationOverlayColor = i7;
        this.elevationOverlayAccentColor = i8;
        this.colorSurface = i9;
        this.displayDensity = f7;
    }
}
