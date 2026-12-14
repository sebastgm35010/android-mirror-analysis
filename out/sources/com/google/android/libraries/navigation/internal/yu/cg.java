package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public enum cg implements com.google.android.libraries.navigation.internal.adh.bm {
    OKAY(0),
    NO_ENDPOINTS_FOUND(1),
    NO_PATH_FOUND(2);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f41141d;

    cg(int i7) {
        this.f41141d = i7;
    }

    public static cg b(int i7) {
        if (i7 == 0) {
            return OKAY;
        }
        if (i7 == 1) {
            return NO_ENDPOINTS_FOUND;
        }
        if (i7 != 2) {
            return null;
        }
        return NO_PATH_FOUND;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f41141d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f41141d);
    }
}
