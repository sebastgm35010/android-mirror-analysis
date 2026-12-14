package com.carbit.map.sdk.utils;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003¨\u0006\u0005"}, d2 = {"reSize", "Landroid/graphics/Bitmap;", "newWidth", "", "newHeight", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ImageUtilKt {
    @NotNull
    public static final Bitmap reSize(@NotNull Bitmap bitmap, int i7, int i8) {
        Intrinsics.j(bitmap, "<this>");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i7 / width, i8 / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        Intrinsics.i(bitmapCreateBitmap, "createBitmap(this, 0, 0,…th, height, matrix, true)");
        return bitmapCreateBitmap;
    }
}
