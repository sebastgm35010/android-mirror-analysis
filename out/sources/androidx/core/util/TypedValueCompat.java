package androidx.core.util;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class TypedValueCompat {
    private static final float INCHES_PER_MM = 0.03937008f;
    private static final float INCHES_PER_PT = 0.013888889f;

    @RequiresApi(34)
    private static class Api34Impl {
        private Api34Impl() {
        }

        @DoNotInline
        public static float deriveDimension(int i7, float f7, DisplayMetrics displayMetrics) {
            return TypedValue.deriveDimension(i7, f7, displayMetrics);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ComplexDimensionUnit {
    }

    private TypedValueCompat() {
    }

    public static float deriveDimension(int i7, float f7, @NonNull DisplayMetrics displayMetrics) {
        float f8;
        float f9;
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.deriveDimension(i7, f7, displayMetrics);
        }
        if (i7 == 0) {
            return f7;
        }
        if (i7 == 1) {
            float f10 = displayMetrics.density;
            if (f10 == 0.0f) {
                return 0.0f;
            }
            return f7 / f10;
        }
        if (i7 == 2) {
            float f11 = displayMetrics.scaledDensity;
            if (f11 == 0.0f) {
                return 0.0f;
            }
            return f7 / f11;
        }
        if (i7 == 3) {
            float f12 = displayMetrics.xdpi;
            if (f12 == 0.0f) {
                return 0.0f;
            }
            f8 = f7 / f12;
            f9 = INCHES_PER_PT;
        } else {
            if (i7 == 4) {
                float f13 = displayMetrics.xdpi;
                if (f13 == 0.0f) {
                    return 0.0f;
                }
                return f7 / f13;
            }
            if (i7 != 5) {
                throw new IllegalArgumentException("Invalid unitToConvertTo " + i7);
            }
            float f14 = displayMetrics.xdpi;
            if (f14 == 0.0f) {
                return 0.0f;
            }
            f8 = f7 / f14;
            f9 = INCHES_PER_MM;
        }
        return f8 / f9;
    }

    public static float dpToPx(float f7, @NonNull DisplayMetrics displayMetrics) {
        return TypedValue.applyDimension(1, f7, displayMetrics);
    }

    @SuppressLint({"WrongConstant"})
    public static int getUnitFromComplexDimension(int i7) {
        return i7 & 15;
    }

    public static float pxToDp(float f7, @NonNull DisplayMetrics displayMetrics) {
        return deriveDimension(1, f7, displayMetrics);
    }

    public static float pxToSp(float f7, @NonNull DisplayMetrics displayMetrics) {
        return deriveDimension(2, f7, displayMetrics);
    }

    public static float spToPx(float f7, @NonNull DisplayMetrics displayMetrics) {
        return TypedValue.applyDimension(2, f7, displayMetrics);
    }
}
