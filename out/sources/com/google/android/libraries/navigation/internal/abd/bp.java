package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public enum bp implements com.google.android.libraries.navigation.internal.adh.bm {
    UNKNOWN_MAP_FACTS_TYPE(0),
    POSTAL_CODE(1),
    ADMINISTRATIVE_AREA1(2),
    ADMINISTRATIVE_AREA2(3),
    COUNTRY(4),
    LOCALITY(5),
    DEPRECATED_NEIGHBORHOOD(6),
    DEPRECATED_SCHOOL_DISTRICT(7),
    ROAD(8),
    INTERSECTION(9),
    DEPRECATED_CLICKABLE_MAPS_ROAD(10),
    DEPRECATED_ADMINISTRATIVE_AREA3(11),
    DEPRECATED_ADMINISTRATIVE_AREA4(12),
    DEPRECATED_SUBLOCALITY_LEVEL_1(13),
    POSTAL_CODE_PREFIX(14),
    ROAD_PILOT(15),
    BUILDING(16),
    SCHOOL_DISTRICT_V2(17),
    NEIGHBORHOOD_PILOT(18),
    LOGGING_ONLY_DATASET(19);


    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f10046u;

    bp(int i7) {
        this.f10046u = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bm
    public final int a() {
        return this.f10046u;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f10046u);
    }
}
