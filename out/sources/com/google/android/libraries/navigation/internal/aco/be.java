package com.google.android.libraries.navigation.internal.aco;

import com.google.maps.android.BuildConfig;
import com.mapbox.navigation.base.trip.model.eh.RoadClass;

/* JADX INFO: loaded from: classes4.dex */
public final class be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f13428a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f13429b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13430c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ int[] f13431d = {f13428a, f13429b, f13430c};

    public static /* synthetic */ String a(int i7) {
        if (i7 == 1) {
            return "UNKNOWN_STEP_CUE_PRIORITY";
        }
        if (i7 != 2) {
            return i7 != 3 ? BuildConfig.TRAVIS : RoadClass.SECONDARY;
        }
        return RoadClass.PRIMARY;
    }

    public static int b(int i7) {
        if (i7 == 0) {
            return f13428a;
        }
        if (i7 == 1) {
            return f13429b;
        }
        if (i7 != 2) {
            return 0;
        }
        return f13430c;
    }

    public static int[] values$ar$edu$ac855105_0() {
        return new int[]{f13428a, f13429b, f13430c};
    }
}
