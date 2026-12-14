package com.google.android.libraries.navigation.internal.zp;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum f implements bm {
    UNKNOWN_ENGINE_TYPE(0),
    FUEL_GASOLINE(1),
    FUEL_DIESEL(2),
    FUEL_HYBRID(3),
    BATTERY_ELECTRIC(4);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f42563f;

    f(int i7) {
        this.f42563f = i7;
    }

    public static f b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_ENGINE_TYPE;
        }
        if (i7 == 1) {
            return FUEL_GASOLINE;
        }
        if (i7 == 2) {
            return FUEL_DIESEL;
        }
        if (i7 == 3) {
            return FUEL_HYBRID;
        }
        if (i7 != 4) {
            return null;
        }
        return BATTERY_ELECTRIC;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f42563f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f42563f);
    }
}
