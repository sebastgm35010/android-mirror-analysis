package com.google.android.libraries.navigation.internal.adn;

import com.google.android.libraries.navigation.internal.adh.bm;

/* JADX INFO: loaded from: classes4.dex */
public enum m implements bm {
    UNKNOWN(0),
    CONTRACT_HAPPY_MEAL(1),
    ALLOWLIST_TOS(2),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f15437f;

    m(int i7) {
        this.f15437f = i7;
    }

    public static m b(int i7) {
        if (i7 == 0) {
            return UNKNOWN;
        }
        if (i7 == 1) {
            return CONTRACT_HAPPY_MEAL;
        }
        if (i7 != 2) {
            return null;
        }
        return ALLOWLIST_TOS;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f15437f;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(a());
    }
}
