package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bm;
import com.google.android.libraries.navigation.internal.adh.bn;

/* JADX INFO: loaded from: classes4.dex */
public enum ao implements bm {
    TRIP_RESULT_DISPLAY_STYLE_UNSPECIFIED(0),
    TRIP_RESULT_DISPLAY_STYLE_DEFAULT(1),
    TRIP_RESULT_DISPLAY_STYLE_GLANCEABLE(2);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final bn f14781e = new bn() { // from class: com.google.android.libraries.navigation.internal.acv.am
        @Override // com.google.android.libraries.navigation.internal.adh.bn
        public final /* synthetic */ bm a(int i7) {
            return ao.b(i7);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14783d;

    ao(int i7) {
        this.f14783d = i7;
    }

    public static ao b(int i7) {
        if (i7 == 0) {
            return TRIP_RESULT_DISPLAY_STYLE_UNSPECIFIED;
        }
        if (i7 == 1) {
            return TRIP_RESULT_DISPLAY_STYLE_DEFAULT;
        }
        if (i7 != 2) {
            return null;
        }
        return TRIP_RESULT_DISPLAY_STYLE_GLANCEABLE;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f14783d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f14783d);
    }
}
