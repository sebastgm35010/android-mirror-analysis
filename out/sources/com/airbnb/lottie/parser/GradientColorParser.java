package com.airbnb.lottie.parser;

import android.graphics.Color;
import com.airbnb.lottie.model.content.GradientColor;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.GammaEvaluator;
import com.airbnb.lottie.utils.MiscUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class GradientColorParser implements ValueParser<GradientColor> {
    private int colorPoints;

    public GradientColorParser(int i7) {
        this.colorPoints = i7;
    }

    private GradientColor addOpacityStopsToGradientIfNeeded(GradientColor gradientColor, List<Float> list) {
        int i7 = this.colorPoints * 4;
        if (list.size() <= i7) {
            return gradientColor;
        }
        float[] positions = gradientColor.getPositions();
        int[] colors = gradientColor.getColors();
        int size = (list.size() - i7) / 2;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i8 = 0;
        while (i7 < list.size()) {
            if (i7 % 2 == 0) {
                fArr[i8] = list.get(i7).floatValue();
            } else {
                fArr2[i8] = list.get(i7).floatValue();
                i8++;
            }
            i7++;
        }
        float[] fArrMergeUniqueElements = mergeUniqueElements(gradientColor.getPositions(), fArr);
        int length = fArrMergeUniqueElements.length;
        int[] iArr = new int[length];
        for (int i9 = 0; i9 < length; i9++) {
            float f7 = fArrMergeUniqueElements[i9];
            int iBinarySearch = Arrays.binarySearch(positions, f7);
            int iBinarySearch2 = Arrays.binarySearch(fArr, f7);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                iArr[i9] = getColorInBetweenColorStops(f7, fArr2[iBinarySearch2], positions, colors);
            } else {
                iArr[i9] = getColorInBetweenOpacityStops(f7, colors[iBinarySearch], fArr, fArr2);
            }
        }
        return new GradientColor(fArrMergeUniqueElements, iArr);
    }

    private int getColorInBetweenOpacityStops(float f7, int i7, float[] fArr, float[] fArr2) {
        float fLerp;
        if (fArr2.length < 2 || f7 <= fArr[0]) {
            return Color.argb((int) (fArr2[0] * 255.0f), Color.red(i7), Color.green(i7), Color.blue(i7));
        }
        for (int i8 = 1; i8 < fArr.length; i8++) {
            float f8 = fArr[i8];
            if (f8 >= f7 || i8 == fArr.length - 1) {
                if (f8 <= f7) {
                    fLerp = fArr2[i8];
                } else {
                    int i9 = i8 - 1;
                    float f9 = fArr[i9];
                    fLerp = MiscUtils.lerp(fArr2[i9], fArr2[i8], (f7 - f9) / (f8 - f9));
                }
                return Color.argb((int) (fLerp * 255.0f), Color.red(i7), Color.green(i7), Color.blue(i7));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    protected static float[] mergeUniqueElements(float[] fArr, float[] fArr2) {
        if (fArr.length == 0) {
            return fArr2;
        }
        if (fArr2.length == 0) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            float f7 = i8 < fArr.length ? fArr[i8] : Float.NaN;
            float f8 = i9 < fArr2.length ? fArr2[i9] : Float.NaN;
            if (Float.isNaN(f8) || f7 < f8) {
                fArr3[i10] = f7;
                i8++;
            } else if (Float.isNaN(f7) || f8 < f7) {
                fArr3[i10] = f8;
                i9++;
            } else {
                fArr3[i10] = f7;
                i8++;
                i9++;
                i7++;
            }
        }
        return i7 == 0 ? fArr3 : Arrays.copyOf(fArr3, length - i7);
    }

    int getColorInBetweenColorStops(float f7, float f8, float[] fArr, int[] iArr) {
        if (iArr.length < 2 || f7 == fArr[0]) {
            return iArr[0];
        }
        for (int i7 = 1; i7 < fArr.length; i7++) {
            float f9 = fArr[i7];
            if (f9 >= f7 || i7 == fArr.length - 1) {
                int i8 = i7 - 1;
                float f10 = fArr[i8];
                float f11 = (f7 - f10) / (f9 - f10);
                int i9 = iArr[i7];
                int i10 = iArr[i8];
                return Color.argb((int) (f8 * 255.0f), GammaEvaluator.evaluate(f11, Color.red(i10), Color.red(i9)), GammaEvaluator.evaluate(f11, Color.green(i10), Color.green(i9)), GammaEvaluator.evaluate(f11, Color.blue(i10), Color.blue(i9)));
            }
        }
        throw new IllegalArgumentException("Unreachable code.");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    @Override // com.airbnb.lottie.parser.ValueParser
    public GradientColor parse(JsonReader jsonReader, float f7) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z6 = jsonReader.peek() == JsonReader.Token.BEGIN_ARRAY;
        if (z6) {
            jsonReader.beginArray();
        }
        while (jsonReader.hasNext()) {
            arrayList.add(Float.valueOf((float) jsonReader.nextDouble()));
        }
        if (arrayList.size() == 4 && arrayList.get(0).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add(arrayList.get(1));
            arrayList.add(arrayList.get(2));
            arrayList.add(arrayList.get(3));
            this.colorPoints = 2;
        }
        if (z6) {
            jsonReader.endArray();
        }
        if (this.colorPoints == -1) {
            this.colorPoints = arrayList.size() / 4;
        }
        int i7 = this.colorPoints;
        float[] fArr = new float[i7];
        int[] iArr = new int[i7];
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < this.colorPoints * 4; i10++) {
            int i11 = i10 / 4;
            double dFloatValue = arrayList.get(i10).floatValue();
            int i12 = i10 % 4;
            if (i12 != 0) {
                if (i12 == 1) {
                    i8 = (int) (dFloatValue * 255.0d);
                } else if (i12 == 2) {
                    i9 = (int) (dFloatValue * 255.0d);
                } else if (i12 == 3) {
                    iArr[i11] = Color.argb(255, i8, i9, (int) (dFloatValue * 255.0d));
                }
            } else if (i11 > 0) {
                float f8 = (float) dFloatValue;
                if (fArr[i11 - 1] >= f8) {
                    fArr[i11] = f8 + 0.01f;
                } else {
                    fArr[i11] = (float) dFloatValue;
                }
            } else {
                fArr[i11] = (float) dFloatValue;
            }
        }
        return addOpacityStopsToGradientIfNeeded(new GradientColor(fArr, iArr), arrayList);
    }
}
