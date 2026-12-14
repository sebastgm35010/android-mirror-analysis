package com.google.maps.android.heatmaps;

import android.graphics.Color;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class Gradient {
    private static final int DEFAULT_COLOR_MAP_SIZE = 1000;
    public final int mColorMapSize;
    public int[] mColors;
    public float[] mStartPoints;

    private class ColorInterval {
        private final int color1;
        private final int color2;
        private final float duration;

        private ColorInterval(int i7, int i8, float f7) {
            this.color1 = i7;
            this.color2 = i8;
            this.duration = f7;
        }
    }

    public Gradient(int[] iArr, float[] fArr) {
        this(iArr, fArr, 1000);
    }

    private HashMap<Integer, ColorInterval> generateColorIntervals() {
        HashMap<Integer, ColorInterval> map = new HashMap<>();
        if (this.mStartPoints[0] != 0.0f) {
            map.put(0, new ColorInterval(Color.argb(0, Color.red(this.mColors[0]), Color.green(this.mColors[0]), Color.blue(this.mColors[0])), this.mColors[0], this.mColorMapSize * this.mStartPoints[0]));
        }
        for (int i7 = 1; i7 < this.mColors.length; i7++) {
            int i8 = i7 - 1;
            Integer numValueOf = Integer.valueOf((int) (this.mColorMapSize * this.mStartPoints[i8]));
            int[] iArr = this.mColors;
            int i9 = iArr[i8];
            int i10 = iArr[i7];
            float f7 = this.mColorMapSize;
            float[] fArr = this.mStartPoints;
            map.put(numValueOf, new ColorInterval(i9, i10, (fArr[i7] - fArr[i8]) * f7));
        }
        float[] fArr2 = this.mStartPoints;
        if (fArr2[fArr2.length - 1] != 1.0f) {
            int length = fArr2.length - 1;
            Integer numValueOf2 = Integer.valueOf((int) (this.mColorMapSize * fArr2[length]));
            int i11 = this.mColors[length];
            map.put(numValueOf2, new ColorInterval(i11, i11, this.mColorMapSize * (1.0f - this.mStartPoints[length])));
        }
        return map;
    }

    static int interpolateColor(int i7, int i8, float f7) {
        int iAlpha = (int) (((Color.alpha(i8) - Color.alpha(i7)) * f7) + Color.alpha(i7));
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(i7), Color.green(i7), Color.blue(i7), fArr);
        float[] fArr2 = new float[3];
        Color.RGBToHSV(Color.red(i8), Color.green(i8), Color.blue(i8), fArr2);
        float f8 = fArr[0];
        float f9 = fArr2[0];
        if (f8 - f9 > 180.0f) {
            fArr2[0] = f9 + 360.0f;
        } else if (f9 - f8 > 180.0f) {
            fArr[0] = f8 + 360.0f;
        }
        float[] fArr3 = new float[3];
        for (int i9 = 0; i9 < 3; i9++) {
            float f10 = fArr2[i9];
            float f11 = fArr[i9];
            fArr3[i9] = ((f10 - f11) * f7) + f11;
        }
        return Color.HSVToColor(iAlpha, fArr3);
    }

    int[] generateColorMap(double d7) {
        HashMap<Integer, ColorInterval> mapGenerateColorIntervals = generateColorIntervals();
        int[] iArr = new int[this.mColorMapSize];
        ColorInterval colorInterval = mapGenerateColorIntervals.get(0);
        int i7 = 0;
        for (int i8 = 0; i8 < this.mColorMapSize; i8++) {
            if (mapGenerateColorIntervals.containsKey(Integer.valueOf(i8))) {
                colorInterval = mapGenerateColorIntervals.get(Integer.valueOf(i8));
                i7 = i8;
            }
            iArr[i8] = interpolateColor(colorInterval.color1, colorInterval.color2, (i8 - i7) / colorInterval.duration);
        }
        if (d7 != 1.0d) {
            for (int i9 = 0; i9 < this.mColorMapSize; i9++) {
                int i10 = iArr[i9];
                iArr[i9] = Color.argb((int) (((double) Color.alpha(i10)) * d7), Color.red(i10), Color.green(i10), Color.blue(i10));
            }
        }
        return iArr;
    }

    public Gradient(int[] iArr, float[] fArr, int i7) {
        if (iArr.length != fArr.length) {
            throw new IllegalArgumentException("colors and startPoints should be same length");
        }
        if (iArr.length == 0) {
            throw new IllegalArgumentException("No colors have been defined");
        }
        for (int i8 = 1; i8 < fArr.length; i8++) {
            if (fArr[i8] <= fArr[i8 - 1]) {
                throw new IllegalArgumentException("startPoints should be in increasing order");
            }
        }
        this.mColorMapSize = i7;
        int[] iArr2 = new int[iArr.length];
        this.mColors = iArr2;
        this.mStartPoints = new float[fArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        System.arraycopy(fArr, 0, this.mStartPoints, 0, fArr.length);
    }
}
