package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum ar implements bm {
    UNKNOWN_PARKING_DIFFICULTY(0),
    EASY(1),
    MEDIUM(2),
    HARD(3);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f13203f;

    ar(int i7) {
        this.f13203f = i7;
    }

    public static ar b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_PARKING_DIFFICULTY;
        }
        if (i7 == 1) {
            return EASY;
        }
        if (i7 == 2) {
            return MEDIUM;
        }
        if (i7 != 3) {
            return null;
        }
        return HARD;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f13203f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f13203f);
    }
}
