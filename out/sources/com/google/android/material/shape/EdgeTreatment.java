package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class EdgeTreatment {
    boolean forceIntersection() {
        return false;
    }

    @Deprecated
    public void getEdgePath(float f7, float f8, @NonNull ShapePath shapePath) {
        getEdgePath(f7, f7 / 2.0f, f8, shapePath);
    }

    public void getEdgePath(float f7, float f8, float f9, @NonNull ShapePath shapePath) {
        shapePath.lineTo(f7, 0.0f);
    }
}
