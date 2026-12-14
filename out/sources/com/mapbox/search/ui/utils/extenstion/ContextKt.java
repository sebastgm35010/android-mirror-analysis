package com.mapbox.search.ui.utils.extenstion;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.util.TypedValue;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.Px;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\t\u001a\u00020\n*\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0001\u001a\u0018\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\u00022\b\b\u0001\u0010\u000e\u001a\u00020\nH\u0000\u001a\u0016\u0010\u000f\u001a\u00020\n*\u00020\u00022\b\b\u0001\u0010\u0010\u001a\u00020\nH\u0001\u001a\u001d\u0010\u0011\u001a\u0004\u0018\u00010\n*\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\nH\u0000¢\u0006\u0002\u0010\u0013\u001a\u001e\u0010\u0011\u001a\u00020\n*\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0000\u001a\u0016\u0010\u0015\u001a\u00020\n*\u00020\u00022\b\b\u0001\u0010\u0012\u001a\u00020\nH\u0000\u001a\u000e\u0010\u0016\u001a\u0004\u0018\u00010\u0017*\u00020\u0002H\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"inputMethodManager", "Landroid/view/inputmethod/InputMethodManager;", "Landroid/content/Context;", "getInputMethodManager", "(Landroid/content/Context;)Landroid/view/inputmethod/InputMethodManager;", "locationManager", "Landroid/location/LocationManager;", "getLocationManager", "(Landroid/content/Context;)Landroid/location/LocationManager;", "getColorCompat", "", "colorId", "getDrawableCompat", "Landroid/graphics/drawable/Drawable;", "id", "getPixelSize", TypedValues.Custom.S_DIMENSION, "resolveAttr", "resId", "(Landroid/content/Context;I)Ljava/lang/Integer;", "defaultValue", "resolveAttrOrThrow", "unwrapActivityOrNull", "Landroid/app/Activity;", "mapbox-search-android-ui-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ContextKt {
    @ColorInt
    public static final int getColorCompat(@NotNull Context context, @ColorRes int i7) {
        Intrinsics.j(context, "<this>");
        return ContextCompat.getColor(context, i7);
    }

    @Nullable
    public static final Drawable getDrawableCompat(@NotNull Context context, @DrawableRes int i7) {
        Intrinsics.j(context, "<this>");
        if (i7 == 0) {
            return null;
        }
        return ContextCompat.getDrawable(context, i7);
    }

    @NotNull
    public static final InputMethodManager getInputMethodManager(@NotNull Context context) {
        Intrinsics.j(context, "<this>");
        Object systemService = context.getSystemService("input_method");
        if (systemService != null) {
            return (InputMethodManager) systemService;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
    }

    @NotNull
    public static final LocationManager getLocationManager(@NotNull Context context) {
        Intrinsics.j(context, "<this>");
        Object systemService = context.getSystemService(EasyDriveProp.LOC);
        if (systemService != null) {
            return (LocationManager) systemService;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.location.LocationManager");
    }

    @Px
    public static final int getPixelSize(@NotNull Context context, @DimenRes int i7) {
        Intrinsics.j(context, "<this>");
        return context.getResources().getDimensionPixelSize(i7);
    }

    public static final int resolveAttr(@NotNull Context context, @AttrRes int i7, int i8) {
        Intrinsics.j(context, "<this>");
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(i7, typedValue, true) ? typedValue.data : i8;
    }

    public static final int resolveAttrOrThrow(@NotNull Context context, @AttrRes int i7) {
        Intrinsics.j(context, "<this>");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i7, typedValue, true)) {
            return typedValue.data;
        }
        throw new IllegalStateException(("Couldn't resolve attribute \"" + ((Object) context.getResources().getResourceEntryName(i7)) + "\"!").toString());
    }

    @Nullable
    public static final Activity unwrapActivityOrNull(@NotNull Context context) {
        Intrinsics.j(context, "<this>");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.i(baseContext, "baseContext");
        return unwrapActivityOrNull(baseContext);
    }

    @Nullable
    public static final Integer resolveAttr(@NotNull Context context, @AttrRes int i7) {
        Intrinsics.j(context, "<this>");
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i7, typedValue, true)) {
            return Integer.valueOf(typedValue.data);
        }
        return null;
    }
}
