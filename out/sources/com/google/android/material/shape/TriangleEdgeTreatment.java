package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class TriangleEdgeTreatment extends EdgeTreatment {
    private final boolean inside;
    private final float size;

    public TriangleEdgeTreatment(float f7, boolean z6) {
        this.size = f7;
        this.inside = z6;
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    public void getEdgePath(float f7, float f8, float f9, @NonNull ShapePath shapePath) {
        shapePath.lineTo(f8 - (this.size * f9), 0.0f);
        shapePath.lineTo(f8, (this.inside ? this.size : -this.size) * f9);
        shapePath.lineTo(f8 + (this.size * f9), 0.0f);
        shapePath.lineTo(f7, 0.0f);
    }
}
