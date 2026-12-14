package com.huawei.hms.scankit.util;

/* JADX INFO: loaded from: classes5.dex */
public class LoadOpencvJNIUtil {
    private static final String TAG = "LoadOpencvJNIUtil";

    public static byte[] QRCornerDetect(byte[] bArr, int i7, int i8, float[] fArr) {
        if (bArr != null) {
            return OpencvJNI.QRCornerDetect(bArr, i7, i8, fArr);
        }
        return null;
    }

    public static float[] QuadFitting(float[] fArr, int i7, float[] fArr2) {
        if (fArr2 != null) {
            return OpencvJNI.QuadFitting(fArr, i7, fArr2);
        }
        return null;
    }

    public static byte[] adaptivebinary(byte[] bArr, int i7, int i8, int i9) {
        if (bArr == null || i7 < i9 || i8 < i9) {
            return null;
        }
        return OpencvJNI.adaptiveBinary(bArr, i7, i8, i9);
    }

    public static byte[] imageResize(byte[] bArr, int i7, int i8, int i9, int i10) {
        if (bArr != null) {
            return OpencvJNI.imageResize(bArr, i7, i8, i9, i10);
        }
        return null;
    }

    public static byte[] imageRotate(byte[] bArr, int i7, int i8, int i9, int i10, float f7, double d7) {
        if (bArr != null) {
            return OpencvJNI.imageRotate(bArr, i7, i8, i9, i10, f7, d7);
        }
        return null;
    }

    public static float[] multiBarcodeDetect(byte[] bArr, int i7, int i8, int i9, boolean z6) {
        if (bArr != null) {
            return OpencvJNI.multiBarcodeDetect(bArr, i7, i8, i9, z6);
        }
        return null;
    }

    public static void setModel(byte[] bArr, int i7, float[] fArr, int i8, byte[] bArr2, int i9, byte[] bArr3, int i10) {
        if (bArr == null || fArr == null) {
            return;
        }
        OpencvJNI.setModel(bArr, i7, fArr, i8, bArr2, i9, bArr3, i10);
    }
}
