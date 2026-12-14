package com.huawei.hms.scankit.p;

/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f44001a;

    static {
        int[] iArr = new int[G.a.values().length];
        f44001a = iArr;
        try {
            iArr[G.a.C40_ENCODE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f44001a[G.a.TEXT_ENCODE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f44001a[G.a.ANSIX12_ENCODE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f44001a[G.a.EDIFACT_ENCODE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f44001a[G.a.BASE256_ENCODE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
