package com.google.android.libraries.navigation.internal.aeg;

/* JADX INFO: loaded from: classes4.dex */
public enum bc implements com.google.android.libraries.navigation.internal.adh.bm {
    OUTDOOR(0),
    INDOOR(1);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17793d;

    bc(int i7) {
        this.f17793d = i7;
    }

    public static bc b(int i7) {
        if (i7 == 0) {
            return OUTDOOR;
        }
        if (i7 != 1) {
            return null;
        }
        return INDOOR;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f17793d;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17793d);
    }
}
