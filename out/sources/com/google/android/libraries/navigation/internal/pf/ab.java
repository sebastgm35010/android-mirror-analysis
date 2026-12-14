package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
enum ab {
    SECONDARY_FIRST,
    TRAILING_EDGE_ALIGNED,
    CENTERED,
    LEADING_EDGE_ALIGNED,
    PRIMARY_FIRST;


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f31316f = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pf.ab");

    final float a(float f7, float f8) {
        float f9;
        float fMax = Math.max(f7, f8);
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return f8 / 2.0f;
        }
        if (iOrdinal == 1) {
            return (fMax - f7) / 2.0f;
        }
        if (iOrdinal == 2) {
            return 0.0f;
        }
        if (iOrdinal == 3) {
            f9 = f7 - fMax;
        } else if (iOrdinal != 4) {
            f9 = -f8;
            ((com.google.android.libraries.navigation.internal.ye.h) f31316f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(872)).s("Unsupported callout label alignment alignment: %s", this);
        } else {
            f9 = -f8;
        }
        return f9 / 2.0f;
    }

    final float b(float f7, float f8) {
        float fMax = Math.max(f7, f8);
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return (-f7) / 2.0f;
        }
        if (iOrdinal == 1) {
            return (fMax - f8) / 2.0f;
        }
        if (iOrdinal == 2) {
            return 0.0f;
        }
        if (iOrdinal == 3) {
            return (f8 - fMax) / 2.0f;
        }
        if (iOrdinal == 4) {
            return f7 / 2.0f;
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f31316f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(873)).s("Unsupported callout label alignment alignment: %s", this);
        return 0.0f;
    }
}
