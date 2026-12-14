package com.google.android.libraries.navigation.internal.aeg;

/* JADX INFO: loaded from: classes4.dex */
public enum bm implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_SEARCH_FILTER(0),
    OUTDOOR(1);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17827c;

    bm(int i7) {
        this.f17827c = i7;
    }

    public static bm b(int i7) {
        if (i7 == 0) {
            return UNKNOWN_SEARCH_FILTER;
        }
        if (i7 != 1) {
            return null;
        }
        return OUTDOOR;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f17827c;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f17827c);
    }
}
