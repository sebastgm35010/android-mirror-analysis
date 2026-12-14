package com.mapbox.search.ui.utils.extenstion;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.core.graphics.drawable.DrawableCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"setTintCompat", "Landroid/graphics/drawable/Drawable;", "color", "", "mode", "Landroid/graphics/PorterDuff$Mode;", "mapbox-search-android-ui-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class DrawableKt {
    @NotNull
    public static final Drawable setTintCompat(@NotNull Drawable drawable, @ColorInt int i7, @NotNull PorterDuff.Mode mode) {
        Intrinsics.j(drawable, "<this>");
        Intrinsics.j(mode, "mode");
        Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
        DrawableCompat.setTintMode(drawableMutate, mode);
        DrawableCompat.setTint(drawableMutate, i7);
        Intrinsics.i(drawableMutate, "{\n        DrawableCompat…s, color)\n        }\n    }");
        return drawableMutate;
    }

    public static /* synthetic */ Drawable setTintCompat$default(Drawable drawable, int i7, PorterDuff.Mode mode, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        return setTintCompat(drawable, i7, mode);
    }
}
