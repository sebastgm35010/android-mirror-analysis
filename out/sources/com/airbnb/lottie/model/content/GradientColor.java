package com.airbnb.lottie.model.content;

import com.airbnb.lottie.utils.GammaEvaluator;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class GradientColor {
    private final int[] colors;
    private final float[] positions;

    public GradientColor(float[] fArr, int[] iArr) {
        this.positions = fArr;
        this.colors = iArr;
    }

    private int getColorForPosition(float f7) {
        int iBinarySearch = Arrays.binarySearch(this.positions, f7);
        if (iBinarySearch >= 0) {
            return this.colors[iBinarySearch];
        }
        int i7 = -(iBinarySearch + 1);
        if (i7 == 0) {
            return this.colors[0];
        }
        int[] iArr = this.colors;
        if (i7 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.positions;
        int i8 = i7 - 1;
        float f8 = fArr[i8];
        return GammaEvaluator.evaluate((f7 - f8) / (fArr[i7] - f8), iArr[i8], iArr[i7]);
    }

    public GradientColor copyWithPositions(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i7 = 0; i7 < fArr.length; i7++) {
            iArr[i7] = getColorForPosition(fArr[i7]);
        }
        return new GradientColor(fArr, iArr);
    }

    public int[] getColors() {
        return this.colors;
    }

    public float[] getPositions() {
        return this.positions;
    }

    public int getSize() {
        return this.colors.length;
    }

    public void lerp(GradientColor gradientColor, GradientColor gradientColor2, float f7) {
        if (gradientColor.colors.length == gradientColor2.colors.length) {
            for (int i7 = 0; i7 < gradientColor.colors.length; i7++) {
                this.positions[i7] = MiscUtils.lerp(gradientColor.positions[i7], gradientColor2.positions[i7], f7);
                this.colors[i7] = GammaEvaluator.evaluate(f7, gradientColor.colors[i7], gradientColor2.colors[i7]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + gradientColor.colors.length + " vs " + gradientColor2.colors.length + ")");
    }
}
