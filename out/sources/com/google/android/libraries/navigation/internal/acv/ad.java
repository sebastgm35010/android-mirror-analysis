package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum ad implements bm {
    REROUTE_TYPE_BETTER_ETA(1),
    REROUTE_TYPE_AVOIDS_CLOSURE(2),
    REROUTE_TYPE_AVOIDS_VEHICLE_RESTRICTION(3),
    REROUTE_TYPE_AVOIDS_DYNAMIC_CLOSURE(4);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14751e;

    ad(int i7) {
        this.f14751e = i7;
    }

    public static ad b(int i7) {
        if (i7 == 1) {
            return REROUTE_TYPE_BETTER_ETA;
        }
        if (i7 == 2) {
            return REROUTE_TYPE_AVOIDS_CLOSURE;
        }
        if (i7 == 3) {
            return REROUTE_TYPE_AVOIDS_VEHICLE_RESTRICTION;
        }
        if (i7 != 4) {
            return null;
        }
        return REROUTE_TYPE_AVOIDS_DYNAMIC_CLOSURE;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f14751e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f14751e);
    }
}
