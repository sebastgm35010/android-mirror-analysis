package com.google.android.libraries.navigation.internal.za;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {
    public static float a(float... fArr) {
        ar.a(fArr.length > 0);
        float fMax = fArr[0];
        for (int i7 = 1; i7 < fArr.length; i7++) {
            fMax = Math.max(fMax, fArr[i7]);
        }
        return fMax;
    }

    public static float b(float... fArr) {
        ar.a(fArr.length > 0);
        float fMin = fArr[0];
        for (int i7 = 1; i7 < fArr.length; i7++) {
            fMin = Math.min(fMin, fArr[i7]);
        }
        return fMin;
    }

    public static float[] c(Collection collection) {
        if (collection instanceof a) {
            throw null;
        }
        Object[] array = collection.toArray();
        int length = array.length;
        float[] fArr = new float[length];
        for (int i7 = 0; i7 < length; i7++) {
            Object obj = array[i7];
            ar.q(obj);
            fArr[i7] = ((Number) obj).floatValue();
        }
        return fArr;
    }
}
