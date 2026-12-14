package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public enum ez implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN(0),
    DIRECTIONS(1),
    PLACE_DETAILS(2),
    START_PAGE(3),
    SEARCH(4),
    DEPRECATED_TILE(5),
    MAPS_ACTIVITIES_TIMELINE(6),
    RIDDLER(7),
    LOCAL_STREAM(8);


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f16857j;

    ez(int i7) {
        this.f16857j = i7;
    }

    public static ez b(int i7) {
        switch (i7) {
            case 0:
                return UNKNOWN;
            case 1:
                return DIRECTIONS;
            case 2:
                return PLACE_DETAILS;
            case 3:
                return START_PAGE;
            case 4:
                return SEARCH;
            case 5:
                return DEPRECATED_TILE;
            case 6:
                return MAPS_ACTIVITIES_TIMELINE;
            case 7:
                return RIDDLER;
            case 8:
                return LOCAL_STREAM;
            default:
                return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f16857j;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f16857j);
    }
}
