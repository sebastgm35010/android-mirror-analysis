package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public enum df implements com.google.android.libraries.navigation.internal.adh.bm {
    PREPARE(0),
    ACT(1),
    SUCCESS(2),
    NOTE(3);


    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13624e;

    df(int i7) {
        this.f13624e = i7;
    }

    public static df b(int i7) {
        if (i7 == 0) {
            return PREPARE;
        }
        if (i7 == 1) {
            return ACT;
        }
        if (i7 == 2) {
            return SUCCESS;
        }
        if (i7 != 3) {
            return null;
        }
        return NOTE;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f13624e;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f13624e);
    }
}
