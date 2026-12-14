package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public enum jn implements com.google.android.libraries.navigation.internal.adh.bm {
    WORLD_ENCODING_UNKNOWN(0),
    WORLD_ENCODING_LAT_LNG_E7(3),
    WORLD_ENCODING_LAT_LNG_DOUBLE(4),
    SCREEN_SPACE_FLOAT(5),
    WORLD_ENCODING_MAX_PRECISION_DELTA_VARINT(6);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12442f;

    jn(int i7) {
        this.f12442f = i7;
    }

    public static jn b(int i7) {
        if (i7 == 0) {
            return WORLD_ENCODING_UNKNOWN;
        }
        if (i7 == 3) {
            return WORLD_ENCODING_LAT_LNG_E7;
        }
        if (i7 == 4) {
            return WORLD_ENCODING_LAT_LNG_DOUBLE;
        }
        if (i7 == 5) {
            return SCREEN_SPACE_FLOAT;
        }
        if (i7 != 6) {
            return null;
        }
        return WORLD_ENCODING_MAX_PRECISION_DELTA_VARINT;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f12442f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f12442f);
    }
}
