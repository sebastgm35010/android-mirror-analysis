package com.google.android.libraries.navigation.internal.acg;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f12651a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f12652b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12653c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f12654d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f12655e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f12656f = 6;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f12657g = 7;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f12658h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ int[] f12659i = {f12651a, f12652b, f12653c, f12654d, f12655e, f12656f, f12657g, f12658h};

    public static /* synthetic */ String a(int i7) {
        switch (i7) {
            case 1:
                return "STATUS_OK";
            case 2:
                return "STATUS_NOT_FOUND";
            case 3:
                return "STATUS_BAD_REQUEST";
            case 4:
                return "STATUS_SERVER_ERROR";
            case 5:
                return "STATUS_IVSERVER_AMBIGUOUS_RESPONSE";
            case 6:
                return "STATUS_OK_EMPTY";
            case 7:
                return "STATUS_OK_DATA_UNCHANGED";
            case 8:
                return "STATUS_SERVICE_UNAVAILABLE";
            default:
                return BuildConfig.TRAVIS;
        }
    }

    public static int b(int i7) {
        switch (i7) {
            case 0:
                return f12651a;
            case 1:
                return f12652b;
            case 2:
                return f12653c;
            case 3:
                return f12654d;
            case 4:
                return f12655e;
            case 5:
                return f12656f;
            case 6:
                return f12657g;
            case 7:
                return f12658h;
            default:
                return 0;
        }
    }

    public static int[] values$ar$edu$36dbbe84_0() {
        return new int[]{f12651a, f12652b, f12653c, f12654d, f12655e, f12656f, f12657g, f12658h};
    }
}
