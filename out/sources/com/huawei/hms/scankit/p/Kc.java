package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class Kc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f44080a;

    static {
        int[] iArr = new int[Va.values().length];
        f44080a = iArr;
        try {
            iArr[Va.NUMERIC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f44080a[Va.ALPHANUMERIC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f44080a[Va.BYTE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f44080a[Va.KANJI.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
