package com.google.android.libraries.navigation.internal.aeg;

/* JADX INFO: loaded from: classes4.dex */
public enum ba implements com.google.android.libraries.navigation.internal.adh.bm {
    SPHERICAL(3),
    CUBIC(4);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17788d;

    ba(int i7) {
        this.f17788d = i7;
    }

    public static ba b(int i7) {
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
        return this.f17788d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17788d);
    }
}
