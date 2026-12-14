package com.huawei.hms.scankit.p;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.ja, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class C0596ja {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f44466a;

    static {
        int[] iArr = new int[C0600ka.a.values().length];
        f44466a = iArr;
        try {
            iArr[C0600ka.a.ALPHA.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f44466a[C0600ka.a.LOWER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f44466a[C0600ka.a.MIXED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f44466a[C0600ka.a.PUNCT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f44466a[C0600ka.a.ALPHA_SHIFT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f44466a[C0600ka.a.PUNCT_SHIFT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
