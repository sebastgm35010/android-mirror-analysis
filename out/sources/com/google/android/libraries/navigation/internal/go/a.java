package com.google.android.libraries.navigation.internal.go;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum a implements bm {
    UNKNOWN(0),
    GMM_API(1),
    PAINT(2),
    CHIME(3),
    NAV_SDK_USAGE_SERVER(4),
    HTTP(5),
    MAPS_MOBILE_SDKS(6);


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f25060i;

    a(int i7) {
        this.f25060i = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f25060i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f25060i);
    }
}
