package com.google.android.libraries.navigation.internal.yv;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f41669a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f41670b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f41671c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f41672d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f41673e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ int[] f41674f = {f41669a, f41670b, f41671c, f41672d, f41673e};

    public static /* synthetic */ String a(int i7) {
        if (i7 == 1) {
            return "LOCATION_SAMPLES";
        }
        if (i7 == 2) {
            return "CLIENT_NAVIGATION";
        }
        if (i7 == 3) {
            return "SERVER_NAVIGATION";
        }
        if (i7 != 4) {
            return i7 != 5 ? BuildConfig.TRAVIS : "DETAILS_NOT_SET";
        }
        return "SENSOR_OBSERVATION";
    }

    public static int[] values$ar$edu$ce9322d2_0() {
        return new int[]{f41669a, f41670b, f41671c, f41672d, f41673e};
    }
}
