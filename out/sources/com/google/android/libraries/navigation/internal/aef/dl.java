package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public enum dl implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_NAVIGATION_SDK_LOG_MECHANISM(0),
    UE3_ONLY(1),
    CLEARCUT_ONLY(2),
    UE3_AND_CLEARCUT(3);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f16668f;

    dl(int i7) {
        this.f16668f = i7;
    }

    public static dl b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_NAVIGATION_SDK_LOG_MECHANISM;
        }
        if (i7 == 1) {
            return UE3_ONLY;
        }
        if (i7 == 2) {
            return CLEARCUT_ONLY;
        }
        if (i7 != 3) {
            return null;
        }
        return UE3_AND_CLEARCUT;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f16668f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f16668f);
    }
}
