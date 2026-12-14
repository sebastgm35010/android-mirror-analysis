package com.google.android.material.canvas;

import android.graphics.Canvas;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class CanvasCompat {
    private CanvasCompat() {
    }

    public static int saveLayerAlpha(@NonNull Canvas canvas, @Nullable RectF rectF, int i7) {
        return canvas.saveLayerAlpha(rectF, i7);
    }

    public static int saveLayerAlpha(@NonNull Canvas canvas, float f7, float f8, float f9, float f10, int i7) {
        return canvas.saveLayerAlpha(f7, f8, f9, f10, i7);
    }
}
