package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class CornerTreatment {
    @Deprecated
    public void getCornerPath(float f7, float f8, @NonNull ShapePath shapePath) {
    }

    public void getCornerPath(@NonNull ShapePath shapePath, float f7, float f8, float f9) {
        getCornerPath(f7, f8, shapePath);
    }

    public void getCornerPath(@NonNull ShapePath shapePath, float f7, float f8, @NonNull RectF rectF, @NonNull CornerSize cornerSize) {
        getCornerPath(shapePath, f7, f8, cornerSize.getCornerSize(rectF));
    }
}
