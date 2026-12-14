package com.google.android.libraries.navigation.internal.aeg;

/* JADX INFO: loaded from: classes4.dex */
public enum as implements com.google.android.libraries.navigation.internal.adh.bm {
    GOOGLE(1),
    IMMERSIVE(2);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17759d;

    as(int i7) {
        this.f17759d = i7;
    }

    public static as b(int i7) {
        if (i7 == 1) {
            return GOOGLE;
        }
        if (i7 != 2) {
            return null;
        }
        return IMMERSIVE;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f17759d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17759d);
    }
}
