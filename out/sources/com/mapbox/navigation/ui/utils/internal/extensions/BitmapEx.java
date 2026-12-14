package com.mapbox.navigation.ui.utils.internal.extensions;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"drawableWithHeight", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/Bitmap;", "drawableHeight", "", "resources", "Landroid/content/res/Resources;", "libnavui-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "BitmapEx")
public final class BitmapEx {
    @NotNull
    public static final Drawable drawableWithHeight(@NotNull Bitmap bitmap, int i7, @NotNull Resources resources) {
        Intrinsics.j(bitmap, "<this>");
        Intrinsics.j(resources, "resources");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmap);
        bitmapDrawable.setBounds(0, 0, (int) ((((double) i7) * ((double) bitmap.getWidth())) / ((double) bitmap.getHeight())), i7);
        return bitmapDrawable;
    }
}
