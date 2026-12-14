package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: classes.dex */
public class GammaEvaluator {
    private static float EOCF_sRGB(float f7) {
        return f7 <= 0.04045f ? f7 / 12.92f : (float) Math.pow((f7 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    private static float OECF_sRGB(float f7) {
        return f7 <= 0.0031308f ? f7 * 12.92f : (float) ((Math.pow(f7, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int evaluate(float f7, int i7, int i8) {
        if (i7 == i8) {
            return i7;
        }
        float f8 = ((i7 >> 24) & 255) / 255.0f;
        float fEOCF_sRGB = EOCF_sRGB(((i7 >> 16) & 255) / 255.0f);
        float fEOCF_sRGB2 = EOCF_sRGB(((i7 >> 8) & 255) / 255.0f);
        float fEOCF_sRGB3 = EOCF_sRGB((i7 & 255) / 255.0f);
        float fEOCF_sRGB4 = EOCF_sRGB(((i8 >> 16) & 255) / 255.0f);
        float f9 = f8 + (((((i8 >> 24) & 255) / 255.0f) - f8) * f7);
        float fEOCF_sRGB5 = fEOCF_sRGB2 + ((EOCF_sRGB(((i8 >> 8) & 255) / 255.0f) - fEOCF_sRGB2) * f7);
        float fEOCF_sRGB6 = fEOCF_sRGB3 + (f7 * (EOCF_sRGB((i8 & 255) / 255.0f) - fEOCF_sRGB3));
        return (Math.round(OECF_sRGB(fEOCF_sRGB + ((fEOCF_sRGB4 - fEOCF_sRGB) * f7)) * 255.0f) << 16) | (Math.round(f9 * 255.0f) << 24) | (Math.round(OECF_sRGB(fEOCF_sRGB5) * 255.0f) << 8) | Math.round(OECF_sRGB(fEOCF_sRGB6) * 255.0f);
    }
}
