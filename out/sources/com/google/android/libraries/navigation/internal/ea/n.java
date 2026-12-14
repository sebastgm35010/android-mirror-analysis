package com.google.android.libraries.navigation.internal.ea;

/* JADX INFO: loaded from: classes4.dex */
public enum n {
    CHEVRON("Navigation chevron", 4),
    CHEVRON_DISC("Navigation chevron disc", 3),
    BEARINGLESS_CHEVRON("Navigation bearingless chevron", 4),
    DIM_CHEVRON("Navigation dim chevron", 4),
    DIM_CHEVRON_DISC("Navigation dim chevron disc", 3),
    DIM_BEARINGLESS_CHEVRON("Navigation dim bearingless chevron", 4);


    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f23570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f23571h;

    n(String str, int i7) {
        this.f23570g = str;
        this.f23571h = i7;
    }

    final int a(p pVar) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return pVar.f23578e;
        }
        if (iOrdinal == 1) {
            return pVar.f23580g;
        }
        if (iOrdinal == 2) {
            return pVar.f23579f;
        }
        if (iOrdinal == 3) {
            return pVar.f23588o;
        }
        if (iOrdinal == 4) {
            return pVar.f23590q;
        }
        if (iOrdinal == 5) {
            return pVar.f23589p;
        }
        throw null;
    }
}
