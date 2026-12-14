package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public enum bx implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_UE3_REPORTER_FLUSH_STRATEGY(0),
    NONE(1),
    SEQUENTIAL_ON_UI_THREAD(2),
    WAIT_ON_UI_THREAD(3);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f16530f;

    bx(int i7) {
        this.f16530f = i7;
    }

    public static bx b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_UE3_REPORTER_FLUSH_STRATEGY;
        }
        if (i7 == 1) {
            return NONE;
        }
        if (i7 == 2) {
            return SEQUENTIAL_ON_UI_THREAD;
        }
        if (i7 != 3) {
            return null;
        }
        return WAIT_ON_UI_THREAD;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f16530f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f16530f);
    }
}
