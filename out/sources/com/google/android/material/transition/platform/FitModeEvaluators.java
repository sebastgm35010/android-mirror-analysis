package com.google.android.material.transition.platform;

import android.graphics.RectF;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(21)
class FitModeEvaluators {
    private static final FitModeEvaluator WIDTH = new FitModeEvaluator() { // from class: com.google.android.material.transition.platform.FitModeEvaluators.1
        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public void applyMask(RectF rectF, float f7, FitModeResult fitModeResult) {
            rectF.bottom -= Math.abs(fitModeResult.currentEndHeight - fitModeResult.currentStartHeight) * f7;
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public FitModeResult evaluate(float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
            float fLerp = TransitionUtils.lerp(f10, f12, f8, f9, f7, true);
            float f14 = fLerp / f10;
            float f15 = fLerp / f12;
            return new FitModeResult(f14, f15, fLerp, f11 * f14, fLerp, f13 * f15);
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public boolean shouldMaskStartBounds(FitModeResult fitModeResult) {
            return fitModeResult.currentStartHeight > fitModeResult.currentEndHeight;
        }
    };
    private static final FitModeEvaluator HEIGHT = new FitModeEvaluator() { // from class: com.google.android.material.transition.platform.FitModeEvaluators.2
        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public void applyMask(RectF rectF, float f7, FitModeResult fitModeResult) {
            float fAbs = (Math.abs(fitModeResult.currentEndWidth - fitModeResult.currentStartWidth) / 2.0f) * f7;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public FitModeResult evaluate(float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
            float fLerp = TransitionUtils.lerp(f11, f13, f8, f9, f7, true);
            float f14 = fLerp / f11;
            float f15 = fLerp / f13;
            return new FitModeResult(f14, f15, f10 * f14, fLerp, f12 * f15, fLerp);
        }

        @Override // com.google.android.material.transition.platform.FitModeEvaluator
        public boolean shouldMaskStartBounds(FitModeResult fitModeResult) {
            return fitModeResult.currentStartWidth > fitModeResult.currentEndWidth;
        }
    };

    private FitModeEvaluators() {
    }

    static FitModeEvaluator get(int i7, boolean z6, RectF rectF, RectF rectF2) {
        if (i7 == 0) {
            return shouldAutoFitToWidth(z6, rectF, rectF2) ? WIDTH : HEIGHT;
        }
        if (i7 == 1) {
            return WIDTH;
        }
        if (i7 == 2) {
            return HEIGHT;
        }
        throw new IllegalArgumentException("Invalid fit mode: " + i7);
    }

    private static boolean shouldAutoFitToWidth(boolean z6, RectF rectF, RectF rectF2) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fWidth2 = rectF2.width();
        float fHeight2 = rectF2.height();
        float f7 = (fHeight2 * fWidth) / fWidth2;
        float f8 = (fWidth2 * fHeight) / fWidth;
        if (z6) {
            if (f7 < fHeight) {
                return false;
            }
        } else if (f8 < fHeight2) {
            return false;
        }
        return true;
    }
}
