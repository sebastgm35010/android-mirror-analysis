package com.google.android.libraries.navigation.internal.aeg;

/* JADX INFO: loaded from: classes4.dex */
public enum bk implements com.google.android.libraries.navigation.internal.adh.bm {
    SPHERICAL(3),
    CUBIC(4);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17822c;

    bk(int i7) {
        this.f17822c = i7;
    }

    public static bk b(int i7) {
        if (i7 == 3) {
            return SPHERICAL;
        }
        if (i7 != 4) {
            return null;
        }
        return CUBIC;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f17822c;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17822c);
    }
}
