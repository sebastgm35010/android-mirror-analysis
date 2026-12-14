package com.google.android.libraries.navigation.internal.aad;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f6107a;

    static {
        int[] iArr = new int[Bitmap.Config.values().length];
        f6107a = iArr;
        try {
            iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f6107a[Bitmap.Config.ARGB_4444.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f6107a[Bitmap.Config.RGB_565.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f6107a[Bitmap.Config.ARGB_8888.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
