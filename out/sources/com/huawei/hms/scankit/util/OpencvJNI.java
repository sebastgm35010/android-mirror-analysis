package com.huawei.hms.scankit.util;

import com.huawei.hms.scankit.l;

/* JADX INFO: loaded from: classes5.dex */
public class OpencvJNI {
    static {
        a.c("OpencvJNI", "start load method");
        try {
            System.loadLibrary("scannative");
        } catch (UnsatisfiedLinkError unused) {
            a.b("OpencvJNI", "UnsatisfiedLinkError");
            l.a(false);
        }
    }

    public static native byte[] QRCornerDetect(byte[] bArr, int i7, int i8, float[] fArr);

    public static native float[] QuadFitting(float[] fArr, int i7, float[] fArr2);

    public static native byte[] adaptiveBinary(byte[] bArr, int i7, int i8, int i9);

    public static native byte[] imageResize(byte[] bArr, int i7, int i8, int i9, int i10);

    public static native byte[] imageRotate(byte[] bArr, int i7, int i8, int i9, int i10, float f7, double d7);

    public static void init() {
        a.c("OpencvJNI", "init()");
    }

    public static native float[] multiBarcodeDetect(byte[] bArr, int i7, int i8, int i9, boolean z6);

    public static native void setModel(byte[] bArr, int i7, float[] fArr, int i8, byte[] bArr2, int i9, byte[] bArr3, int i10);
}
