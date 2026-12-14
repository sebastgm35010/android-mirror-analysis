package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public enum el implements com.google.android.libraries.navigation.internal.adh.bm {
    NONE(0),
    LEFT(1),
    RIGHT(2);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f13765e;

    el(int i7) {
        this.f13765e = i7;
    }

    public static el b(int i7) {
        if (i7 == 0) {
            return NONE;
        }
        if (i7 == 1) {
            return LEFT;
        }
        if (i7 != 2) {
            return null;
        }
        return RIGHT;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f13765e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f13765e);
    }
}
