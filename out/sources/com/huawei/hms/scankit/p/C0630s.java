package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class C0630s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f44554a;

    static {
        int[] iArr = new int[C0634t.a.values().length];
        f44554a = iArr;
        try {
            iArr[C0634t.a.UPPER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f44554a[C0634t.a.LOWER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f44554a[C0634t.a.MIXED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f44554a[C0634t.a.PUNCT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f44554a[C0634t.a.DIGIT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
