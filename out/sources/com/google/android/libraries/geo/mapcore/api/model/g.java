package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public static int a(int i7, int i8) {
        long j7;
        long j8 = ((long) i7) + ((long) i8);
        if (j8 > -1800000000) {
            j7 = j8 > 1800000000 ? -3600000000L : 3600000000L;
            return (int) j8;
        }
        j8 += j7;
        return (int) j8;
    }
}
