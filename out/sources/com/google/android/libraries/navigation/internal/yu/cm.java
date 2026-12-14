package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public enum cm implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_SYNTHESIS_TYPE(0),
    LOCAL(1),
    NETWORK(2);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f41157d;

    cm(int i7) {
        this.f41157d = i7;
    }

    public static cm b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_SYNTHESIS_TYPE;
        }
        if (i7 == 1) {
            return LOCAL;
        }
        if (i7 != 2) {
            return null;
        }
        return NETWORK;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f41157d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f41157d);
    }
}
