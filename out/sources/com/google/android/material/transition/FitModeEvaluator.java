package com.google.android.material.transition;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes5.dex */
interface FitModeEvaluator {
    void applyMask(RectF rectF, float f7, FitModeResult fitModeResult);

    FitModeResult evaluate(float f7, float f8, float f9, float f10, float f11, float f12, float f13);

    boolean shouldMaskStartBounds(FitModeResult fitModeResult);
}
